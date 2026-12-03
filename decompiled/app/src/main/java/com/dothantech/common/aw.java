package com.dothantech.common;

import android.os.Looper;

/* JADX INFO: compiled from: WorkThread.java */
/* JADX INFO: loaded from: classes.dex */
final class aw implements Runnable {
    private /* synthetic */ Looper a;

    aw(WorkThread workThread, Looper looper) {
        this.a = looper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.quit();
    }
}
