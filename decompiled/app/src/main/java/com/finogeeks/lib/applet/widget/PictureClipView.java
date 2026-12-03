package com.finogeeks.lib.applet.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.y;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PictureClipView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\b*\u0001a\u0018\u00002\u00020\u0001:\u0001gB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010\u001fJ\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u001fJ\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u001fJ\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020+¢\u0006\u0004\b5\u00106R\"\u00107\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b7\u0010$\"\u0004\b1\u00109R\"\u0010:\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00108\u001a\u0004\b;\u0010$\"\u0004\b<\u00109R\u0014\u0010>\u001a\u00020=8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010BR\u0014\u0010J\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u0014\u0010K\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010HR\u0016\u0010L\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010MR\u0016\u0010O\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00108R\u0016\u0010P\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00108R\u0016\u0010Q\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00108R\u0016\u0010R\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u00108R\u0016\u0010S\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00108R\u0016\u0010T\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u00108R\u0014\u0010U\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010HR\u0014\u0010V\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010HR\u0016\u0010W\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010@R\u0016\u0010X\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010MR\u0016\u0010Y\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010MR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010BR\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010BR\u0014\u0010]\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010HR\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010d\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010HR\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010BR\u0016\u0010f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010B¨\u0006h"}, d2 = {"Lcom/finogeeks/lib/applet/widget/PictureClipView;", "Landroid/view/View;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", "bitmap", "", "setBitmapResource", "(Landroid/graphics/Bitmap;)V", "w", bt.aE, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "clipBorderCenter", "()V", "computeBitmapRectF", "computeDragRectF", "fixedClipSizeMeasure", "isDragging", "()Z", "reset", "resetBitmapRectF", "resetState", "rotate", "saveBitmap", "()Landroid/graphics/Bitmap;", "", "scaleFactor", "scaleBitmap", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "ratioWidth", "ratioHeight", "setFixedRatioClip", "(II)V", "top", "bottom", "setPadding", "(FF)V", "isFixedRatioClip", "Z", "(Z)V", "fixedClipSizeMeasured", "getFixedClipSizeMeasured", "setFixedClipSizeMeasured", "", "TAG", "Ljava/lang/String;", "Landroid/graphics/Bitmap;", "bitmapHeight", "I", "Landroid/graphics/Matrix;", "bitmapMatrix", "Landroid/graphics/Matrix;", "Landroid/graphics/RectF;", "bitmapRectF", "Landroid/graphics/RectF;", "bitmapWidth", "bottomDragRectF", "clipRectF", "downX", "F", "downY", "isBitmapDrag", "isBottomDrag", "isLeftDrag", "isRightDrag", "isScaling", "isTopDrag", "leftDragRectF", "maxClipRectF", "orgBitmap", "paddingBottom", "paddingTop", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "rightDragRectF", "Landroid/view/ScaleGestureDetector;", "scaleGestureDetector", "Landroid/view/ScaleGestureDetector;", "com/finogeeks/lib/applet/widget/PictureClipView$sgListener$1", "sgListener", "Lcom/finogeeks/lib/applet/widget/PictureClipView$sgListener$1;", "topDragRectF", "viewHeight", "viewWidth", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PictureClipView extends View {
    private float A;
    private boolean B;
    private boolean C;
    private int D;
    private int E;
    private final b F;
    private final ScaleGestureDetector G;
    private final String b;
    private float c;
    private float d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Bitmap i;
    private Bitmap j;
    private final Matrix k;
    private final RectF l;
    private final Paint m;
    private final RectF n;
    private final RectF o;
    private final RectF p;
    private final RectF q;
    private final RectF r;
    private final RectF s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private float z;

    /* JADX INFO: compiled from: PictureClipView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PictureClipView.kt */
    public static final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        b() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkParameterIsNotNull(detector, "detector");
            PictureClipView.this.y = true;
            float f = y.a(PictureClipView.this.k)[0];
            float scaleFactor = detector.getScaleFactor();
            if (f * scaleFactor <= 0.1f) {
                scaleFactor = 0.1f / f;
            }
            if (f * scaleFactor >= 2.0f) {
                scaleFactor = 2.0f / f;
            }
            PictureClipView.this.k.setScale(scaleFactor, scaleFactor, detector.getFocusX(), detector.getFocusY());
            FLog.d$default(PictureClipView.this.b, "onScale scaleFactor=" + scaleFactor, null, 4, null);
            PictureClipView.this.k.mapRect(PictureClipView.this.l);
            return true;
        }
    }

    static {
        new a(null);
    }

    public PictureClipView(Context context) {
        this(context, null, 0, 6, null);
    }

    public PictureClipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PictureClipView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void d() {
        float fMin;
        float fWidth = (this.e - this.n.width()) * 0.5f;
        RectF rectF = this.n;
        float f = fWidth - rectF.left;
        float fHeight = (this.f - rectF.height()) * 0.5f;
        RectF rectF2 = this.n;
        float f2 = fHeight - rectF2.top;
        rectF2.offset(f, f2);
        this.l.offset(f, f2);
        FLog.d$default(this.b, "clipBorderCenter maxClipRectFW=" + this.o.width() + " ; maxClipRectFH=" + this.o.height() + " ; clipRectFW=" + this.n.width() + " ; clipRectFH=" + this.n.height(), null, 4, null);
        if (this.B) {
            fMin = 1.0f;
        } else {
            float fWidth2 = this.o.width() / this.n.width();
            float fHeight2 = this.o.height() / this.n.height();
            FLog.d$default(this.b, "clipBorderCenter  a=" + fWidth2 + " ; b=" + fHeight2, null, 4, null);
            fMin = Math.min(fWidth2, fHeight2);
        }
        this.k.setScale(fMin, fMin, this.n.centerX(), this.n.centerY());
        this.k.mapRect(this.l);
        this.k.mapRect(this.n);
        f();
    }

    private final void e() {
        this.o.set(75.0f, this.c + 75.0f, this.e - 75.0f, (this.f - 75.0f) - this.d);
        FLog.d$default(this.b, "viewWidth=" + this.e + " ; viewHeight=" + this.f + " ; bitmapWidth=" + this.g + " ; bitmapHeight=" + this.h + " ; maxClipRectFWidth=" + this.o.width() + " ; maxClipRectFHeight=" + this.o.height(), null, 4, null);
        float fMin = Math.min(this.o.width() / ((float) this.g), this.o.height() / ((float) this.h));
        String str = this.b;
        StringBuilder sb = new StringBuilder("scaleFactor=");
        sb.append(fMin);
        FLog.d$default(str, sb.toString(), null, 4, null);
        float f = (float) this.e;
        float f2 = (f - (((float) this.g) * fMin)) * 0.5f;
        float f3 = (float) this.f;
        float f4 = (f3 - (((float) this.h) * fMin)) * 0.5f;
        this.l.set(f2, f4, f - f2, f3 - f4);
        FLog.d$default(this.b, "bitmapRectFWidth=" + this.l.width() + " ; bitmapRectFHeight=" + this.l.height(), null, 4, null);
        if (this.B) {
            return;
        }
        this.n.set(RangesKt.coerceAtLeast(this.l.left, this.o.left), RangesKt.coerceAtLeast(this.l.top, this.o.top), RangesKt.coerceAtMost(this.l.right, this.o.right), RangesKt.coerceAtMost(this.l.bottom, this.o.bottom));
    }

    private final void f() {
        RectF rectF = this.n;
        float f = rectF.left;
        float f2 = f - 75.0f;
        float f3 = rectF.top - 75.0f;
        float f4 = rectF.right + 75.0f;
        float f5 = rectF.bottom + 75.0f;
        this.p.set(f2, f3, f + 75.0f, f5);
        this.q.set(f2, f3, f4, this.n.top + 75.0f);
        this.r.set(this.n.right - 75.0f, f3, f4, f5);
        this.s.set(f2, this.n.bottom - 75.0f, f4, f5);
    }

    private final void g() {
        float fMin = Math.min(this.l.width(), (this.l.height() * this.D) / this.E);
        float f = (this.E * fMin) / this.D;
        FLog.d$default(this.b, "fixedClipSizeMeasure clipWidth=" + fMin + ", clipHeight=" + f, null, 4, null);
        float f2 = (((float) this.e) - fMin) * 0.5f;
        float f3 = (((float) this.f) - f) * 0.5f;
        this.n.set(f2, f3, fMin + f2, f + f3);
    }

    private final boolean h() {
        return this.t || this.u || this.v || this.w;
    }

    private final void i() {
        if (this.l.width() < this.n.width() || this.l.height() < this.n.height()) {
            float fWidth = this.n.width() / this.l.width();
            float fHeight = this.n.height() / this.l.height();
            float fMax = Math.max(fWidth, fHeight);
            float fCenterX = this.l.centerX();
            float fCenterY = this.l.centerY();
            FLog.d$default(this.b, "resetBitmapRectF scale=" + fMax + " ; a=" + fWidth + " ; b=" + fHeight, null, 4, null);
            this.k.setScale(fMax, fMax, fCenterX, fCenterY);
            this.k.mapRect(this.l);
        }
        RectF rectF = this.l;
        float f = rectF.left;
        float f2 = this.n.left;
        if (f > f2) {
            rectF.offset(f2 - f, 0.0f);
        }
        RectF rectF2 = this.l;
        float f3 = rectF2.top;
        float f4 = this.n.top;
        if (f3 > f4) {
            rectF2.offset(0.0f, f4 - f3);
        }
        RectF rectF3 = this.l;
        float f5 = rectF3.right;
        float f6 = this.n.right;
        if (f5 < f6) {
            rectF3.offset(f6 - f5, 0.0f);
        }
        RectF rectF4 = this.l;
        float f7 = rectF4.bottom;
        float f8 = this.n.bottom;
        if (f7 < f8) {
            rectF4.offset(0.0f, f8 - f7);
        }
    }

    private final void j() {
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
    }

    /* JADX INFO: renamed from: getFixedClipSizeMeasured, reason: from getter */
    public final boolean getC() {
        return this.C;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        canvas.drawBitmap(bitmap, (Rect) null, this.l, (Paint) null);
        canvas.restore();
        float f = this.e;
        float f2 = this.f;
        RectF rectF = this.n;
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = rectF.right;
        float f6 = rectF.bottom;
        this.m.setColor(Color.parseColor(this.B ? "#60565c5c" : "#60000000"));
        canvas.drawRect(0.0f, 0.0f, f, f4, this.m);
        canvas.drawRect(0.0f, f4, f3, f6, this.m);
        canvas.drawRect(f5, f4, f, f6, this.m);
        canvas.drawRect(0.0f, f6, f, f2, this.m);
        this.m.setColor(-1);
        if (!this.B) {
            float f7 = 3;
            float fWidth = this.n.width() / f7;
            float fHeight = this.n.height() / f7;
            for (int i = 1; i <= 2; i++) {
                float f8 = i;
                float f9 = f3 + (fWidth * f8);
                canvas.drawRect(f9, f4, f9 + 2.0f, f6, this.m);
                float f10 = f4 + (f8 * fHeight);
                canvas.drawRect(f3, f10, f5, f10 + 2.0f, this.m);
            }
        }
        float f11 = this.B ? 0.0f : 5.0f;
        canvas.drawRect(f3, f4, f5, f4 + f11, this.m);
        canvas.drawRect(f3, f4, f3 + f11, f6, this.m);
        canvas.drawRect(f5 - f11, f4, f5, f6, this.m);
        canvas.drawRect(f3, f6 - f11, f5, f6, this.m);
        if (this.B) {
            return;
        }
        float f12 = f3 - 10.0f;
        float f13 = f4 + 50.0f;
        canvas.drawRect(f12, f4, f3, f13, this.m);
        float f14 = f4 - 10.0f;
        float f15 = f3 + 50.0f;
        canvas.drawRect(f12, f14, f15, f4, this.m);
        float f16 = f5 + 10.0f;
        canvas.drawRect(f5, f4, f16, f13, this.m);
        float f17 = f5 - 50.0f;
        canvas.drawRect(f17, f14, f16, f4, this.m);
        float f18 = f6 - 50.0f;
        canvas.drawRect(f12, f18, f3, f6, this.m);
        float f19 = 10.0f + f6;
        canvas.drawRect(f12, f6, f15, f19, this.m);
        canvas.drawRect(f5, f18, f16, f6, this.m);
        canvas.drawRect(f17, f6, f16, f19, this.m);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.e = w;
        this.f = h;
        e();
        if (this.B) {
            g();
        }
        f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.G.onTouchEvent(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.z = event.getX();
            this.A = event.getY();
            if (!this.B) {
                if (this.p.contains(event.getX(), event.getY())) {
                    this.t = true;
                    this.v = false;
                }
                if (this.q.contains(event.getX(), event.getY())) {
                    this.u = true;
                    this.w = false;
                }
                if (this.r.contains(event.getX(), event.getY())) {
                    this.t = false;
                    this.v = true;
                }
                if (this.s.contains(event.getX(), event.getY())) {
                    this.u = false;
                    this.w = true;
                }
            }
        } else if (actionMasked == 1) {
            this.z = 0.0f;
            this.A = 0.0f;
            i();
            d();
            j();
        } else if (actionMasked == 2 && !this.y && this.o.contains(event.getX(), event.getY())) {
            if (!this.x && !this.B) {
                if (this.t) {
                    this.n.left = Math.min(event.getX(), this.r.left);
                }
                if (this.u) {
                    this.n.top = Math.min(event.getY(), this.s.top);
                }
                if (this.v) {
                    this.n.right = Math.max(event.getX(), this.p.right);
                }
                if (this.w) {
                    this.n.bottom = Math.max(event.getY(), this.q.bottom);
                }
                if (this.l.width() < this.n.width()) {
                    float fWidth = this.n.width() / this.l.width();
                    this.k.setScale(fWidth, fWidth, this.l.centerX(), (this.l.top - 75.0f) + this.n.centerY());
                    this.k.mapRect(this.l);
                    RectF rectF = this.l;
                    rectF.offset(this.n.left - rectF.left, 0.0f);
                }
                if (this.l.height() < this.n.height()) {
                    float fHeight = this.n.height() / this.l.height();
                    this.k.setScale(fHeight, fHeight, (this.l.left - 75.0f) + this.n.centerX(), this.l.centerY());
                    this.k.mapRect(this.l);
                    RectF rectF2 = this.l;
                    rectF2.offset(0.0f, this.n.top - rectF2.top);
                }
            }
            if (!h() && this.l.contains(event.getX(), event.getY())) {
                this.x = true;
                this.l.offset(event.getX() - this.z, event.getY() - this.A);
                this.z = event.getX();
                this.A = event.getY();
            }
        }
        postInvalidate();
        return true;
    }

    public final void setBitmapResource(Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        this.i = bitmap;
        this.j = bitmap;
        this.g = bitmap.getWidth();
        this.h = bitmap.getHeight();
        postInvalidate();
    }

    public final void setFixedClipSizeMeasured(boolean z) {
        this.C = z;
    }

    public final void setFixedRatioClip(boolean z) {
        this.B = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PictureClipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = "PictureClipView";
        this.k = new Matrix();
        this.l = new RectF();
        this.m = new Paint(1);
        this.n = new RectF();
        this.o = new RectF();
        this.p = new RectF();
        this.q = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.D = 1;
        this.E = 1;
        b bVar = new b();
        this.F = bVar;
        this.G = new ScaleGestureDetector(context, bVar);
    }

    public final void b() {
        this.k.reset();
        this.k.setRotate(-90.0f, this.n.centerX(), this.n.centerY());
        this.k.mapRect(this.l);
        if (!this.B) {
            this.k.mapRect(this.n);
        }
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, this.g, this.h, this.k, true);
        Intrinsics.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Bitmap.createBitmap(bitm…ight, bitmapMatrix, true)");
        this.j = bitmapCreateBitmap;
        if (bitmapCreateBitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        this.g = bitmapCreateBitmap.getWidth();
        Bitmap bitmap2 = this.j;
        if (bitmap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        this.h = bitmap2.getHeight();
        f();
        d();
        postInvalidate();
    }

    public final Bitmap c() {
        RectF rectF = new RectF(this.n);
        RectF rectF2 = new RectF(this.l);
        if (this.B) {
            rectF.intersect(rectF2);
        }
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(rectF.width()), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt(rectF.height()), 1);
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        Bitmap clipBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, bitmap.getConfig());
        FLog.d$default(this.b, "saveBitmap clipBitmapWidth:" + iCoerceAtLeast + " clipBitmapHeight:" + iCoerceAtLeast2, null, 4, null);
        Canvas canvas = new Canvas(clipBitmap);
        float f = -rectF.left;
        float f2 = -rectF.top;
        rectF.offset(f, f2);
        canvas.drawRect(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        rectF2.offset(f, f2);
        Bitmap bitmap2 = this.j;
        if (bitmap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        canvas.drawBitmap(bitmap2, (Rect) null, rectF2, paint);
        float fWidth = this.g / rectF2.width();
        Intrinsics.checkExpressionValueIsNotNull(clipBitmap, "clipBitmap");
        return a(clipBitmap, fWidth);
    }

    public final void a() {
        Bitmap bitmap = this.i;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orgBitmap");
        }
        this.j = bitmap;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        this.g = bitmap.getWidth();
        Bitmap bitmap2 = this.j;
        if (bitmap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        }
        this.h = bitmap2.getHeight();
        this.k.reset();
        e();
        f();
        d();
        postInvalidate();
    }

    public final void a(int i, int i2) {
        this.B = true;
        this.D = i;
        this.E = i2;
    }

    private final Bitmap a(Bitmap bitmap, float f) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(bitmap.getWidth() * f), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt(bitmap.getHeight() * f), 1);
        FLog.d$default(this.b, "saveBitmap scaleBitmapwidth:" + iCoerceAtLeast + " clipBitmapHeight:" + iCoerceAtLeast2, null, 4, null);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCoerceAtLeast, iCoerceAtLeast2, true);
        Intrinsics.checkExpressionValueIsNotNull(bitmapCreateScaledBitmap, "Bitmap.createScaledBitma…map, width, height, true)");
        return bitmapCreateScaledBitmap;
    }
}
