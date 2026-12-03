package com.finogeeks.lib.applet.canvas._2d.geometry;

import android.graphics.PointF;
import com.huawei.hms.network.embedded.g4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorF2D.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private float a;
    private float b;
    private final PointF c;
    private b d;

    public b(float f, float f2) {
        this.c = new PointF();
        this.a = f;
        this.b = f2;
        f();
    }

    private final void f() {
        if (d()) {
            this.c.set(0.0f, 0.0f);
        } else {
            this.c.set(this.a / e(), this.b / e());
        }
        this.d = null;
    }

    public final b a() {
        if (this.d == null) {
            PointF pointF = this.c;
            this.d = new b(pointF.x, pointF.y);
        }
        b bVar = this.d;
        if (bVar == null) {
            Intrinsics.throwNpe();
        }
        return bVar;
    }

    public final float b() {
        return this.a;
    }

    public final float c() {
        return this.b;
    }

    public final boolean d() {
        return this.a == 0.0f && this.b == 0.0f;
    }

    public final float e() {
        double d = 2;
        return (float) Math.sqrt(((float) Math.pow(this.a, d)) + ((float) Math.pow(this.b, d)));
    }

    public String toString() {
        return "VectorF2D(x=" + this.a + ", y=" + this.b + g4.l;
    }

    public final float b(b vector) {
        Intrinsics.checkParameterIsNotNull(vector, "vector");
        return (float) Math.toDegrees(d(vector));
    }

    public final float c(b vector) {
        Intrinsics.checkParameterIsNotNull(vector, "vector");
        return (this.a * vector.a) + (this.b * vector.b);
    }

    public final float d(b vector) {
        Intrinsics.checkParameterIsNotNull(vector, "vector");
        return (float) Math.acos(c(vector) / (e() * vector.e()));
    }

    public final void a(float f, float f2) {
        if (this.a == f && this.b == f2) {
            return;
        }
        this.a = f;
        this.b = f2;
        f();
    }

    public final void a(PointF from, PointF to) {
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(to, "to");
        a(to.x - from.x, to.y - from.y);
    }

    public final float[] a(b vector) {
        Intrinsics.checkParameterIsNotNull(vector, "vector");
        return new float[]{0.0f, 0.0f, (this.a * vector.b) - (vector.a * this.b)};
    }

    public final void a(b vector, b angleMidTo) {
        Intrinsics.checkParameterIsNotNull(vector, "vector");
        Intrinsics.checkParameterIsNotNull(angleMidTo, "angleMidTo");
        PointF pointF = this.c;
        float f = pointF.x;
        PointF pointF2 = vector.c;
        angleMidTo.a(f + pointF2.x, pointF.y + pointF2.y);
    }

    public b() {
        this(0.0f, 0.0f);
    }
}
