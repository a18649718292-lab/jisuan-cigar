package com.huawei.hms.scankit.p;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class e4 extends q3 {
    private static int f = 3;
    private static int g = 8;
    private static int h = 7;
    private static int i = 40;
    private static int j = 24;
    private s e;

    private static int a(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public e4(p4 p4Var) {
        super(p4Var);
        a(r3.o);
    }

    private static int[] a(int i2, int i3, int i4, byte[] bArr) {
        int i5 = (i3 * i4) + i2;
        int i6 = 0;
        int i7 = 0;
        int i8 = 255;
        int i9 = 0;
        while (i6 < g) {
            for (int i10 = 0; i10 < g; i10++) {
                int i11 = bArr[i5 + i10] & 255;
                i7 += i11;
                if (i11 < i8) {
                    i8 = i11;
                }
                if (i11 > i9) {
                    i9 = i11;
                }
            }
            if (i9 - i8 > j) {
                while (true) {
                    i6++;
                    i5 += i4;
                    if (i6 < g) {
                        for (int i12 = 0; i12 < g; i12++) {
                            i7 += bArr[i5 + i12] & 255;
                        }
                    }
                }
            }
            i6++;
            i5 += i4;
        }
        return new int[]{i7, i8, i9};
    }

    private static int[][] a(byte[] bArr, int i2, int i3, int i4, int i5) {
        int i6 = g;
        int i7 = i5 - i6;
        int i8 = i4 - i6;
        char c = 1;
        char c2 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i3, i2);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i3, i2);
        int i9 = 0;
        while (i9 < i3) {
            int i10 = i9 << f;
            if (i10 > i7) {
                i10 = i7;
            }
            int i11 = 0;
            int i12 = 0;
            while (i11 < i2) {
                int i13 = i11 << f;
                if (i13 > i8) {
                    i13 = i8;
                }
                int[] iArrA = a(i13, i10, i4, bArr);
                int i14 = iArrA[c2];
                int i15 = iArrA[c];
                int i16 = iArrA[2];
                int i17 = i14 >> (f * 2);
                if (i16 - i15 <= j) {
                    i17 = i15 / 2;
                    if (i9 > 0 && i11 > 0) {
                        int[] iArr3 = iArr2[i9 - 1];
                        int i18 = i11 - 1;
                        int i19 = ((iArr3[i11] + (iArr2[i9][i18] * 2)) + iArr3[i18]) / 4;
                        if (i15 < i19) {
                            i17 = i19;
                        }
                    }
                }
                i12 += i17;
                iArr2[i9][i11] = i17;
                if (i9 == 0 && i11 == 0) {
                    iArr[i9][i11] = i17;
                } else if (i9 == 0) {
                    iArr[i9][i11] = i12;
                } else {
                    iArr[i9][i11] = iArr[i9 - 1][i11] + i12;
                }
                i11++;
                c = 1;
                c2 = 0;
            }
            i9++;
            c = 1;
            c2 = 0;
        }
        return iArr;
    }

    private static s a(byte[] bArr, int i2, int i3, int i4, int i5, int[][] iArr) {
        int i6;
        int i7;
        int i8;
        int[] iArr2 = new int[i2 * i3];
        for (int i9 = 0; i9 < i3; i9++) {
            int iA = a(i9, 2, i3 - 3);
            for (int i10 = 0; i10 < i2; i10++) {
                int iA2 = a(i10, 2, i2 - 3);
                int[] iArr3 = iArr[iA + 2];
                int i11 = iA2 + 2;
                int i12 = iArr3[i11];
                if (iA == 2 && iA2 == 2) {
                    i8 = 0;
                } else {
                    if (iA == 2) {
                        i7 = iArr3[iA2 - 3];
                        i8 = 0;
                        i6 = 0;
                    } else if (iA2 == 2) {
                        i8 = iArr[iA - 3][i11];
                    } else {
                        int[] iArr4 = iArr[iA - 3];
                        int i13 = iA2 - 3;
                        i6 = iArr4[i13];
                        int i14 = iArr4[i11];
                        i7 = iArr3[i13];
                        i8 = i14;
                    }
                    iArr2[(i9 * i2) + i10] = (((i12 + i6) - i8) - i7) / 25;
                }
                i7 = 0;
                i6 = 0;
                iArr2[(i9 * i2) + i10] = (((i12 + i6) - i8) - i7) / 25;
            }
        }
        return new s(i4, i5, (i4 + 31) / 32, a(bArr, iArr2, i2, i3, i4, i5));
    }

    private void a(boolean z) {
        if (z) {
            f = 2;
            g = 4;
            h = 3;
            i = 20;
            return;
        }
        f = 3;
        g = 8;
        h = 7;
        i = 40;
    }

    @Override // com.huawei.hms.scankit.p.q3, com.huawei.hms.scankit.p.o
    public s a() {
        s sVar = this.e;
        if (sVar != null) {
            return sVar;
        }
        p4 p4VarC = c();
        int iC = p4VarC.c();
        int iA = p4VarC.a();
        int i2 = i;
        if (iC >= i2 && iA >= i2) {
            byte[] bArrB = p4VarC.b();
            int i3 = f;
            int i4 = iC >> i3;
            int i5 = h;
            if ((iC & i5) != 0) {
                i4++;
            }
            int i6 = iA >> i3;
            if ((i5 & iA) != 0) {
                i6++;
            }
            int i7 = i6;
            this.e = a(bArrB, i4, i7, iC, iA, a(bArrB, i4, i7, iC, iA));
        } else {
            this.e = super.a();
        }
        return this.e;
    }

    private static int[] a(byte[] bArr, int[] iArr, int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = (i4 + 31) / 32;
        int i8 = i7 * i5;
        int[] iArr2 = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr2[i9] = 0;
        }
        int i10 = g;
        for (int i11 = 0; i11 < i5; i11++) {
            int i12 = i11 / i10;
            for (int i13 = 0; i13 < i4; i13++) {
                if ((bArr[(i11 * i4) + i13] & 255) <= iArr[(i12 * i2) + (i13 / i10)] && (i6 = (i11 * i7) + (i13 / 32)) < i8) {
                    iArr2[i6] = iArr2[i6] | (1 << (i13 & 31));
                }
            }
        }
        return iArr2;
    }

    @Override // com.huawei.hms.scankit.p.q3, com.huawei.hms.scankit.p.o
    public o a(p4 p4Var) {
        return new e4(p4Var);
    }
}
