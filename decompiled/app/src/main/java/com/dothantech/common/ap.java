package com.dothantech.common;

import android.widget.Toast;

/* JADX INFO: compiled from: DzToast.java */
/* JADX INFO: loaded from: classes.dex */
final class ap implements Runnable {
    private /* synthetic */ Toast a;

    ap(Toast toast) {
        this.a = toast;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a == ao.b) {
            this.a.show();
        }
    }
}
