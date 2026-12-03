package com.finogeeks.lib.applet.p009page.view.webview;

import android.app.Activity;
import com.finogeeks.lib.applet.sdk.api.IAppletWebViewClientHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultAppletWebViewClientHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends IAppletWebViewClientHandler {
    @Override // com.finogeeks.lib.applet.sdk.api.IAppletWebViewClientHandler
    public AppletWebChromeClient getWebChromeClient(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        return new AppletWebChromeClient(activity);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletWebViewClientHandler
    public AppletWebViewClient getWebViewClient(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        return new AppletWebViewClient();
    }
}
