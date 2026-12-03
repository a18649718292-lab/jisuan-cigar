package com.finogeeks.lib.applet.p004e.e;

/* JADX INFO: compiled from: ExceptionUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static <T extends Throwable> void a(Throwable th, Class<T> cls) throws Throwable {
        if (cls.isInstance(th)) {
            throw th;
        }
    }

    public static RuntimeException a(Throwable th) throws Throwable {
        a(th, Error.class);
        a(th, RuntimeException.class);
        throw new RuntimeException(th);
    }
}
