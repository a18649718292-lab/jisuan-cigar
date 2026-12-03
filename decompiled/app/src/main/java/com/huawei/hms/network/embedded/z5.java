package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class z5 {
    public static final String a = "PingNet";
    public static final String b = "\n";

    public static a6 a(String str, a6 a6Var) {
        String strA = a(str);
        if (strA != null) {
            a6Var.d(strA);
            Logger.v(a, "ping time:" + strA);
        }
        if (str.contains("avg")) {
            int iIndexOf = str.indexOf("/", 20);
            int iIndexOf2 = str.indexOf(".", iIndexOf);
            StringBuilder sb = new StringBuilder("ping avg time:");
            int i = iIndexOf + 1;
            sb.append(str.substring(i, iIndexOf2));
            sb.append("ms");
            Logger.v(a, sb.toString());
            a6Var.a(str.substring(i, iIndexOf2) + "ms");
        }
        if (str.contains("packet loss")) {
            int iIndexOf3 = str.indexOf("%");
            StringBuilder sb2 = new StringBuilder("packet loss rate:");
            int i2 = iIndexOf3 - 2;
            sb2.append(str.substring(i2, iIndexOf3));
            Logger.v(a, sb2.toString());
            a6Var.c(str.substring(i2, iIndexOf3));
        }
        return a6Var;
    }

    public static String a(String str) {
        String strSubstring = null;
        for (String str2 : str.split("\n")) {
            if (str2.contains("time=")) {
                strSubstring = str2.substring(str2.indexOf("time=") + 5);
                Logger.v(a, "the ping time is : " + strSubstring);
            }
        }
        return strSubstring;
    }

    public static void a(StringBuffer stringBuffer, String str) {
        if (stringBuffer != null) {
            stringBuffer.append(str).append("\n");
        }
    }

    public static String[] a(a6 a6Var) {
        return new String[]{"ping", "-c", String.valueOf(a6Var.d()), "-w", String.valueOf(a6Var.f()), a6Var.b()};
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 2631. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public com.huawei.hms.network.embedded.a6 a(java.lang.String r9, int r10, int r11, java.lang.StringBuffer r12) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.z5.a(java.lang.String, int, int, java.lang.StringBuffer):com.huawei.hms.network.embedded.a6");
    }
}
