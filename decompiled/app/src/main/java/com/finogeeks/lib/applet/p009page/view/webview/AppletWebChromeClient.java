package com.finogeeks.lib.applet.p009page.view.webview;

import android.app.Activity;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletWebChromeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/AppletWebChromeClient;", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebChromeClient;", q2.b, "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class AppletWebChromeClient extends FinHTMLWebChromeClient {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletWebChromeClient(Activity activity) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }
}
