package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class tb implements cb {
    public final bb a = new bb();
    public final yb b;
    public boolean c;

    public class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            tb.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            tb tbVar = tb.this;
            if (tbVar.c) {
                return;
            }
            tbVar.flush();
        }

        public String toString() {
            return tb.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            tb tbVar = tb.this;
            if (tbVar.c) {
                throw new IOException("closed");
            }
            tbVar.a.writeByte((int) ((byte) i));
            tb.this.d();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            tb tbVar = tb.this;
            if (tbVar.c) {
                throw new IOException("closed");
            }
            tbVar.a.write(bArr, i, i2);
            tb.this.d();
        }
    }

    public tb(yb ybVar) {
        if (ybVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.b = ybVar;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public long a(zb zbVar) throws IOException {
        if (zbVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = zbVar.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            d();
        }
    }

    @Override // com.huawei.hms.network.embedded.cb
    public bb a() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(i);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(j);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(eb ebVar) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(ebVar);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(zb zbVar, long j) throws IOException {
        while (j > 0) {
            long j2 = zbVar.read(this.a, j);
            if (j2 == -1) {
                throw new EOFException();
            }
            j -= j2;
            d();
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(String str) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(String str, int i, int i2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str, i, i2);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(String str, int i, int i2, Charset charset) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str, i, i2, charset);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb a(String str, Charset charset) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str, charset);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb b(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(i);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb b(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(j);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public OutputStream b() {
        return new a();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb c() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jB = this.a.B();
        if (jB > 0) {
            this.b.write(this.a, jB);
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb c(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.c(i);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb c(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.c(j);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws Throwable {
        if (this.c) {
            return;
        }
        if (this.a.b > 0) {
            yb ybVar = this.b;
            bb bbVar = this.a;
            ybVar.write(bbVar, bbVar.b);
        }
        th = null;
        try {
            this.b.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.c = true;
        if (th != null) {
            cc.a(th);
        }
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb d() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jT = this.a.t();
        if (jT > 0) {
            this.b.write(this.a, jT);
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.cb, com.huawei.hms.network.embedded.yb, java.io.Flushable
    public void flush() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        bb bbVar = this.a;
        long j = bbVar.b;
        if (j > 0) {
            this.b.write(bbVar, j);
        }
        this.b.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // com.huawei.hms.network.embedded.yb
    public ac timeout() {
        return this.b.timeout();
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.a.write(byteBuffer);
        d();
        return iWrite;
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb write(byte[] bArr) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(bArr);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb write(byte[] bArr, int i, int i2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(bArr, i, i2);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.yb
    public void write(bb bbVar, long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(bbVar, j);
        d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb writeByte(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeByte(i);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb writeInt(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeInt(i);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb writeLong(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeLong(j);
        return d();
    }

    @Override // com.huawei.hms.network.embedded.cb
    public cb writeShort(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeShort(i);
        return d();
    }
}
