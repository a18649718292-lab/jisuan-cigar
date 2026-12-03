package com.finogeeks.lib.applet.h.compressor;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: compiled from: OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements SurfaceTexture.OnFrameAvailableListener {
    private EGL10 a;
    private SurfaceTexture e;
    private Surface f;
    private boolean h;
    private h i;
    private EGLDisplay b = null;
    private EGLContext c = null;
    private EGLSurface d = null;
    private final Object g = new Object();
    private int j = 0;

    public g() {
        d();
    }

    private void d() {
        h hVar = new h(this.j);
        this.i = hVar;
        hVar.b();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.i.a());
        this.e = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f = new Surface(this.e);
    }

    public void a() {
        synchronized (this.g) {
            while (!this.h) {
                try {
                    this.g.wait(5000L);
                    if (!this.h) {
                        throw new RuntimeException("Surface frame wait timed out");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            this.h = false;
        }
        this.i.a("before updateTexImage");
        this.e.updateTexImage();
    }

    public Surface b() {
        return this.f;
    }

    public void c() {
        EGL10 egl10 = this.a;
        if (egl10 != null) {
            if (egl10.eglGetCurrentContext().equals(this.c)) {
                EGL10 egl11 = this.a;
                EGLDisplay eGLDisplay = this.b;
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                egl11.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            }
            this.a.eglDestroySurface(this.b, this.d);
            this.a.eglDestroyContext(this.b, this.c);
        }
        this.f.release();
        this.b = null;
        this.c = null;
        this.d = null;
        this.a = null;
        this.i = null;
        this.f = null;
        this.e = null;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.g) {
            if (this.h) {
                throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
            }
            this.h = true;
            this.g.notifyAll();
        }
    }

    public void a(boolean z) {
        this.i.a(this.e, z);
    }
}
