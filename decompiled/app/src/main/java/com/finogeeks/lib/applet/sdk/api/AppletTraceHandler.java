package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTraceHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AppletTraceHandler;", "", "()V", "requestUserAuthorization", "", f.X, "Landroid/content/Context;", "appId", "", "callback", "Lcom/finogeeks/lib/applet/sdk/api/AppletTraceHandler$Callback;", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class AppletTraceHandler {

    /* JADX INFO: compiled from: AppletTraceHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AppletTraceHandler$Callback;", "", "allowAuthorization", "", "allow", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface Callback {
        void allowAuthorization(boolean allow);
    }

    public void requestUserAuthorization(Context context, String appId, Callback callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        callback.allowAuthorization(false);
    }
}
