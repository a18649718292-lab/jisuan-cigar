package com.finogeeks.lib.applet.f.d;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.text.Typography;

/* JADX INFO: compiled from: RealBufferedSource.java */
/* JADX INFO: loaded from: classes.dex */
final class p implements e {
    public final c b = new c();
    public final u c;
    boolean d;

    p(u uVar) {
        if (uVar == null) {
            throw new NullPointerException("source == null");
        }
        this.c = uVar;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void a(c cVar, long j) throws EOFException {
        try {
            h(j);
            this.b.a(cVar, j);
        } catch (EOFException e) {
            cVar.a((u) this.b);
            throw e;
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public long c(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        c cVar2 = this.b;
        if (cVar2.c == 0 && this.c.c(cVar2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.b.c(cVar, Math.min(j, this.b.c));
    }

    @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c.close();
        this.b.e();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public f d(long j) throws EOFException {
        h(j);
        return this.b.d(j);
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public boolean e(long j) {
        c cVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        do {
            cVar = this.b;
            if (cVar.c >= j) {
                return true;
            }
        } while (this.c.c(cVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // com.finogeeks.lib.applet.f.d.e, com.finogeeks.lib.applet.f.d.d
    public c f() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public String g(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.b.j(jA);
        }
        if (j2 < Long.MAX_VALUE && e(j2) && this.b.a(j2 - 1) == 13 && e(1 + j2) && this.b.a(j2) == 10) {
            return this.b.j(j2);
        }
        c cVar = new c();
        c cVar2 = this.b;
        cVar2.a(cVar, 0L, Math.min(32L, cVar2.v()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b.v(), j) + " content=" + cVar.s().b() + Typography.ellipsis);
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void h(long j) throws EOFException {
        if (!e(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.d;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public String j() {
        return g(Long.MAX_VALUE);
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public byte[] k() {
        this.b.a(this.c);
        return this.b.k();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public int l() throws EOFException {
        h(4L);
        return this.b.l();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public boolean m() {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        return this.b.m() && this.c.c(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public short n() throws EOFException {
        h(2L);
        return this.b.n();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long o() throws EOFException {
        h(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!e(i2)) {
                break;
            }
            byte bA = this.b.a(i);
            if ((bA < 48 || bA > 57) && ((bA < 97 || bA > 102) && (bA < 65 || bA > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bA)));
            }
            i = i2;
        }
        return this.b.o();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public InputStream p() {
        return new a();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        c cVar = this.b;
        if (cVar.c == 0 && this.c.c(cVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.b.read(byteBuffer);
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public byte readByte() throws EOFException {
        h(1L);
        return this.b.readByte();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void readFully(byte[] bArr) throws EOFException {
        try {
            h(bArr.length);
            this.b.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                c cVar = this.b;
                long j = cVar.c;
                if (j <= 0) {
                    throw e;
                }
                int iA = cVar.a(bArr, i, (int) j);
                if (iA == -1) {
                    throw new AssertionError();
                }
                i += iA;
            }
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public int readInt() throws EOFException {
        h(4L);
        return this.b.readInt();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long readLong() throws EOFException {
        h(8L);
        return this.b.readLong();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public short readShort() throws EOFException {
        h(2L);
        return this.b.readShort();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public void skip(long j) throws EOFException {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            c cVar = this.b;
            if (cVar.c == 0 && this.c.c(cVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.b.v());
            this.b.skip(jMin);
            j -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.c + ")";
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public byte[] f(long j) throws EOFException {
        h(j);
        return this.b.f(j);
    }

    /* JADX INFO: compiled from: RealBufferedSource.java */
    class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            p pVar = p.this;
            if (pVar.d) {
                throw new IOException("closed");
            }
            return (int) Math.min(pVar.b.c, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            p.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            p pVar = p.this;
            if (pVar.d) {
                throw new IOException("closed");
            }
            c cVar = pVar.b;
            if (cVar.c == 0 && pVar.c.c(cVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
            return p.this.b.readByte() & UByte.MAX_VALUE;
        }

        public String toString() {
            return p.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!p.this.d) {
                w.a(bArr.length, i, i2);
                p pVar = p.this;
                c cVar = pVar.b;
                if (cVar.c == 0 && pVar.c.c(cVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return p.this.b.a(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long a(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.c.c(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jQ = this.b.q();
            if (jQ > 0) {
                j += jQ;
                tVar.b(this.b, jQ);
            }
        }
        if (this.b.v() <= 0) {
            return j;
        }
        long jV = j + this.b.v();
        c cVar = this.b;
        tVar.b(cVar, cVar.v());
        return jV;
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public v g() {
        return this.c.g();
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public String a(Charset charset) {
        if (charset != null) {
            this.b.a(this.c);
            return this.b.a(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public long a(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    public long a(byte b, long j, long j2) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jA = this.b.a(b, j, j2);
            if (jA != -1) {
                return jA;
            }
            c cVar = this.b;
            long j3 = cVar.c;
            if (j3 >= j2 || this.c.c(cVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // com.finogeeks.lib.applet.f.d.e
    public boolean a(long j, f fVar) {
        return a(j, fVar, 0, fVar.e());
    }

    public boolean a(long j, f fVar, int i, int i2) {
        if (!this.d) {
            if (j < 0 || i < 0 || i2 < 0 || fVar.e() - i < i2) {
                return false;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = ((long) i3) + j;
                if (!e(1 + j2) || this.b.a(j2) != fVar.a(i + i3)) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalStateException("closed");
    }
}
