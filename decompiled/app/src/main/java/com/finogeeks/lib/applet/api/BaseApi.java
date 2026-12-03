package com.finogeeks.lib.applet.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseApi extends AbsApi {
    protected static final String TAG = "InnerApi";
    private final Context context;
    protected final Handler handler = new Handler(Looper.getMainLooper());

    public BaseApi(Context context) {
        this.context = context;
    }

    public Context getContext() {
        return this.context;
    }
}
