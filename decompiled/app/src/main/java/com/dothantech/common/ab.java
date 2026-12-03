package com.dothantech.common;

import android.text.TextUtils;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.text.Collator;
import java.util.Locale;
import kotlin.UByte;

/* JADX INFO: compiled from: DzString.java */
/* JADX INFO: loaded from: classes.dex */
public final class ab {
    public String a = null;

    static {
        h(com.dothantech.b.s.a(au.a.a, ""));
        h(com.dothantech.b.s.a(au.a.z, ""));
        h(com.dothantech.b.s.a(au.a.F, ""));
        h(com.dothantech.b.s.a(au.a.B, ""));
        h(com.dothantech.b.s.a(au.a.A, ""));
        h(com.dothantech.b.s.a(au.a.C, ""));
        h(com.dothantech.b.s.a(au.a.D, ""));
        w.a("DzCommon");
        Collator.getInstance(Locale.CHINESE);
        Collator.getInstance(Locale.ENGLISH);
        new ac();
        new ad();
        new ae();
        new af();
    }

    public static boolean a(CharSequence charSequence) {
        return TextUtils.isEmpty(charSequence) || charSequence.length() <= 0;
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null) {
            return charSequence2 == null;
        }
        return charSequence == charSequence2 || charSequence.equals(charSequence2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0019 A[RETURN] */
    public static boolean a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        if (str == null) {
            if (str.equalsIgnoreCase(str2)) {
                return false;
            }
        } else if (str.equalsIgnoreCase(str2)) {
            return false;
        }
        return true;
    }

    public static int b(String str, String str2) {
        if (str == null) {
            return str2 == null ? 0 : -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }

    public static int c(String str, String str2) {
        if (str == null) {
            return str2 == null ? 0 : -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareToIgnoreCase(str2);
    }

    public static String a(String str) {
        if (a((CharSequence) str)) {
            return "";
        }
        return str.trim();
    }

    public static boolean d(String str, String str2) {
        int length;
        if (str == null || str2 == null || str.length() < (length = str2.length())) {
            return false;
        }
        return str.regionMatches(true, 0, str2, 0, length);
    }

    public static String b(String str) {
        return str == null ? "" : str;
    }

    public static String a(String str, int i, int i2) {
        if (a((CharSequence) str)) {
            return str;
        }
        if (4 >= str.length()) {
            return "";
        }
        if (8 >= str.length()) {
            return str.substring(4);
        }
        return str.substring(4, 8);
    }

    public static String a(String str, int i) {
        if (str == null) {
            return null;
        }
        return 2 >= str.length() ? str : str.substring(str.length() - 2);
    }

    public static String c(String str) {
        return a((CharSequence) str) ? str : str.toUpperCase(Locale.getDefault());
    }

    public static String d(String str) {
        return a((CharSequence) str) ? str : str.toLowerCase(Locale.getDefault());
    }

    public static String e(String str) {
        if (a((CharSequence) str)) {
            return "";
        }
        return c(str);
    }

    public static String a(byte[] bArr) {
        return a(bArr, new u(0), bArr.length, null);
    }

    public static String a(byte[] bArr, int i, int i2) {
        return a(bArr, new u(i), i2, null);
    }

    public static String a(byte[] bArr, u uVar, int i, String str) {
        if (bArr != null && uVar.a >= 0 && uVar.a <= i && i <= bArr.length) {
            try {
                int i2 = uVar.a;
                uVar.a = i;
                for (int i3 = i2; i3 < i; i3++) {
                    if (bArr[i3] == 0) {
                        uVar.a = i3 + 1;
                        i = i3;
                        break;
                    }
                }
                if (a((CharSequence) str)) {
                    str = a.m();
                }
                return new String(bArr, i2, i - i2, str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static boolean f(String str) {
        return (a((CharSequence) str) || str.equalsIgnoreCase("00:00:00:00:00:00")) ? false : true;
    }

    public static String a(byte[] bArr, int i) {
        if (bArr == null || i < 0 || i + 6 > bArr.length) {
            return null;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 3];
        byte b5 = bArr[i + 4];
        byte b6 = bArr[i + 5];
        return String.format("%02X:%02X:%02X:%02X:%02X:%02X", Integer.valueOf(b & UByte.MAX_VALUE), Integer.valueOf(b2 & UByte.MAX_VALUE), Integer.valueOf(b3 & UByte.MAX_VALUE), Integer.valueOf(b4 & UByte.MAX_VALUE), Integer.valueOf(b5 & UByte.MAX_VALUE), Integer.valueOf(b6 & UByte.MAX_VALUE));
    }

    public static int a(CharSequence charSequence, int i) {
        if (i < 0 || i >= charSequence.length()) {
            return 0;
        }
        return Character.codePointAt(charSequence, i);
    }

    public static int b(CharSequence charSequence) {
        if (a(charSequence)) {
            return 0;
        }
        return Character.codePointCount(charSequence, 0, charSequence.length());
    }

    public static String[] g(String str) {
        if (str == null) {
            return null;
        }
        return a(str, (CharSequence) "\\|;,、");
    }

    public static String[] a(String str, char c) {
        if (str == null) {
            return null;
        }
        return str.split("[" + c + "]");
    }

    public static String[] a(String str, CharSequence charSequence) {
        if (str == null) {
            return null;
        }
        if (a(charSequence)) {
            return new String[]{str.toString()};
        }
        String str2 = "";
        for (int i = 0; i < charSequence.length(); i++) {
            str2 = str2 + PolicyNetworkService.ProfileConstants.SEPARATOR + charSequence.charAt(i);
        }
        return str.split("[" + str2.substring(1) + "]");
    }

    public static String a(char c, int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append('0');
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    public static int f(String str, String str2) {
        String strTrim;
        String strTrim2;
        String strTrim3;
        String strTrim4;
        int iCompareToIgnoreCase;
        if (a((CharSequence) str)) {
            return a((CharSequence) str2) ? 0 : -1;
        }
        if (a((CharSequence) str2)) {
            return 1;
        }
        if (str.compareToIgnoreCase(str2) == 0) {
            return 0;
        }
        int iIndexOf = str.indexOf(46);
        int iIndexOf2 = iIndexOf >= 0 ? str.indexOf(46, iIndexOf + 1) : -1;
        int iIndexOf3 = str2.indexOf(46);
        int iIndexOf4 = iIndexOf3 >= 0 ? str2.indexOf(46, iIndexOf3 + 1) : -1;
        String strTrim5 = null;
        if (iIndexOf2 >= 0) {
            strTrim2 = str.substring(0, iIndexOf2).trim();
            strTrim = str.substring(iIndexOf2 + 1).trim();
        } else if (iIndexOf < 0 || iIndexOf >= 4) {
            strTrim = str.trim();
            strTrim2 = null;
        } else {
            strTrim2 = str.trim();
            strTrim = null;
        }
        if (iIndexOf4 >= 0) {
            strTrim5 = str2.substring(0, iIndexOf4).trim();
            strTrim3 = str2.substring(iIndexOf4 + 1).trim();
        } else {
            if (iIndexOf3 < 0 || iIndexOf3 >= 4) {
                strTrim3 = str2.trim();
            } else {
                strTrim4 = str2.trim();
            }
            if (!a((CharSequence) strTrim) || a((CharSequence) strTrim5)) {
                iCompareToIgnoreCase = 0;
            } else {
                int iIndexOf5 = strTrim.indexOf(46);
                if (iIndexOf5 >= 0) {
                    if (iIndexOf5 + 4 >= strTrim.length()) {
                        strTrim = strTrim.substring(0, iIndexOf5) + '0' + strTrim.substring(iIndexOf5 + 1);
                    } else {
                        strTrim = strTrim.substring(0, iIndexOf5) + strTrim.substring(iIndexOf5 + 1);
                    }
                }
                int iIndexOf6 = strTrim5.indexOf(46);
                if (iIndexOf6 >= 0) {
                    if (iIndexOf6 + 4 >= strTrim5.length()) {
                        strTrim5 = strTrim5.substring(0, iIndexOf6) + '0' + strTrim5.substring(iIndexOf6 + 1);
                    } else {
                        strTrim5 = strTrim5.substring(0, iIndexOf6) + strTrim5.substring(iIndexOf6 + 1);
                    }
                }
                iCompareToIgnoreCase = strTrim.compareToIgnoreCase(strTrim5);
            }
            if (iCompareToIgnoreCase == 0 || a((CharSequence) strTrim2) || a((CharSequence) strTrim4)) {
                return iCompareToIgnoreCase;
            }
            int iIndexOf7 = strTrim2.indexOf(46);
            int iIndexOf8 = strTrim4.indexOf(46);
            int iCompareToIgnoreCase2 = iIndexOf7 - iIndexOf8;
            if (iCompareToIgnoreCase2 == 0) {
                iCompareToIgnoreCase2 = strTrim2.substring(0, iIndexOf7).compareToIgnoreCase(strTrim4.substring(0, iIndexOf8));
            }
            int length = iCompareToIgnoreCase2 == 0 ? strTrim2.length() - strTrim4.length() : iCompareToIgnoreCase2;
            return length == 0 ? strTrim2.compareToIgnoreCase(strTrim4) : length;
        }
        String str3 = strTrim5;
        strTrim5 = strTrim3;
        strTrim4 = str3;
        if (a((CharSequence) strTrim)) {
            iCompareToIgnoreCase = 0;
        } else {
            iCompareToIgnoreCase = 0;
        }
        return iCompareToIgnoreCase == 0 ? iCompareToIgnoreCase : iCompareToIgnoreCase;
    }

    private static String h(String str) {
        int i;
        if (a((CharSequence) str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= '0' && cCharAt <= '9') {
                i = cCharAt - '0';
            } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                i = cCharAt - '7';
            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                i = cCharAt - '=';
            } else if (cCharAt == '_') {
                i = 62;
            } else {
                i = cCharAt == '$' ? 63 : -1;
            }
            if (i >= 0) {
                cCharAt = "BgZvPNjyXiH0fJGoEAuDkxR5U4bMrhOsa8_2WQznmC1T96KqedFwlSV$I3pL7cYt".charAt(i);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static boolean a(String str, ab abVar, ab abVar2) {
        if (str == null) {
            return false;
        }
        int iIndexOf = str.indexOf(61);
        if (iIndexOf < 0) {
            abVar.a = str.trim();
            abVar2.a = null;
        } else {
            abVar.a = str.substring(0, iIndexOf).trim();
            abVar2.a = str.substring(iIndexOf + 1).trim();
        }
        return true;
    }

    public final String toString() {
        return b(this.a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public static int e(String str, String str2) {
        int i = -1;
        if (!a((CharSequence) str) && !a((CharSequence) str2)) {
            int length = str2.length();
            for (int i2 = 0; i2 < length; i2++) {
                int iIndexOf = str.indexOf(str2.charAt(i2), 0);
                if (iIndexOf >= 0 && (i < 0 || i > iIndexOf)) {
                    i = iIndexOf;
                }
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (obj != null) {
            if (obj instanceof ab) {
                ab abVar = (ab) obj;
                if (abVar == null) {
                    return a((CharSequence) this.a);
                }
                if (a((CharSequence) this.a)) {
                    return a((CharSequence) abVar.a);
                }
                if (a((CharSequence) abVar.a)) {
                    return false;
                }
                return this.a.equals(abVar.a);
            }
            if (obj instanceof String) {
                String str = (String) obj;
                if (a((CharSequence) str)) {
                    return a((CharSequence) this.a);
                }
                if (a((CharSequence) this.a)) {
                    return false;
                }
                return this.a.equals(str);
            }
            return super.equals(obj);
        }
        return a((CharSequence) this.a);
    }
}
