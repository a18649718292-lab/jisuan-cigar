package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes2.dex */
public final class fb implements yb {
    public final cb a;
    public final Deflater b;
    public boolean c;

    public fb(cb cbVar, Deflater deflater) {
        if (cbVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = cbVar;
        this.b = deflater;
    }

    public fb(yb ybVar, Deflater deflater) {
        this(ob.a(ybVar), deflater);
    }

    private void a(boolean z) throws IOException {
        vb vbVarE;
        bb bbVarA = this.a.a();
        while (true) {
            vbVarE = bbVarA.e(1);
            Deflater deflater = this.b;
            byte[] bArr = vbVarE.a;
            int i = vbVarE.c;
            int i2 = 8192 - i;
            int iDeflate = z ? deflater.deflate(bArr, i, i2, 2) : deflater.deflate(bArr, i, i2);
            if (iDeflate > 0) {
                vbVarE.c += iDeflate;
                bbVarA.b += (long) iDeflate;
                this.a.d();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (vbVarE.b == vbVarE.c) {
            bbVarA.a = vbVarE.b();
            wb.a(vbVarE);
        }
    }

    @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws Throwable {
        if (this.c) {
            return;
        }
        e();
        th = null;
        try {
            this.b.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th != null) {
            cc.a(th);
        }
    }

    public void e() throws IOException {
        this.b.finish();
        a(false);
    }

    @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.a.flush();
    }

    @Override // com.huawei.hms.network.embedded.yb
    public ac timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.a + ")";
    }

    @Override // com.huawei.hms.network.embedded.yb
    public void write(bb bbVar, long j) throws IOException {
        cc.a(bbVar.b, 0L, j);
        while (j > 0) {
            vb vbVar = bbVar.a;
            int iMin = (int) Math.min(j, vbVar.c - vbVar.b);
            this.b.setInput(vbVar.a, vbVar.b, iMin);
            a(false);
            long j2 = iMin;
            bbVar.b -= j2;
            vbVar.b += iMin;
            if (vbVar.b == vbVar.c) {
                bbVar.a = vbVar.b();
                wb.a(vbVar);
            }
            j -= j2;
        }
    }
}
