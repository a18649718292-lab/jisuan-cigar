package com.finogeeks.lib.applet.p009page.components.canvas.vector;

import android.graphics.PointF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorLineF.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006B\u0015\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0000J\u0011\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aH\u0086\u0002J\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0000J\b\u0010\u000b\u001a\u00020\bH\u0002J\u0011\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0086\u0002J\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0000J\u0006\u0010\u001f\u001a\u00020\u0000J\u0016\u0010 \u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0000J\u0016\u0010 \u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u0011\u0010&\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aH\u0086\u0002J\b\u0010'\u001a\u00020(H\u0016R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\rR\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\rR\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/vector/VectorLineF;", "", "()V", TypedValues.TransitionType.S_FROM, "Landroid/graphics/PointF;", TypedValues.TransitionType.S_TO, "(Landroid/graphics/PointF;Landroid/graphics/PointF;)V", "x", "", "y", "(FF)V", bt.e, "getModule", "()F", "moduleReal", "unit", "getUnit", "()Landroid/graphics/PointF;", "getX", "xReal", "getY", "yReal", "degreesWith", "line", "div", "number", "", "innerProduct", "plus", "other", "radianWith", "reverseVectorLineF", "set", "", "vector", "symbolOfX", "", "symbolOfY", "times", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class VectorLineF {
    private float moduleReal;
    private final PointF unit;
    private float xReal;
    private float yReal;

    public VectorLineF(float f, float f2) {
        this.unit = new PointF();
        set(f, f2);
    }

    private final float module() {
        double d = 2;
        return (float) Math.sqrt(((float) Math.pow(getXReal(), d)) + ((float) Math.pow(getYReal(), d)));
    }

    public final float degreesWith(VectorLineF line) {
        Intrinsics.checkParameterIsNotNull(line, "line");
        return (float) Math.toDegrees(radianWith(line));
    }

    public final VectorLineF div(Number number) {
        Intrinsics.checkParameterIsNotNull(number, "number");
        return new VectorLineF(getXReal() / number.floatValue(), getYReal() / number.floatValue());
    }

    /* JADX INFO: renamed from: getModule, reason: from getter */
    public final float getModuleReal() {
        return this.moduleReal;
    }

    public final PointF getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: getX, reason: from getter */
    public final float getXReal() {
        return this.xReal;
    }

    /* JADX INFO: renamed from: getY, reason: from getter */
    public final float getYReal() {
        return this.yReal;
    }

    public final float innerProduct(VectorLineF line) {
        Intrinsics.checkParameterIsNotNull(line, "line");
        return (getXReal() * line.getXReal()) + (getYReal() * line.getYReal());
    }

    public final VectorLineF plus(VectorLineF other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        return new VectorLineF(getXReal() + other.getXReal(), getYReal() + other.getYReal());
    }

    public final float radianWith(VectorLineF line) {
        Intrinsics.checkParameterIsNotNull(line, "line");
        return (float) Math.acos(innerProduct(line) / (module() * line.module()));
    }

    public final VectorLineF reverseVectorLineF() {
        return new VectorLineF(-getXReal(), -getYReal());
    }

    public final void set(float x, float y) {
        this.xReal = x;
        this.yReal = y;
        this.moduleReal = module();
        this.unit.set(x / getModuleReal(), y / getModuleReal());
    }

    public final int symbolOfX() {
        if (getXReal() == 0.0f) {
            return 0;
        }
        return (int) (getXReal() / Math.abs(getXReal()));
    }

    public final int symbolOfY() {
        if (getYReal() == 0.0f) {
            return 0;
        }
        return (int) (getYReal() / Math.abs(getYReal()));
    }

    public final VectorLineF times(Number number) {
        Intrinsics.checkParameterIsNotNull(number, "number");
        return new VectorLineF(getXReal() * number.floatValue(), getYReal() * number.floatValue());
    }

    public String toString() {
        return "VectorLineF(x=" + getXReal() + ", y=" + getYReal() + g4.l;
    }

    public final void set(PointF from, PointF to) {
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(to, "to");
        set(to.x - from.x, to.y - from.y);
    }

    public final void set(VectorLineF vector) {
        Intrinsics.checkParameterIsNotNull(vector, "vector");
        set(vector.getXReal(), vector.getYReal());
    }

    public VectorLineF() {
        this(0.0f, 0.0f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VectorLineF(PointF from, PointF to) {
        this(to.x - from.x, to.y - from.y);
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(to, "to");
    }
}
