package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes2.dex */
public final class jb implements yb {
    public final cb a;
    public final Deflater b;
    public final fb c;
    public boolean d;
    public final CRC32 e = new CRC32();

    public jb(yb ybVar) {
        if (ybVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        Deflater deflater = new Deflater(-1, true);
        this.b = deflater;
        cb cbVarA = ob.a(ybVar);
        this.a = cbVarA;
        this.c = new fb(cbVarA, deflater);
        g();
    }

    private void a(bb bbVar, long j) {
        vb vbVar = bbVar.a;
        while (j > 0) {
            int iMin = (int) Math.min(j, vbVar.c - vbVar.b);
            this.e.update(vbVar.a, vbVar.b, iMin);
            j -= (long) iMin;
            vbVar = vbVar.f;
        }
    }

    private void f() throws IOException {
        this.a.a((int) this.e.getValue());
        this.a.a((int) this.b.getBytesRead());
    }

    private void g() {
        bb bbVarA = this.a.a();
        bbVarA.writeShort(8075);
        bbVarA.writeByte(8);
        bbVarA.writeByte(0);
        bbVarA.writeInt(0);
        bbVarA.writeByte(0);
        bbVarA.writeByte(0);
    }

    @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws Throwable {
        if (this.d) {
            return;
        }
        this.c.e();
        f();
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
        this.d = true;
        if (th != null) {
            cc.a(th);
        }
    }

    public final Deflater e() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
    public void flush() throws IOException {
        this.c.flush();
    }

    @Override // com.huawei.hms.network.embedded.yb
    public ac timeout() {
        return this.a.timeout();
    }

    @Override // com.huawei.hms.network.embedded.yb
    public void write(bb bbVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return;
        }
        a(bbVar, j);
        this.c.write(bbVar, j);
    }
}
