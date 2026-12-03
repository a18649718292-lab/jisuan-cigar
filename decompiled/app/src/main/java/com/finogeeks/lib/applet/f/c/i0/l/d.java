package com.finogeeks.lib.applet.f.c.i0.l;

import android.support.v4.media.session.PlaybackStateCompat;
import com.finogeeks.lib.applet.f.d.f;
import com.finogeeks.lib.applet.f.d.t;
import com.finogeeks.lib.applet.f.d.v;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: compiled from: WebSocketWriter.java */
/* JADX INFO: loaded from: classes.dex */
final class d {
    final boolean a;
    final Random b;
    final com.finogeeks.lib.applet.f.d.d c;
    final com.finogeeks.lib.applet.f.d.c d;
    boolean e;
    final com.finogeeks.lib.applet.f.d.c f = new com.finogeeks.lib.applet.f.d.c();
    final a g = new a();
    boolean h;
    private final byte[] i;
    private final com.finogeeks.lib.applet.f.d.c.C0079c j;

    /* JADX INFO: compiled from: WebSocketWriter.java */
    final class a implements t {
        int b;
        long c;
        boolean d;
        boolean e;

        a() {
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            if (this.e) {
                throw new IOException("closed");
            }
            d.this.f.b(cVar, j);
            boolean z = this.d && this.c != -1 && d.this.f.v() > this.c - PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            long jQ = d.this.f.q();
            if (jQ <= 0 || z) {
                return;
            }
            d.this.a(this.b, jQ, this.d, false);
            this.d = false;
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.e) {
                throw new IOException("closed");
            }
            d dVar = d.this;
            dVar.a(this.b, dVar.f.v(), this.d, true);
            this.e = true;
            d.this.h = false;
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
        public void flush() throws IOException {
            if (this.e) {
                throw new IOException("closed");
            }
            d dVar = d.this;
            dVar.a(this.b, dVar.f.v(), this.d, false);
            this.d = false;
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public v g() {
            return d.this.c.g();
        }
    }

    d(boolean z, com.finogeeks.lib.applet.f.d.d dVar, Random random) {
        if (dVar == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.a = z;
        this.c = dVar;
        this.d = dVar.f();
        this.b = random;
        this.i = z ? new byte[4] : null;
        this.j = z ? new com.finogeeks.lib.applet.f.d.c.C0079c() : null;
    }

    void a(f fVar) throws IOException {
        b(9, fVar);
    }

    void b(f fVar) throws IOException {
        b(10, fVar);
    }

    private void b(int i, f fVar) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        int iE = fVar.e();
        if (iE > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.d.writeByte(i | 128);
        if (this.a) {
            this.d.writeByte(iE | 128);
            this.b.nextBytes(this.i);
            this.d.write(this.i);
            if (iE > 0) {
                long jV = this.d.v();
                this.d.a(fVar);
                this.d.a(this.j);
                this.j.a(jV);
                b.a(this.j, this.i);
                this.j.close();
            }
        } else {
            this.d.writeByte(iE);
            this.d.a(fVar);
        }
        this.c.flush();
    }

    void a(int i, f fVar) {
        f fVarS = f.f;
        if (i != 0 || fVar != null) {
            if (i != 0) {
                b.b(i);
            }
            com.finogeeks.lib.applet.f.d.c cVar = new com.finogeeks.lib.applet.f.d.c();
            cVar.writeShort(i);
            if (fVar != null) {
                cVar.a(fVar);
            }
            fVarS = cVar.s();
        }
        try {
            b(8, fVarS);
        } finally {
            this.e = true;
        }
    }

    t a(int i, long j) {
        if (!this.h) {
            this.h = true;
            a aVar = this.g;
            aVar.b = i;
            aVar.c = j;
            aVar.d = true;
            aVar.e = false;
            return aVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    void a(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.e) {
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.d.writeByte(i);
            int i2 = this.a ? 128 : 0;
            if (j <= 125) {
                this.d.writeByte(((int) j) | i2);
            } else if (j <= 65535) {
                this.d.writeByte(i2 | 126);
                this.d.writeShort((int) j);
            } else {
                this.d.writeByte(i2 | 127);
                this.d.k(j);
            }
            if (this.a) {
                this.b.nextBytes(this.i);
                this.d.write(this.i);
                if (j > 0) {
                    long jV = this.d.v();
                    this.d.b(this.f, j);
                    this.d.a(this.j);
                    this.j.a(jV);
                    b.a(this.j, this.i);
                    this.j.close();
                }
            } else {
                this.d.b(this.f, j);
            }
            this.c.h();
            return;
        }
        throw new IOException("closed");
    }
}
