package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.auth.constant.AuthEnum;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAuthRequestHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\fJ(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAuthRequestHandler;", "", "onAuthRequest", "", f.X, "Landroid/content/Context;", Performance.EntryName.APP_INFO, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "auth", "Lcom/finogeeks/lib/applet/modules/auth/constant/AuthEnum;", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IAuthRequestHandler$IAuthRequestCallback;", "IAuthRequestCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAuthRequestHandler {

    /* JADX INFO: compiled from: IAuthRequestHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAuthRequestHandler$IAuthRequestCallback;", "", "allowAuthRequest", "", "preAllow", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface IAuthRequestCallback {
        void allowAuthRequest(boolean preAllow);
    }

    void onAuthRequest(Context context, FinAppInfo appInfo, AuthEnum auth, IAuthRequestCallback callback);
}
