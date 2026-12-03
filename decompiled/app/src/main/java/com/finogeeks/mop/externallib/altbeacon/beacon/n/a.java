package com.finogeeks.mop.externallib.altbeacon.beacon.n;

import android.os.Build;

/* JADX INFO: compiled from: AndroidModel.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    String a;
    String b;
    String c;
    String d;

    public a(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public static a e() {
        return new a(Build.VERSION.RELEASE, Build.ID, Build.MODEL, Build.MANUFACTURER);
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public String toString() {
        return "" + this.d + ";" + this.c + ";" + this.b + ";" + this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int a(a aVar) {
        boolean zEqualsIgnoreCase = this.d.equalsIgnoreCase(aVar.d);
        ?? r0 = zEqualsIgnoreCase;
        if (zEqualsIgnoreCase && this.c.equals(aVar.c)) {
            r0 = zEqualsIgnoreCase;
            r0 = 2;
        }
        r0 = zEqualsIgnoreCase;
        ?? r1 = r0;
        if (r0 == 2 && this.b.equals(aVar.b)) {
            r1 = r0;
            r1 = 3;
        }
        if (r1 == 3 && this.a.equals(aVar.a)) {
            r1 = 4;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("AndroidModel", "Score is %s for %s compared to %s", Integer.valueOf((int) r1), toString(), aVar);
        return r1;
    }
}
