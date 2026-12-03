package com.finogeeks.lib.applet.p004e.f.h;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: PeersRegisteredListener.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements b {
    private AtomicInteger a = new AtomicInteger(0);

    protected abstract void a();

    @Override // com.finogeeks.lib.applet.p004e.f.h.b
    public final void a(com.finogeeks.lib.applet.p004e.f.i.c cVar) {
        if (this.a.decrementAndGet() == 0) {
            b();
        }
        d(cVar);
    }

    protected abstract void b();

    @Override // com.finogeeks.lib.applet.p004e.f.h.b
    public final void b(com.finogeeks.lib.applet.p004e.f.i.c cVar) {
        if (this.a.incrementAndGet() == 1) {
            a();
        }
        c(cVar);
    }

    protected void c(com.finogeeks.lib.applet.p004e.f.i.c cVar) {
    }

    protected void d(com.finogeeks.lib.applet.p004e.f.i.c cVar) {
    }
}
