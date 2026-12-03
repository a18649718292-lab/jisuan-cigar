package com.dothantech.e;

import android.text.TextUtils;
import com.dothantech.common.ab;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.bt;
import java.net.URL;

/* JADX INFO: compiled from: ScanURL.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    protected d(String str, String str2, String str3, String str4, String str5) {
    }

    private static char a(String str, String str2) {
        int i;
        int i2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return (char) 0;
        }
        if (bt.av.equalsIgnoreCase(str)) {
            i = 51;
        } else {
            str = ab.c(str);
            str2 = ab.c(str2);
            i = 25;
        }
        int iB = ((b(str) * 17) + (b(str2) * 19)) % i;
        if (iB >= 0) {
            if (iB < 26) {
                i2 = iB + 65;
            } else if (iB < 52) {
                i2 = iB + 71;
            } else if (iB < 62) {
                i2 = iB - 4;
            } else {
                if (iB == 62) {
                    return '-';
                }
                if (iB == 63) {
                    return '_';
                }
            }
            return (char) i2;
        }
        return (char) 0;
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int iCharAt = 0;
        for (int i = 0; i < str.length(); i++) {
            iCharAt += str.charAt(i) * ((i * 13) + 17);
        }
        return iCharAt % 253;
    }

    public static d c(String str) {
        String strD;
        String strC;
        String strSubstring;
        String strSubstring2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        if (ab.d(strTrim, "ttps://d6688.cn/l/")) {
            strTrim = bt.aE + strTrim;
        }
        try {
            URL url = new URL(strTrim);
            if (!ab.a("d6688.cn", url.getHost())) {
                return null;
            }
            String path = url.getPath();
            if (TextUtils.isEmpty(path)) {
                return null;
            }
            while (path.startsWith("/")) {
                path = path.substring(1);
            }
            while (path.endsWith("/")) {
                path = path.substring(0, path.length() - 1);
            }
            String[] strArrA = ab.a(path, g4.n);
            if (strArrA != null && strArrA.length > 0) {
                if (strArrA.length == 1) {
                    if (TextUtils.isEmpty(strArrA[0])) {
                        return null;
                    }
                    strC = strArrA[0];
                    strD = bt.av;
                } else {
                    if (TextUtils.isEmpty(strArrA[0]) || strArrA[0].length() > 2 || TextUtils.isEmpty(strArrA[1])) {
                        return null;
                    }
                    strD = ab.d(strArrA[0]);
                    strC = strArrA[1];
                }
                String query = url.getQuery();
                if (TextUtils.isEmpty(strC) || strC.length() < 4) {
                    return null;
                }
                if (!bt.av.equalsIgnoreCase(strD)) {
                    strC = ab.c(strC);
                }
                int length = strC.length();
                int i = length - 1;
                if (a(strD, strC.substring(0, i)) != strC.charAt(i)) {
                    return null;
                }
                int i2 = length - 3;
                if (Character.isDigit(strC.charAt(i2))) {
                    int i3 = length - 2;
                    strSubstring = strC.substring(0, i3);
                    strSubstring2 = strC.substring(i3, i);
                } else {
                    strSubstring = strC.substring(0, i2);
                    String strSubstring3 = strC.substring(i2, i);
                    if (!Character.isAlphabetic(strSubstring3.charAt(0))) {
                        return null;
                    }
                    strSubstring2 = strSubstring3;
                }
                if (!Character.isDigit(strSubstring.charAt(strSubstring.length() - 1))) {
                    return null;
                }
                if (bt.av.equalsIgnoreCase(strD)) {
                    return a.a(bt.av, strC, strSubstring, strSubstring2, query);
                }
                if ("l".equalsIgnoreCase(strD)) {
                    return e.a("l", strC, strSubstring, strSubstring2, query);
                }
                if ("r".equalsIgnoreCase(strD)) {
                    return b.a("r", strC, strSubstring, strSubstring2, query);
                }
                if ("sl".equalsIgnoreCase(strD)) {
                    return c.a("sl", strC, strSubstring, strSubstring2, query);
                }
            }
            return null;
        } catch (Throwable unused) {
        }
    }
}
