package com.finogeeks.lib.applet.modules.barcode;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.finogeeks.lib.applet.R;
import com.google.zxing.ResultPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewfinderView extends View {
    protected static final int[] x = {0, 64, 128, 192, 255, 192, 128, 64};
    private float b;
    protected final Paint c;
    protected Bitmap d;
    protected int e;
    protected final int f;
    protected final int g;
    protected final int h;
    protected boolean i;
    protected int j;
    protected List<ResultPoint> k;
    protected List<ResultPoint> l;
    protected c m;
    protected Rect n;
    protected q o;
    private final int p;
    private final int q;
    private ValueAnimator r;
    private int s;
    private int t;
    private int u;
    private p v;
    private final float w;

    class a implements c.f {
        a() {
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void a() {
            ViewfinderView.this.b();
            ViewfinderView.this.invalidate();
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void a(Exception exc) {
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void b() {
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void c() {
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void d() {
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ Rect a;

        b(Rect rect) {
            this.a = rect;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (iIntValue == ViewfinderView.this.s) {
                return;
            }
            ViewfinderView.this.s = iIntValue;
            if (ViewfinderView.this.s - this.a.top < ViewfinderView.this.w) {
                ViewfinderView viewfinderView = ViewfinderView.this;
                viewfinderView.t = (int) (((viewfinderView.s - this.a.top) / ViewfinderView.this.w) * 255.0f);
            } else if (ViewfinderView.this.s + ViewfinderView.this.u > this.a.bottom - ViewfinderView.this.w) {
                ViewfinderView viewfinderView2 = ViewfinderView.this;
                viewfinderView2.t = (int) ((((this.a.bottom - viewfinderView2.s) - ViewfinderView.this.u) / ViewfinderView.this.w) * 255.0f);
            } else {
                ViewfinderView.this.t = 255;
            }
            ViewfinderView.this.invalidate();
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f = getContext().getResources().getDisplayMetrics().density;
        this.b = f;
        this.s = 0;
        this.t = 0;
        this.u = (int) (8.0f * f);
        this.v = new p(f * 4.0f);
        this.p = com.finogeeks.lib.applet.modules.ext.m.a((View) this, 2.5f);
        this.q = com.finogeeks.lib.applet.modules.ext.m.a((View) this, 30);
        this.c = new Paint(1);
        this.w = com.finogeeks.lib.applet.modules.ext.m.a((View) this, 40.0f);
        Resources resources = getResources();
        this.e = resources.getColor(R.color.fin_applet_barcode_viewfinder_mask);
        this.f = resources.getColor(R.color.fin_applet_barcode_result_view);
        this.g = resources.getColor(R.color.fin_applet_barcode_viewfinder_laser);
        this.h = resources.getColor(R.color.fin_applet_barcode_possible_result_points);
        this.j = 0;
        this.k = new ArrayList(20);
        this.l = new ArrayList(20);
    }

    private void d() {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r = null;
        }
        this.s = 0;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        q qVar;
        b();
        Rect rect = this.n;
        if (rect == null || (qVar = this.o) == null) {
            d();
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.c.setColor(this.g);
        int i = rect.left;
        int i2 = rect.top;
        canvas.drawRect(i, i2, i + this.q, i2 + this.p, this.c);
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = this.p;
        canvas.drawRect(i3, i4 + i5, i3 + i5, i4 + this.q, this.c);
        int i6 = rect.right + 1;
        float f = i6 - this.q;
        int i7 = rect.top;
        canvas.drawRect(f, i7, i6, i7 + this.p, this.c);
        int i8 = rect.right + 1;
        int i9 = this.p;
        int i10 = rect.top;
        canvas.drawRect(i8 - i9, i9 + i10, i8, i10 + this.q, this.c);
        int i11 = rect.left;
        int i12 = rect.bottom + 1;
        canvas.drawRect(i11, i12 - this.p, i11 + this.q, i12, this.c);
        int i13 = rect.left;
        int i14 = rect.bottom + 1;
        float f2 = i14 - this.q;
        int i15 = this.p;
        canvas.drawRect(i13, f2, i13 + i15, i14 - i15, this.c);
        int i16 = rect.right + 1;
        float f3 = i16 - this.q;
        int i17 = rect.bottom + 1;
        canvas.drawRect(f3, i17 - this.p, i16, i17, this.c);
        int i18 = rect.right + 1;
        int i19 = this.p;
        int i20 = rect.bottom + 1;
        canvas.drawRect(i18 - i19, i20 - this.q, i18, i20 - i19, this.c);
        this.c.setColor(this.d != null ? this.f : this.e);
        float f4 = width;
        canvas.drawRect(0.0f, 0.0f, f4, rect.top, this.c);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.c);
        canvas.drawRect(rect.right + 1, rect.top, f4, rect.bottom + 1, this.c);
        canvas.drawRect(0.0f, rect.bottom + 1, f4, height, this.c);
        if (this.d != null) {
            this.c.setAlpha(160);
            canvas.drawBitmap(this.d, (Rect) null, rect, this.c);
        } else {
            if (this.i) {
                this.c.setColor(this.g);
                Paint paint = this.c;
                int[] iArr = x;
                paint.setAlpha(iArr[this.j]);
                this.j = (this.j + 1) % iArr.length;
                int iHeight = (rect.height() / 2) + rect.top;
                canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.c);
            }
            float width2 = getWidth() / qVar.b;
            float height2 = getHeight() / qVar.c;
            if (!this.l.isEmpty()) {
                this.c.setAlpha(80);
                this.c.setColor(this.h);
                for (ResultPoint resultPoint : this.l) {
                    canvas.drawCircle((int) (resultPoint.getX() * width2), (int) (resultPoint.getY() * height2), 3.0f, this.c);
                }
                this.l.clear();
            }
            if (!this.k.isEmpty()) {
                this.c.setAlpha(160);
                this.c.setColor(this.h);
                for (ResultPoint resultPoint2 : this.k) {
                    canvas.drawCircle((int) (resultPoint2.getX() * width2), (int) (resultPoint2.getY() * height2), 6.0f, this.c);
                }
                List<ResultPoint> list = this.k;
                List<ResultPoint> list2 = this.l;
                this.k = list2;
                this.l = list;
                list2.clear();
            }
        }
        int i21 = this.s;
        if (i21 != 0) {
            this.v.c(i21);
            this.v.b(rect.left);
            this.v.a(rect.width(), this.u);
            this.v.a(this.t);
            this.v.a(canvas);
        }
        c();
    }

    public void setCameraPreview(c cVar) {
        this.m = cVar;
        cVar.a(new a());
    }

    public void setLaserVisibility(boolean z) {
        this.i = z;
    }

    public void setMaskColor(int i) {
        this.e = i;
    }

    private void c() {
        Rect rect;
        if (this.r != null || (rect = this.n) == null || this.o == null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(rect.top, rect.bottom - this.u);
        this.r = valueAnimatorOfInt;
        valueAnimatorOfInt.setStartDelay(500L);
        this.r.setRepeatCount(-1);
        this.r.setRepeatMode(1);
        this.r.setDuration(2000L);
        this.r.setInterpolator(new LinearInterpolator());
        this.r.addUpdateListener(new b(rect));
        this.r.start();
    }

    public void a() {
        d();
    }

    protected void b() {
        c cVar = this.m;
        if (cVar == null) {
            d();
            return;
        }
        Rect framingRect = cVar.getFramingRect();
        q previewSize = this.m.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.n = framingRect;
        this.o = previewSize;
    }
}
