package com.dothantech.h.a.a;

import com.huawei.hms.network.ai.a0;

/* JADX INFO: compiled from: GenericGFPoly.java */
/* JADX INFO: loaded from: classes.dex */
final class b {
    private final a a;
    private final int[] b;

    b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.a = aVar;
        int length = iArr.length;
        int i = 1;
        if (length > 1 && iArr[0] == 0) {
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        this.b = iArr;
    }

    final int[] a() {
        return this.b;
    }

    private boolean b() {
        return this.b[0] == 0;
    }

    private int a(int i) {
        int[] iArr = this.b;
        return iArr[(iArr.length - 1) - i];
    }

    private b c(b bVar) {
        if (!this.a.equals(bVar.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (b()) {
            return bVar;
        }
        if (bVar.b()) {
            return this;
        }
        int[] iArr = this.b;
        int[] iArr2 = bVar.b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = a.b(iArr2[i - length], iArr[i]);
        }
        return new b(this.a, iArr3);
    }

    final b a(b bVar) {
        if (!this.a.equals(bVar.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (b() || bVar.b()) {
            return this.a.a();
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = bVar.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = a.b(iArr3[i4], this.a.c(i2, iArr2[i3]));
            }
        }
        return new b(this.a, iArr3);
    }

    final b a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.a.a();
        }
        int length = this.b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.a.c(this.b[i3], i2);
        }
        return new b(this.a, iArr);
    }

    final b[] b(b bVar) {
        if (!this.a.equals(bVar.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (bVar.b()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        b bVarA = this.a.a();
        int iC = this.a.c(bVar.a(bVar.b.length - 1));
        b bVarC = this;
        while (bVarC.b.length - 1 >= bVar.b.length - 1 && !bVarC.b()) {
            int[] iArr = bVarC.b;
            int length = (iArr.length - 1) - (bVar.b.length - 1);
            int iC2 = this.a.c(bVarC.a(iArr.length - 1), iC);
            b bVarA2 = bVar.a(length, iC2);
            bVarA = bVarA.c(this.a.a(length, iC2));
            bVarC = bVarC.c(bVarA2);
        }
        return new b[]{bVarA, bVarC};
    }

    public final String toString() {
        if (b()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder((this.b.length - 1) * 8);
        for (int length = this.b.length - 1; length >= 0; length--) {
            int iA = a(length);
            if (iA != 0) {
                if (iA >= 0) {
                    if (sb.length() > 0) {
                        sb.append(" + ");
                    }
                } else {
                    if (length == this.b.length - 1) {
                        sb.append(a0.n);
                    } else {
                        sb.append(" - ");
                    }
                    iA = -iA;
                }
                if (length == 0 || iA != 1) {
                    int iB = this.a.b(iA);
                    if (iB == 0) {
                        sb.append('1');
                    } else if (iB == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iB);
                    }
                }
                if (length != 0) {
                    if (length == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(length);
                    }
                }
            }
        }
        return sb.toString();
    }
}
