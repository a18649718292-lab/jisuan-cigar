package com.finogeeks.lib.applet.p009page.view.refreshlayout;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.finogeeks.lib.applet.R;

/* JADX INFO: compiled from: FinChrysanthemumView.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends View {
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Paint i;
    private int[] j;
    private int k;
    private ValueAnimator l;

    /* JADX INFO: compiled from: FinChrysanthemumView.java */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (c.this.k != ((Integer) valueAnimator.getAnimatedValue()).intValue()) {
                c.this.k = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Log.d("ChrysanthemumView", "onAnimationUpdate: " + c.this.k);
                c.this.invalidate();
            }
        }
    }

    public c(Context context) {
        this(context, null);
    }

    private int b(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || (mode != 0 && mode == 1073741824)) ? View.MeasureSpec.getSize(i2) : i;
    }

    private void c() {
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        int i = this.h;
        this.j = new int[i];
        while (i > 0) {
            int i2 = this.h;
            this.j[i2 - i] = ((Integer) argbEvaluator.evaluate(i / i2, Integer.valueOf(this.c), Integer.valueOf(this.d))).intValue();
            i--;
        }
    }

    private void d() {
        Paint paint = new Paint();
        this.i = paint;
        paint.setAntiAlias(true);
        this.i.setStrokeJoin(Paint.Join.ROUND);
        this.i.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.e / 2;
        canvas.rotate(360.0f / this.h, f, f);
        int i = 0;
        while (true) {
            int i2 = this.h;
            if (i >= i2) {
                return;
            }
            this.i.setColor(this.j[(this.k + i) % i2]);
            int i3 = this.b >> 1;
            canvas.drawLine(f, i3, f, i3 + this.g, this.i);
            canvas.rotate(360.0f / this.h, f, f);
            i++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e = b(a(getContext(), 40.0f), i);
        int iB = b(a(getContext(), 40.0f), i2);
        this.f = iB;
        int iMin = Math.min(this.e, iB);
        this.e = iMin;
        this.f = iMin;
        this.g = iMin / 6;
        int i3 = iMin / this.h;
        this.b = i3;
        this.i.setStrokeWidth(i3);
        setMeasuredDimension(this.e, this.f);
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = Color.parseColor("#FFFFFF");
        this.d = Color.parseColor("#9B9B9B");
        this.h = 12;
        a(context, attributeSet);
        d();
        c();
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FinChrysanthemumView);
        this.c = typedArrayObtainStyledAttributes.getColor(R.styleable.FinChrysanthemumView_fin_applet_startColor, this.c);
        this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.FinChrysanthemumView_fin_applet_endColor, this.d);
        this.h = typedArrayObtainStyledAttributes.getInt(R.styleable.FinChrysanthemumView_fin_applet_lineCount, this.h);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void b() {
        Log.d("ChrysanthemumView", "stopAnimation: " + this.k);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void a(int i) {
        Log.d("ChrysanthemumView", "startAnimation: " + this.k);
        if (this.l == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.h, 0);
            this.l = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(i);
            this.l.setTarget(0);
            this.l.setRepeatCount(-1);
            this.l.setInterpolator(new LinearInterpolator());
            this.l.addUpdateListener(new a());
        }
        this.l.start();
    }

    public void a() {
        a(1800);
    }

    public static int a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public void a(int i, int i2) {
        this.c = i;
        this.d = i2;
        c();
    }
}
