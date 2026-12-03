package com.dothantech.common;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import com.dothantech.view.DzWindow;

/* JADX INFO: compiled from: DzCrashHandler.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Thread.UncaughtExceptionHandler {
    private a a;
    private boolean b;
    private boolean c;

    /* JADX INFO: compiled from: DzCrashHandler.java */
    public interface a {
    }

    public n() {
        this(null, false, true);
    }

    private n(a aVar, boolean z, boolean z2) {
        this.a = aVar;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            Throwable thA = a(th);
            thA.printStackTrace();
            String strA = com.dothantech.view.b.a(au.a.x, ag.a(), Build.MODEL + "@" + Build.MANUFACTURER, Build.VERSION.SDK, Build.VERSION.RELEASE, com.dothantech.common.a.b(true), thread.toString(), b(thA), com.dothantech.view.b.a(au.a.E));
            if (this.a != null) {
                com.dothantech.common.a.a("DzCrashInfo.bin", strA);
            } else {
                try {
                    ((ClipboardManager) DzWindow.getMainActivity().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", strA));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (this.b) {
                new o(this, com.dothantech.view.b.a(au.a.y, ag.a(), com.dothantech.view.b.a(au.a.E), com.dothantech.common.a.b(true), Build.MODEL + "@" + Build.MANUFACTURER, Build.VERSION.RELEASE, thA.toString())).start();
                Thread.sleep(4500L);
            }
            if (this.c) {
                com.dothantech.common.a.n();
            }
        } catch (Throwable unused) {
            com.dothantech.common.a.n();
        }
    }

    private static Throwable a(Throwable th) {
        if (th == null) {
            return null;
        }
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    private static String b(Throwable th) {
        Throwable thA = a(th);
        StringBuilder sb = new StringBuilder();
        sb.append("\n" + thA.toString() + "\n");
        StackTraceElement[] stackTrace = thA.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString() + "\n");
            }
        }
        return sb.toString();
    }

    public static void a(a aVar) {
        Thread.setDefaultUncaughtExceptionHandler(new n(null, true, true));
    }
}
