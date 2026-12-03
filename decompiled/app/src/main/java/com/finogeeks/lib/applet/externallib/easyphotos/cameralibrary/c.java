package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* JADX INFO: compiled from: ReturnButton.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends View {
    private int b;
    private int c;
    private int d;
    private float e;
    private Paint f;
    Path g;

    public c(Context context, int i) {
        this(context);
        this.b = i;
        int i2 = i / 2;
        this.c = i2;
        this.d = i2;
        this.e = i / 15.0f;
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        this.f.setColor(-1);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.e);
        this.g = new Path();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.g;
        float f = this.e;
        path.moveTo(f, f / 2.0f);
        this.g.lineTo(this.c, this.d - (this.e / 2.0f));
        Path path2 = this.g;
        float f2 = this.b;
        float f3 = this.e;
        path2.lineTo(f2 - f3, f3 / 2.0f);
        canvas.drawPath(this.g, this.f);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.b;
        setMeasuredDimension(i3, i3 / 2);
    }

    public c(Context context) {
        super(context);
    }
}
