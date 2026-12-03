package com.dothantech.h.c;

import com.dothantech.common.ab;

/* JADX INFO: compiled from: UPCAWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends k {
    private final h a = new h();

    @Override // com.dothantech.h.c.k
    public final boolean[] a(String str) {
        h hVar = this.a;
        if (str == null) {
            str = "";
        }
        int length = str.length();
        if (length == 11) {
            int iCharAt = 0;
            for (int i = 0; i < 11; i++) {
                iCharAt += (str.charAt(i) - '0') * (i % 2 == 0 ? 3 : 1);
            }
            str = str + ((1000 - iCharAt) % 10);
        } else if (length != 12) {
            throw new IllegalArgumentException("Requested contents should be 11 or 12 digits long, but got " + str.length());
        }
        return hVar.a("0" + str);
    }

    @Override // com.dothantech.h.c.k
    public final com.dothantech.a.a.c.a b(String str) {
        com.dothantech.a.a.c.a aVar;
        com.dothantech.a.a.c.a aVarA = a(com.dothantech.h.a.UPC_A, str, 12, '0');
        String str2 = aVarA.a;
        if (str2.length() < 11) {
            String str3 = ab.a('0', 11 - str2.length()) + str2;
            try {
                str3 = str3 + d(str3);
            } catch (com.dothantech.h.d unused) {
            }
            aVar = new com.dothantech.a.a.c.a(aVarA, str3, true, false);
        } else if (str2.length() == 11) {
            try {
                str2 = str2 + d(str2);
            } catch (com.dothantech.h.d unused2) {
            }
            aVar = new com.dothantech.a.a.c.a(aVarA, str2, false, false);
        } else {
            if (str2.length() != 12) {
                return aVarA;
            }
            try {
                char cD = d(str2.substring(0, 11));
                if (cD == str2.charAt(11)) {
                    return aVarA;
                }
                return new com.dothantech.a.a.c.a(aVarA, str2.substring(0, 11) + cD, true);
            } catch (com.dothantech.h.d unused3) {
                return aVarA;
            }
        }
        return aVar;
    }

    public static char d(String str) throws com.dothantech.h.d {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            int iCharAt = str.charAt(i2) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw com.dothantech.h.d.a();
            }
            i += ((i2 & 1) != 0 ? 1 : 3) * iCharAt;
        }
        int i3 = 10 - (i % 10);
        return (char) ((i3 != 10 ? i3 : 0) + 48);
    }
}
