package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: compiled from: CameraMachine.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements e {
    private Context a;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a c;
    private e d = new d(this);
    private e e = new a(this);
    private e f = new b(this);
    private e b = this.d;

    public c(Context context, com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a aVar, com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.e eVar) {
        this.a = context;
        this.c = aVar;
    }

    public void a(e eVar) {
        this.b = eVar;
    }

    e b() {
        return this.e;
    }

    e c() {
        return this.f;
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void confirm() {
        this.b.confirm();
    }

    public Context d() {
        return this.a;
    }

    e e() {
        return this.d;
    }

    public com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a f() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(SurfaceHolder surfaceHolder, float f) {
        this.b.a(surfaceHolder, f);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void b(SurfaceHolder surfaceHolder, float f) {
        this.b.b(surfaceHolder, f);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void c(SurfaceHolder surfaceHolder, float f) {
        this.b.c(surfaceHolder, f);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(float f, float f2, com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.g gVar) {
        this.b.a(f, f2, gVar);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a() {
        this.b.a();
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(Surface surface, float f) {
        this.b.a(surface, f);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(boolean z, long j) {
        this.b.a(z, j);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.e
    public void a(float f, int i) {
        this.b.a(f, i);
    }
}
