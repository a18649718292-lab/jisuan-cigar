package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
abstract class i7 {
    static final i7 b = new a7(null, 0, 0);
    private final i7 a;

    abstract void a(r rVar, byte[] bArr);

    final i7 b(int i, int i2) {
        return new q(this, i, i2);
    }

    i7(i7 i7Var) {
        this.a = i7Var;
    }

    final i7 a() {
        return this.a;
    }

    final i7 a(int i, int i2) {
        return new a7(this, i, i2);
    }
}
