package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
final class a0 {
    private final s a;
    private final u6 b;
    private final u6 c;
    private final u6 d;
    private final u6 e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    a0(s sVar, u6 u6Var, u6 u6Var2, u6 u6Var3, u6 u6Var4) throws a {
        boolean z = u6Var == null || u6Var2 == null;
        boolean z2 = u6Var3 == null || u6Var4 == null;
        if (z && z2) {
            throw a.a();
        }
        if (z) {
            u6Var = new u6(0.0f, u6Var3.c());
            u6Var2 = new u6(0.0f, u6Var4.c());
        } else if (z2) {
            u6Var3 = new u6(sVar.d() - 1, u6Var.c());
            u6Var4 = new u6(sVar.d() - 1, u6Var2.c());
        }
        this.a = sVar;
        this.b = u6Var;
        this.c = u6Var2;
        this.d = u6Var3;
        this.e = u6Var4;
        this.f = (int) Math.min(u6Var.b(), u6Var2.b());
        this.g = (int) Math.max(u6Var3.b(), u6Var4.b());
        this.h = (int) Math.min(u6Var.c(), u6Var3.c());
        this.i = (int) Math.max(u6Var2.c(), u6Var4.c());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    a0 a(int i, int i2, boolean z) {
        u6 u6Var;
        u6 u6Var2;
        u6 u6Var3;
        u6 u6Var4;
        u6 u6Var5;
        int iC;
        u6 u6Var6;
        u6 u6Var7 = this.b;
        u6 u6Var8 = this.c;
        u6 u6Var9 = this.d;
        u6 u6Var10 = this.e;
        if (i > 0) {
            u6 u6Var11 = z ? u6Var7 : u6Var9;
            int iC2 = ((int) u6Var11.c()) - i;
            if (iC2 < 0) {
                iC2 = 0;
            }
            u6 u6Var12 = new u6(u6Var11.b(), iC2);
            if (z) {
                u6Var = u6Var12;
            } else {
                u6Var2 = u6Var12;
                u6Var = u6Var7;
            }
            if (i2 > 0) {
                if (z) {
                    u6Var5 = this.c;
                } else {
                    u6Var5 = this.e;
                }
                iC = ((int) u6Var5.c()) + i2;
                if (iC >= this.a.b()) {
                    iC = this.a.b() - 1;
                }
                u6Var6 = new u6(u6Var5.b(), iC);
                if (z) {
                    u6Var3 = u6Var6;
                } else {
                    u6Var4 = u6Var6;
                    u6Var3 = u6Var8;
                }
                return new a0(this.a, u6Var, u6Var3, u6Var2, u6Var4);
            }
            u6Var3 = u6Var8;
            u6Var4 = u6Var10;
            return new a0(this.a, u6Var, u6Var3, u6Var2, u6Var4);
        }
        u6Var = u6Var7;
        u6Var2 = u6Var9;
        if (i2 > 0) {
            if (z) {
                u6Var5 = this.c;
            } else {
                u6Var5 = this.e;
            }
            iC = ((int) u6Var5.c()) + i2;
            if (iC >= this.a.b()) {
                iC = this.a.b() - 1;
            }
            u6Var6 = new u6(u6Var5.b(), iC);
            if (z) {
                u6Var3 = u6Var6;
            } else {
                u6Var4 = u6Var6;
                u6Var3 = u6Var8;
            }
            return new a0(this.a, u6Var, u6Var3, u6Var2, u6Var4);
        }
        u6Var3 = u6Var8;
        u6Var4 = u6Var10;
        return new a0(this.a, u6Var, u6Var3, u6Var2, u6Var4);
    }

    int e() {
        return this.f;
    }

    int c() {
        return this.g;
    }

    int f() {
        return this.h;
    }

    a0(a0 a0Var) {
        this.a = a0Var.a;
        this.b = a0Var.g();
        this.c = a0Var.a();
        this.d = a0Var.h();
        this.e = a0Var.b();
        this.f = a0Var.e();
        this.g = a0Var.c();
        this.h = a0Var.f();
        this.i = a0Var.d();
    }

    int d() {
        return this.i;
    }

    u6 g() {
        return this.b;
    }

    u6 h() {
        return this.d;
    }

    u6 b() {
        return this.e;
    }

    u6 a() {
        return this.c;
    }

    static a0 a(a0 a0Var, a0 a0Var2) {
        if (a0Var == null) {
            return a0Var2;
        }
        return a0Var2 == null ? a0Var : new a0(a0Var.a, a0Var.b, a0Var.c, a0Var2.d, a0Var2.e);
    }
}
