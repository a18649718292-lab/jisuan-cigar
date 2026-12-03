package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;

/* JADX INFO: compiled from: CaptureButton.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends View {
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private float g;
    private Paint h;
    private float i;
    private int j;
    private int k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private int q;
    private float r;
    private int s;
    private int t;
    private int u;
    private RectF v;
    private f w;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a x;
    private g y;
    private long z;

    /* JADX INFO: compiled from: CaptureButton.java */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CaptureButton.java */
    class C0065b extends AnimatorListenerAdapter {
        C0065b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            b.this.x.a();
            b.this.b = 5;
        }
    }

    /* JADX INFO: compiled from: CaptureButton.java */
    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: CaptureButton.java */
    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: CaptureButton.java */
    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (b.this.b == 3) {
                if (b.this.x != null) {
                    b.this.x.c();
                }
                b.this.b = 4;
                b.this.y.start();
            }
        }
    }

    /* JADX INFO: compiled from: CaptureButton.java */
    private class f implements Runnable {
        private f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b = 3;
            if (com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.c.a() != 1) {
                b.this.b = 1;
                if (b.this.x != null) {
                    b.this.x.b();
                    return;
                }
            }
            b bVar = b.this;
            bVar.a(bVar.o, b.this.o + b.this.j, b.this.p, b.this.p - b.this.k);
        }

        /* synthetic */ f(b bVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CaptureButton.java */
    private class g extends CountDownTimer {
        g(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            b.this.a(0L);
            b.this.c();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            b.this.a(j);
        }
    }

    public b(Context context, int i) {
        super(context);
        this.d = -300503530;
        this.e = -287515428;
        this.f = -1;
        this.q = i;
        float f2 = i / 2.0f;
        this.n = f2;
        this.o = f2;
        this.p = f2 * 0.75f;
        this.i = i / 15;
        this.j = i / 5;
        this.k = i / 8;
        Paint paint = new Paint();
        this.h = paint;
        paint.setAntiAlias(true);
        this.r = 0.0f;
        this.w = new f(this, null);
        this.b = 1;
        this.c = 259;
        this.s = 15000;
        this.t = 1000;
        int i2 = this.q;
        int i3 = this.j;
        float f3 = (i2 + (i3 * 2)) / 2;
        this.l = f3;
        this.m = f3;
        float f4 = this.l;
        float f5 = (this.n + i3) - (this.i / 2.0f);
        float f6 = this.m;
        this.v = new RectF(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
        int i4 = this.s;
        this.y = new g(i4, (long) ((i4 / 360.0f) + 0.5f));
        this.d = ContextCompat.getColor(context, R.color.easy_photos_camera_fg_accent);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.h.setStyle(Paint.Style.FILL);
        this.h.setColor(this.e);
        canvas.drawCircle(this.l, this.m, this.o, this.h);
        this.h.setColor(this.f);
        canvas.drawCircle(this.l, this.m, this.p, this.h);
        if (this.b == 4) {
            this.h.setColor(this.d);
            this.h.setStyle(Paint.Style.STROKE);
            this.h.setStrokeWidth(this.i);
            canvas.drawArc(this.v, -90.0f, this.r, false, this.h);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.q + (this.j * 2);
        setMeasuredDimension(i3, i3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && this.x != null && this.b == 4 && ((i = this.c) == 258 || i == 259)) {
                    float y = (this.g - motionEvent.getY()) / 25.0f;
                    if (y > 1.0f) {
                        this.x.a(y);
                    }
                }
            } else if (System.currentTimeMillis() - this.z > 300) {
                this.z = System.currentTimeMillis();
                b();
            }
        } else if (motionEvent.getPointerCount() <= 1 && this.b == 1) {
            this.g = motionEvent.getY();
            this.b = 2;
            int i2 = this.c;
            if (i2 == 258 || i2 == 259) {
                postDelayed(this.w, 300L);
            }
        }
        return true;
    }

    public void setButtonFeatures(int i) {
        this.c = i;
    }

    public void setCaptureListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a aVar) {
        this.x = aVar;
    }

    public void setDuration(int i) {
        this.s = i;
        this.y = new g(i, (long) ((i / 360.0f) + 0.5f));
    }

    public void setMinDuration(int i) {
        this.t = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a aVar = this.x;
        if (aVar != null) {
            int i = this.u;
            if (i < this.t) {
                aVar.b(i);
            } else {
                aVar.a(i);
            }
        }
        d();
    }

    private void d() {
        this.b = 5;
        this.r = 0.0f;
        invalidate();
        float f2 = this.o;
        float f3 = this.n;
        a(f2, f3, this.p, 0.75f * f3);
    }

    private void b() {
        int i;
        removeCallbacks(this.w);
        int i2 = this.b;
        if (i2 != 2) {
            if (i2 != 4) {
                return;
            }
            this.y.cancel();
            c();
            return;
        }
        if (this.x != null && ((i = this.c) == 257 || i == 259)) {
            a(this.p);
        } else {
            this.b = 1;
        }
    }

    private void a(float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, 0.75f * f2, f2);
        valueAnimatorOfFloat.addUpdateListener(new a());
        valueAnimatorOfFloat.addListener(new C0065b());
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f2, float f3, float f4, float f5) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f3);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f4, f5);
        valueAnimatorOfFloat.addUpdateListener(new c());
        valueAnimatorOfFloat2.addUpdateListener(new d());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new e());
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(200L);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        int i = this.s;
        int i2 = (int) (((long) i) - j);
        this.u = i2;
        float f2 = i;
        if (i2 >= f2 - 100.0f) {
            this.r = 360.0f;
        } else {
            this.r = 360.0f - ((j / f2) * 360.0f);
        }
        invalidate();
    }

    public void a() {
        this.b = 1;
    }
}
