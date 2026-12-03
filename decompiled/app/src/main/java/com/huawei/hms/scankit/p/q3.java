package com.huawei.hms.scankit.p;

import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public class q3 extends o {
    private static final byte[] d = new byte[0];
    private byte[] b;
    private final int[] c;

    public q3(p4 p4Var) {
        super(p4Var);
        this.b = d;
        this.c = new int[32];
    }

    private static int a(int[] iArr, boolean z) throws a {
        int length = iArr.length;
        boolean z2 = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 > i) {
                i3 = i4;
                i = i5;
            }
            if (i5 > i2) {
                i2 = i5;
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 - i3;
            int i10 = iArr[i8] * i9 * i9;
            if (i10 > i7) {
                i6 = i8;
                i7 = i10;
            }
        }
        if (i3 <= i6) {
            int i11 = i3;
            i3 = i6;
            i6 = i11;
        }
        int i12 = i3 - i6;
        if (i12 <= length / 16) {
            throw a.a();
        }
        int i13 = i3 - 1;
        int i14 = i13;
        int i15 = -1;
        while (i13 > i6) {
            int i16 = i13 - i6;
            int i17 = i16 * i16 * (i3 - i13) * (i2 - iArr[i13]);
            if (i17 > i15) {
                i14 = i13;
                i15 = i17;
            }
            i13--;
        }
        if (z) {
            if (i14 < 10 && i15 < 100000 && i12 < 10) {
                z2 = true;
            }
            r3.u = z2;
        }
        return i14 << 3;
    }

    @Override // com.huawei.hms.scankit.p.o
    public s a() throws a {
        p4 p4VarC = c();
        int iC = p4VarC.c();
        int iA = p4VarC.a();
        a(iC);
        int[] iArr = this.c;
        for (int i = 1; i < 5; i++) {
            byte[] bArrA = p4VarC.a((iA * i) / 5, this.b);
            int i2 = (iC * 4) / 5;
            for (int i3 = iC / 5; i3 < i2; i3++) {
                int i4 = (bArrA[i3] & UByte.MAX_VALUE) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int iA2 = a(iArr, true);
        byte[] bArrB = p4VarC.b();
        int i5 = (iC + 31) / 32;
        int[] iArr2 = new int[i5 * iA];
        for (int i6 = 0; i6 < iA; i6++) {
            int i7 = i6 * iC;
            for (int i8 = 0; i8 < iC; i8++) {
                if ((bArrB[i7 + i8] & UByte.MAX_VALUE) < iA2) {
                    int i9 = (i6 * i5) + (i8 >> 5);
                    iArr2[i9] = iArr2[i9] | (1 << (i8 & 31));
                }
            }
        }
        return new s(iC, iA, i5, iArr2);
    }

    @Override // com.huawei.hms.scankit.p.o
    public r a(int i, r rVar) throws a {
        p4 p4VarC = c();
        int iC = p4VarC.c();
        if (rVar != null && rVar.d() >= iC) {
            rVar.a();
        } else {
            rVar = new r(iC);
        }
        a(iC);
        byte[] bArrA = p4VarC.a(i, this.b);
        int[] iArr = this.c;
        for (int i2 = 0; i2 < iC; i2++) {
            int i3 = (bArrA[i2] & UByte.MAX_VALUE) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int iA = a(iArr, false);
        if (iC < 3) {
            for (int i4 = 0; i4 < iC; i4++) {
                if ((bArrA[i4] & UByte.MAX_VALUE) < iA) {
                    rVar.g(i4);
                }
            }
        } else {
            int i5 = 1;
            int i6 = bArrA[0] & UByte.MAX_VALUE;
            int i7 = bArrA[1] & UByte.MAX_VALUE;
            while (i5 < iC - 1) {
                int i8 = i5 + 1;
                int i9 = bArrA[i8] & UByte.MAX_VALUE;
                if ((((i7 * 4) - i6) - i9) / 2 < iA) {
                    rVar.g(i5);
                }
                i6 = i7;
                i5 = i8;
                i7 = i9;
            }
        }
        return rVar;
    }

    private void a(int i) {
        if (this.b.length < i) {
            this.b = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.c[i2] = 0;
        }
    }

    @Override // com.huawei.hms.scankit.p.o
    public o a(p4 p4Var) {
        return new q3(p4Var);
    }
}
