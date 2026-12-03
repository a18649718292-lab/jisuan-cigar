package com.finogeeks.lib.applet.canvas._2d.gradient;

import android.graphics.LinearGradient;
import android.graphics.Shader;

/* JADX INFO: compiled from: LinearGradient.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c extends CanvasGradient {
    private final float b;
    private final float c;
    private final float d;
    private final float e;

    public c(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.gradient.CanvasGradient
    public Shader c() {
        return new LinearGradient(this.b, this.c, this.d, this.e, a(), b(), Shader.TileMode.CLAMP);
    }
}
