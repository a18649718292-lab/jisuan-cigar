package com.finogeeks.lib.applet.f.d;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: InflaterSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class m implements u {
    private final e b;
    private final Inflater c;
    private int d;
    private boolean e;

    m(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.b = eVar;
        this.c = inflater;
    }

    private void b() {
        int i = this.d;
        if (i == 0) {
            return;
        }
        int remaining = i - this.c.getRemaining();
        this.d -= remaining;
        this.b.skip(remaining);
    }

    public boolean a() {
        if (!this.c.needsInput()) {
            return false;
        }
        b();
        if (this.c.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.b.m()) {
            return true;
        }
        q qVar = this.b.f().b;
        int i = qVar.c;
        int i2 = qVar.b;
        this.d = i - i2;
        this.c.setInput(qVar.a, i2, this.d);
        return false;
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public long c(c cVar, long j) throws IOException {
        boolean zA;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zA = a();
            try {
                q qVarC = cVar.c(1);
                int iInflate = this.c.inflate(qVarC.a, qVarC.c, (int) Math.min(j, 8192 - qVarC.c));
                if (iInflate > 0) {
                    qVarC.c += iInflate;
                    long j2 = iInflate;
                    cVar.c += j2;
                    return j2;
                }
                if (!this.c.finished() && !this.c.needsDictionary()) {
                }
                b();
                if (qVarC.b != qVarC.c) {
                    return -1L;
                }
                cVar.b = qVarC.b();
                r.a(qVarC);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zA);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.e) {
            return;
        }
        this.c.end();
        this.e = true;
        this.b.close();
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public v g() {
        return this.b.g();
    }
}
