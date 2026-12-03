package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.e;

/* JADX INFO: loaded from: classes.dex */
public class FoucsView extends View {
    private int b;
    private int c;
    private int d;
    private int e;
    private Paint f;

    public FoucsView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.c;
        int i2 = this.e;
        int i3 = this.d;
        canvas.drawRect(i - i2, i3 - i2, i + i2, i3 + i2, this.f);
        canvas.drawLine(2.0f, getHeight() / 2, this.b / 10, getHeight() / 2, this.f);
        canvas.drawLine(getWidth() - 2, getHeight() / 2, getWidth() - (this.b / 10), getHeight() / 2, this.f);
        canvas.drawLine(getWidth() / 2, 2.0f, getWidth() / 2, this.b / 10, this.f);
        canvas.drawLine(getWidth() / 2, getHeight() - 2, getWidth() / 2, getHeight() - (this.b / 10), this.f);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.b;
        int i4 = (int) (((double) i3) / 2.0d);
        this.c = i4;
        this.d = i4;
        this.e = i4 - 2;
        setMeasuredDimension(i3, i3);
    }

    public FoucsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FoucsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = e.b(context) / 3;
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        this.f.setDither(true);
        this.f.setColor(ContextCompat.getColor(context, R.color.easy_photos_camera_fg_accent));
        this.f.setStrokeWidth(4.0f);
        this.f.setStyle(Paint.Style.STROKE);
    }
}
