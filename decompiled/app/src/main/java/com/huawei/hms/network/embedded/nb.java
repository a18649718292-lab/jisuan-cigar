package com.huawei.hms.network.embedded;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class nb implements zb {
    public final db a;
    public final Inflater b;
    public int c;
    public boolean d;

    public nb(db dbVar, Inflater inflater) {
        if (dbVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = dbVar;
        this.b = inflater;
    }

    public nb(zb zbVar, Inflater inflater) {
        this(ob.a(zbVar), inflater);
    }

    private void c() throws IOException {
        int i = this.c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.b.getRemaining();
        this.c -= remaining;
        this.a.skip(remaining);
    }

    public final boolean b() throws IOException {
        if (!this.b.needsInput()) {
            return false;
        }
        c();
        if (this.b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.a.i()) {
            return true;
        }
        vb vbVar = this.a.a().a;
        int i = vbVar.c;
        int i2 = vbVar.b;
        this.c = i - i2;
        this.b.setInput(vbVar.a, i2, this.c);
        return false;
    }

    @Override // com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
    public void close() throws IOException {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // com.huawei.hms.network.embedded.zb
    public long read(bb bbVar, long j) throws IOException {
        boolean zB;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zB = b();
            try {
                vb vbVarE = bbVar.e(1);
                int iInflate = this.b.inflate(vbVarE.a, vbVarE.c, (int) Math.min(j, 8192 - vbVarE.c));
                if (iInflate > 0) {
                    vbVarE.c += iInflate;
                    long j2 = iInflate;
                    bbVar.b += j2;
                    return j2;
                }
                if (!this.b.finished() && !this.b.needsDictionary()) {
                }
                c();
                if (vbVarE.b != vbVarE.c) {
                    return -1L;
                }
                bbVar.a = vbVarE.b();
                wb.a(vbVarE);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zB);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.huawei.hms.network.embedded.zb, com.huawei.hms.network.embedded.yb
    public ac timeout() {
        return this.a.timeout();
    }
}
