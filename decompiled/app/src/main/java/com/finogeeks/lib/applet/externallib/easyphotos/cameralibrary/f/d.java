package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: compiled from: PreviewState.java */
/* JADX INFO: loaded from: classes.dex */
class d implements e {
    private c a;

    /* JADX INFO: compiled from: PreviewState.java */
    class a implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.i {
        a() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.i
        public void a(Bitmap bitmap, boolean z) {
            d.this.a.f().a(bitmap, z);
            d.this.a.a(d.this.a.b());
        }
    }

    /* JADX INFO: compiled from: PreviewState.java */
    class b implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.h {
        final /* synthetic */ boolean a;

        b(boolean z) {
            this.a = z;
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.h
        public void a(String str) {
            if (this.a) {
                d.this.a.f().a(3);
            } else {
                d.this.a.f().a(str);
                d.this.a.a(d.this.a.c());
            }
        }
    }

    d(c cVar) {
        this.a = cVar;
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void b(SurfaceHolder surfaceHolder, float f) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().b(surfaceHolder, f);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void c(SurfaceHolder surfaceHolder, float f) {
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void confirm() {
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(SurfaceHolder surfaceHolder, float f) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(surfaceHolder, f);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(float f, float f2, com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.g gVar) {
        if (this.a.f().a(f, f2)) {
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(this.a.d(), f, f2, gVar);
        }
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a() {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(new a());
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(Surface surface, float f) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(surface, f, (com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f) null);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(boolean z, long j) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(z, new b(z));
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(float f, int i) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(f, i);
    }
}
