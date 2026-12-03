package com.dothantech.e;

import android.text.TextUtils;
import com.dothantech.common.ab;

/* JADX INFO: compiled from: PrinterURL.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends d {
    public static final int[] a = {305, 180, com.umeng.ccg.c.n, 300, 600};
    private String b;
    private int c;
    private int d;

    private a(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3) {
        super(str, str2, str3, str4, str5);
        this.b = str6;
        this.c = i2;
        this.d = i3;
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 10 || !ab.a(str, 2).equalsIgnoreCase(this.b)) {
            return false;
        }
        com.dothantech.b.b.a aVar = new com.dothantech.b.b.a();
        return com.dothantech.b.b.a(str, aVar) != com.dothantech.b.b.EnumC0007b.a && this.c == aVar.d && b(str) == this.d;
    }

    protected static a a(String str, String str2, String str3, String str4, String str5) {
        int iA;
        int iA2;
        int iA3;
        if (str3.length() != 5) {
            return null;
        }
        String strSubstring = str3.substring(3, 5);
        if (!TextUtils.isDigitsOnly(strSubstring) || (iA = com.dothantech.a.a.a.C0005a.a(str3.charAt(0))) < 0 || iA >= 64 || (iA2 = com.dothantech.a.a.a.C0005a.a(str3.charAt(1))) < 0 || iA2 >= 64 || (iA3 = com.dothantech.a.a.a.C0005a.a(str3.charAt(2))) < 0 || iA3 >= 64) {
            return null;
        }
        int i = iA3 | ((iA2 >>> 3) << 6);
        int i2 = iA2 & 7;
        if (i2 < 5) {
            i2 = a[i2];
        }
        return new a(str, str2, str3, str4, str5, strSubstring, iA, i2, i);
    }
}
