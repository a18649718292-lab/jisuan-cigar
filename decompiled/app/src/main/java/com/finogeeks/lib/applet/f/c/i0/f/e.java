package com.finogeeks.lib.applet.f.c.i0.f;

import java.io.IOException;

/* JADX INFO: compiled from: RouteException.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends RuntimeException {
    private IOException b;
    private IOException c;

    public e(IOException iOException) {
        super(iOException);
        this.b = iOException;
        this.c = iOException;
    }

    public IOException a() {
        return this.b;
    }

    public IOException b() {
        return this.c;
    }

    public void a(IOException iOException) {
        com.finogeeks.lib.applet.f.c.i0.c.a((Throwable) this.b, (Throwable) iOException);
        this.c = iOException;
    }
}
