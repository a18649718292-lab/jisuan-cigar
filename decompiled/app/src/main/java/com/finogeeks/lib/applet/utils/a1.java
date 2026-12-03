package com.finogeeks.lib.applet.utils;

import com.huawei.hms.network.embedded.g4;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes2.dex */
public class a1 implements b1<Float> {
    private final float a = c().floatValue() * b().floatValue();
    private final float b;
    private final float c;

    public a1(float f, float f2) {
        this.b = f;
        this.c = f2;
        if (c().floatValue() != 0.0f) {
            b().floatValue();
        }
    }

    public Float a() {
        return Float.valueOf(this.a);
    }

    public Float b() {
        return Float.valueOf(this.c);
    }

    public Float c() {
        return Float.valueOf(this.b);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return c().floatValue() == a1Var.c().floatValue() && b().floatValue() == a1Var.b().floatValue();
    }

    public int hashCode() {
        return (((c().hashCode() * 31) + b().hashCode()) * 31) + a().hashCode();
    }

    public String toString() {
        return "Size(width=" + c().floatValue() + ", height=" + b().floatValue() + g4.l;
    }
}
