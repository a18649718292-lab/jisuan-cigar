package com.finogeeks.lib.applet.f.d;

import java.util.zip.Deflater;

/* JADX INFO: compiled from: DeflaterSink.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements t {
    private final d b;
    private final Deflater c;
    private boolean d;

    g(d dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.b = dVar;
        this.c = deflater;
    }

    private void a(boolean z) {
        q qVarC;
        int iDeflate;
        c cVarF = this.b.f();
        while (true) {
            qVarC = cVarF.c(1);
            if (z) {
                Deflater deflater = this.c;
                byte[] bArr = qVarC.a;
                int i = qVarC.c;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                Deflater deflater2 = this.c;
                byte[] bArr2 = qVarC.a;
                int i2 = qVarC.c;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                qVarC.c += iDeflate;
                cVarF.c += (long) iDeflate;
                this.b.i();
            } else if (this.c.needsInput()) {
                break;
            }
        }
        if (qVarC.b == qVarC.c) {
            cVarF.b = qVarC.b();
            r.a(qVarC);
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.t
    public void b(c cVar, long j) {
        w.a(cVar.c, 0L, j);
        while (j > 0) {
            q qVar = cVar.b;
            int iMin = (int) Math.min(j, qVar.c - qVar.b);
            this.c.setInput(qVar.a, qVar.b, iMin);
            a(false);
            long j2 = iMin;
            cVar.c -= j2;
            qVar.b += iMin;
            if (qVar.b == qVar.c) {
                cVar.b = qVar.b();
                r.a(qVar);
            }
            j -= j2;
        }
    }

    @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.d) {
            return;
        }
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
        this.d = true;
        if (th == null) {
            return;
        }
        w.a(th);
        throw null;
    }

    @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
    public void flush() {
        a(true);
        this.b.flush();
    }

    @Override // com.finogeeks.lib.applet.f.d.t
    public v g() {
        return this.b.g();
    }

    public String toString() {
        return "DeflaterSink(" + this.b + ")";
    }

    void a() {
        this.c.finish();
        a(false);
    }
}
