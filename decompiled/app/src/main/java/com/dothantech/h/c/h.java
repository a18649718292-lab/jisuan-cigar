package com.dothantech.h.c;

import com.dothantech.common.ab;

/* JADX INFO: compiled from: EAN13Writer.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends m {
    private static int[] i = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    @Override // com.dothantech.h.c.k
    public final boolean[] a(String str) {
        if (str.length() != 13) {
            throw new IllegalArgumentException("Requested contents should be 13 digits long, but got " + str.length());
        }
        int i2 = i[Integer.parseInt(str.substring(0, 1))];
        boolean[] zArr = new boolean[95];
        int iA = a(zArr, 0, m.a, true);
        int i3 = 1;
        while (i3 <= 6) {
            int i4 = i3 + 1;
            int i5 = Integer.parseInt(str.substring(i3, i4));
            if (((i2 >> (6 - i3)) & 1) == 1) {
                i5 += 10;
            }
            iA += a(zArr, iA, m.h[i5], false);
            i3 = i4;
        }
        int iA2 = iA + a(zArr, iA, m.b, false);
        int i6 = 7;
        while (i6 <= 12) {
            int i7 = i6 + 1;
            iA2 += a(zArr, iA2, m.f[Integer.parseInt(str.substring(i6, i7))], true);
            i6 = i7;
        }
        a(zArr, iA2, m.a, true);
        return zArr;
    }

    @Override // com.dothantech.h.c.k
    public com.dothantech.a.a.c.a b(String str) {
        com.dothantech.a.a.c.a aVar;
        com.dothantech.a.a.c.a aVarA = a(com.dothantech.h.a.EAN_13, str, 13, '0');
        String str2 = aVarA.a;
        if (str2.length() < 12) {
            String str3 = ab.a('0', 12 - str2.length()) + str2;
            try {
                str3 = str3 + d(str3);
            } catch (com.dothantech.h.d unused) {
            }
            aVar = new com.dothantech.a.a.c.a(aVarA, str3, true, false);
        } else if (str2.length() == 12) {
            try {
                str2 = str2 + d(str2);
            } catch (com.dothantech.h.d unused2) {
            }
            aVar = new com.dothantech.a.a.c.a(aVarA, str2, false, false);
        } else {
            if (str2.length() != 13) {
                return aVarA;
            }
            try {
                char cD = d(str2.substring(0, 12));
                if (cD == str2.charAt(12)) {
                    return aVarA;
                }
                return new com.dothantech.a.a.c.a(aVarA, str2.substring(0, 12) + cD, true);
            } catch (com.dothantech.h.d unused3) {
                return aVarA;
            }
        }
        return aVar;
    }

    /* JADX INFO: compiled from: EAN13Writer.java */
    public static class a extends h {
        @Override // com.dothantech.h.c.h, com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            if (str == null) {
                str = "";
            }
            int length = str.length();
            boolean z = false;
            if (length == 9 || length == 10) {
                str = "978" + str;
            } else if (length < 9) {
                str = "978" + ab.a('0', 9 - length) + str;
                z = true;
            }
            com.dothantech.a.a.c.a aVarB = super.b(str);
            if (z) {
                return new com.dothantech.a.a.c.a(com.dothantech.h.a.ISBN, aVarB.a, true, false, false, aVarB.c);
            }
            return new com.dothantech.a.a.c.a(aVarB, com.dothantech.h.a.ISBN);
        }
    }

    private static char d(String str) throws com.dothantech.h.d {
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            int iCharAt = str.charAt(i3) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw com.dothantech.h.d.a();
            }
            i2 += ((i3 & 1) != 0 ? 3 : 1) * iCharAt;
        }
        int i4 = 10 - (i2 % 10);
        return (char) ((i4 != 10 ? i4 : 0) + 48);
    }
}
