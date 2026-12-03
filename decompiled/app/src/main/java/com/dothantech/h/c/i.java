package com.dothantech.h.c;

import com.dothantech.common.ab;

/* JADX INFO: compiled from: EAN8Writer.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends m {
    @Override // com.dothantech.h.c.k
    public final boolean[] a(String str) {
        if (str.length() != 8) {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + str.length());
        }
        boolean[] zArr = new boolean[67];
        int iA = a(zArr, 0, m.a, true);
        int i = 0;
        while (i <= 3) {
            int i2 = i + 1;
            iA += a(zArr, iA, m.f[Integer.parseInt(str.substring(i, i2))], false);
            i = i2;
        }
        int iA2 = iA + a(zArr, iA, m.b, false);
        int i3 = 4;
        while (i3 <= 7) {
            int i4 = i3 + 1;
            iA2 += a(zArr, iA2, m.f[Integer.parseInt(str.substring(i3, i4))], true);
            i3 = i4;
        }
        a(zArr, iA2, m.a, true);
        return zArr;
    }

    @Override // com.dothantech.h.c.k
    public final com.dothantech.a.a.c.a b(String str) {
        com.dothantech.a.a.c.a aVar;
        com.dothantech.a.a.c.a aVarA = a(com.dothantech.h.a.EAN_8, str, 8, '0');
        String str2 = aVarA.a;
        if (str2.length() < 7) {
            String str3 = ab.a('0', 7 - str2.length()) + str2;
            try {
                str3 = str3 + d(str3);
            } catch (com.dothantech.h.d unused) {
            }
            aVar = new com.dothantech.a.a.c.a(aVarA, str3, true, false);
        } else if (str2.length() == 7) {
            try {
                str2 = str2 + d(str2);
            } catch (com.dothantech.h.d unused2) {
            }
            aVar = new com.dothantech.a.a.c.a(aVarA, str2, false, false);
        } else {
            if (str2.length() != 8) {
                return aVarA;
            }
            try {
                char cD = d(str2.substring(0, 7));
                if (cD == str2.charAt(7)) {
                    return aVarA;
                }
                return new com.dothantech.a.a.c.a(aVarA, str2.substring(0, 7) + cD, true);
            } catch (com.dothantech.h.d unused3) {
                return aVarA;
            }
        }
        return aVar;
    }

    private static char d(String str) {
        return l.d(str);
    }
}
