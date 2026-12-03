package com.dothantech.h.c;

import java.util.Map;

/* JADX INFO: compiled from: OneDimensionalCodeWriter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public Map<com.dothantech.h.c, ?> c = null;

    public abstract boolean[] a(String str);

    public abstract com.dothantech.a.a.c.a b(String str);

    protected static int a(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    protected static boolean[] c(String str) {
        int iCharAt = 0;
        for (int i = 0; i < str.length(); i++) {
            iCharAt += str.charAt(i) - '0';
        }
        boolean[] zArr = new boolean[iCharAt];
        boolean z = true;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            int iCharAt2 = str.charAt(i3) - '0';
            int i4 = 0;
            while (i4 < iCharAt2) {
                zArr[i2] = z;
                i4++;
                i2++;
            }
            z = !z;
        }
        return zArr;
    }

    public static com.dothantech.a.a.c.a a(com.dothantech.h.a aVar, String str, int i, char c) {
        return a(aVar, str, i, (g) new g.a(), '0');
    }

    public static com.dothantech.a.a.c.a a(com.dothantech.h.a aVar, String str, int i, String str2, char c) {
        return a(aVar, str, i, (g) new g.b(str2), '0');
    }

    public static com.dothantech.a.a.c.a a(com.dothantech.h.a aVar, String str, int i, g gVar, char c) {
        boolean z;
        if (i <= 0 || str.length() <= i) {
            z = false;
        } else {
            str = str.substring(0, i);
            z = true;
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        boolean z2 = false;
        for (int i2 = 0; i2 < length; i2++) {
            if (gVar.a(str.charAt(i2))) {
                stringBuffer.append(str.charAt(i2));
            } else {
                stringBuffer.append(c);
                z2 = true;
            }
        }
        return new com.dothantech.a.a.c.a(aVar, stringBuffer.toString(), false, z, z2);
    }
}
