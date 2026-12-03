package com.finogeeks.lib.applet.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface LifecycleObserver {
    void onCreate();

    void onDestroy();

    void onPause();

    void onResume();

    void onStart();

    void onStop();
}
