package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
final class c1 {
    private final int a;
    private final byte[] b;

    private c1(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    byte[] a() {
        return this.b;
    }

    int b() {
        return this.a;
    }

    static c1[] a(byte[] bArr, a8 a8Var, c3 c3Var) {
        if (bArr.length == a8Var.l()) {
            a8.b bVarA = a8Var.a(c3Var);
            a8.a[] aVarArrA = bVarA.a();
            int iA = 0;
            for (a8.a aVar : aVarArrA) {
                iA += aVar.a();
            }
            c1[] c1VarArr = new c1[iA];
            int i = 0;
            for (a8.a aVar2 : aVarArrA) {
                int i2 = 0;
                while (i2 < aVar2.a()) {
                    int iB = aVar2.b();
                    c1VarArr[i] = new c1(iB, new byte[bVarA.b() + iB]);
                    i2++;
                    i++;
                }
            }
            int length = c1VarArr[0].b.length;
            int i3 = iA - 1;
            while (i3 >= 0 && c1VarArr[i3].b.length != length) {
                i3--;
            }
            int i4 = i3 + 1;
            int iB2 = length - bVarA.b();
            int i5 = 0;
            for (int i6 = 0; i6 < iB2; i6++) {
                int i7 = 0;
                while (i7 < i) {
                    c1VarArr[i7].b[i6] = bArr[i5];
                    i7++;
                    i5++;
                }
            }
            int i8 = i4;
            while (i8 < i) {
                c1VarArr[i8].b[iB2] = bArr[i5];
                i8++;
                i5++;
            }
            int length2 = c1VarArr[0].b.length;
            while (iB2 < length2) {
                int i9 = 0;
                while (i9 < i) {
                    c1VarArr[i9].b[i9 < i4 ? iB2 : iB2 + 1] = bArr[i5];
                    i9++;
                    i5++;
                }
                iB2++;
            }
            return c1VarArr;
        }
        throw new IllegalArgumentException();
    }
}
