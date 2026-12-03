package com.dothantech.h.c;

import com.huawei.hms.network.embedded.g4;
import java.util.Arrays;

/* JADX INFO: compiled from: CodaBarWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends k {
    private static final char[] a = {'A', 'B', 'C', 'D'};
    private static final char[] b = {'T', 'N', '*', 'E'};
    private static final char[] d = {g4.n, ':', '+', '.'};
    private static char[] e = "0123456789-$:/.+ABCD".toCharArray();
    private static int[] f = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    @Override // com.dothantech.h.c.k
    public final boolean[] a(String str) {
        int i;
        if (str.length() < 2) {
            throw new IllegalArgumentException("Codabar should start/end with start/stop symbols");
        }
        char upperCase = Character.toUpperCase(str.charAt(0));
        char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
        char[] cArr = a;
        boolean z = a(cArr, upperCase) && a(cArr, upperCase2);
        char[] cArr2 = b;
        boolean z2 = a(cArr2, upperCase) && a(cArr2, upperCase2);
        if (!z && !z2) {
            throw new IllegalArgumentException("Codabar should start/end with " + Arrays.toString(cArr) + ", or start/end with " + Arrays.toString(cArr2));
        }
        int i2 = 20;
        for (int i3 = 1; i3 < str.length() - 1; i3++) {
            if (Character.isDigit(str.charAt(i3)) || str.charAt(i3) == '-' || str.charAt(i3) == '$') {
                i2 += 9;
            } else {
                if (!a(d, str.charAt(i3))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i3) + '\'');
                }
                i2 += 10;
            }
        }
        boolean[] zArr = new boolean[i2 + (str.length() - 1)];
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i5));
            if (i5 == 0 || i5 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i6 = 0;
            while (true) {
                char[] cArr3 = e;
                if (i6 >= cArr3.length) {
                    i = 0;
                    break;
                }
                if (upperCase3 == cArr3[i6]) {
                    i = f[i6];
                    break;
                }
                i6++;
            }
            int i7 = 0;
            boolean z3 = true;
            while (true) {
                int i8 = 0;
                while (i7 < 7) {
                    zArr[i4] = z3;
                    i4++;
                    if (((i >> (6 - i7)) & 1) == 0 || i8 == 1) {
                        z3 = !z3;
                        i7++;
                    } else {
                        i8++;
                    }
                }
                break;
            }
            if (i5 < str.length() - 1) {
                zArr[i4] = false;
                i4++;
            }
        }
        return zArr;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    @Override // com.dothantech.h.c.k
    public final com.dothantech.a.a.c.a b(String str) {
        char upperCase;
        char c = 'A';
        boolean z = true;
        if (str.length() >= 2) {
            char upperCase2 = Character.toUpperCase(str.charAt(0));
            upperCase = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = a;
            boolean z2 = a(cArr, upperCase2) && a(cArr, upperCase);
            char[] cArr2 = b;
            boolean z3 = a(cArr2, upperCase2) && a(cArr2, upperCase);
            if (z2 || z3) {
                str = str.substring(1, str.length() - 1);
                c = upperCase2;
                z = false;
            } else {
                upperCase = 'A';
            }
        } else {
            upperCase = 'A';
        }
        com.dothantech.a.a.c.a aVarA = a(com.dothantech.h.a.CODABAR, str, 0, "0123456789-$:/.+ABCD", '0');
        return new com.dothantech.a.a.c.a(aVarA, c + aVarA.a + upperCase, z, false);
    }

    private static boolean a(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }
}
