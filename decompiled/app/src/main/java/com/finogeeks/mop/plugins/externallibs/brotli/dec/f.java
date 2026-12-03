package com.finogeeks.mop.plugins.externallibs.brotli.dec;

/* JADX INFO: compiled from: Huffman.java */
/* JADX INFO: loaded from: classes2.dex */
final class f {
    private static int a(int i, int i2) {
        int i3 = 1 << (i2 - 1);
        while ((i & i3) != 0) {
            i3 >>= 1;
        }
        return (i & (i3 - 1)) + i3;
    }

    private static void a(int[] iArr, int i, int i2, int i3, int i4) {
        do {
            i3 -= i2;
            iArr[i + i3] = i4;
        } while (i3 > 0);
    }

    private static int a(int[] iArr, int i, int i2) {
        int i3;
        int i4 = 1 << (i - i2);
        while (i < 15 && (i3 = i4 - iArr[i]) > 0) {
            i++;
            i4 = i3 << 1;
        }
        return i - i2;
    }

    static void a(int[] iArr, int i, int i2, int[] iArr2, int i3) {
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = iArr2[i5];
            iArr4[i6] = iArr4[i6] + 1;
        }
        iArr5[1] = 0;
        int i7 = 1;
        while (i7 < 15) {
            int i8 = i7 + 1;
            iArr5[i8] = iArr5[i7] + iArr4[i7];
            i7 = i8;
        }
        for (int i9 = 0; i9 < i3; i9++) {
            int i10 = iArr2[i9];
            if (i10 != 0) {
                int i11 = iArr5[i10];
                iArr5[i10] = i11 + 1;
                iArr3[i11] = i9;
            }
        }
        int i12 = 1 << i2;
        if (iArr5[15] == 1) {
            for (int i13 = 0; i13 < i12; i13++) {
                iArr[i + i13] = iArr3[0];
            }
            return;
        }
        int i14 = 2;
        int iA = 0;
        int i15 = 1;
        int i16 = 2;
        while (i15 <= i2) {
            while (iArr4[i15] > 0) {
                a(iArr, i + iA, i16, i12, iArr3[i4] | (i15 << 16));
                iA = a(iA, i15);
                iArr4[i15] = iArr4[i15] - 1;
                i4++;
            }
            i15++;
            i16 <<= 1;
        }
        int i17 = i12 - 1;
        int i18 = i2 + 1;
        int i19 = -1;
        int i20 = i;
        while (i18 <= 15) {
            while (iArr4[i18] > 0) {
                int i21 = iA & i17;
                if (i21 != i19) {
                    i20 += i12;
                    int iA2 = a(iArr4, i18, i2);
                    iArr[i + i21] = ((iA2 + i2) << 16) | ((i20 - i) - i21);
                    i12 = 1 << iA2;
                    i19 = i21;
                }
                a(iArr, (iA >> i2) + i20, i14, i12, ((i18 - i2) << 16) | iArr3[i4]);
                iA = a(iA, i18);
                iArr4[i18] = iArr4[i18] - 1;
                i4++;
            }
            i18++;
            i14 <<= 1;
        }
    }
}
