package com.dothantech.h.a.a;

import com.huawei.hms.network.embedded.g4;

/* JADX INFO: compiled from: GenericGF.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a a;
    private static a b;
    private static a c;
    private final int[] d;
    private final int[] e;
    private final b f;
    private final int g;
    private final int h;
    private final int i;

    static int b(int i, int i2) {
        return i ^ i2;
    }

    static {
        new a(4201, 4096, 1);
        new a(1033, 1024, 1);
        b = new a(67, 64, 1);
        new a(19, 16, 1);
        a = new a(285, 256, 0);
        c = new a(301, 256, 1);
    }

    private a(int i, int i2, int i3) {
        this.h = i;
        this.g = i2;
        this.i = i3;
        this.d = new int[i2];
        this.e = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.d[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.e[this.d[i6]] = i6;
        }
        this.f = new b(this, new int[]{0});
        new b(this, new int[]{1});
    }

    final b a() {
        return this.f;
    }

    final b a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new b(this, iArr);
    }

    final int a(int i) {
        return this.d[i];
    }

    final int b(int i) {
        if (i == 0) {
            throw new IllegalArgumentException();
        }
        return this.e[i];
    }

    final int c(int i) {
        if (i == 0) {
            throw new ArithmeticException();
        }
        return this.d[(this.g - this.e[i]) - 1];
    }

    final int c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.d;
        int[] iArr2 = this.e;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.g - 1)];
    }

    public final int b() {
        return this.i;
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.h) + ',' + this.g + g4.l;
    }
}
