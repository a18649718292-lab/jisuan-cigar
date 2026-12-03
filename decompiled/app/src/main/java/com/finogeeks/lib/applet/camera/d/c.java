package com.finogeeks.lib.applet.camera.d;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.util.Log;

/* JADX INFO: compiled from: EglSurfaceBase.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    protected b a;
    private EGLSurface b = EGL14.EGL_NO_SURFACE;

    protected c(b bVar) {
        this.a = bVar;
    }

    public void a(Object obj) {
        if (this.b != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        this.b = this.a.a(obj);
    }

    public void b() {
        this.a.b(this.b);
        this.b = EGL14.EGL_NO_SURFACE;
    }

    public boolean c() {
        boolean zC = this.a.c(this.b);
        if (!zC) {
            Log.d("Grafika", "WARNING: swapBuffers() failed");
        }
        return zC;
    }

    public void a() {
        this.a.a(this.b);
    }

    public void a(long j) {
        this.a.a(this.b, j);
    }
}
