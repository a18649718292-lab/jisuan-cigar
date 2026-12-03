package com.finogeeks.lib.applet.f.c.i0.i;

import java.io.IOException;

/* JADX INFO: compiled from: StreamResetException.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends IOException {
    public final b b;

    public n(b bVar) {
        super("stream was reset: " + bVar);
        this.b = bVar;
    }
}
