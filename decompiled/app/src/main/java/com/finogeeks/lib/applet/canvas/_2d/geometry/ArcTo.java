package com.finogeeks.lib.applet.canvas._2d.geometry;

import android.graphics.PointF;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.c.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ArcTo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0011R\"\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$R\u0017\u0010*\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b*\u0010\u0011\u001a\u0004\b+\u0010,R\u0017\u0010-\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010\u0011\u001a\u0004\b.\u0010,R\u0014\u0010/\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0014¨\u00061"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/geometry/ArcTo;", "", "<init>", "()V", "", "x0", "y0", "x1", "y1", "x2", "y2", "radius", "", "set", "(FFFFFFF)V", "Landroid/graphics/PointF;", "cPoint", "Landroid/graphics/PointF;", "Lcom/finogeeks/lib/applet/canvas/_2d/geometry/VectorF2D;", "ct1Vec", "Lcom/finogeeks/lib/applet/canvas/_2d/geometry/VectorF2D;", "ct2Vec", "ePoint", "oPoint", "ocVec", "oeVec", "osVec", "Landroid/graphics/RectF;", "rect", "Landroid/graphics/RectF;", "getRect", "()Landroid/graphics/RectF;", "sPoint", "startDegrees", "F", "getStartDegrees", "()F", "setStartDegrees", "(F)V", "<set-?>", "sweepDegrees", "getSweepDegrees", "tangentPoint1", "getTangentPoint1", "()Landroid/graphics/PointF;", "tangentPoint2", "getTangentPoint2", "xPositiveVec", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ArcTo {
    private final PointF a = new PointF();
    private final PointF b = new PointF();
    private final PointF c = new PointF();
    private final b d = new b();
    private final b e = new b();
    private final PointF f = new PointF();
    private final b g = new b();
    private final b h = new b();
    private final b i = new b();
    private final b j = new b(1.0f, 0.0f);
    private final RectF k = new RectF();
    private final PointF l = new PointF();
    private final PointF m = new PointF();
    private float n;
    private float o;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.c.a$a */
    /* JADX INFO: compiled from: ArcTo.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RectF getK() {
        return this.k;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getO() {
        return this.o;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PointF getL() {
        return this.l;
    }

    public final void a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a.set(f, f2);
        this.b.set(f3, f4);
        this.c.set(f5, f6);
        this.d.a(this.b, this.a);
        this.e.a(this.b, this.c);
        double d = this.d.d(this.e) / 2;
        float fSin = f7 / ((float) Math.sin(d));
        this.d.a(this.e, this.g);
        this.f.set(this.b.x + (this.g.a().b() * fSin), this.b.y + (this.g.a().c() * fSin));
        RectF rectF = this.k;
        PointF pointF = this.f;
        float f8 = pointF.x;
        float f9 = pointF.y;
        rectF.set(f8 - f7, f9 - f7, f8 + f7, f9 + f7);
        float fTan = f7 / ((float) Math.tan(d));
        this.l.set(this.b.x + (this.d.a().b() * fTan), this.b.y + (this.d.a().c() * fTan));
        this.m.set(this.b.x + (this.e.a().b() * fTan), this.b.y + (this.e.a().c() * fTan));
        this.h.a(this.f, this.l);
        this.i.a(this.f, this.m);
        float f10 = this.h.a(this.i)[2];
        this.o = (f10 / Math.abs(f10)) * this.h.b(this.i);
        this.n = -this.h.b(this.j);
    }
}
