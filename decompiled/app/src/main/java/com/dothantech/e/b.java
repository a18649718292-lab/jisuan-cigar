package com.dothantech.e;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: RibbonURL.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f {
    private b(String str, String str2, String str3, String str4, String str5, int i) {
        super(str, str2, str3, str4, str5, i);
    }

    protected static b a(String str, String str2, String str3, String str4, String str5) {
        int iCharAt = str3.charAt(str3.length() - 1) - '0';
        String strSubstring = str3.substring(0, str3.length() - 1);
        if (Pattern.matches("^R[A-Z0-9]{2,8}$", strSubstring)) {
            return new b(str, str2, strSubstring, str4, str5, iCharAt);
        }
        return null;
    }
}
