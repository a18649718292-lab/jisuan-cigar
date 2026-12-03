package com.dothantech.view;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: DzHandler.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static Handler a;

    public static synchronized Handler a() {
        if (a == null) {
            a = new Handler(Looper.getMainLooper());
        }
        return a;
    }

    public static synchronized Handler a(Handler.Callback callback) {
        Looper looperMyLooper;
        looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        return new Handler(looperMyLooper, callback);
    }
}
