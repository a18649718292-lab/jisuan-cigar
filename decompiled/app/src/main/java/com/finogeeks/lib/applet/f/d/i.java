package com.finogeeks.lib.applet.f.d;

/* JADX INFO: compiled from: ForwardingSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements u {
    private final u b;

    public i(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.b = uVar;
    }

    public final u a() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public long c(c cVar, long j) {
        return this.b.c(cVar, j);
    }

    @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public v g() {
        return this.b.g();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.b.toString() + ")";
    }
}
