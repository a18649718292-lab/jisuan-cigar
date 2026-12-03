package com.finogeeks.lib.applet.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.canvas._2d._CanvasKt;
import com.finogeeks.lib.applet.utils.y;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PictureClipPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001>\u0018\u00002\u00020\u0001:\u0001CB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u001fR\u0014\u0010%\u001a\u00020$8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010)R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00105\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u00108\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010/R\u0014\u00109\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010/R\u0018\u0010:\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010'R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010)R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010)¨\u0006D"}, d2 = {"Lcom/finogeeks/lib/applet/widget/PictureClipPreview;", "Landroid/view/View;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", "bitmap", "", "setBitmapResource", "(Landroid/graphics/Bitmap;)V", "w", bt.aE, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "clipBorderCenter", "()V", "computeBitmapRectF", "reset", "resetBitmapRectF", "resetState", "", "TAG", "Ljava/lang/String;", "Landroid/graphics/Bitmap;", "bitmapHeight", "I", "Landroid/graphics/Matrix;", "bitmapMatrix", "Landroid/graphics/Matrix;", "Landroid/graphics/RectF;", "bitmapRectF", "Landroid/graphics/RectF;", "bitmapWidth", "", "downX", "F", "downY", "isBitmapDrag", "Z", "isScaling", "maxViewRectF", "minShowRectF", "orgBitmap", "Landroid/view/ScaleGestureDetector;", "scaleGestureDetector", "Landroid/view/ScaleGestureDetector;", "com/finogeeks/lib/applet/widget/PictureClipPreview$sgListener$1", "sgListener", "Lcom/finogeeks/lib/applet/widget/PictureClipPreview$sgListener$1;", "viewHeight", "viewWidth", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PictureClipPreview extends View {
    private final String b;
    private int c;
    private int d;
    private int e;
    private int f;
    private Bitmap g;
    private Bitmap h;
    private final Matrix i;
    private final RectF j;
    private final RectF k;
    private final RectF l;
    private boolean m;
    private float n;
    private float o;
    private final b p;
    private final ScaleGestureDetector q;

    /* JADX INFO: compiled from: PictureClipPreview.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PictureClipPreview.kt */
    public static final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        b() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkParameterIsNotNull(detector, "detector");
            PictureClipPreview.this.m = true;
            float f = y.a(PictureClipPreview.this.i)[0];
            float scaleFactor = detector.getScaleFactor();
            if (f * scaleFactor <= 0.1f) {
                scaleFactor = 0.1f / f;
            }
            if (f * scaleFactor >= 2.0f) {
                scaleFactor = 2.0f / f;
            }
            PictureClipPreview.this.i.setScale(scaleFactor, scaleFactor, detector.getFocusX(), detector.getFocusY());
            PictureClipPreview.this.i.mapRect(PictureClipPreview.this.j);
            return true;
        }
    }

    static {
        new a(null);
    }

    public PictureClipPreview(Context context) {
        this(context, null, 0, 6, null);
    }

    public PictureClipPreview(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PictureClipPreview(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void c() {
        this.k.set(0.0f, 0.0f, this.c, this.d);
        float fMin = Math.min(this.k.width() / this.e, this.k.height() / this.f);
        FLog.d$default(this.b, "scaleFactor=" + fMin, null, 4, null);
        float f = (float) this.c;
        float f2 = (f - (((float) this.e) * fMin)) * 0.5f;
        float f3 = this.d;
        float f4 = (f3 - (this.f * fMin)) * 0.5f;
        this.j.set(f2, f4, f - f2, f3 - f4);
        this.l.set(this.j);
    }

    private final void d() {
        if (this.j.width() < this.l.width() || this.j.height() < this.l.height()) {
            c();
        }
        RectF rectF = this.j;
        float f = rectF.left;
        float f2 = this.k.left;
        if (f > f2) {
            rectF.offset(f2 - f, 0.0f);
        }
        RectF rectF2 = this.j;
        float f3 = rectF2.top;
        float f4 = this.k.top;
        if (f3 > f4) {
            rectF2.offset(0.0f, f4 - f3);
        }
        RectF rectF3 = this.j;
        float f5 = rectF3.right;
        float f6 = this.k.right;
        if (f5 < f6) {
            rectF3.offset(f6 - f5, 0.0f);
        }
        RectF rectF4 = this.j;
        float f7 = rectF4.bottom;
        float f8 = this.k.bottom;
        if (f7 < f8) {
            rectF4.offset(0.0f, f8 - f7);
        }
    }

    private final void e() {
        this.m = false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            _CanvasKt.clear(canvas);
            canvas.save();
            canvas.drawBitmap(bitmap, (Rect) null, this.j, (Paint) null);
            canvas.restore();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.c = w;
        this.d = h;
        c();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.q.onTouchEvent(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.n = event.getX();
            this.o = event.getY();
        } else if (actionMasked == 1) {
            this.n = 0.0f;
            this.o = 0.0f;
            d();
            b();
            e();
        } else if (actionMasked == 2 && !this.m && this.k.contains(event.getX(), event.getY()) && this.j.contains(event.getX(), event.getY())) {
            this.j.offset(event.getX() - this.n, event.getY() - this.o);
            this.n = event.getX();
            this.o = event.getY();
        }
        postInvalidate();
        return true;
    }

    public final void setBitmapResource(Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        boolean z = this.h != null;
        this.g = bitmap;
        this.h = bitmap;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        if (z) {
            a();
        } else {
            postInvalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PictureClipPreview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = "PictureClipPreview";
        this.i = new Matrix();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        b bVar = new b();
        this.p = bVar;
        this.q = new ScaleGestureDetector(context, bVar);
    }

    private final void b() {
        this.j.offset(0.0f, this.l.centerY() - this.j.centerY());
    }

    public final void a() {
        Bitmap bitmap = this.g;
        if (bitmap == null || this.h == null) {
            return;
        }
        this.h = bitmap;
        this.e = s.a(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null).intValue();
        Bitmap bitmap2 = this.h;
        this.f = s.a(bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null).intValue();
        this.i.reset();
        c();
        b();
        postInvalidate();
    }
}
