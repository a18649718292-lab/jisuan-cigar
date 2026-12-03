package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
final class p7 {
    private static final int[] c = {1, 1, 2};
    private final n7 a = new n7();
    private final o7 b = new o7();

    p7() {
    }

    s6 a(int i, r rVar, int i2) {
        int[] iArrA = q7.a(rVar, i2, false, c);
        try {
            return this.b.a(i, rVar, iArrA);
        } catch (a unused) {
            return this.a.a(i, rVar, iArrA);
        }
    }
}
