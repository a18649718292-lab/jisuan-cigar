package com.finogeeks.lib.applet.utils;

import com.huawei.hms.network.embedded.g4;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes2.dex */
public class z0 implements b1<Integer> {
    private final int a = c().intValue() * b().intValue();
    private final boolean b;
    private final int c;
    private final int d;

    public z0(int i, int i2) {
        this.c = i;
        this.d = i2;
        this.b = c().intValue() == 0 || b().intValue() == 0;
    }

    public Integer a() {
        return Integer.valueOf(this.a);
    }

    public Integer b() {
        return Integer.valueOf(this.d);
    }

    public Integer c() {
        return Integer.valueOf(this.c);
    }

    public boolean d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return c().intValue() == z0Var.c().intValue() && b().intValue() == z0Var.b().intValue();
    }

    public int hashCode() {
        return (((c().intValue() * 31) + b().intValue()) * 31) + a().intValue();
    }

    public String toString() {
        return "Size(width=" + c().intValue() + ", height=" + b().intValue() + g4.l;
    }
}
