package com.dothantech.common;

import android.os.Looper;

/* JADX INFO: compiled from: DzCrashHandler.java */
/* JADX INFO: loaded from: classes.dex */
final class o extends Thread {
    private /* synthetic */ String a;

    o(n nVar, String str) {
        this.a = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Looper.prepare();
        ao.a((CharSequence) this.a);
        Looper.loop();
    }
}
