package com.dothantech.h.d.b;

import com.dothantech.h.g;
import com.dothantech.printer.ab;
import com.huawei.hms.network.ai.z;
import com.huawei.hms.network.embedded.g4;

/* JADX INFO: compiled from: MatrixUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class d {
    private static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    private static final int[][] c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, z.t}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    private static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    private static boolean a(int i) {
        return i == -1;
    }

    private static void a(com.dothantech.h.d.a.c cVar, com.dothantech.c.a aVar) throws g {
        if (cVar.a() < 7) {
            return;
        }
        com.dothantech.h.a.a aVar2 = new com.dothantech.h.a.a();
        aVar2.a(cVar.a(), 6);
        aVar2.a(a(cVar.a(), 7973), 12);
        if (aVar2.a() != 18) {
            throw new g("should not happen but we got: " + aVar2.a());
        }
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean zA = aVar2.a(i);
                i--;
                aVar.a(i2, (aVar.d() - 11) + i3, zA);
                aVar.a((aVar.d() - 11) + i3, i2, zA);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    private static void a(com.dothantech.h.a.a aVar, int i, com.dothantech.c.a aVar2) throws g {
        boolean zA;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int iE = aVar2.e() - 1;
        int iD = aVar2.d() - 1;
        int i6 = 0;
        int i7 = -1;
        while (iE > 0) {
            if (iE == 6) {
                iE--;
            }
            while (iD >= 0 && iD < aVar2.d()) {
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = iE - i8;
                    if (a(aVar2.a(i9, iD))) {
                        if (i6 < aVar.a()) {
                            zA = aVar.a(i6);
                            i6++;
                        } else {
                            zA = false;
                        }
                        if (i != -1) {
                            switch (i) {
                                case 0:
                                    i2 = iD + i9;
                                    i3 = i2 & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                case 1:
                                    i3 = iD & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                case 2:
                                    i3 = i9 % 3;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                case 3:
                                    i3 = (iD + i9) % 3;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                case 4:
                                    i4 = iD / 2;
                                    i5 = i9 / 3;
                                    i2 = i4 + i5;
                                    i3 = i2 & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                case 5:
                                    int i10 = iD * i9;
                                    i3 = (i10 % 3) + (i10 & 1);
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                case 6:
                                    int i11 = iD * i9;
                                    i3 = ((i11 & 1) + (i11 % 3)) & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                case 7:
                                    i4 = (iD * i9) % 3;
                                    i5 = (iD + i9) & 1;
                                    i2 = i4 + i5;
                                    i3 = i2 & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zA = !zA;
                                    }
                                    break;
                                default:
                                    throw new IllegalArgumentException("Invalid mask pattern: " + i);
                            }
                        }
                        aVar2.a(i9, iD, zA);
                    }
                }
                iD += i7;
            }
            i7 = -i7;
            iD += i7;
            iE -= 2;
        }
        if (i6 == aVar.a()) {
            return;
        }
        throw new g("Not all bits consumed: " + i6 + g4.n + aVar.a());
    }

    private static void a(int i, int i2, com.dothantech.c.a aVar) throws g {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!a(aVar.a(i4, i2))) {
                throw new g();
            }
            aVar.a(i4, i2, 0);
        }
    }

    private static void b(int i, int i2, com.dothantech.c.a aVar) throws g {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!a(aVar.a(i, i4))) {
                throw new g();
            }
            aVar.a(i, i4, 0);
        }
    }

    private static void c(int i, int i2, com.dothantech.c.a aVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                aVar.a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    static void a(com.dothantech.h.a.a aVar, com.dothantech.h.d.a.a aVar2, com.dothantech.h.d.a.c cVar, int i, com.dothantech.c.a aVar3) {
        int iD;
        int iE;
        aVar3.a((byte) -1);
        int length = a[0].length;
        c(0, 0, aVar3);
        c(aVar3.e() - length, 0, aVar3);
        c(0, aVar3.e() - length, aVar3);
        a(0, 7, aVar3);
        a(aVar3.e() - 8, 7, aVar3);
        a(0, aVar3.e() - 8, aVar3);
        b(7, 0, aVar3);
        b(aVar3.d() - 8, 0, aVar3);
        b(7, aVar3.d() - 7, aVar3);
        if (aVar3.a(8, aVar3.d() - 8) == 0) {
            throw new g();
        }
        aVar3.a(8, aVar3.d() - 8, 1);
        int i2 = 5;
        if (cVar.a() >= 2) {
            int[] iArr = c[cVar.a() - 1];
            int length2 = iArr.length;
            int i3 = 0;
            while (i3 < length2) {
                int i4 = iArr[i3];
                if (i4 >= 0) {
                    int length3 = iArr.length;
                    int i5 = 0;
                    while (i5 < length3) {
                        int i6 = iArr[i5];
                        if (i6 >= 0 && a(aVar3.a(i6, i4))) {
                            int i7 = i6 - 2;
                            int i8 = i4 - 2;
                            int i9 = 0;
                            while (i9 < i2) {
                                int[] iArr2 = b[i9];
                                int i10 = 0;
                                while (i10 < i2) {
                                    aVar3.a(i7 + i10, i8 + i9, iArr2[i10]);
                                    i10++;
                                    i2 = 5;
                                }
                                i9++;
                                i2 = 5;
                            }
                        }
                        i5++;
                        i2 = 5;
                    }
                }
                i3++;
                i2 = 5;
            }
        }
        int i11 = 8;
        while (i11 < aVar3.e() - 8) {
            int i12 = i11 + 1;
            int i13 = i12 % 2;
            if (a(aVar3.a(i11, 6))) {
                aVar3.a(i11, 6, i13);
            }
            if (a(aVar3.a(6, i11))) {
                aVar3.a(6, i11, i13);
            }
            i11 = i12;
        }
        com.dothantech.h.a.a aVar4 = new com.dothantech.h.a.a();
        if (!ab.b(i)) {
            throw new g("Invalid mask pattern");
        }
        int iA = (aVar2.a() << 3) | i;
        aVar4.a(iA, 5);
        aVar4.a(a(iA, 1335), 10);
        com.dothantech.h.a.a aVar5 = new com.dothantech.h.a.a();
        aVar5.a(21522, 15);
        aVar4.b(aVar5);
        if (aVar4.a() == 15) {
            for (int i14 = 0; i14 < aVar4.a(); i14++) {
                boolean zA = aVar4.a((aVar4.a() - 1) - i14);
                int[] iArr3 = d[i14];
                aVar3.a(iArr3[0], iArr3[1], zA);
                if (i14 < 8) {
                    iE = (aVar3.e() - i14) - 1;
                    iD = 8;
                } else {
                    iD = (aVar3.d() - 7) + (i14 - 8);
                    iE = 8;
                }
                aVar3.a(iE, iD, zA);
            }
            a(cVar, aVar3);
            a(aVar, i, aVar3);
            return;
        }
        throw new g("should not happen but we got: " + aVar4.a());
    }

    private static int a(int i, int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
        int i3 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i3) {
            iNumberOfLeadingZeros2 ^= i2 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i3);
        }
        return iNumberOfLeadingZeros2;
    }
}
