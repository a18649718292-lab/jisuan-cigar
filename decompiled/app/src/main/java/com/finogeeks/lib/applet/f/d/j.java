package com.finogeeks.lib.applet.f.d;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingTimeout.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends v {
    private v e;

    public j(v vVar) {
        if (vVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.e = vVar;
    }

    public final j a(v vVar) {
        if (vVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.e = vVar;
        return this;
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public v b() {
        return this.e.b();
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public long c() {
        return this.e.c();
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public boolean d() {
        return this.e.d();
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public void e() throws InterruptedIOException {
        this.e.e();
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public long f() {
        return this.e.f();
    }

    public final v g() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public v a(long j, TimeUnit timeUnit) {
        return this.e.a(j, timeUnit);
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public v a(long j) {
        return this.e.a(j);
    }

    @Override // com.finogeeks.lib.applet.f.d.v
    public v a() {
        return this.e.a();
    }
}
