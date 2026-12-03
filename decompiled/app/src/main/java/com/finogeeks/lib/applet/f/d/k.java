package com.finogeeks.lib.applet.f.d;

import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: GzipSink.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements t {
    private final d b;
    private final Deflater c;
    private final g d;
    private boolean e;
    private final CRC32 f = new CRC32();

    public k(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        Deflater deflater = new Deflater(-1, true);
        this.c = deflater;
        d dVarA = n.a(tVar);
        this.b = dVarA;
        this.d = new g(dVarA, deflater);
        b();
    }

    private void a() {
        this.b.b((int) this.f.getValue());
        this.b.b((int) this.c.getBytesRead());
    }

    @Override // com.finogeeks.lib.applet.f.d.t
    public void b(c cVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return;
        }
        a(cVar, j);
        this.d.b(cVar, j);
    }

    @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.e) {
            return;
        }
        this.d.a();
        a();
        th = null;
        try {
            this.c.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.e = true;
        if (th == null) {
            return;
        }
        w.a(th);
        throw null;
    }

    @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
    public void flush() {
        this.d.flush();
    }

    @Override // com.finogeeks.lib.applet.f.d.t
    public v g() {
        return this.b.g();
    }

    private void a(c cVar, long j) {
        q qVar = cVar.b;
        while (j > 0) {
            int iMin = (int) Math.min(j, qVar.c - qVar.b);
            this.f.update(qVar.a, qVar.b, iMin);
            j -= (long) iMin;
            qVar = qVar.f;
        }
    }

    private void b() {
        c cVarF = this.b.f();
        cVarF.writeShort(8075);
        cVarF.writeByte(8);
        cVarF.writeByte(0);
        cVarF.writeInt(0);
        cVarF.writeByte(0);
        cVarF.writeByte(0);
    }
}
