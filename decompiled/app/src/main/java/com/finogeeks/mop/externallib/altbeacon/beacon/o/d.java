package com.finogeeks.mop.externallib.altbeacon.beacon.o;

/* JADX INFO: compiled from: LogManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private static e a = f.b();
    private static boolean b = false;

    public static void a(e eVar) {
        if (eVar == null) {
            throw new NullPointerException("Logger may not be null.");
        }
        a = eVar;
    }

    public static void b(Throwable th, String str, String str2, Object... objArr) {
        a.a(th, str, str2, objArr);
    }

    public static void c(String str, String str2, Object... objArr) {
        a.b(str, str2, objArr);
    }

    public static void d(String str, String str2, Object... objArr) {
        a.a(str, str2, objArr);
    }

    public static void b(String str, String str2, Object... objArr) {
        a.c(str, str2, objArr);
    }

    public static boolean a() {
        return b;
    }

    public static void a(boolean z) {
        b = z;
    }

    public static void a(String str, String str2, Object... objArr) {
        a.d(str, str2, objArr);
    }

    public static void a(Throwable th, String str, String str2, Object... objArr) {
        a.b(th, str, str2, objArr);
    }
}
