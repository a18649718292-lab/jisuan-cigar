package com.dothantech.common;

import android.text.TextUtils;

/* JADX INFO: compiled from: DzBoolean.java */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public boolean a;

    public static boolean a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        String strTrim = str.trim();
        if (TextUtils.isEmpty(strTrim)) {
            return z;
        }
        char cCharAt = strTrim.charAt(0);
        if (cCharAt != '+') {
            if (cCharAt != '-' && cCharAt != 'F') {
                if (cCharAt != 'T' && cCharAt != 'Y') {
                    if (cCharAt != 'f') {
                        if (cCharAt != 't' && cCharAt != 'y') {
                            if (cCharAt != 'N') {
                                if (cCharAt != 'O') {
                                    if (cCharAt != 'n') {
                                        if (cCharAt != 'o') {
                                            switch (cCharAt) {
                                                case '0':
                                                    break;
                                                case '1':
                                                case '2':
                                                case '3':
                                                case '4':
                                                case '5':
                                                case '6':
                                                case '7':
                                                case '8':
                                                case '9':
                                                    break;
                                                default:
                                                    return z;
                                            }
                                        }
                                    }
                                }
                                if (strTrim.length() == 1) {
                                    return false;
                                }
                                return strTrim.charAt(1) == 'n' || strTrim.charAt(1) == 'N';
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static j a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof j) {
            return new j(((j) obj).a);
        }
        if (obj instanceof Boolean) {
            return new j(((Boolean) obj).booleanValue());
        }
        if (obj instanceof u) {
            return new j(((u) obj).a != 0);
        }
        if (obj instanceof Integer) {
            return new j(((Integer) obj).intValue() != 0);
        }
        if (obj instanceof ab) {
            ab abVar = (ab) obj;
            if (!TextUtils.isEmpty(abVar.a)) {
                return new j(a(abVar.a, false));
            }
        }
        if (!(obj instanceof String)) {
            return null;
        }
        String strTrim = ((String) obj).trim();
        if (TextUtils.isEmpty(strTrim)) {
            return null;
        }
        return new j(a(strTrim, false));
    }

    public j() {
    }

    private j(boolean z) {
        this.a = z;
    }

    private boolean a(String str) {
        return !TextUtils.isEmpty(str) && this.a == a(str, false);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return jVar != null && this.a == jVar.a;
        }
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            return bool != null && this.a == bool.booleanValue();
        }
        if (obj instanceof ab) {
            return a(((ab) obj).a);
        }
        if (obj instanceof String) {
            return a((String) obj);
        }
        return super.equals(obj);
    }

    public final String toString() {
        return this.a ? "yes" : "no";
    }

    public final int hashCode() {
        return this.a ? 1231 : 1237;
    }
}
