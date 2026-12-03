package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import com.umeng.analytics.pro.dn;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.text.Typography;
import okhttp3.internal.connection.RealConnection;
import okio.Utf8;
import okio.internal.BufferKt;

/* JADX INFO: loaded from: classes2.dex */
public final class bb implements db, cb, Cloneable, ByteChannel {
    public static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public static final int d = 65533;

    @Nullable
    public vb a;
    public long b;

    public class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return bb.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            bb.this.writeByte((int) ((byte) i));
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            bb.this.write(bArr, i, i2);
        }
    }

    public class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(bb.this.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            bb bbVar = bb.this;
            if (bbVar.b > 0) {
                return bbVar.readByte() & UByte.MAX_VALUE;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return bb.this.read(bArr, i, i2);
        }

        public String toString() {
            return bb.this + ".inputStream()";
        }
    }

    public static final class c implements Closeable {
        public bb a;
        public boolean b;
        public vb c;
        public byte[] e;
        public long d = -1;
        public int f = -1;
        public int g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.a = null;
            this.c = null;
            this.d = -1L;
            this.e = null;
            this.f = -1;
            this.g = -1;
        }

        public final long d(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i);
            }
            if (i > 8192) {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i);
            }
            bb bbVar = this.a;
            if (bbVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long j = bbVar.b;
            vb vbVarE = bbVar.e(i);
            int i2 = 8192 - vbVarE.c;
            vbVarE.c = 8192;
            long j2 = i2;
            this.a.b = j + j2;
            this.c = vbVarE;
            this.d = j;
            this.e = vbVarE.a;
            this.f = 8192 - i2;
            this.g = 8192;
            return j2;
        }

        public final long j(long j) {
            bb bbVar = this.a;
            if (bbVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j2 = bbVar.b;
            if (j <= j2) {
                if (j < 0) {
                    throw new IllegalArgumentException("newSize < 0: " + j);
                }
                long j3 = j2 - j;
                while (j3 > 0) {
                    bb bbVar2 = this.a;
                    vb vbVar = bbVar2.a.g;
                    int i = vbVar.c;
                    long j4 = i - vbVar.b;
                    if (j4 > j3) {
                        vbVar.c = (int) (((long) i) - j3);
                        break;
                    }
                    bbVar2.a = vbVar.b();
                    wb.a(vbVar);
                    j3 -= j4;
                }
                this.c = null;
                this.d = j;
                this.e = null;
                this.f = -1;
                this.g = -1;
            } else if (j > j2) {
                long j5 = j - j2;
                boolean z = true;
                while (j5 > 0) {
                    vb vbVarE = this.a.e(1);
                    int iMin = (int) Math.min(j5, 8192 - vbVarE.c);
                    vbVarE.c += iMin;
                    j5 -= (long) iMin;
                    if (z) {
                        this.c = vbVarE;
                        this.d = j2;
                        this.e = vbVarE.a;
                        int i2 = vbVarE.c;
                        this.f = i2 - iMin;
                        this.g = i2;
                        z = false;
                    }
                }
            }
            this.a.b = j;
            return j2;
        }

        public final int k(long j) {
            if (j >= -1) {
                bb bbVar = this.a;
                long j2 = bbVar.b;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.c = null;
                        this.d = j;
                        this.e = null;
                        this.f = -1;
                        this.g = -1;
                        return -1;
                    }
                    vb vbVar = bbVar.a;
                    vb vbVarA = this.c;
                    long j3 = 0;
                    if (vbVarA != null) {
                        long j4 = this.d - ((long) (this.f - vbVarA.b));
                        if (j4 > j) {
                            j2 = j4;
                            vbVarA = vbVar;
                            vbVar = vbVarA;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        vbVarA = vbVar;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            long j5 = ((long) (vbVarA.c - vbVarA.b)) + j3;
                            if (j < j5) {
                                break;
                            }
                            vbVarA = vbVarA.f;
                            j3 = j5;
                        }
                    } else {
                        while (j2 > j) {
                            vbVar = vbVar.g;
                            j2 -= (long) (vbVar.c - vbVar.b);
                        }
                        vbVarA = vbVar;
                        j3 = j2;
                    }
                    if (this.b && vbVarA.d) {
                        vb vbVarD = vbVarA.d();
                        bb bbVar2 = this.a;
                        if (bbVar2.a == vbVarA) {
                            bbVar2.a = vbVarD;
                        }
                        vbVarA = vbVarA.a(vbVarD);
                        vbVarA.g.b();
                    }
                    this.c = vbVarA;
                    this.d = j;
                    this.e = vbVarA.a;
                    this.f = vbVarA.b + ((int) (j - j3));
                    int i = vbVarA.c;
                    this.g = i;
                    return i - this.f;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.a.b)));
        }

        public final int s() {
            long j = this.d;
            if (j != this.a.b) {
                return k(j == -1 ? 0L : j + ((long) (this.g - this.f)));
            }
            throw new IllegalStateException();
        }
    }

    private eb a(String str, eb ebVar) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(ebVar.m(), str));
            vb vbVar = this.a;
            if (vbVar != null) {
                mac.update(vbVar.a, this.a.b, this.a.c - this.a.b);
                vb vbVar2 = this.a;
                while (true) {
                    vbVar2 = vbVar2.f;
                    if (vbVar2 == this.a) {
                        break;
                    }
                    mac.update(vbVar2.a, vbVar2.b, vbVar2.c - vbVar2.b);
                }
            }
            return eb.e(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private void a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            vb vbVarE = e(1);
            int i = inputStream.read(vbVarE.a, vbVarE.c, (int) Math.min(j, 8192 - vbVarE.c));
            if (i == -1) {
                if (vbVarE.b == vbVarE.c) {
                    this.a = vbVarE.b();
                    wb.a(vbVarE);
                }
                if (!z) {
                    throw new EOFException();
                }
                return;
            }
            vbVarE.c += i;
            long j2 = i;
            this.b += j2;
            j -= j2;
        }
    }

    private boolean a(vb vbVar, int i, eb ebVar, int i2, int i3) {
        int i4 = vbVar.c;
        byte[] bArr = vbVar.a;
        while (i2 < i3) {
            if (i == i4) {
                vbVar = vbVar.f;
                byte[] bArr2 = vbVar.a;
                bArr = bArr2;
                i = vbVar.b;
                i4 = vbVar.c;
            }
            if (bArr[i] != ebVar.a(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    private eb b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            vb vbVar = this.a;
            if (vbVar != null) {
                messageDigest.update(vbVar.a, this.a.b, this.a.c - this.a.b);
                vb vbVar2 = this.a;
                while (true) {
                    vbVar2 = vbVar2.f;
                    if (vbVar2 == this.a) {
                        break;
                    }
                    messageDigest.update(vbVar2.a, vbVar2.b, vbVar2.c - vbVar2.b);
                }
            }
            return eb.e(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final eb A() {
        return b("SHA-512");
    }

    public final long B() {
        return this.b;
    }

    public final eb C() {
        long j = this.b;
        if (j <= 2147483647L) {
            return d((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }

    @Override // com.huawei.hms.network.embedded.db
    public int a(pb pbVar) {
        int iA = a(pbVar, false);
        if (iA == -1) {
            return -1;
        }
        try {
            skip(pbVar.a[iA].j());
            return iA;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public int a(pb pbVar, boolean z) {
        int i;
        int i2;
        vb vbVar;
        int i3;
        int i4;
        vb vbVar2 = this.a;
        int i5 = -2;
        if (vbVar2 == null) {
            if (z) {
                return -2;
            }
            return pbVar.indexOf(eb.f);
        }
        byte[] bArr = vbVar2.a;
        int i6 = vbVar2.b;
        int i7 = vbVar2.c;
        int[] iArr = pbVar.b;
        vb vbVar3 = vbVar2;
        int i8 = 0;
        int i9 = -1;
        loop0: while (true) {
            int i10 = i8 + 1;
            int i11 = iArr[i8];
            int i12 = i8 + 2;
            int i13 = iArr[i10];
            if (i13 != -1) {
                i9 = i13;
            }
            if (vbVar3 == null) {
                break;
            }
            if (i11 >= 0) {
                int i14 = i6 + 1;
                int i15 = bArr[i6] & UByte.MAX_VALUE;
                int i16 = i12 + i11;
                while (i12 != i16) {
                    if (i15 == iArr[i12]) {
                        i = iArr[i12 + i11];
                        if (i14 == i7) {
                            vbVar3 = vbVar3.f;
                            i2 = vbVar3.b;
                            bArr = vbVar3.a;
                            i7 = vbVar3.c;
                            if (vbVar3 == vbVar2) {
                                vbVar3 = null;
                            }
                        } else {
                            i2 = i14;
                        }
                    } else {
                        i12++;
                    }
                }
                return i9;
            }
            int i17 = i12 + (i11 * (-1));
            while (true) {
                int i18 = i6 + 1;
                int i19 = i12 + 1;
                if ((bArr[i6] & UByte.MAX_VALUE) != iArr[i12]) {
                    return i9;
                }
                boolean z2 = i19 == i17;
                if (i18 == i7) {
                    vb vbVar4 = vbVar3.f;
                    i4 = vbVar4.b;
                    byte[] bArr2 = vbVar4.a;
                    i3 = vbVar4.c;
                    if (vbVar4 != vbVar2) {
                        vbVar = vbVar4;
                        bArr = bArr2;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        bArr = bArr2;
                        vbVar = null;
                    }
                } else {
                    vbVar = vbVar3;
                    i3 = i7;
                    i4 = i18;
                }
                if (z2) {
                    i = iArr[i19];
                    i2 = i4;
                    i7 = i3;
                    vbVar3 = vbVar;
                    break;
                }
                i6 = i4;
                i7 = i3;
                vbVar3 = vbVar;
                i12 = i19;
            }
            if (i >= 0) {
                return i;
            }
            i8 = -i;
            i6 = i2;
            i5 = -2;
        }
        return z ? i5 : i9;
    }

    @Override // com.huawei.hms.network.embedded.db
    public long a(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.db
    public long a(byte b2, long j) {
        return a(b2, j, Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.db
    public long a(byte b2, long j, long j2) {
        vb vbVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.b;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (vbVar = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                vbVar = vbVar.g;
                j4 -= (long) (vbVar.c - vbVar.b);
            }
        } else {
            while (true) {
                long j6 = ((long) (vbVar.c - vbVar.b)) + j3;
                if (j6 >= j) {
                    break;
                }
                vbVar = vbVar.f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = vbVar.a;
            int iMin = (int) Math.min(vbVar.c, (((long) vbVar.b) + j5) - j4);
            for (int i = (int) ((((long) vbVar.b) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - vbVar.b)) + j4;
                }
            }
            j4 += (long) (vbVar.c - vbVar.b);
            vbVar = vbVar.f;
            j7 = j4;
        }
        return -1L;
    }

    @Override // com.huawei.hms.network.embedded.db
    public long a(eb ebVar, long j) throws IOException {
        if (ebVar.j() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        vb vbVar = this.a;
        long j3 = -1;
        if (vbVar == null) {
            return -1L;
        }
        long j4 = this.b;
        if (j4 - j < j) {
            while (j4 > j) {
                vbVar = vbVar.g;
                j4 -= (long) (vbVar.c - vbVar.b);
            }
        } else {
            while (true) {
                long j5 = ((long) (vbVar.c - vbVar.b)) + j2;
                if (j5 >= j) {
                    break;
                }
                vbVar = vbVar.f;
                j2 = j5;
            }
            j4 = j2;
        }
        byte bA = ebVar.a(0);
        int iJ = ebVar.j();
        long j6 = 1 + (this.b - ((long) iJ));
        long j7 = j;
        vb vbVar2 = vbVar;
        long j8 = j4;
        while (j8 < j6) {
            byte[] bArr = vbVar2.a;
            int iMin = (int) Math.min(vbVar2.c, (((long) vbVar2.b) + j6) - j8);
            int i = (int) ((((long) vbVar2.b) + j7) - j8);
            while (i < iMin) {
                if (bArr[i] == bA) {
                    if (a(vbVar2, i + 1, ebVar, 1, iJ)) {
                        return ((long) (i - vbVar2.b)) + j8;
                    }
                }
                i++;
                bArr = bArr;
            }
            j8 += (long) (vbVar2.c - vbVar2.b);
            vbVar2 = vbVar2.f;
            j7 = j8;
            j3 = -1;
        }
        return j3;
    }

    @Override // com.huawei.hms.network.embedded.db
    public long a(yb ybVar) throws IOException {
        long j = this.b;
        if (j > 0) {
            ybVar.write(this, j);
        }
        return j;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public long a(zb zbVar) throws IOException {
        if (zbVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = zbVar.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public final c a(c cVar) {
        if (cVar.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        cVar.a = this;
        cVar.b = true;
        return cVar;
    }

    @Override // com.huawei.hms.network.embedded.db, com.huawei.hms.network.embedded.cb
    public bb a() {
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a(int i) {
        return writeInt(cc.a(i));
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a(long j) {
        boolean z;
        if (j == 0) {
            return writeByte(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return a("-9223372036854775808");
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
        vb vbVarE = e(i);
        byte[] bArr = vbVarE.a;
        int i2 = vbVarE.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        vbVarE.c += i;
        this.b += (long) i;
        return this;
    }

    public final bb a(bb bbVar, long j, long j2) {
        if (bbVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        cc.a(this.b, j, j2);
        if (j2 == 0) {
            return this;
        }
        bbVar.b += j2;
        vb vbVar = this.a;
        while (true) {
            long j3 = vbVar.c - vbVar.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            vbVar = vbVar.f;
        }
        while (j2 > 0) {
            vb vbVarC = vbVar.c();
            vbVarC.b = (int) (((long) vbVarC.b) + j);
            vbVarC.c = Math.min(vbVarC.b + ((int) j2), vbVarC.c);
            vb vbVar2 = bbVar.a;
            if (vbVar2 == null) {
                vbVarC.g = vbVarC;
                vbVarC.f = vbVarC;
                bbVar.a = vbVarC;
            } else {
                vbVar2.g.a(vbVarC);
            }
            j2 -= (long) (vbVarC.c - vbVarC.b);
            vbVar = vbVar.f;
            j = 0;
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a(eb ebVar) {
        if (ebVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        ebVar.a(this);
        return this;
    }

    public final bb a(InputStream inputStream) throws IOException {
        a(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    public final bb a(InputStream inputStream, long j) throws IOException {
        if (j >= 0) {
            a(inputStream, j, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    public final bb a(OutputStream outputStream) throws IOException {
        return a(outputStream, 0L, this.b);
    }

    public final bb a(OutputStream outputStream, long j) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        cc.a(this.b, 0L, j);
        vb vbVar = this.a;
        while (j > 0) {
            int iMin = (int) Math.min(j, vbVar.c - vbVar.b);
            outputStream.write(vbVar.a, vbVar.b, iMin);
            vbVar.b += iMin;
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            if (vbVar.b == vbVar.c) {
                vb vbVarB = vbVar.b();
                this.a = vbVarB;
                wb.a(vbVar);
                vbVar = vbVarB;
            }
        }
        return this;
    }

    public final bb a(OutputStream outputStream, long j, long j2) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        cc.a(this.b, j, j2);
        if (j2 == 0) {
            return this;
        }
        vb vbVar = this.a;
        while (true) {
            long j3 = vbVar.c - vbVar.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            vbVar = vbVar.f;
        }
        while (j2 > 0) {
            int i = (int) (((long) vbVar.b) + j);
            int iMin = (int) Math.min(vbVar.c - i, j2);
            outputStream.write(vbVar.a, i, iMin);
            j2 -= (long) iMin;
            vbVar = vbVar.f;
            j = 0;
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a(String str) {
        return a(str, 0, str.length());
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a(String str, int i, int i2) {
        char cCharAt;
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                vb vbVarE = e(1);
                byte[] bArr = vbVarE.a;
                int i4 = vbVarE.c - i;
                int iMin = Math.min(i2, 8192 - i4);
                int i5 = i + 1;
                bArr[i + i4] = (byte) cCharAt2;
                while (true) {
                    i = i5;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i5 = i + 1;
                    bArr[i + i4] = (byte) cCharAt;
                }
                int i6 = vbVarE.c;
                int i7 = (i4 + i) - i6;
                vbVarE.c = i6 + i7;
                this.b += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    i3 = (cCharAt2 >> 6) | 192;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    writeByte((cCharAt2 >> '\f') | 224);
                    i3 = ((cCharAt2 >> 6) & 63) | 128;
                } else {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        writeByte(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        writeByte((i9 >> 18) | 240);
                        writeByte(((i9 >> 12) & 63) | 128);
                        writeByte(((i9 >> 6) & 63) | 128);
                        writeByte((i9 & 63) | 128);
                        i += 2;
                    }
                }
                writeByte(i3);
                writeByte((cCharAt2 & '?') | 128);
                i++;
            }
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(cc.a)) {
            return a(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return write(bytes, 0, bytes.length);
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a(String str, Charset charset) {
        return a(str, 0, str.length(), charset);
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(zb zbVar, long j) throws IOException {
        while (j > 0) {
            long j2 = zbVar.read(this, j);
            if (j2 == -1) {
                throw new EOFException();
            }
            j -= j2;
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.db
    public String a(long j, Charset charset) throws EOFException {
        cc.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        vb vbVar = this.a;
        int i = vbVar.b;
        if (((long) i) + j > vbVar.c) {
            return new String(g(j), charset);
        }
        String str = new String(vbVar.a, i, (int) j, charset);
        vbVar.b = (int) (((long) vbVar.b) + j);
        this.b -= j;
        if (vbVar.b == vbVar.c) {
            this.a = vbVar.b();
            wb.a(vbVar);
        }
        return str;
    }

    @Override // com.huawei.hms.network.embedded.db
    public String a(Charset charset) {
        try {
            return a(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public void a(bb bbVar, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            bbVar.write(this, j);
        } else {
            bbVar.write(this, j2);
            throw new EOFException();
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public boolean a(long j, eb ebVar) {
        return a(j, ebVar, 0, ebVar.j());
    }

    @Override // com.huawei.hms.network.embedded.db
    public boolean a(long j, eb ebVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.b - j < i2 || ebVar.j() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (j(((long) i3) + j) != ebVar.a(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.huawei.hms.network.embedded.db
    public long b(eb ebVar) throws IOException {
        return a(ebVar, 0L);
    }

    @Override // com.huawei.hms.network.embedded.db
    public long b(eb ebVar, long j) {
        int i;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        vb vbVar = this.a;
        if (vbVar == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                vbVar = vbVar.g;
                j3 -= (long) (vbVar.c - vbVar.b);
            }
        } else {
            while (true) {
                long j4 = ((long) (vbVar.c - vbVar.b)) + j2;
                if (j4 >= j) {
                    break;
                }
                vbVar = vbVar.f;
                j2 = j4;
            }
            j3 = j2;
        }
        if (ebVar.j() == 2) {
            byte bA = ebVar.a(0);
            byte bA2 = ebVar.a(1);
            while (j3 < this.b) {
                byte[] bArr = vbVar.a;
                i = (int) ((((long) vbVar.b) + j) - j3);
                int i2 = vbVar.c;
                while (i < i2) {
                    byte b2 = bArr[i];
                    if (b2 == bA || b2 == bA2) {
                        return ((long) (i - vbVar.b)) + j3;
                    }
                    i++;
                }
                j3 += (long) (vbVar.c - vbVar.b);
                vbVar = vbVar.f;
                j = j3;
            }
            return -1L;
        }
        byte[] bArrE = ebVar.e();
        while (j3 < this.b) {
            byte[] bArr2 = vbVar.a;
            i = (int) ((((long) vbVar.b) + j) - j3);
            int i3 = vbVar.c;
            while (i < i3) {
                byte b3 = bArr2[i];
                for (byte b4 : bArrE) {
                    if (b3 == b4) {
                        return ((long) (i - vbVar.b)) + j3;
                    }
                }
                i++;
            }
            j3 += (long) (vbVar.c - vbVar.b);
            vbVar = vbVar.f;
            j = j3;
        }
        return -1L;
    }

    public final c b(c cVar) {
        if (cVar.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        cVar.a = this;
        cVar.b = false;
        return cVar;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb b(int i) {
        return writeShort((int) cc.a((short) i));
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb b(long j) {
        return writeLong(cc.a(j));
    }

    public final bb b(OutputStream outputStream) throws IOException {
        return a(outputStream, this.b);
    }

    @Override // com.huawei.hms.network.embedded.cb
    public OutputStream b() {
        return new a();
    }

    @Override // com.huawei.hms.network.embedded.db
    public long c(eb ebVar) {
        return b(ebVar, 0L);
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb c(int i) {
        int i2;
        int i3;
        if (i >= 128) {
            if (i < 2048) {
                i3 = (i >> 6) | 192;
            } else {
                if (i < 65536) {
                    if (i < 55296 || i > 57343) {
                        i2 = (i >> 12) | 224;
                    } else {
                        writeByte(63);
                    }
                } else {
                    if (i > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    writeByte((i >> 18) | 240);
                    i2 = ((i >> 12) & 63) | 128;
                }
                writeByte(i2);
                i3 = ((i >> 6) & 63) | 128;
            }
            writeByte(i3);
            i = (i & 63) | 128;
            writeByte(i);
        } else {
            writeByte(i);
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb c(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        vb vbVarE = e(iNumberOfTrailingZeros);
        byte[] bArr = vbVarE.a;
        int i = vbVarE.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        vbVarE.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb c() {
        return this;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public bb m236clone() {
        bb bbVar = new bb();
        if (this.b == 0) {
            return bbVar;
        }
        vb vbVarC = this.a.c();
        bbVar.a = vbVarC;
        vbVarC.g = vbVarC;
        vbVarC.f = vbVarC;
        vb vbVar = this.a;
        while (true) {
            vbVar = vbVar.f;
            if (vbVar == this.a) {
                bbVar.b = this.b;
                return bbVar;
            }
            bbVar.a.g.a(vbVar.c());
        }
    }

    @Override // com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
    public void close() {
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb d() {
        return this;
    }

    public final eb d(int i) {
        return i == 0 ? eb.f : new xb(this, i);
    }

    @Override // com.huawei.hms.network.embedded.db
    public eb d(long j) throws EOFException {
        return new eb(g(j));
    }

    public final eb d(eb ebVar) {
        return a("HmacSHA1", ebVar);
    }

    @Override // com.huawei.hms.network.embedded.db
    public int e() {
        return cc.a(readInt());
    }

    public final eb e(eb ebVar) {
        return a("HmacSHA256", ebVar);
    }

    public vb e(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        vb vbVar = this.a;
        if (vbVar != null) {
            vb vbVar2 = vbVar.g;
            return (vbVar2.c + i > 8192 || !vbVar2.e) ? vbVar2.a(wb.a()) : vbVar2;
        }
        vb vbVarA = wb.a();
        this.a = vbVarA;
        vbVarA.g = vbVarA;
        vbVarA.f = vbVarA;
        return vbVarA;
    }

    @Override // com.huawei.hms.network.embedded.db
    public String e(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return k(jA);
        }
        if (j2 < B() && j(j2 - 1) == 13 && j(j2) == 10) {
            return k(j2);
        }
        bb bbVar = new bb();
        a(bbVar, 0L, Math.min(32L, B()));
        throw new EOFException("\\n not found: limit=" + Math.min(B(), j) + " content=" + bbVar.r().d() + Typography.ellipsis);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb)) {
            return false;
        }
        bb bbVar = (bb) obj;
        long j = this.b;
        if (j != bbVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        vb vbVar = this.a;
        vb vbVar2 = bbVar.a;
        int i = vbVar.b;
        int i2 = vbVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(vbVar.c - i, vbVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (vbVar.a[i] != vbVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == vbVar.c) {
                vbVar = vbVar.f;
                i = vbVar.b;
            }
            if (i2 == vbVar2.c) {
                vbVar2 = vbVar2.f;
                i2 = vbVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.huawei.hms.network.embedded.db
    public long f() {
        return cc.a(readLong());
    }

    public final eb f(eb ebVar) {
        return a("HmacSHA512", ebVar);
    }

    @Override // com.huawei.hms.network.embedded.db
    public String f(long j) throws EOFException {
        return a(j, cc.a);
    }

    @Override // com.huawei.hms.network.embedded.cb, com.huawei.hms.network.embedded.yb, java.io.Flushable
    public void flush() {
    }

    @Override // com.huawei.hms.network.embedded.db
    public bb g() {
        return this;
    }

    @Override // com.huawei.hms.network.embedded.db
    public byte[] g(long j) throws EOFException {
        cc.a(this.b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // com.huawei.hms.network.embedded.db
    public int h() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            throw new EOFException();
        }
        byte bJ = j(0L);
        if ((bJ & ByteCompanionObject.MIN_VALUE) == 0) {
            i = bJ & ByteCompanionObject.MAX_VALUE;
            i2 = 1;
            i3 = 0;
        } else if ((bJ & 224) == 192) {
            i = bJ & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bJ & 240) == 224) {
            i = bJ & dn.m;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bJ & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bJ & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.b < j) {
            throw new EOFException("size < " + i2 + ": " + this.b + " (to read code point prefixed 0x" + Integer.toHexString(bJ) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bJ2 = j(j2);
            if ((bJ2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bJ2 & Utf8.REPLACEMENT_BYTE);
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

    @Override // com.huawei.hms.network.embedded.db
    public boolean h(long j) {
        return this.b >= j;
    }

    public int hashCode() {
        vb vbVar = this.a;
        if (vbVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = vbVar.c;
            for (int i3 = vbVar.b; i3 < i2; i3++) {
                i = (i * 31) + vbVar.a[i3];
            }
            vbVar = vbVar.f;
        } while (vbVar != this.a);
        return i;
    }

    @Override // com.huawei.hms.network.embedded.db
    public void i(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public boolean i() {
        return this.b == 0;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final byte j(long j) {
        int i;
        cc.a(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j <= j) {
            long j3 = j - j2;
            vb vbVar = this.a;
            do {
                vbVar = vbVar.g;
                int i2 = vbVar.c;
                i = vbVar.b;
                j3 += (long) (i2 - i);
            } while (j3 < 0);
            return vbVar.a[i + ((int) j3)];
        }
        vb vbVar2 = this.a;
        while (true) {
            int i3 = vbVar2.c;
            int i4 = vbVar2.b;
            long j4 = i3 - i4;
            if (j < j4) {
                return vbVar2.a[i4 + ((int) j)];
            }
            j -= j4;
            vbVar2 = vbVar2.f;
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public short j() {
        return cc.a(readShort());
    }

    @Override // com.huawei.hms.network.embedded.db
    public long k() {
        int i;
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i2 = 0;
        long j = 0;
        boolean z = false;
        do {
            vb vbVar = this.a;
            byte[] bArr = vbVar.a;
            int i3 = vbVar.b;
            int i4 = vbVar.c;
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
                    throw new NumberFormatException("Number too large: " + new bb().c(j).writeByte((int) b2).o());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.a = vbVar.b();
                wb.a(vbVar);
            } else {
                vbVar.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i2;
        return j;
    }

    public String k(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (j(j2) == 13) {
                String strF = f(j2);
                skip(2L);
                return strF;
            }
        }
        String strF2 = f(j);
        skip(1L);
        return strF2;
    }

    @Override // com.huawei.hms.network.embedded.db
    @Nullable
    public String l() throws EOFException {
        long jA = a((byte) 10);
        if (jA != -1) {
            return k(jA);
        }
        long j = this.b;
        if (j != 0) {
            return f(j);
        }
        return null;
    }

    @Override // com.huawei.hms.network.embedded.db
    public InputStream m() {
        return new b();
    }

    @Override // com.huawei.hms.network.embedded.db
    public String n() throws EOFException {
        return e(Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.db
    public String o() {
        try {
            return a(this.b, cc.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public long p() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i = 0;
        long j = -7;
        boolean z = false;
        long j2 = 0;
        boolean z2 = false;
        do {
            vb vbVar = this.a;
            byte[] bArr = vbVar.a;
            int i2 = vbVar.b;
            int i3 = vbVar.c;
            while (i2 < i3) {
                byte b2 = bArr[i2];
                if (b2 >= 48 && b2 <= 57) {
                    int i4 = 48 - b2;
                    if (j2 < BufferKt.OVERFLOW_ZONE || (j2 == BufferKt.OVERFLOW_ZONE && i4 < j)) {
                        bb bbVarWriteByte = new bb().a(j2).writeByte((int) b2);
                        if (!z) {
                            bbVarWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bbVarWriteByte.o());
                    }
                    j2 = (j2 * 10) + ((long) i4);
                } else {
                    if (b2 != 45 || i != 0) {
                        if (i != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b2));
                    }
                    j--;
                    z = true;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                this.a = vbVar.b();
                wb.a(vbVar);
            } else {
                vbVar.b = i2;
            }
            if (z2) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i;
        return z ? j2 : -j2;
    }

    @Override // com.huawei.hms.network.embedded.db
    public db peek() {
        return ob.a(new qb(this));
    }

    @Override // com.huawei.hms.network.embedded.db
    public byte[] q() {
        try {
            return g(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public eb r() {
        return new eb(q());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        vb vbVar = this.a;
        if (vbVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), vbVar.c - vbVar.b);
        byteBuffer.put(vbVar.a, vbVar.b, iMin);
        vbVar.b += iMin;
        this.b -= (long) iMin;
        if (vbVar.b == vbVar.c) {
            this.a = vbVar.b();
            wb.a(vbVar);
        }
        return iMin;
    }

    @Override // com.huawei.hms.network.embedded.db
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.huawei.hms.network.embedded.db
    public int read(byte[] bArr, int i, int i2) {
        cc.a(bArr.length, i, i2);
        vb vbVar = this.a;
        if (vbVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, vbVar.c - vbVar.b);
        System.arraycopy(vbVar.a, vbVar.b, bArr, i, iMin);
        vbVar.b += iMin;
        this.b -= (long) iMin;
        if (vbVar.b == vbVar.c) {
            this.a = vbVar.b();
            wb.a(vbVar);
        }
        return iMin;
    }

    @Override // com.huawei.hms.network.embedded.zb
    public long read(bb bbVar, long j) {
        if (bbVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        bbVar.write(this, j);
        return j;
    }

    @Override // com.huawei.hms.network.embedded.db
    public byte readByte() {
        long j = this.b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        vb vbVar = this.a;
        int i = vbVar.b;
        int i2 = vbVar.c;
        int i3 = i + 1;
        byte b2 = vbVar.a[i];
        this.b = j - 1;
        if (i3 == i2) {
            this.a = vbVar.b();
            wb.a(vbVar);
        } else {
            vbVar.b = i3;
        }
        return b2;
    }

    @Override // com.huawei.hms.network.embedded.db
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public int readInt() {
        long j = this.b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        vb vbVar = this.a;
        int i = vbVar.b;
        int i2 = vbVar.c;
        if (i2 - i < 4) {
            return ((readByte() & UByte.MAX_VALUE) << 24) | ((readByte() & UByte.MAX_VALUE) << 16) | ((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE);
        }
        byte[] bArr = vbVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.b = j - 4;
        if (i5 == i2) {
            this.a = vbVar.b();
            wb.a(vbVar);
        } else {
            vbVar.b = i5;
        }
        return i6;
    }

    @Override // com.huawei.hms.network.embedded.db
    public long readLong() {
        long j = this.b;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        vb vbVar = this.a;
        int i = vbVar.b;
        int i2 = vbVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = vbVar.a;
        int i3 = i + 7;
        long j2 = ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (((long) bArr[i3]) & 255);
        this.b = j - 8;
        if (i4 == i2) {
            this.a = vbVar.b();
            wb.a(vbVar);
        } else {
            vbVar.b = i4;
        }
        return j3;
    }

    @Override // com.huawei.hms.network.embedded.db
    public short readShort() {
        long j = this.b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        vb vbVar = this.a;
        int i = vbVar.b;
        int i2 = vbVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE));
        }
        byte[] bArr = vbVar.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & UByte.MAX_VALUE) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.b = j - 2;
        if (i5 == i2) {
            this.a = vbVar.b();
            wb.a(vbVar);
        } else {
            vbVar.b = i5;
        }
        return (short) i6;
    }

    public final void s() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.huawei.hms.network.embedded.db
    public void skip(long j) throws EOFException {
        while (j > 0) {
            vb vbVar = this.a;
            if (vbVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, vbVar.c - vbVar.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            vb vbVar2 = this.a;
            vbVar2.b += iMin;
            if (vbVar2.b == vbVar2.c) {
                this.a = vbVar2.b();
                wb.a(vbVar2);
            }
        }
    }

    public final long t() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        vb vbVar = this.a.g;
        int i = vbVar.c;
        return (i >= 8192 || !vbVar.e) ? j : j - ((long) (i - vbVar.b));
    }

    @Override // com.huawei.hms.network.embedded.zb, com.huawei.hms.network.embedded.yb
    public ac timeout() {
        return ac.d;
    }

    public String toString() {
        return C().toString();
    }

    public final eb u() {
        return b(FinAppConfig.ENCRYPTION_TYPE_MD5);
    }

    public final c v() {
        return a(new c());
    }

    public final c w() {
        return b(new c());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            vb vbVarE = e(1);
            int iMin = Math.min(i, 8192 - vbVarE.c);
            byteBuffer.get(vbVarE.a, vbVarE.c, iMin);
            i -= iMin;
            vbVarE.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb write(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        cc.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            vb vbVarE = e(1);
            int iMin = Math.min(i3 - i, 8192 - vbVarE.c);
            System.arraycopy(bArr, i, vbVarE.a, vbVarE.c, iMin);
            i += iMin;
            vbVarE.c += iMin;
        }
        this.b += j;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.yb
    public void write(bb bbVar, long j) {
        if (bbVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (bbVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        cc.a(bbVar.b, 0L, j);
        while (j > 0) {
            vb vbVar = bbVar.a;
            if (j < vbVar.c - vbVar.b) {
                vb vbVar2 = this.a;
                vb vbVar3 = vbVar2 != null ? vbVar2.g : null;
                if (vbVar3 != null && vbVar3.e) {
                    if ((((long) vbVar3.c) + j) - ((long) (vbVar3.d ? 0 : vbVar3.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        bbVar.a.a(vbVar3, (int) j);
                        bbVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                bbVar.a = bbVar.a.a((int) j);
            }
            vb vbVar4 = bbVar.a;
            long j2 = vbVar4.c - vbVar4.b;
            bbVar.a = vbVar4.b();
            vb vbVar5 = this.a;
            if (vbVar5 == null) {
                this.a = vbVar4;
                vbVar4.g = vbVar4;
                vbVar4.f = vbVar4;
            } else {
                vbVar5.g.a(vbVar4).a();
            }
            bbVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb writeByte(int i) {
        vb vbVarE = e(1);
        byte[] bArr = vbVarE.a;
        int i2 = vbVarE.c;
        vbVarE.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb writeInt(int i) {
        vb vbVarE = e(4);
        byte[] bArr = vbVarE.a;
        int i2 = vbVarE.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        vbVarE.c = i2 + 4;
        this.b += 4;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb writeLong(long j) {
        vb vbVarE = e(8);
        byte[] bArr = vbVarE.a;
        int i = vbVarE.c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        vbVarE.c = i + 8;
        this.b += 8;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb writeShort(int i) {
        vb vbVarE = e(2);
        byte[] bArr = vbVarE.a;
        int i2 = vbVarE.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        vbVarE.c = i2 + 2;
        this.b += 2;
        return this;
    }

    public List<Integer> x() {
        if (this.a == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        vb vbVar = this.a;
        arrayList.add(Integer.valueOf(vbVar.c - vbVar.b));
        vb vbVar2 = this.a;
        while (true) {
            vbVar2 = vbVar2.f;
            if (vbVar2 == this.a) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(vbVar2.c - vbVar2.b));
        }
    }

    public final eb y() {
        return b("SHA-1");
    }

    public final eb z() {
        return b("SHA-256");
    }
}
