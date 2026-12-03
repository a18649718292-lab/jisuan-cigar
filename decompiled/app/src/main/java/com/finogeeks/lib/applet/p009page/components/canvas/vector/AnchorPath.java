package com.finogeeks.lib.applet.p009page.components.canvas.vector;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnchorPath.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ&\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eJ.\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eJ\b\u0010\u0017\u001a\u00020\nH\u0016J8\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016J\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016J(\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010 \u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/vector/AnchorPath;", "Landroid/graphics/Path;", "()V", "anchorPointF", "Landroid/graphics/PointF;", "arcTo", "Lcom/finogeeks/lib/applet/page/components/canvas/vector/AnchorPath$ArcTo;", "directionIndex", "", "addRect", "", "rectF", "Landroid/graphics/RectF;", "left", "", "top", "width", "height", "x1", "y1", "x2", "y2", "radius", "close", "cubicTo", "x3", "y3", "lineTo", "x", "y", "moveTo", "quadTo", "reset", "ArcTo", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AnchorPath extends Path {
    private static final Path.Direction[] RECT_DIRECTION = {Path.Direction.CW, Path.Direction.CCW};
    private static final String TAG = "AnchorPath";
    private final PointF anchorPointF = new PointF();
    private final ArcTo arcTo = new ArcTo(this);
    private int directionIndex;

    /* JADX INFO: compiled from: AnchorPath.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J.\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0017J\u001e\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/vector/AnchorPath$ArcTo;", "", "path", "Lcom/finogeeks/lib/applet/page/components/canvas/vector/AnchorPath;", "(Lcom/finogeeks/lib/applet/page/components/canvas/vector/AnchorPath;)V", "pointA", "Landroid/graphics/PointF;", "getPointA", "()Landroid/graphics/PointF;", "pointB", "getPointB", "pointC", "getPointC", "pointD", "getPointD", "pointE", "getPointE", "pointO", "rect", "Landroid/graphics/RectF;", "getRect", "()Landroid/graphics/RectF;", "startDegrees", "", "getStartDegrees", "()F", "setStartDegrees", "(F)V", "sweepDegrees", "getSweepDegrees", "setSweepDegrees", "vectorBA", "Lcom/finogeeks/lib/applet/page/components/canvas/vector/VectorLineF;", "vectorBC", "vectorBDOffset", "vectorBEOffset", "vectorBO", "vectorBOOffset", "vectorOP", "vectorOR", "set", "", "x1", "y1", "x2", "y2", "radius", "startDegreesToPoint", bt.av, "o", "r", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    private static final class ArcTo {
        private final AnchorPath path;
        private final PointF pointA;
        private final PointF pointB;
        private final PointF pointC;
        private final PointF pointD;
        private final PointF pointE;
        private final PointF pointO;
        private final RectF rect;
        private float startDegrees;
        private float sweepDegrees;
        private final VectorLineF vectorBA;
        private final VectorLineF vectorBC;
        private final VectorLineF vectorBDOffset;
        private final VectorLineF vectorBEOffset;
        private final VectorLineF vectorBO;
        private final VectorLineF vectorBOOffset;
        private final VectorLineF vectorOP;
        private final VectorLineF vectorOR;

        public ArcTo(AnchorPath path) {
            Intrinsics.checkParameterIsNotNull(path, "path");
            this.path = path;
            this.pointA = new PointF();
            this.pointB = new PointF();
            this.pointC = new PointF();
            this.pointO = new PointF();
            this.pointD = new PointF();
            this.pointE = new PointF();
            this.vectorBA = new VectorLineF();
            this.vectorBC = new VectorLineF();
            this.vectorBO = new VectorLineF();
            this.vectorBOOffset = new VectorLineF();
            this.vectorBDOffset = new VectorLineF();
            this.vectorBEOffset = new VectorLineF();
            this.rect = new RectF();
            this.vectorOR = new VectorLineF();
            this.vectorOP = new VectorLineF();
        }

        public final PointF getPointA() {
            return this.pointA;
        }

        public final PointF getPointB() {
            return this.pointB;
        }

        public final PointF getPointC() {
            return this.pointC;
        }

        public final PointF getPointD() {
            return this.pointD;
        }

        public final PointF getPointE() {
            return this.pointE;
        }

        public final RectF getRect() {
            return this.rect;
        }

        public final float getStartDegrees() {
            return this.startDegrees;
        }

        public final float getSweepDegrees() {
            return this.sweepDegrees;
        }

        public final void set(float x1, float y1, float x2, float y2, float radius) {
            this.pointA.set(this.path.anchorPointF.x, this.path.anchorPointF.y);
            this.pointB.set(x1, y1);
            this.pointC.set(x2, y2);
            this.vectorBA.set(this.pointB, this.pointA);
            this.vectorBC.set(this.pointB, this.pointC);
            this.vectorBO.set(this.vectorBA.getXReal() + this.vectorBC.getXReal(), this.vectorBA.getYReal() + this.vectorBC.getYReal());
            double dRadianWith = this.vectorBA.radianWith(this.vectorBC) / 2;
            float fSin = radius / ((float) Math.sin(dRadianWith));
            float fTan = radius / ((float) Math.tan(dRadianWith));
            this.vectorBOOffset.set(this.vectorBO.getUnit().x * fSin, this.vectorBO.getUnit().y * fSin);
            this.pointO.set(this.pointB.x + this.vectorBOOffset.getXReal(), this.pointB.y + this.vectorBOOffset.getYReal());
            this.vectorBDOffset.set(this.vectorBA.getUnit().x * fTan, this.vectorBA.getUnit().y * fTan);
            this.pointD.set(this.pointB.x + this.vectorBDOffset.getXReal(), this.pointB.y + this.vectorBDOffset.getYReal());
            this.vectorBEOffset.set(this.vectorBC.getUnit().x * fTan, this.vectorBC.getUnit().y * fTan);
            this.pointE.set(this.pointB.x + this.vectorBEOffset.getXReal(), this.pointB.y + this.vectorBEOffset.getYReal());
            float fStartDegreesToPoint = startDegreesToPoint(this.pointD, this.pointO, radius);
            float fStartDegreesToPoint2 = startDegreesToPoint(this.pointE, this.pointO, radius) - fStartDegreesToPoint;
            if (fStartDegreesToPoint2 < -180) {
                fStartDegreesToPoint2 += 360;
            } else if (fStartDegreesToPoint2 > 180) {
                fStartDegreesToPoint2 -= 360;
            } else if (fStartDegreesToPoint2 == 180.0f) {
                fStartDegreesToPoint2 = 0.0f;
            }
            this.sweepDegrees = fStartDegreesToPoint2;
            RectF rectF = this.rect;
            PointF pointF = this.pointO;
            float f = pointF.x;
            float f2 = pointF.y;
            rectF.set(f - radius, f2 - radius, f + radius, f2 + radius);
            this.startDegrees = fStartDegreesToPoint;
        }

        public final void setStartDegrees(float f) {
            this.startDegrees = f;
        }

        public final void setSweepDegrees(float f) {
            this.sweepDegrees = f;
        }

        public final float startDegreesToPoint(PointF p, PointF o, float r) {
            Intrinsics.checkParameterIsNotNull(p, "p");
            Intrinsics.checkParameterIsNotNull(o, "o");
            this.vectorOR.set(r, 0.0f);
            this.vectorOP.set(o, p);
            float fDegreesWith = this.vectorOR.degreesWith(this.vectorOP);
            int iSymbolOfX = this.vectorOP.symbolOfX();
            int iSymbolOfY = this.vectorOP.symbolOfY();
            if (iSymbolOfY < 0) {
                return -fDegreesWith;
            }
            if (iSymbolOfY > 0) {
                return fDegreesWith;
            }
            return (iSymbolOfX <= 0 && iSymbolOfX < 0) ? 180.0f : 0.0f;
        }
    }

    public final void addRect(RectF rectF) {
        Intrinsics.checkParameterIsNotNull(rectF, "rectF");
        Path.Direction[] directionArr = RECT_DIRECTION;
        super.addRect(rectF, directionArr[this.directionIndex]);
        this.directionIndex = (this.directionIndex + 1) % directionArr.length;
    }

    public final void arcTo(float x1, float y1, float x2, float y2, float radius) {
        ArcTo arcTo = this.arcTo;
        arcTo.set(x1, y1, x2, y2, radius);
        lineTo(arcTo.getPointD().x, arcTo.getPointD().y);
        arcTo(arcTo.getRect(), arcTo.getStartDegrees(), arcTo.getSweepDegrees(), false);
        this.anchorPointF.set(arcTo.getPointE());
    }

    @Override // android.graphics.Path
    public void close() {
        super.close();
        this.directionIndex = 0;
    }

    @Override // android.graphics.Path
    public void cubicTo(float x1, float y1, float x2, float y2, float x3, float y3) {
        super.cubicTo(x1, y1, x2, y2, x3, y3);
        this.anchorPointF.set(x3, y3);
    }

    @Override // android.graphics.Path
    public void lineTo(float x, float y) {
        super.lineTo(x, y);
        this.anchorPointF.set(x, y);
    }

    @Override // android.graphics.Path
    public void moveTo(float x, float y) {
        super.moveTo(x, y);
        this.anchorPointF.set(x, y);
    }

    @Override // android.graphics.Path
    public void quadTo(float x1, float y1, float x2, float y2) {
        super.quadTo(x1, y1, x2, y2);
        this.anchorPointF.set(x2, y2);
    }

    @Override // android.graphics.Path
    public void reset() {
        super.reset();
        this.directionIndex = 0;
    }

    public final void addRect(float left, float top, float width, float height) {
        Path.Direction[] directionArr = RECT_DIRECTION;
        super.addRect(left, top, left + width, top + height, directionArr[this.directionIndex]);
        this.directionIndex = (this.directionIndex + 1) % directionArr.length;
    }
}
