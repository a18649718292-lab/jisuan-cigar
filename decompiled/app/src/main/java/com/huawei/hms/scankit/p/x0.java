package com.huawei.hms.scankit.p;

import com.huawei.hms.network.inner.api.PolicyNetworkService;

/* JADX INFO: loaded from: classes2.dex */
final class x0 {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private int e = -1;

    public String toString() {
        return this.e + PolicyNetworkService.ProfileConstants.SEPARATOR + this.d;
    }

    x0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    boolean g() {
        return a(this.e);
    }

    void h() {
        this.e = ((this.d / 30) * 3) + (this.c / 3);
    }

    int f() {
        return this.b - this.a;
    }

    int d() {
        return this.a;
    }

    int b() {
        return this.b;
    }

    int a() {
        return this.c;
    }

    int e() {
        return this.d;
    }

    int c() {
        return this.e;
    }

    boolean a(int i) {
        return i != -1 && this.c == (i % 3) * 3;
    }

    void b(int i) {
        this.e = i;
    }
}
