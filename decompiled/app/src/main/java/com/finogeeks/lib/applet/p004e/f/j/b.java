package com.finogeeks.lib.applet.p004e.f.j;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: AsyncPrettyPrinterExecutorHolder.java */
/* JADX INFO: loaded from: classes.dex */
final class b {
    private static ExecutorService a;

    public static void a() {
        if (a == null) {
            a = Executors.newCachedThreadPool();
        }
    }

    @Nullable
    public static ExecutorService b() {
        return a;
    }

    public static void c() {
        a.shutdown();
        a = null;
    }
}
