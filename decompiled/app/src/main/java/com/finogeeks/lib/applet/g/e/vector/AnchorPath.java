package com.finogeeks.lib.applet.g.e.vector;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.e.a.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AnchorPath.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ?\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0014J5\u0010 \u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010 \u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/game/twod/vector/AnchorPath;", "Landroid/graphics/Path;", "<init>", "()V", "", "x", "y", "", "moveTo", "(FF)V", "lineTo", "x1", "y1", "x2", "y2", "x3", "y3", "cubicTo", "(FFFFFF)V", "quadTo", "(FFFF)V", "reset", "close", "Landroid/graphics/RectF;", "rectF", "addRect", "(Landroid/graphics/RectF;)V", "left", "top", "width", "height", "radius", "arcTo", "(FFFFF)V", "Landroid/graphics/PointF;", "anchorPointF", "Landroid/graphics/PointF;", "Lcom/finogeeks/lib/applet/game/twod/vector/AnchorPath$ArcTo;", "Lcom/finogeeks/lib/applet/game/twod/vector/AnchorPath$ArcTo;", "", "directionIndex", "I", "ArcTo", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AnchorPath extends Path {
    private static final Path.Direction[] d;
    private int b;
    private final PointF a = new PointF();
    private final a c = new a(this);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.e.a.a$a */
    /* JADX INFO: compiled from: AnchorPath.kt */
    private static final class a {
        private final PointF a;
        private final PointF b;
        private final PointF c;
        private final PointF d;
        private final PointF e;
        private final PointF f;
        private final com.finogeeks.lib.applet.g.e.vector.b g;
        private final com.finogeeks.lib.applet.g.e.vector.b h;
        private final com.finogeeks.lib.applet.g.e.vector.b i;
        private final com.finogeeks.lib.applet.g.e.vector.b j;
        private final com.finogeeks.lib.applet.g.e.vector.b k;
        private final com.finogeeks.lib.applet.g.e.vector.b l;
        private float m;
        private float n;
        private final RectF o;
        private final com.finogeeks.lib.applet.g.e.vector.b p;
        private final com.finogeeks.lib.applet.g.e.vector.b q;
        private final AnchorPath r;

        public a(AnchorPath path) {
            Intrinsics.checkParameterIsNotNull(path, "path");
            this.r = path;
            this.a = new PointF();
            this.b = new PointF();
            this.c = new PointF();
            this.d = new PointF();
            this.e = new PointF();
            this.f = new PointF();
            this.g = new com.finogeeks.lib.applet.g.e.vector.b();
            this.h = new com.finogeeks.lib.applet.g.e.vector.b();
            this.i = new com.finogeeks.lib.applet.g.e.vector.b();
            this.j = new com.finogeeks.lib.applet.g.e.vector.b();
            this.k = new com.finogeeks.lib.applet.g.e.vector.b();
            this.l = new com.finogeeks.lib.applet.g.e.vector.b();
            this.o = new RectF();
            this.p = new com.finogeeks.lib.applet.g.e.vector.b();
            this.q = new com.finogeeks.lib.applet.g.e.vector.b();
        }

        public final PointF a() {
            return this.e;
        }

        public final PointF b() {
            return this.f;
        }

        public final RectF c() {
            return this.o;
        }

        public final float d() {
            return this.m;
        }

        public final float e() {
            return this.n;
        }

        public final void a(float f, float f2, float f3, float f4, float f5) {
            this.a.set(this.r.a.x, this.r.a.y);
            this.b.set(f, f2);
            this.c.set(f3, f4);
            this.g.a(this.b, this.a);
            this.h.a(this.b, this.c);
            this.i.a(this.g.c() + this.h.c(), this.g.d() + this.h.d());
            double dC = this.g.c(this.h) / 2;
            float fSin = f5 / ((float) Math.sin(dC));
            float fTan = f5 / ((float) Math.tan(dC));
            this.j.a(this.i.b().x * fSin, this.i.b().y * fSin);
            this.d.set(this.b.x + this.j.c(), this.b.y + this.j.d());
            this.k.a(this.g.b().x * fTan, this.g.b().y * fTan);
            this.e.set(this.b.x + this.k.c(), this.b.y + this.k.d());
            this.l.a(this.h.b().x * fTan, this.h.b().y * fTan);
            this.f.set(this.b.x + this.l.c(), this.b.y + this.l.d());
            float fA = a(this.e, this.d, f5);
            float fA2 = a(this.f, this.d, f5) - fA;
            if (fA2 < -180) {
                fA2 += 360;
            } else if (fA2 > 180) {
                fA2 -= 360;
            } else if (fA2 == 180.0f) {
                fA2 = 0.0f;
            }
            this.n = fA2;
            RectF rectF = this.o;
            PointF pointF = this.d;
            float f6 = pointF.x;
            float f7 = pointF.y;
            rectF.set(f6 - f5, f7 - f5, f6 + f5, f7 + f5);
            this.m = fA;
        }

        public final float a(PointF p, PointF o, float f) {
            Intrinsics.checkParameterIsNotNull(p, "p");
            Intrinsics.checkParameterIsNotNull(o, "o");
            this.p.a(f, 0.0f);
            this.q.a(o, p);
            float fA = this.p.a(this.q);
            int iE = this.q.e();
            int iF = this.q.f();
            if (iF < 0) {
                return -fA;
            }
            if (iF > 0) {
                return fA;
            }
            return (iE <= 0 && iE < 0) ? 180.0f : 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.e.a.a$b */
    /* JADX INFO: compiled from: AnchorPath.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
        d = new Path.Direction[]{Path.Direction.CW, Path.Direction.CCW};
    }

    @Override // android.graphics.Path
    public void close() {
        super.close();
        this.b = 0;
    }

    @Override // android.graphics.Path
    public void cubicTo(float x1, float y1, float x2, float y2, float x3, float y3) {
        super.cubicTo(x1, y1, x2, y2, x3, y3);
        this.a.set(x3, y3);
    }

    @Override // android.graphics.Path
    public void lineTo(float x, float y) {
        super.lineTo(x, y);
        this.a.set(x, y);
    }

    @Override // android.graphics.Path
    public void moveTo(float x, float y) {
        super.moveTo(x, y);
        this.a.set(x, y);
    }

    @Override // android.graphics.Path
    public void quadTo(float x1, float y1, float x2, float y2) {
        super.quadTo(x1, y1, x2, y2);
        this.a.set(x2, y2);
    }

    @Override // android.graphics.Path
    public void reset() {
        super.reset();
        this.b = 0;
    }

    public final void a(float f, float f2, float f3, float f4, float f5) {
        a aVar = this.c;
        aVar.a(f, f2, f3, f4, f5);
        lineTo(aVar.a().x, aVar.a().y);
        arcTo(aVar.c(), aVar.d(), aVar.e(), false);
        this.a.set(aVar.b());
    }

    public final void a(RectF rectF) {
        Intrinsics.checkParameterIsNotNull(rectF, "rectF");
        Path.Direction[] directionArr = d;
        super.addRect(rectF, directionArr[this.b]);
        this.b = (this.b + 1) % directionArr.length;
    }
}
