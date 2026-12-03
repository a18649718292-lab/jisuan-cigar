package com.finogeeks.lib.applet.sdk.api;

import android.app.Activity;
import com.finogeeks.lib.applet.p009page.view.webview.AppletWebChromeClient;
import com.finogeeks.lib.applet.p009page.view.webview.AppletWebViewClient;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAppletWebViewClientHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletWebViewClientHandler;", "", "()V", "getWebChromeClient", "Lcom/finogeeks/lib/applet/page/view/webview/AppletWebChromeClient;", q2.b, "Landroid/app/Activity;", "getWebViewClient", "Lcom/finogeeks/lib/applet/page/view/webview/AppletWebViewClient;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class IAppletWebViewClientHandler {
    public abstract AppletWebChromeClient getWebChromeClient(Activity activity);

    public abstract AppletWebViewClient getWebViewClient(Activity activity);
}
