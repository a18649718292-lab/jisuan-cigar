package com.finogeeks.lib.applet.interfaces;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigateDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001JT\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00100\u000fH&¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/NavigateDelegate;", "", "navigateToMiniProgram", "", f.X, "Landroid/content/Context;", "apiServer", "", "appId", "startParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "fromAppId", "navigator", "Lcom/finogeeks/lib/applet/interfaces/Navigator;", "callback", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface NavigateDelegate {
    void navigateToMiniProgram(Context context, String apiServer, String appId, FinAppInfo.StartParams startParams, String fromAppId, Navigator navigator, FinCallback<Map<String, Object>> callback);
}
