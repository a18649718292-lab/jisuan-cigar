package com.finogeeks.lib.applet.interfaces;

/* JADX INFO: loaded from: classes.dex */
public interface FinCallback<T> {
    void onError(int i, String str);

    void onProgress(int i, String str);

    void onSuccess(T t);
}
