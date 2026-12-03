package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
public final class y1 extends s3 {
    @Override // com.huawei.hms.scankit.p.s3
    public s a(s sVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return a(sVar, i, i2, d6.a(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16), false);
    }

    public s a(s sVar, int i, int i2, d6 d6Var) throws a {
        if (i > 0 && i2 > 0) {
            s sVar2 = new s(i, i2);
            char c = 0;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = 0;
                while (i4 < i) {
                    float f = i4;
                    float f2 = (f - 0.2f) + 0.5f;
                    float f3 = i3;
                    float f4 = f3 + 0.5f;
                    float f5 = f + 0.2f + 0.5f;
                    float f6 = f + 0.5f;
                    float[] fArr = new float[10];
                    fArr[c] = f2;
                    fArr[1] = f4;
                    fArr[2] = f5;
                    fArr[3] = f4;
                    fArr[4] = f6;
                    fArr[5] = (f3 - 0.2f) + 0.5f;
                    fArr[6] = f6;
                    fArr[7] = f3 + 0.2f + 0.5f;
                    fArr[8] = f6;
                    fArr[9] = f4;
                    if (r3.q && r3.n) {
                        d6Var.b(fArr);
                    } else {
                        d6Var.a(fArr);
                    }
                    int iD = sVar.d();
                    int iB = sVar.b();
                    int i5 = 0;
                    for (int i6 = 0; i6 < 5; i6++) {
                        int i7 = i6 * 2;
                        try {
                            int i8 = (int) fArr[i7];
                            int i9 = (int) fArr[i7 + 1];
                            if (i8 >= -1 && i8 <= iD && i9 >= -1 && i9 <= iB) {
                                if (sVar.b(i8, i9)) {
                                    i5++;
                                }
                            }
                        } catch (ArrayIndexOutOfBoundsException unused) {
                            throw a.a();
                        }
                    }
                    if (i5 >= 3) {
                        sVar2.c(i4, i3);
                    }
                    i4++;
                    c = 0;
                }
                i3++;
                c = 0;
            }
            return sVar2;
        }
        throw a.a();
    }

    public s b(s sVar, int i, int i2, d6 d6Var) throws a {
        if (i > 0 && i2 > 0) {
            s sVar2 = new s(i, i2);
            int i3 = i * 2;
            float[] fArr = new float[i3];
            for (int i4 = 0; i4 < i2; i4++) {
                float f = i4 + 0.5f;
                for (int i5 = 0; i5 < i3; i5 += 2) {
                    fArr[i5] = (i5 / 2) + 0.5f;
                    fArr[i5 + 1] = f;
                }
                if (r3.q && r3.n) {
                    d6Var.b(fArr);
                } else {
                    d6Var.a(fArr);
                }
                int iD = sVar.d();
                int iB = sVar.b();
                for (int i6 = 0; i6 < i3; i6 += 2) {
                    try {
                        int i7 = (int) fArr[i6];
                        int i8 = (int) fArr[i6 + 1];
                        if (i7 >= -1 && i7 <= iD && i8 >= -1 && i8 <= iB) {
                            if (sVar.b(i7, i8)) {
                                sVar2.c(i6 / 2, i4);
                            }
                        } else {
                            sVar2.c(i6 / 2, i4);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw a.a();
                    }
                }
            }
            return sVar2;
        }
        throw a.a();
    }

    @Override // com.huawei.hms.scankit.p.s3
    public s a(s sVar, int i, int i2, d6 d6Var, boolean z) {
        boolean z2 = r3.o;
        if ((z2 && z) || ((!z2 && !z) || r3.v)) {
            return b(sVar, i, i2, d6Var);
        }
        return a(sVar, i, i2, d6Var);
    }
}
