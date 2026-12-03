package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;

/* JADX INFO: compiled from: TypeButton.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends View {
    private int b;
    private int c;
    private float d;
    private float e;
    private float f;
    private Paint g;
    private Path h;
    private float i;
    private float j;
    private RectF k;
    private int l;

    public d(Context context, int i, int i2) {
        super(context);
        this.b = i;
        this.c = i2;
        float f = i2;
        float f2 = f / 2.0f;
        this.f = f2;
        this.d = f2;
        this.e = f2;
        this.g = new Paint();
        this.h = new Path();
        this.i = f / 50.0f;
        this.j = this.c / 12.0f;
        float f3 = this.d;
        float f4 = this.e;
        float f5 = this.j;
        this.k = new RectF(f3, f4 - f5, (2.0f * f5) + f3, f4 + f5);
        this.l = ContextCompat.getColor(context, R.color.easy_photos_camera_fg_accent);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b == 1) {
            this.g.setAntiAlias(true);
            this.g.setColor(-287515428);
            this.g.setStyle(Paint.Style.FILL);
            canvas.drawCircle(this.d, this.e, this.f, this.g);
            this.g.setColor(-16777216);
            this.g.setStyle(Paint.Style.STROKE);
            this.g.setStrokeWidth(this.i);
            Path path = this.h;
            float f = this.d;
            float f2 = this.j;
            path.moveTo(f - (f2 / 7.0f), this.e + f2);
            Path path2 = this.h;
            float f3 = this.d;
            float f4 = this.j;
            path2.lineTo(f3 + f4, this.e + f4);
            this.h.arcTo(this.k, 90.0f, -180.0f);
            Path path3 = this.h;
            float f5 = this.d;
            float f6 = this.j;
            path3.lineTo(f5 - f6, this.e - f6);
            canvas.drawPath(this.h, this.g);
            this.g.setStyle(Paint.Style.FILL);
            this.h.reset();
            Path path4 = this.h;
            float f7 = this.d;
            float f8 = this.j;
            path4.moveTo(f7 - f8, (float) (((double) this.e) - (((double) f8) * 1.5d)));
            Path path5 = this.h;
            float f9 = this.d;
            float f10 = this.j;
            path5.lineTo(f9 - f10, (float) (((double) this.e) - (((double) f10) / 2.3d)));
            Path path6 = this.h;
            double d = this.d;
            float f11 = this.j;
            path6.lineTo((float) (d - (((double) f11) * 1.6d)), this.e - f11);
            this.h.close();
            canvas.drawPath(this.h, this.g);
        }
        if (this.b == 2) {
            this.g.setAntiAlias(true);
            this.g.setColor(-1);
            this.g.setStyle(Paint.Style.FILL);
            canvas.drawCircle(this.d, this.e, this.f, this.g);
            this.g.setAntiAlias(true);
            this.g.setStyle(Paint.Style.STROKE);
            this.g.setColor(this.l);
            this.g.setStrokeWidth(this.i);
            this.h.moveTo(this.d - (this.c / 6.0f), this.e);
            Path path7 = this.h;
            float f12 = this.d;
            float f13 = this.c;
            path7.lineTo(f12 - (f13 / 21.2f), this.e + (f13 / 7.7f));
            Path path8 = this.h;
            float f14 = this.d;
            float f15 = this.c;
            path8.lineTo(f14 + (f15 / 4.0f), this.e - (f15 / 8.5f));
            Path path9 = this.h;
            float f16 = this.d;
            float f17 = this.c;
            path9.lineTo(f16 - (f17 / 21.2f), this.e + (f17 / 9.4f));
            this.h.close();
            canvas.drawPath(this.h, this.g);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.c;
        setMeasuredDimension(i3, i3);
    }
}
