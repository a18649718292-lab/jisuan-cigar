package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
final class c2 extends b2 {
    private final boolean c;

    @Override // com.huawei.hms.scankit.p.b2
    public String toString() {
        return "IsLeft: " + this.c + '\n' + super.toString();
    }

    c2(a0 a0Var, boolean z) {
        super(a0Var);
        this.c = z;
    }

    private void f() {
        for (x0 x0Var : b()) {
            if (x0Var != null) {
                x0Var.h();
            }
        }
    }

    void a(k kVar) throws a {
        x0[] x0VarArrB = b();
        f();
        a(x0VarArrB, kVar);
        a0 a0VarA = a();
        u6 u6VarG = this.c ? a0VarA.g() : a0VarA.h();
        u6 u6VarA = this.c ? a0VarA.a() : a0VarA.b();
        int iC = c((int) u6VarG.c());
        int iC2 = c((int) u6VarA.c());
        int iC3 = -1;
        int i = 0;
        int iMax = 1;
        while (iC < iC2) {
            x0 x0Var = x0VarArrB[iC];
            if (x0Var != null) {
                int iC4 = x0Var.c() - iC3;
                if (iC4 == 0) {
                    i++;
                } else {
                    if (iC4 == 1) {
                        iMax = Math.max(iMax, i);
                        iC3 = x0Var.c();
                    } else if (iC4 < 0 || x0Var.c() >= kVar.c() || iC4 > iC) {
                        x0VarArrB[iC] = null;
                    } else {
                        if (iMax > 2) {
                            iC4 *= iMax - 2;
                        }
                        boolean z = iC4 >= iC;
                        for (int i2 = 1; i2 <= iC4 && !z; i2++) {
                            z = x0VarArrB[iC - i2] != null;
                        }
                        if (z) {
                            x0VarArrB[iC] = null;
                        } else {
                            iC3 = x0Var.c();
                        }
                    }
                    i = 1;
                }
            }
            iC++;
        }
    }

    int[] d() throws a {
        int iC;
        k kVarC = c();
        if (kVarC == null) {
            return null;
        }
        b(kVarC);
        int iC2 = kVarC.c();
        int[] iArr = new int[iC2];
        for (x0 x0Var : b()) {
            if (x0Var != null && (iC = x0Var.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    private void b(k kVar) {
        a0 a0VarA = a();
        u6 u6VarG = this.c ? a0VarA.g() : a0VarA.h();
        u6 u6VarA = this.c ? a0VarA.a() : a0VarA.b();
        int iC = c((int) u6VarA.c());
        x0[] x0VarArrB = b();
        int iC2 = -1;
        int i = 0;
        int iMax = 1;
        for (int iC3 = c((int) u6VarG.c()); iC3 < iC; iC3++) {
            x0 x0Var = x0VarArrB[iC3];
            if (x0Var != null) {
                x0Var.h();
                int iC4 = x0Var.c() - iC2;
                if (iC4 == 0) {
                    i++;
                } else {
                    if (iC4 == 1) {
                        iMax = Math.max(iMax, i);
                        iC2 = x0Var.c();
                    } else if (x0Var.c() >= kVar.c()) {
                        x0VarArrB[iC3] = null;
                    } else {
                        iC2 = x0Var.c();
                    }
                    i = 1;
                }
            }
        }
    }

    k c() throws a {
        x0[] x0VarArrB = b();
        m mVar = new m();
        m mVar2 = new m();
        m mVar3 = new m();
        m mVar4 = new m();
        for (x0 x0Var : x0VarArrB) {
            if (x0Var != null) {
                x0Var.h();
                int iE = x0Var.e() % 30;
                int iC = x0Var.c();
                if (!this.c) {
                    iC += 2;
                }
                int i = iC % 3;
                if (i == 0) {
                    mVar2.a((iE * 3) + 1);
                } else if (i == 1) {
                    mVar4.a(iE / 3);
                    mVar3.a(iE % 3);
                } else if (i == 2) {
                    mVar.a(iE + 1);
                } else {
                    throw a.a();
                }
            }
        }
        if (mVar.a().length == 0 || mVar2.a().length == 0 || mVar3.a().length == 0 || mVar4.a().length == 0 || mVar.a()[0] < 1 || mVar2.a()[0] + mVar3.a()[0] < 3 || mVar2.a()[0] + mVar3.a()[0] > 90) {
            return null;
        }
        k kVar = new k(mVar.a()[0], mVar2.a()[0], mVar3.a()[0], mVar4.a()[0]);
        a(x0VarArrB, kVar);
        return kVar;
    }

    boolean e() {
        return this.c;
    }

    private void a(x0[] x0VarArr, k kVar) throws a {
        for (int i = 0; i < x0VarArr.length; i++) {
            x0 x0Var = x0VarArr[i];
            if (x0Var != null) {
                int iE = x0Var.e() % 30;
                int iC = x0Var.c();
                if (iC > kVar.c()) {
                    x0VarArr[i] = null;
                } else {
                    if (!this.c) {
                        iC += 2;
                    }
                    int i2 = iC % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                if (iE + 1 != kVar.a()) {
                                    x0VarArr[i] = null;
                                }
                            } else {
                                throw a.a();
                            }
                        } else if (iE / 3 != kVar.b() || iE % 3 != kVar.d()) {
                            x0VarArr[i] = null;
                        }
                    } else if ((iE * 3) + 1 != kVar.e()) {
                        x0VarArr[i] = null;
                    }
                }
            }
        }
    }
}
