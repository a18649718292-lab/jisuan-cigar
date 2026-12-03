package com.finogeeks.mop.plugins.a.a.a;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final String a = "c";
    public static boolean b = true;
    private static boolean c = true;
    private static boolean d = true;
    private static boolean e = true;
    private static boolean f = true;
    private static boolean g = true;

    private static void a(String str, String str2, Throwable th) {
    }

    public static void a(String str, String str2, Object... objArr) {
        if (d) {
            String strA = a(str2, objArr);
            String strA2 = a("^_^" + str, 28);
            Log.d(strA2, strA);
            a(strA2, strA);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        if (g) {
            String strA = a(str2, objArr);
            String strA2 = a("^_^" + str, 28);
            Log.e(strA2, strA);
            a(strA2, strA);
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        if (e) {
            String strA = a(str2, objArr);
            String strA2 = a("^_^" + str, 28);
            Log.i(strA2, strA);
            a(strA2, strA);
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (c) {
            String strA = a(str2, objArr);
            String strA2 = a("^_^" + str, 28);
            Log.v(strA2, strA);
            a(strA2, strA);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (f) {
            String strA = a(str2, objArr);
            String strA2 = a("^_^" + str, 28);
            Log.w(strA2, strA);
            a(strA2, strA);
        }
    }

    public static void a(Throwable th, String str, String str2, Object... objArr) {
        if (g) {
            String strA = a(str2, objArr);
            String strA2 = a("^_^" + str, 28);
            Log.e(strA2, strA, th);
            a(strA2, strA, th);
        }
    }

    private static void a(String str, String str2) {
        a(str, str2, (Throwable) null);
    }

    private static String a(String str, Object[] objArr) {
        String strSubstring;
        String methodName;
        String fileName;
        int lineNumber;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    str = String.format(Locale.US, str, objArr);
                }
            } catch (Exception e2) {
                a(e2, a, e2.getMessage(), new Object[0]);
                return "----->ERROR LOG STRING<------";
            }
        }
        if (!b) {
            return str;
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                strSubstring = "";
                methodName = "";
                fileName = methodName;
                lineNumber = 0;
                break;
            }
            if (!stackTrace[i].getClass().equals(c.class)) {
                String className = stackTrace[i].getClassName();
                strSubstring = className.substring(className.lastIndexOf(46) + 1);
                methodName = stackTrace[i].getMethodName();
                fileName = stackTrace[i].getFileName();
                lineNumber = stackTrace[i].getLineNumber();
                break;
            }
            i++;
        }
        return String.format(Locale.US, "%s> %s", a(String.format(Locale.US, "[%03d] %s.%s(%s:%d)", Long.valueOf(Thread.currentThread().getId()), strSubstring, methodName, fileName, Integer.valueOf(lineNumber)), 93), str);
    }

    private static String a(String str, int i) {
        StringBuilder sb = new StringBuilder();
        if (str.length() >= i) {
            sb.append(str);
        } else {
            sb.append(str);
            sb.append("====================================================================================================".substring(0, i - str.length()));
        }
        return sb.toString();
    }
}
