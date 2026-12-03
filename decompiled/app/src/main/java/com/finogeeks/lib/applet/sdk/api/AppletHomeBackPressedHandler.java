package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletHomeBackPressedHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AppletHomeBackPressedHandler;", "", "()V", "onAppletHomeBackPressed", "", f.X, "Landroid/content/Context;", "appId", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class AppletHomeBackPressedHandler {
    public boolean onAppletHomeBackPressed(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return false;
    }
}
