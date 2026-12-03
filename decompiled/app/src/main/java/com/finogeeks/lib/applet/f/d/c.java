package com.finogeeks.lib.applet.f.d;

import android.support.v4.media.session.PlaybackStateCompat;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import com.umeng.analytics.pro.dn;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.text.Typography;
import okhttp3.internal.connection.RealConnection;
import okio.Utf8;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] d = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    q b;
    long c;

    /* JADX INFO: compiled from: Buffer.java */
    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            c.this.writeByte((int) ((byte) i));
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            c.this.write(bArr, i, i2);
        }
    }

    /* JADX INFO: compiled from: Buffer.java */
    class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.c, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.c > 0) {
                return cVar.readByte() & UByte.MAX_VALUE;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return c.this.a(bArr, i, i2);
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public f d(long j) {
        return new f(f(j));
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public boolean e(long j) {
        return this.c >= j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.c;
        if (j != cVar.c) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        q qVar = this.b;
        q qVar2 = cVar.b;
        int i = qVar.b;
        int i2 = qVar2.b;
        while (j2 < this.c) {
            long jMin = Math.min(qVar.c - i, qVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (qVar.a[i] != qVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == qVar.c) {
                qVar = qVar.f;
                i = qVar.b;
            }
            if (i2 == qVar2.c) {
                qVar2 = qVar2.f;
                i2 = qVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.finogeeks.lib.applet.f.d.e, com.finogeeks.lib.applet.f.d.d
    public c f() {
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public byte[] f(long j) throws EOFException {
        w.a(this.c, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // com.finogeeks.lib.applet.f.d.d, com.finogeeks.lib.applet.f.d.t, java.io.Flushable
    public void flush() {
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public String g(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return j(jA);
        }
        if (j2 < v() && a(j2 - 1) == 13 && a(j2) == 10) {
            return j(j2);
        }
        c cVar = new c();
        a(cVar, 0L, Math.min(32L, v()));
        throw new EOFException("\\n not found: limit=" + Math.min(v(), j) + " content=" + cVar.s().b() + Typography.ellipsis);
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d h() {
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void h(long j) throws EOFException {
        if (this.c < j) {
            throw new EOFException();
        }
    }

    public int hashCode() {
        q qVar = this.b;
        if (qVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = qVar.c;
            for (int i3 = qVar.b; i3 < i2; i3++) {
                i = (i * 31) + qVar.a[i3];
            }
            qVar = qVar.f;
        } while (qVar != this.b);
        return i;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c i() {
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public String j() {
        return g(Long.MAX_VALUE);
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public byte[] k() {
        try {
            return f(this.c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public int l() {
        return w.a(readInt());
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public boolean m() {
        return this.c == 0;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public short n() {
        return w.a(readShort());
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long o() {
        int i;
        if (this.c == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i2 = 0;
        long j = 0;
        boolean z = false;
        do {
            q qVar = this.b;
            byte[] bArr = qVar.a;
            int i3 = qVar.b;
            int i4 = qVar.c;
            while (i3 < i4) {
                byte b2 = bArr[i3];
                if (b2 >= 48 && b2 <= 57) {
                    i = b2 - 48;
                } else if (b2 >= 97 && b2 <= 102) {
                    i = b2 - 87;
                } else {
                    if (b2 < 65 || b2 > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b2));
                    }
                    i = b2 - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new c().b(j).writeByte((int) b2).t());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.b = qVar.b();
                r.a(qVar);
            } else {
                qVar.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.b != null);
        this.c -= (long) i2;
        return j;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public InputStream p() {
        return new b();
    }

    public long q() {
        long j = this.c;
        if (j == 0) {
            return 0L;
        }
        q qVar = this.b.g;
        int i = qVar.c;
        return (i >= 8192 || !qVar.e) ? j : j - ((long) (i - qVar.b));
    }

    public OutputStream r() {
        return new a();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        q qVar = this.b;
        if (qVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), qVar.c - qVar.b);
        byteBuffer.put(qVar.a, qVar.b, iMin);
        qVar.b += iMin;
        this.c -= (long) iMin;
        if (qVar.b == qVar.c) {
            this.b = qVar.b();
            r.a(qVar);
        }
        return iMin;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public byte readByte() {
        long j = this.c;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        q qVar = this.b;
        int i = qVar.b;
        int i2 = qVar.c;
        int i3 = i + 1;
        byte b2 = qVar.a[i];
        this.c = j - 1;
        if (i3 == i2) {
            this.b = qVar.b();
            r.a(qVar);
        } else {
            qVar.b = i3;
        }
        return b2;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iA = a(bArr, i, bArr.length - i);
            if (iA == -1) {
                throw new EOFException();
            }
            i += iA;
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public int readInt() {
        long j = this.c;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.c);
        }
        q qVar = this.b;
        int i = qVar.b;
        int i2 = qVar.c;
        if (i2 - i < 4) {
            return ((readByte() & UByte.MAX_VALUE) << 24) | ((readByte() & UByte.MAX_VALUE) << 16) | ((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE);
        }
        byte[] bArr = qVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.c = j - 4;
        if (i5 == i2) {
            this.b = qVar.b();
            r.a(qVar);
        } else {
            qVar.b = i5;
        }
        return i6;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long readLong() {
        long j = this.c;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.c);
        }
        q qVar = this.b;
        int i = qVar.b;
        int i2 = qVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = qVar.a;
        int i3 = i + 7;
        long j2 = ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (((long) bArr[i3]) & 255);
        this.c = j - 8;
        if (i4 == i2) {
            this.b = qVar.b();
            r.a(qVar);
        } else {
            qVar.b = i4;
        }
        return j3;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public short readShort() {
        long j = this.c;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.c);
        }
        q qVar = this.b;
        int i = qVar.b;
        int i2 = qVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE));
        }
        byte[] bArr = qVar.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & UByte.MAX_VALUE) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.c = j - 2;
        if (i5 == i2) {
            this.b = qVar.b();
            r.a(qVar);
        } else {
            qVar.b = i5;
        }
        return (short) i6;
    }

    public f s() {
        return new f(k());
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void skip(long j) throws EOFException {
        while (j > 0) {
            q qVar = this.b;
            if (qVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, qVar.c - qVar.b);
            long j2 = iMin;
            this.c -= j2;
            j -= j2;
            q qVar2 = this.b;
            qVar2.b += iMin;
            if (qVar2.b == qVar2.c) {
                this.b = qVar2.b();
                r.a(qVar2);
            }
        }
    }

    public String t() {
        try {
            return a(this.c, w.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String toString() {
        return w().toString();
    }

    public int u() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.c == 0) {
            throw new EOFException();
        }
        byte bA = a(0L);
        if ((bA & ByteCompanionObject.MIN_VALUE) == 0) {
            i = bA & ByteCompanionObject.MAX_VALUE;
            i2 = 1;
            i3 = 0;
        } else if ((bA & 224) == 192) {
            i = bA & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bA & 240) == 224) {
            i = bA & dn.m;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bA & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bA & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.c < j) {
            throw new EOFException("size < " + i2 + ": " + this.c + " (to read code point prefixed 0x" + Integer.toHexString(bA) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bA2 = a(j2);
            if ((bA2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bA2 & Utf8.REPLACEMENT_BYTE);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public long v() {
        return this.c;
    }

    public f w() {
        long j = this.c;
        if (j <= 2147483647L) {
            return a((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.c);
    }

    public c a(c cVar, long j, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        w.a(this.c, j, j2);
        if (j2 == 0) {
            return this;
        }
        cVar.c += j2;
        q qVar = this.b;
        while (true) {
            long j3 = qVar.c - qVar.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            qVar = qVar.f;
        }
        while (j2 > 0) {
            q qVarC = qVar.c();
            qVarC.b = (int) (((long) qVarC.b) + j);
            qVarC.c = Math.min(qVarC.b + ((int) j2), qVarC.c);
            q qVar2 = cVar.b;
            if (qVar2 == null) {
                qVarC.g = qVarC;
                qVarC.f = qVarC;
                cVar.b = qVarC;
            } else {
                qVar2.g.a(qVarC);
            }
            j2 -= (long) (qVarC.c - qVarC.b);
            qVar = qVar.f;
            j = 0;
        }
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c c(long j) {
        boolean z;
        if (j == 0) {
            return writeByte(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return b("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < PreConnectManager.CONNECT_INTERNAL) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        q qVarC = c(i);
        byte[] bArr = qVarC.a;
        int i2 = qVarC.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = d[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        qVarC.c += i;
        this.c += (long) i;
        return this;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public c m208clone() {
        c cVar = new c();
        if (this.c == 0) {
            return cVar;
        }
        q qVarC = this.b.c();
        cVar.b = qVarC;
        qVarC.g = qVarC;
        qVarC.f = qVarC;
        for (q qVar = this.b.f; qVar != this.b; qVar = qVar.f) {
            cVar.b.g.a(qVar.c());
        }
        cVar.c = this.c;
        return cVar;
    }

    public c d(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            writeByte((i >> 6) | 192);
            writeByte((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                writeByte((i >> 12) | 224);
                writeByte(((i >> 6) & 63) | 128);
                writeByte((i & 63) | 128);
            } else {
                writeByte(63);
            }
        } else {
            if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
            }
            writeByte((i >> 18) | 240);
            writeByte(((i >> 12) & 63) | 128);
            writeByte(((i >> 6) & 63) | 128);
            writeByte((i & 63) | 128);
        }
        return this;
    }

    public void e() {
        try {
            skip(this.c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String i(long j) {
        return a(j, w.a);
    }

    String j(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (a(j2) == 13) {
                String strI = i(j2);
                skip(2L);
                return strI;
            }
        }
        String strI2 = i(j);
        skip(1L);
        return strI2;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c writeByte(int i) {
        q qVarC = c(1);
        byte[] bArr = qVarC.a;
        int i2 = qVarC.c;
        qVarC.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.c++;
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c writeInt(int i) {
        q qVarC = c(4);
        byte[] bArr = qVarC.a;
        int i2 = qVarC.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        qVarC.c = i2 + 4;
        this.c += 4;
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c writeShort(int i) {
        q qVarC = c(2);
        byte[] bArr = qVarC.a;
        int i2 = qVarC.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        qVarC.c = i2 + 2;
        this.c += 2;
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.d.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Buffer.java */
    public static final class C0079c implements Closeable {
        public c b;
        public boolean c;
        private q d;
        public byte[] f;
        public long e = -1;
        public int g = -1;
        public int h = -1;

        public int a() {
            long j = this.e;
            if (j != this.b.c) {
                return j == -1 ? a(0L) : a(j + ((long) (this.h - this.g)));
            }
            throw new IllegalStateException();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.b = null;
            this.d = null;
            this.e = -1L;
            this.f = null;
            this.g = -1;
            this.h = -1;
        }

        public int a(long j) {
            if (j >= -1) {
                c cVar = this.b;
                long j2 = cVar.c;
                if (j <= j2) {
                    if (j != -1 && j != j2) {
                        q qVar = cVar.b;
                        q qVarA = this.d;
                        long j3 = 0;
                        if (qVarA != null) {
                            long j4 = this.e - ((long) (this.g - qVarA.b));
                            if (j4 > j) {
                                j2 = j4;
                                qVarA = qVar;
                                qVar = qVarA;
                            } else {
                                j3 = j4;
                            }
                        } else {
                            qVarA = qVar;
                        }
                        if (j2 - j > j - j3) {
                            while (true) {
                                long j5 = ((long) (qVarA.c - qVarA.b)) + j3;
                                if (j < j5) {
                                    break;
                                }
                                qVarA = qVarA.f;
                                j3 = j5;
                            }
                        } else {
                            while (j2 > j) {
                                qVar = qVar.g;
                                j2 -= (long) (qVar.c - qVar.b);
                            }
                            qVarA = qVar;
                            j3 = j2;
                        }
                        if (this.c && qVarA.d) {
                            q qVarD = qVarA.d();
                            c cVar2 = this.b;
                            if (cVar2.b == qVarA) {
                                cVar2.b = qVarD;
                            }
                            qVarA = qVarA.a(qVarD);
                            qVarA.g.b();
                        }
                        this.d = qVarA;
                        this.e = j;
                        this.f = qVarA.a;
                        this.g = qVarA.b + ((int) (j - j3));
                        int i = qVarA.c;
                        this.h = i;
                        return i - this.g;
                    }
                    this.d = null;
                    this.e = j;
                    this.f = null;
                    this.g = -1;
                    this.h = -1;
                    return -1;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.b.c)));
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c b(String str) {
        return a(str, 0, str.length());
    }

    public c k(long j) {
        q qVarC = c(8);
        byte[] bArr = qVarC.a;
        int i = qVarC.c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        qVarC.c = i + 8;
        this.c += 8;
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c b(int i) {
        return writeInt(w.a(i));
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            w.a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                q qVarC = c(1);
                int iMin = Math.min(i3 - i, 8192 - qVarC.c);
                System.arraycopy(bArr, i, qVarC.a, qVarC.c, iMin);
                i += iMin;
                qVarC.c += iMin;
            }
            this.c += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c b(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        q qVarC = c(iNumberOfTrailingZeros);
        byte[] bArr = qVarC.a;
        int i = qVarC.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = d[(int) (15 & j)];
            j >>>= 4;
        }
        qVarC.c += iNumberOfTrailingZeros;
        this.c += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public v g() {
        return v.d;
    }

    @Override // com.finogeeks.lib.applet.f.d.t
    public void b(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar != this) {
            w.a(cVar.c, 0L, j);
            while (j > 0) {
                q qVar = cVar.b;
                if (j < qVar.c - qVar.b) {
                    q qVar2 = this.b;
                    q qVar3 = qVar2 != null ? qVar2.g : null;
                    if (qVar3 != null && qVar3.e) {
                        if ((((long) qVar3.c) + j) - ((long) (qVar3.d ? 0 : qVar3.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            cVar.b.a(qVar3, (int) j);
                            cVar.c -= j;
                            this.c += j;
                            return;
                        }
                    }
                    cVar.b = cVar.b.a((int) j);
                }
                q qVar4 = cVar.b;
                long j2 = qVar4.c - qVar4.b;
                cVar.b = qVar4.b();
                q qVar5 = this.b;
                if (qVar5 == null) {
                    this.b = qVar4;
                    qVar4.g = qVar4;
                    qVar4.f = qVar4;
                } else {
                    qVar5.g.a(qVar4).a();
                }
                cVar.c -= j2;
                this.c += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            int i = iRemaining;
            while (i > 0) {
                q qVarC = c(1);
                int iMin = Math.min(i, 8192 - qVarC.c);
                byteBuffer.get(qVarC.a, qVarC.c, iMin);
                i -= iMin;
                qVarC.c += iMin;
            }
            this.c += (long) iRemaining;
            return iRemaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte a(long j) {
        w.a(this.c, j, 1L);
        long j2 = this.c;
        if (j2 - j > j) {
            q qVar = this.b;
            while (true) {
                int i = qVar.c;
                int i2 = qVar.b;
                long j3 = i - i2;
                if (j < j3) {
                    return qVar.a[i2 + ((int) j)];
                }
                j -= j3;
                qVar = qVar.f;
            }
        } else {
            long j4 = j - j2;
            q qVar2 = this.b.g;
            while (true) {
                int i3 = qVar2.c;
                int i4 = qVar2.b;
                j4 += (long) (i3 - i4);
                if (j4 >= 0) {
                    return qVar2.a[i4 + ((int) j4)];
                }
                qVar2 = qVar2.g;
            }
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void a(c cVar, long j) throws EOFException {
        long j2 = this.c;
        if (j2 >= j) {
            cVar.b(this, j);
        } else {
            cVar.b(this, j2);
            throw new EOFException();
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long a(t tVar) {
        long j = this.c;
        if (j > 0) {
            tVar.b(this, j);
        }
        return j;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public String a(Charset charset) {
        try {
            return a(this.c, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    q c(int i) {
        if (i >= 1 && i <= 8192) {
            q qVar = this.b;
            if (qVar == null) {
                q qVarA = r.a();
                this.b = qVarA;
                qVarA.g = qVarA;
                qVarA.f = qVarA;
                return qVarA;
            }
            q qVar2 = qVar.g;
            return (qVar2.c + i > 8192 || !qVar2.e) ? qVar2.a(r.a()) : qVar2;
        }
        throw new IllegalArgumentException();
    }

    public String a(long j, Charset charset) {
        w.a(this.c, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        q qVar = this.b;
        int i = qVar.b;
        if (((long) i) + j > qVar.c) {
            return new String(f(j), charset);
        }
        String str = new String(qVar.a, i, (int) j, charset);
        qVar.b = (int) (((long) qVar.b) + j);
        this.c -= j;
        if (qVar.b == qVar.c) {
            this.b = qVar.b();
            r.a(qVar);
        }
        return str;
    }

    public long b(f fVar) {
        return a(fVar, 0L);
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public long c(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j2 = this.c;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.b(this, j);
            return j;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    public int a(byte[] bArr, int i, int i2) {
        w.a(bArr.length, i, i2);
        q qVar = this.b;
        if (qVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, qVar.c - qVar.b);
        System.arraycopy(qVar.a, qVar.b, bArr, i, iMin);
        qVar.b += iMin;
        this.c -= (long) iMin;
        if (qVar.b == qVar.c) {
            this.b = qVar.b();
            r.a(qVar);
        }
        return iMin;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c a(f fVar) {
        if (fVar != null) {
            fVar.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    public c a(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    q qVarC = c(1);
                    byte[] bArr = qVarC.a;
                    int i3 = qVarC.c - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = qVarC.c;
                    int i6 = (i3 + i) - i5;
                    qVarC.c = i5 + i6;
                    this.c += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        writeByte((cCharAt2 >> 6) | 192);
                        writeByte((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            writeByte((i8 >> 18) | 240);
                            writeByte(((i8 >> 12) & 63) | 128);
                            writeByte(((i8 >> 6) & 63) | 128);
                            writeByte((i8 & 63) | 128);
                            i += 2;
                        } else {
                            writeByte(63);
                            i = i7;
                        }
                    } else {
                        writeByte((cCharAt2 >> '\f') | 224);
                        writeByte(((cCharAt2 >> 6) & 63) | 128);
                        writeByte((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public c a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(w.a)) {
                    return a(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return write(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public long a(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jC = uVar.c(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jC == -1) {
                return j;
            }
            j += jC;
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long a(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    public long a(byte b2, long j, long j2) {
        q qVar;
        long j3 = 0;
        if (j >= 0 && j2 >= j) {
            long j4 = this.c;
            long j5 = j2 > j4 ? j4 : j2;
            if (j == j5 || (qVar = this.b) == null) {
                return -1L;
            }
            if (j4 - j < j) {
                while (j4 > j) {
                    qVar = qVar.g;
                    j4 -= (long) (qVar.c - qVar.b);
                }
            } else {
                while (true) {
                    long j6 = ((long) (qVar.c - qVar.b)) + j3;
                    if (j6 >= j) {
                        break;
                    }
                    qVar = qVar.f;
                    j3 = j6;
                }
                j4 = j3;
            }
            long j7 = j;
            while (j4 < j5) {
                byte[] bArr = qVar.a;
                int iMin = (int) Math.min(qVar.c, (((long) qVar.b) + j5) - j4);
                for (int i = (int) ((((long) qVar.b) + j7) - j4); i < iMin; i++) {
                    if (bArr[i] == b2) {
                        return ((long) (i - qVar.b)) + j4;
                    }
                }
                j4 += (long) (qVar.c - qVar.b);
                qVar = qVar.f;
                j7 = j4;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.c), Long.valueOf(j), Long.valueOf(j2)));
    }

    public long a(f fVar, long j) {
        if (fVar.e() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j2 = 0;
        if (j >= 0) {
            q qVar = this.b;
            long j3 = -1;
            if (qVar == null) {
                return -1L;
            }
            long j4 = this.c;
            if (j4 - j < j) {
                while (j4 > j) {
                    qVar = qVar.g;
                    j4 -= (long) (qVar.c - qVar.b);
                }
            } else {
                while (true) {
                    long j5 = ((long) (qVar.c - qVar.b)) + j2;
                    if (j5 >= j) {
                        break;
                    }
                    qVar = qVar.f;
                    j2 = j5;
                }
                j4 = j2;
            }
            byte bA = fVar.a(0);
            int iE = fVar.e();
            long j6 = 1 + (this.c - ((long) iE));
            long j7 = j;
            q qVar2 = qVar;
            long j8 = j4;
            while (j8 < j6) {
                byte[] bArr = qVar2.a;
                int iMin = (int) Math.min(qVar2.c, (((long) qVar2.b) + j6) - j8);
                int i = (int) ((((long) qVar2.b) + j7) - j8);
                while (i < iMin) {
                    if (bArr[i] == bA) {
                        if (a(qVar2, i + 1, fVar, 1, iE)) {
                            return ((long) (i - qVar2.b)) + j8;
                        }
                    }
                    i++;
                    bArr = bArr;
                }
                j8 += (long) (qVar2.c - qVar2.b);
                qVar2 = qVar2.f;
                j7 = j8;
                j3 = -1;
            }
            return j3;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public boolean a(long j, f fVar) {
        return a(j, fVar, 0, fVar.e());
    }

    public boolean a(long j, f fVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.c - j < i2 || fVar.e() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (a(((long) i3) + j) != fVar.a(i + i3)) {
                return false;
            }
        }
        return true;
    }

    private boolean a(q qVar, int i, f fVar, int i2, int i3) {
        int i4 = qVar.c;
        byte[] bArr = qVar.a;
        while (i2 < i3) {
            if (i == i4) {
                qVar = qVar.f;
                byte[] bArr2 = qVar.a;
                bArr = bArr2;
                i = qVar.b;
                i4 = qVar.c;
            }
            if (bArr[i] != fVar.a(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public f a(int i) {
        if (i == 0) {
            return f.f;
        }
        return new s(this, i);
    }

    public C0079c a(C0079c c0079c) {
        if (c0079c.b == null) {
            c0079c.b = this;
            c0079c.c = true;
            return c0079c;
        }
        throw new IllegalStateException("already attached to a buffer");
    }
}
