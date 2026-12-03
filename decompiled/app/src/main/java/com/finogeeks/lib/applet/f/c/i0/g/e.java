package com.finogeeks.lib.applet.f.c.i0.g;

import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.l;
import com.finogeeks.lib.applet.f.c.m;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.t;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: HttpHeaders.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    static {
        Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");
    }

    public static long a(c0 c0Var) {
        return a(c0Var.q());
    }

    public static boolean b(c0 c0Var) {
        if (c0Var.x().e().equals("HEAD")) {
            return false;
        }
        int iD = c0Var.d();
        return (((iD >= 100 && iD < 200) || iD == 204 || iD == 304) && a(c0Var) == -1 && !"chunked".equalsIgnoreCase(c0Var.a("Transfer-Encoding"))) ? false : true;
    }

    public static long a(s sVar) {
        return a(sVar.a("Content-Length"));
    }

    private static long a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static void a(m mVar, t tVar, s sVar) {
        if (mVar == m.a) {
            return;
        }
        List<l> listA = l.a(tVar, sVar);
        if (listA.isEmpty()) {
            return;
        }
        mVar.a(tVar, listA);
    }

    public static int a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int a(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int b(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }
}
