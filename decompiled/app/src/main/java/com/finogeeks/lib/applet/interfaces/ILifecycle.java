package com.finogeeks.lib.applet.interfaces;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public interface ILifecycle {
    void onActivityResult(int i, int i2, Intent intent, ICallback iCallback);

    void onCreate();

    void onDestroy();

    void onNewIntent(Intent intent);

    void onPause();

    void onResume();
}
