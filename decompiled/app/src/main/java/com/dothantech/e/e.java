package com.dothantech.e;

import android.text.TextUtils;
import com.dothantech.b.s;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TemplateURL.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f {
    private e(String str, String str2, String str3, String str4, String str5, int i) {
        super(str, str2, str3, str4, str5, i);
    }

    protected static e a(String str, String str2, String str3, String str4, String str5) {
        int iCharAt = str3.charAt(str3.length() - 1) - '0';
        String strSubstring = str3.substring(0, str3.length() - 1);
        int length = strSubstring.length();
        if (length == 32 || length == 36) {
            String strB = s.b(strSubstring);
            if (TextUtils.isEmpty(strB)) {
                return null;
            }
            return new e(str, str2, strB, str4, str5, iCharAt);
        }
        char cCharAt = strSubstring.charAt(0);
        if (cCharAt != 'A') {
            if (cCharAt != 'B') {
                if (cCharAt == 'G') {
                    if ((strSubstring.length() & 1) != 1 || !Pattern.matches("^G[A-Z0-9]{2,12}$", strSubstring)) {
                        return null;
                    }
                } else if (cCharAt != 'P' || (strSubstring.length() & 1) != 0 || !Pattern.matches("^PJBQ[0-9]{8,12}$", strSubstring)) {
                    return null;
                }
            } else if ((strSubstring.length() & 1) != 0 || !Pattern.matches("^BQ[0-9]{6,12}$", strSubstring)) {
                return null;
            }
        } else if ((strSubstring.length() & 1) != 1 || !Pattern.matches("^A[A-Z0-9]{2,12}$", strSubstring)) {
            return null;
        }
        return new e(str, str2, strSubstring, str4, str5, iCharAt);
    }
}
