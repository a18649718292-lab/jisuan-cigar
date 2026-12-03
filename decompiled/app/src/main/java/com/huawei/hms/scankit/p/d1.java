package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
final class d1 {
    private final int a;
    private final byte[] b;

    private d1(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    private static d1[] a(d1[] d1VarArr, byte[] bArr, int i, b8.b bVar, int i2, int i3) {
        int iB = i - bVar.b();
        int i4 = 0;
        for (int i5 = 0; i5 < iB; i5++) {
            int i6 = 0;
            while (i6 < i2) {
                d1VarArr[i6].b[i5] = bArr[i4];
                i6++;
                i4++;
            }
        }
        int i7 = i3;
        while (i7 < i2) {
            d1VarArr[i7].b[iB] = bArr[i4];
            i7++;
            i4++;
        }
        int length = d1VarArr[0].b.length;
        while (iB < length) {
            int i8 = 0;
            while (i8 < i2) {
                int i9 = i8 < i3 ? iB : iB + 1;
                if (i8 >= 0 && i8 < d1VarArr.length && w7.a(d1VarArr[i8].b, i9) && w7.a(bArr, i4)) {
                    d1VarArr[i8].b[i9] = bArr[i4];
                    i8++;
                    i4++;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            iB++;
        }
        return d1VarArr;
    }

    int b() {
        return this.a;
    }

    byte[] a() {
        return this.b;
    }

    static d1[] a(byte[] bArr, b8 b8Var, b3 b3Var) {
        if (bArr.length == b8Var.e()) {
            b8.b bVarA = b8Var.a(b3Var);
            b8.a[] aVarArrA = bVarA.a();
            int iA = 0;
            for (b8.a aVar : aVarArrA) {
                iA += aVar.a();
            }
            d1[] d1VarArr = new d1[iA];
            int i = 0;
            for (b8.a aVar2 : aVarArrA) {
                int i2 = 0;
                while (i2 < aVar2.a()) {
                    int iB = aVar2.b();
                    d1VarArr[i] = new d1(iB, new byte[bVarA.b() + iB]);
                    i2++;
                    i++;
                }
            }
            int length = d1VarArr[0].b.length;
            int i3 = iA - 1;
            while (i3 >= 0 && d1VarArr[i3].b.length != length) {
                i3--;
            }
            return a(d1VarArr, bArr, length, bVarA, i, i3 + 1);
        }
        throw new IllegalArgumentException();
    }
}
