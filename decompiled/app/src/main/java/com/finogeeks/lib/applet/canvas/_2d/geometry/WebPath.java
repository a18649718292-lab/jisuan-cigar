package com.finogeeks.lib.applet.canvas._2d.geometry;

import android.graphics.Path;
import android.graphics.PointF;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.c.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebPath.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ?\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0014J5\u0010 \u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010 \u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/geometry/WebPath;", "Landroid/graphics/Path;", "<init>", "()V", "", "x", "y", "", "moveTo", "(FF)V", "lineTo", "x1", "y1", "x2", "y2", "x3", "y3", "cubicTo", "(FFFFFF)V", "quadTo", "(FFFF)V", "reset", "close", "Landroid/graphics/RectF;", "rectF", "addRect", "(Landroid/graphics/RectF;)V", "left", "top", "width", "height", "radius", "arcTo", "(FFFFF)V", "Landroid/graphics/PointF;", "anchorPointF", "Landroid/graphics/PointF;", "Lcom/finogeeks/lib/applet/canvas/_2d/geometry/ArcTo;", "Lcom/finogeeks/lib/applet/canvas/_2d/geometry/ArcTo;", "", "directionIndex", "I", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebPath extends Path {
    private static final Path.Direction[] d;
    private int b;
    private final PointF a = new PointF();
    private final ArcTo c = new ArcTo();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.c.c$a */
    /* JADX INFO: compiled from: WebPath.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        d = new Path.Direction[]{Path.Direction.CW, Path.Direction.CCW};
    }

    public final void a(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f && f2 == 0.0f && f3 == 0.0f && f4 == 0.0f && f5 == 0.0f) {
            lineTo(0.0f, 0.0f);
            return;
        }
        ArcTo arcTo = this.c;
        PointF pointF = this.a;
        arcTo.a(pointF.x, pointF.y, f, f2, f3, f4, f5);
        lineTo(this.c.getL().x, this.c.getL().y);
        arcTo(this.c.getK(), this.c.getN(), this.c.getO(), false);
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

    public final void a(float f, float f2, float f3, float f4) {
        Path.Direction[] directionArr = d;
        super.addRect(f, f2, f + f3, f2 + f4, directionArr[this.b]);
        this.b = (this.b + 1) % directionArr.length;
    }
}
