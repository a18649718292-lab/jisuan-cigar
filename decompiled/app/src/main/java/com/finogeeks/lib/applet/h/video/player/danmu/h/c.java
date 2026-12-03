package com.finogeeks.lib.applet.h.video.player.danmu.h;

import android.graphics.Canvas;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: compiled from: SurfaceProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private Surface a;
    private SurfaceHolder b;

    public c(Surface surface) {
        this.a = surface;
    }

    public Canvas a() {
        SurfaceHolder surfaceHolder = this.b;
        return surfaceHolder != null ? surfaceHolder.lockCanvas() : this.a.lockCanvas(null);
    }

    public void a(Canvas canvas) {
        if (this.a.isValid()) {
            SurfaceHolder surfaceHolder = this.b;
            if (surfaceHolder != null) {
                surfaceHolder.unlockCanvasAndPost(canvas);
            } else {
                this.a.unlockCanvasAndPost(canvas);
            }
        }
    }
}
