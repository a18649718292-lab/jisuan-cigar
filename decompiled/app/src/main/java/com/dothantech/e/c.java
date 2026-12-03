package com.dothantech.e;

import android.text.TextUtils;
import com.dothantech.b.s;

/* JADX INFO: compiled from: ScanLoginURL.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {
    private c(String str, String str2, String str3, String str4, String str5, int i) {
        super(str, str2, str3, str4, str5, i);
    }

    protected static c a(String str, String str2, String str3, String str4, String str5) {
        int iCharAt = str3.charAt(str3.length() - 1) - '0';
        String strSubstring = str3.substring(0, str3.length() - 1);
        int length = strSubstring.length();
        if (length != 32 && length != 36) {
            return null;
        }
        String strB = s.b(strSubstring);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return new c(str, str2, strB, str4, str5, iCharAt);
    }
}
