package com.finogeeks.lib.applet.camera.d;

import android.view.Surface;

/* JADX INFO: compiled from: WindowSurface.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends c {
    private Surface c;
    private boolean d;

    public g(b bVar, Surface surface, boolean z) {
        super(bVar);
        a(surface);
        this.c = surface;
        this.d = z;
    }

    public void d() {
        b();
        Surface surface = this.c;
        if (surface != null) {
            if (this.d) {
                surface.release();
            }
            this.c = null;
        }
    }
}
