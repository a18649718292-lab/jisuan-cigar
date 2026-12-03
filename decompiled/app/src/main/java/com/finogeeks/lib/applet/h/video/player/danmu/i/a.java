package com.finogeeks.lib.applet.h.video.player.danmu.i;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;
import com.finogeeks.lib.applet.h.video.player.danmu.f;

/* JADX INFO: compiled from: BaseDmEntity.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public final Bitmap a;
    public final RectF b;

    public a(View view) {
        this(view, 0);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public a(View view, int i) {
        RectF rectF = new RectF();
        this.b = rectF;
        Bitmap bitmapA = f.a(view);
        this.a = bitmapA;
        rectF.set(0.0f, 0.0f, bitmapA.getWidth(), bitmapA.getHeight());
    }
}
