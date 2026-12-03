package com.finogeeks.lib.applet.modules.appletloadinglayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.ext.m;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FinAppletLoadingSurfaceView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\u0018\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\bH\u0014J\u000e\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\u000bJ\u000e\u0010.\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\bJ\u000e\u00101\u001a\u00020&2\u0006\u00100\u001a\u00020\bJ\b\u00102\u001a\u00020&H\u0002J\b\u00103\u001a\u00020&H\u0002J(\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020$2\u0006\u00106\u001a\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u00107\u001a\u00020\bH\u0016J\u0010\u00108\u001a\u00020&2\u0006\u00105\u001a\u00020$H\u0016J\u0010\u00109\u001a\u00020&2\u0006\u00105\u001a\u00020$H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/modules/appletloadinglayout/FinAppletLoadingSurfaceView;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", f.X, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animationDuration", "", "animatorValue", "", "borderPaint", "Landroid/graphics/Paint;", "borderWidth", "dotBorderPaint", "dotBorderWidth", "dotPaint", "dotRadius", "dotWidth", "interpolator", "Landroid/view/animation/Interpolator;", "isRunning", "", "path", "Landroid/graphics/Path;", "pathLength", "pathMeasure", "Landroid/graphics/PathMeasure;", "pathPosition", "", "stopAnimationRunnable", "Ljava/lang/Runnable;", "surfaceHolder", "Landroid/view/SurfaceHolder;", "drawClear", "", "drawLoadingView", "onVisibilityChanged", "changedView", "Landroid/view/View;", "visibility", "setAnimationDuration", "duration", "setAnimationInterpolator", "setBorderWidth", "width", "setDotWidth", "startAnimation", "stopAnimation", "surfaceChanged", "holder", "format", "height", "surfaceCreated", "surfaceDestroyed", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppletLoadingSurfaceView extends SurfaceView implements SurfaceHolder.Callback {
    private int b;
    private final Paint c;
    private int d;
    private float e;
    private final Paint f;
    private final int g;
    private final Paint h;
    private final Path i;
    private final PathMeasure j;
    private float k;
    private final float[] l;
    private long m;
    private float n;
    private volatile boolean o;
    private Runnable p;
    private SurfaceHolder q;
    private Interpolator r;

    /* JADX INFO: compiled from: FinAppletLoadingSurfaceView.kt */
    static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppletLoadingSurfaceView>, Unit> {
        a() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<FinAppletLoadingSurfaceView> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (FinAppletLoadingSurfaceView.this.o) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                FinAppletLoadingSurfaceView finAppletLoadingSurfaceView = FinAppletLoadingSurfaceView.this;
                finAppletLoadingSurfaceView.n = jCurrentTimeMillis2 / finAppletLoadingSurfaceView.m;
                if (FinAppletLoadingSurfaceView.this.n >= 1.0f) {
                    FinAppletLoadingSurfaceView.this.n = 1.0f;
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                FinAppletLoadingSurfaceView finAppletLoadingSurfaceView2 = FinAppletLoadingSurfaceView.this;
                finAppletLoadingSurfaceView2.n = finAppletLoadingSurfaceView2.r.getInterpolation(FinAppletLoadingSurfaceView.this.n);
                FinAppletLoadingSurfaceView.this.b();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppletLoadingSurfaceView> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppletLoadingSurfaceView.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletLoadingSurfaceView.this.o = false;
            FinAppletLoadingSurfaceView.this.a();
            FinAppletLoadingSurfaceView.this.p = null;
        }
    }

    public FinAppletLoadingSurfaceView(Context context) {
        this(context, null, 0, 6, null);
    }

    public FinAppletLoadingSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FinAppletLoadingSurfaceView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkParameterIsNotNull(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 8) {
            d();
        }
    }

    public final void setAnimationDuration(long duration) {
        this.m = duration;
    }

    public final void setAnimationInterpolator(Interpolator interpolator) {
        Intrinsics.checkParameterIsNotNull(interpolator, "interpolator");
        this.r = interpolator;
    }

    public final void setBorderWidth(int width) {
        this.b = width;
    }

    public final void setDotWidth(int width) {
        this.d = width;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        if (isShown()) {
            c();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletLoadingSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setZOrderOnTop(true);
        SurfaceHolder holder = getHolder();
        this.q = holder;
        if (holder != null) {
            holder.setFormat(-3);
            holder.addCallback(this);
        }
        this.b = m.a((View) this, 0.5f);
        int iA = m.a((View) this, 12.0f);
        this.d = iA;
        this.e = iA / 2.0f;
        int iA2 = m.a((View) this, 1.5f);
        this.g = iA2;
        this.m = 1500L;
        this.r = new LinearInterpolator();
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(ContextCompat.getColor(context, R.color.color_dedede));
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(ContextCompat.getColor(context, R.color.color_4285f4));
        Paint paint3 = new Paint(1);
        this.h = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(-1);
        paint3.setStrokeWidth(iA2);
        this.i = new Path();
        this.j = new PathMeasure();
        this.l = new float[2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Canvas canvasLockCanvas;
        Surface surface;
        SurfaceHolder surfaceHolder = this.q;
        if (h.c((surfaceHolder == null || (surface = surfaceHolder.getSurface()) == null) ? null : Boolean.valueOf(surface.isValid()))) {
            this.o = false;
            return;
        }
        try {
            SurfaceHolder surfaceHolder2 = this.q;
            if (surfaceHolder2 == null || (canvasLockCanvas = surfaceHolder2.lockCanvas()) == null) {
                return;
            }
            if (this.k == 0.0f) {
                int width = getWidth();
                if (width == 0) {
                    return;
                }
                float f = this.e;
                float f2 = width - f;
                this.i.addArc(new RectF(f, f, f2, f2), -45.0f, 360.0f);
                this.j.setPath(this.i, false);
                this.k = this.j.getLength();
                this.c.setStrokeWidth(this.b);
            }
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvasLockCanvas.drawPath(this.i, this.c);
            this.j.getPosTan(this.k * this.n, this.l, null);
            float[] fArr = this.l;
            float f3 = fArr[0];
            float f4 = fArr[1];
            canvasLockCanvas.drawCircle(f3, f4, this.e - this.g, this.f);
            canvasLockCanvas.drawCircle(f3, f4, this.e - (this.g / 2.0f), this.h);
            try {
                SurfaceHolder surfaceHolder3 = this.q;
                if (surfaceHolder3 != null) {
                    surfaceHolder3.unlockCanvasAndPost(canvasLockCanvas);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final void c() {
        Runnable runnable = this.p;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.p = null;
            this.o = false;
        }
        if (this.o) {
            return;
        }
        this.o = true;
        d.a(this, null, new a(), 1, null);
    }

    private final void d() {
        if (this.p == null && this.o) {
            b bVar = new b();
            this.p = bVar;
            post(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        Canvas canvasLockCanvas;
        Surface surface;
        SurfaceHolder surfaceHolder = this.q;
        if (h.c((surfaceHolder == null || (surface = surfaceHolder.getSurface()) == null) ? null : Boolean.valueOf(surface.isValid()))) {
            return;
        }
        try {
            SurfaceHolder surfaceHolder2 = this.q;
            if (surfaceHolder2 == null || (canvasLockCanvas = surfaceHolder2.lockCanvas()) == null) {
                return;
            }
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            try {
                SurfaceHolder surfaceHolder3 = this.q;
                if (surfaceHolder3 != null) {
                    surfaceHolder3.unlockCanvasAndPost(canvasLockCanvas);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
