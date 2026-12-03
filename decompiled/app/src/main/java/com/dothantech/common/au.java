package com.dothantech.common;

import java.util.Arrays;

/* JADX INFO: compiled from: R.java */
/* JADX INFO: loaded from: classes.dex */
public class au {
    private final CharSequence a;
    private final int b;
    private final int c;
    private final byte[] d;

    /* JADX INFO: compiled from: R.java */
    public static final class a {
        public static int A = 2132082915;
        public static int B = 2132082916;
        public static int C = 2132082917;
        public static int D = 2132082918;
        public static int E = 2132082919;
        public static int F = 2132082922;
        public static int a = 2132082689;
        public static int b = 2132082691;
        public static int c = 2132082694;
        public static int d = 2132082715;
        public static int e = 2132082723;
        public static int f = 2132082734;
        public static int g = 2132082735;
        public static int h = 2132082736;
        public static int i = 2132082737;
        public static int j = 2132082738;
        public static int k = 2132082739;
        public static int l = 2132082740;
        public static int m = 2132082741;
        public static int n = 2132082742;
        public static int o = 2132082743;
        public static int p = 2132082744;
        public static int q = 2132082745;
        public static int r = 2132082746;
        public static int s = 2132082747;
        public static int t = 2132082748;
        public static int u = 2132082771;
        public static int v = 2132082870;
        public static int w = 2132082871;
        public static int x = 2132082877;
        public static int y = 2132082878;
        public static int z = 2132082914;
    }

    public au(CharSequence charSequence, int i, int i2) {
        this.a = charSequence;
        this.c = i;
        this.b = i2;
        byte[] bArr = new byte[i * i2];
        this.d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public boolean a(int i, int i2) {
        return this.d[(i2 * this.c) + i] == 1;
    }

    private void a(int i, int i2, boolean z) {
        this.d[(i2 * this.c) + i] = z ? (byte) 1 : (byte) 0;
    }

    private boolean b(int i, int i2) {
        return this.d[(i2 * this.c) + i] < 0;
    }

    public void a() {
        int i;
        int i2;
        int i3 = 4;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.b;
            if (i3 == i6 && i4 == 0) {
                a(i6 - 1, 0, i5, 1);
                a(this.b - 1, 1, i5, 2);
                a(this.b - 1, 2, i5, 3);
                a(0, this.c - 2, i5, 4);
                a(0, this.c - 1, i5, 5);
                a(1, this.c - 1, i5, 6);
                a(2, this.c - 1, i5, 7);
                a(3, this.c - 1, i5, 8);
                i5++;
            }
            int i7 = this.b;
            if (i3 == i7 - 2 && i4 == 0 && this.c % 4 != 0) {
                a(i7 - 3, 0, i5, 1);
                a(this.b - 2, 0, i5, 2);
                a(this.b - 1, 0, i5, 3);
                a(0, this.c - 4, i5, 4);
                a(0, this.c - 3, i5, 5);
                a(0, this.c - 2, i5, 6);
                a(0, this.c - 1, i5, 7);
                a(1, this.c - 1, i5, 8);
                i5++;
            }
            int i8 = this.b;
            if (i3 == i8 - 2 && i4 == 0 && this.c % 8 == 4) {
                a(i8 - 3, 0, i5, 1);
                a(this.b - 2, 0, i5, 2);
                a(this.b - 1, 0, i5, 3);
                a(0, this.c - 2, i5, 4);
                a(0, this.c - 1, i5, 5);
                a(1, this.c - 1, i5, 6);
                a(2, this.c - 1, i5, 7);
                a(3, this.c - 1, i5, 8);
                i5++;
            }
            int i9 = this.b;
            if (i3 == i9 + 4 && i4 == 2 && this.c % 8 == 0) {
                a(i9 - 1, 0, i5, 1);
                a(this.b - 1, this.c - 1, i5, 2);
                a(0, this.c - 3, i5, 3);
                a(0, this.c - 2, i5, 4);
                a(0, this.c - 1, i5, 5);
                a(1, this.c - 3, i5, 6);
                a(1, this.c - 2, i5, 7);
                a(1, this.c - 1, i5, 8);
                i5++;
            }
            while (true) {
                if (i3 < this.b && i4 >= 0 && b(i4, i3)) {
                    a(i3, i4, i5);
                    i5++;
                }
                int i10 = i3 - 2;
                int i11 = i4 + 2;
                if (i10 < 0 || i11 >= this.c) {
                    break;
                }
                i3 = i10;
                i4 = i11;
            }
            int i12 = i3 - 1;
            int i13 = i4 + 5;
            while (true) {
                if (i12 >= 0 && i13 < this.c && b(i13, i12)) {
                    a(i12, i13, i5);
                    i5++;
                }
                int i14 = i12 + 2;
                int i15 = i13 - 2;
                i = this.b;
                if (i14 >= i || i15 < 0) {
                    break;
                }
                i12 = i14;
                i13 = i15;
            }
            i3 = i12 + 5;
            i4 = i13 - 1;
            if (i3 >= i && i4 >= (i2 = this.c)) {
                break;
            }
        }
        if (b(i2 - 1, i - 1)) {
            a(this.c - 1, this.b - 1, true);
            a(this.c - 2, this.b - 2, true);
        }
    }

    private void a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.b;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.c;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        a(i2, i, (this.a.charAt(i3) & (1 << (8 - i4))) != 0);
    }

    private void a(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        a(i4, i5, i3, 1);
        int i6 = i2 - 1;
        a(i4, i6, i3, 2);
        int i7 = i - 1;
        a(i7, i5, i3, 3);
        a(i7, i6, i3, 4);
        a(i7, i2, i3, 5);
        a(i, i5, i3, 6);
        a(i, i6, i3, 7);
        a(i, i2, i3, 8);
    }
}
