package com.finogeeks.lib.applet.camera.d;

import com.finogeeks.lib.applet.modules.log.FLog;

/* JADX INFO: compiled from: FullFrameRect.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private final a a = new a(a.b.FULL_RECTANGLE);
    private f b;

    public d(f fVar) {
        this.b = fVar;
    }

    public void a(boolean z) {
        f fVar = this.b;
        if (fVar != null) {
            if (z) {
                fVar.b();
            }
            this.b = null;
        }
    }

    public int a() {
        return this.b.a();
    }

    public void a(int i, float[] fArr) {
        try {
            this.b.a(e.a, this.a.d(), 0, this.a.e(), this.a.a(), this.a.f(), fArr, this.a.b(), i, this.a.c());
        } catch (Throwable th) {
            FLog.d("FullFrameRect", "drawFrame e.message=" + th.getMessage());
            th.printStackTrace();
        }
    }
}
