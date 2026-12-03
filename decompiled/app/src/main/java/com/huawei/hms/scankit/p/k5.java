package com.huawei.hms.scankit.p;

import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public final class k5 extends q3 {
    private s e;
    private p4 f;

    public k5(p4 p4Var) {
        super(p4Var);
        this.f = p4Var;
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
        byte[] bArrB = p4VarC.b();
        s sVar2 = new s(iC, iA);
        byte[] bArrB2 = this.f.b();
        int iC2 = this.f.c();
        int iA2 = this.f.a();
        int[] iArr = new int[256];
        for (int i = 0; i < iA2; i++) {
            int i2 = i * iC2;
            for (int i3 = 0; i3 < iC2; i3++) {
                int i4 = bArrB2[i2 + i3] & UByte.MAX_VALUE;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int i5 = 0;
        int i6 = 0;
        double d = 0.0d;
        for (int i7 = 256; i5 < i7; i7 = 256) {
            int i8 = 0;
            int i9 = 0;
            double d2 = 0.0d;
            while (i8 < i5) {
                int i10 = iArr[i8];
                i9 += i10;
                d2 += (double) (i10 * i8);
                i8++;
                iArr = iArr;
            }
            int[] iArr2 = iArr;
            int i11 = i5;
            int i12 = 0;
            double d3 = 0.0d;
            for (int i13 = 256; i11 < i13; i13 = 256) {
                int i14 = iArr2[i11];
                i12 += i14;
                d3 += (double) (i14 * i11);
                i11++;
                i9 = i9;
            }
            int i15 = i9;
            double d4 = i15;
            int i16 = iC2;
            int i17 = iA2;
            double d5 = iC2 * iA2;
            double d6 = d4 / d5;
            byte[] bArr = bArrB;
            double d7 = i12;
            double d8 = d7 / d5;
            double d9 = i15 > 0 ? d2 / d4 : 0.0d;
            double d10 = i12 > 0 ? d3 / d7 : 0.0d;
            double d11 = (d6 * d9) + (d8 * d10);
            double d12 = d9 - d11;
            double d13 = d10 - d11;
            double d14 = (d6 * d12 * d12) + (d8 * d13 * d13);
            if (d14 > d) {
                i6 = i5;
                d = d14;
            }
            i5++;
            bArrB = bArr;
            iC2 = i16;
            iArr = iArr2;
            iA2 = i17;
        }
        byte[] bArr2 = bArrB;
        for (int i18 = 0; i18 < iA; i18++) {
            int i19 = i18 * iC;
            for (int i20 = 0; i20 < iC; i20++) {
                if ((bArr2[i19 + i20] & UByte.MAX_VALUE) <= i6) {
                    sVar2.c(i20, i18);
                }
            }
        }
        this.e = sVar2;
        return sVar2;
    }
}
