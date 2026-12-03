package com.finogeeks.lib.applet.f.d;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: RealBufferedSink.java */
/* JADX INFO: loaded from: classes.dex */
final class o implements d {
    public final c b = new c();
    public final t c;
    boolean d;

    o(t tVar) {
        if (tVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.c = tVar;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d a(f fVar) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.a(fVar);
        return i();
    }

    @Override // com.finogeeks.lib.applet.f.d.t
    public void b(c cVar, long j) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.b(cVar, j);
        i();
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d c(long j) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.c(j);
        return i();
    }

    @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.d) {
            return;
        }
        if (this.b.c > 0) {
            t tVar = this.c;
            c cVar = this.b;
            tVar.b(cVar, cVar.c);
        }
        th = null;
        try {
            this.c.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.d = true;
        if (th == null) {
            return;
        }
        w.a(th);
        throw null;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public c f() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.f.d.d, com.finogeeks.lib.applet.f.d.t, java.io.Flushable
    public void flush() {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        c cVar = this.b;
        long j = cVar.c;
        if (j > 0) {
            this.c.b(cVar, j);
        }
        this.c.flush();
    }

    @Override // com.finogeeks.lib.applet.f.d.t
    public v g() {
        return this.c.g();
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d h() {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        long jV = this.b.v();
        if (jV > 0) {
            this.c.b(this.b, jV);
        }
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d i() {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        long jQ = this.b.q();
        if (jQ > 0) {
            this.c.b(this.b, jQ);
        }
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.d;
    }

    public String toString() {
        return "buffer(" + this.c + ")";
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d write(byte[] bArr) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.write(bArr);
        return i();
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d writeByte(int i) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.writeByte(i);
        return i();
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d writeInt(int i) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.writeInt(i);
        return i();
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d writeShort(int i) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.writeShort(i);
        return i();
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public long a(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jC = uVar.c(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jC == -1) {
                return j;
            }
            j += jC;
            i();
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d b(String str) {
        if (!this.d) {
            this.b.b(str);
            return i();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d write(byte[] bArr, int i, int i2) {
        if (!this.d) {
            this.b.write(bArr, i, i2);
            return i();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d b(int i) {
        if (!this.d) {
            this.b.b(i);
            return i();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (!this.d) {
            int iWrite = this.b.write(byteBuffer);
            i();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.finogeeks.lib.applet.f.d.d
    public d b(long j) {
        if (!this.d) {
            this.b.b(j);
            return i();
        }
        throw new IllegalStateException("closed");
    }
}
