package com.dothantech.common;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: compiled from: DzDirectory.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    private static w a = w.a("DzCommon");

    public static String a(String str) {
        if (TextUtils.isEmpty(str) || str.endsWith(File.separator)) {
            return str;
        }
        return str + File.separator;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return a(new File(str));
        } catch (Exception e) {
            a.d("DzDirectory.exists(%s) failed for %s", str, e.toString());
            return false;
        }
    }

    private static boolean a(File file) {
        try {
            return file.exists() && file.isDirectory();
        } catch (Exception e) {
            a.d("DzDirectory.exists(%s) failed for %s", file.getPath(), e.toString());
            return false;
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (a(file)) {
                return true;
            }
            return file.mkdirs();
        } catch (Throwable th) {
            a.d("DzDirectory.create(%s) failed for %s", str, th.toString());
            return false;
        }
    }

    private static boolean a(String str, boolean z) {
        try {
            return r.a(new File(str), true);
        } catch (Throwable th) {
            a.d("DzDirectory.delete(%s, %s) failed for %s", str, Boolean.TRUE, th.toString());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean a(String str, String str2) {
        String strSubstring;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !b(str)) {
            return false;
        }
        String strA = a(str);
        String strA2 = a(str2);
        if (strA.equalsIgnoreCase(strA2)) {
            return true;
        }
        if (strA2.charAt(0) != File.separatorChar) {
            try {
                if (new File(strA).renameTo(new File(strA2))) {
                    return true;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            if (TextUtils.isEmpty(strA2)) {
                strSubstring = strA2;
            } else {
                int iLastIndexOf = strA2.lastIndexOf(File.separatorChar);
                if (iLastIndexOf == strA2.length() - 1) {
                    iLastIndexOf = strA2.substring(0, strA2.length() - 1).lastIndexOf(File.separatorChar);
                }
                if (iLastIndexOf < 0) {
                    strSubstring = "";
                } else {
                    strSubstring = strA2.substring(0, iLastIndexOf + 1);
                }
            }
            if (c(strSubstring)) {
                if (new File(strA).renameTo(new File(strA2))) {
                    return true;
                }
            }
        }
        if (c(strA2)) {
            for (File file : new File(strA).listFiles()) {
                if (file.isFile()) {
                    r.a(file.getAbsolutePath(), strA2 + file.getName());
                } else if (file.isDirectory()) {
                    a(file.getAbsolutePath(), strA2 + file.getName());
                }
            }
            a(strA, true);
        }
        return true;
    }
}
