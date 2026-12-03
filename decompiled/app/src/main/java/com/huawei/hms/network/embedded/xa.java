package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class xa {
    public final boolean a;
    public final Random b;
    public final cb c;
    public final bb d;
    public boolean e;
    public final bb f;
    public final a g;
    public boolean h;
    public boolean i;
    public final byte[] j;
    public final bb.c k;

    public final class a implements yb {
        public int a;
        public long b;
        public boolean c;
        public boolean d;

        public a() {
        }

        @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            xa xaVar = xa.this;
            xaVar.a(this.a, xaVar.f.B(), this.c, true);
            this.d = true;
            xa.this.h = false;
        }

        @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
        public void flush() throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            xa xaVar = xa.this;
            xaVar.a(this.a, xaVar.f.B(), this.c, false);
            this.c = false;
        }

        @Override // com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return xa.this.c.timeout();
        }

        @Override // com.huawei.hms.network.embedded.yb
        public void write(bb bbVar, long j) throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            xa.this.f.write(bbVar, j);
            boolean z = this.c && this.b != -1 && xa.this.f.B() > this.b - PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            long jT = xa.this.f.t();
            if (jT <= 0 || z) {
                return;
            }
            xa.this.a(this.a, jT, this.c, false);
            this.c = false;
        }
    }

    public xa(boolean z, cb cbVar, Random random) {
        this.f = new bb();
        this.g = new a();
        this.i = false;
        if (cbVar == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.a = z;
        this.c = cbVar;
        this.d = cbVar.a();
        this.b = random;
        this.j = z ? new byte[4] : null;
        this.k = z ? new bb.c() : null;
    }

    public xa(boolean z, cb cbVar, Random random, boolean z2) {
        this(z, cbVar, random);
        this.i = z2;
    }

    private void b(int i, eb ebVar) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        int iJ = ebVar.j();
        if (iJ > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.d.writeByte(i | 128);
        if (this.a) {
            this.d.writeByte(iJ | 128);
            this.b.nextBytes(this.j);
            this.d.write(this.j);
            if (iJ > 0) {
                long jB = this.d.B();
                this.d.a(ebVar);
                this.d.a(this.k);
                this.k.k(jB);
                va.a(this.k, this.j);
                this.k.close();
            }
        } else {
            this.d.writeByte(iJ);
            this.d.a(ebVar);
        }
        this.c.flush();
    }

    public yb a(int i, long j) {
        if (this.h) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.h = true;
        a aVar = this.g;
        aVar.a = i;
        aVar.b = j;
        aVar.c = true;
        aVar.d = false;
        return aVar;
    }

    public void a(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= 128;
        }
        if (this.i) {
            i |= 64;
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
            this.d.writeLong(j);
        }
        if (this.a) {
            this.b.nextBytes(this.j);
            this.d.write(this.j);
            if (j > 0) {
                long jB = this.d.B();
                this.d.write(this.f, j);
                this.d.a(this.k);
                this.k.k(jB);
                va.a(this.k, this.j);
                this.k.close();
            }
        } else {
            this.d.write(this.f, j);
        }
        this.c.c();
    }

    public void a(int i, eb ebVar) throws IOException {
        eb ebVarR = eb.f;
        if (i != 0 || ebVar != null) {
            if (i != 0) {
                va.b(i);
            }
            bb bbVar = new bb();
            bbVar.writeShort(i);
            if (ebVar != null) {
                bbVar.a(ebVar);
            }
            ebVarR = bbVar.r();
        }
        try {
            b(8, ebVarR);
        } finally {
            this.e = true;
        }
    }

    public void a(eb ebVar) throws IOException {
        b(9, ebVar);
    }

    public void b(eb ebVar) throws IOException {
        b(10, ebVar);
    }
}
