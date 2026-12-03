package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import android.graphics.Bitmap;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.model.PrivacyInfo;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAppletProcessApiManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001'J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH&J(\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bH&J\u001a\u0010\u000e\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u0013\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0005H&J\u001e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH&J\u0018\u0010\u001c\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H&¨\u0006("}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager;", "", "callInMainProcess", "", "name", "", "params", "callback", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "captureAppletPicture", "appId", "snapShotWholePage", "", "Landroid/graphics/Bitmap;", "changMoreMenuRedDotVisibility", "visible", "getAppletInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getCurrentAppletId", "getCurrentWebViewURL", "getCurrentWebViewUserAgent", "getFinFileAbsolutePath", "finFilePath", "getPrivacyInfo", f.X, "Landroid/content/Context;", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/model/PrivacyInfo;", "reloadCurrentWebView", "sendCustomEvent", "setAppletProcessHandler", "appletProcessHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessHandler;", "setMainProcessCallHandler", "mainProcessCallHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager$MainProcessCallHandler;", "updateFloatWindowConfig", "floatWindowConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$FloatWindowConfig;", "MainProcessCallHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAppletProcessApiManager {

    /* JADX INFO: compiled from: IAppletProcessApiManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager$MainProcessCallHandler;", "", "onMainProcessCall", "", "name", "", "params", "callback", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface MainProcessCallHandler {
        void onMainProcessCall(String name, String params, FinCallback<String> callback);
    }

    void callInMainProcess(String name, String params, FinCallback<String> callback);

    void captureAppletPicture(String appId, boolean snapShotWholePage, FinCallback<Bitmap> callback);

    void changMoreMenuRedDotVisibility(String appId, boolean visible);

    FinAppInfo getAppletInfo();

    String getCurrentAppletId();

    void getCurrentWebViewURL(FinCallback<String> callback);

    void getCurrentWebViewUserAgent(FinCallback<String> callback);

    String getFinFileAbsolutePath(String finFilePath);

    void getPrivacyInfo(Context context, FinSimpleCallback<PrivacyInfo> callback);

    void reloadCurrentWebView(FinCallback<Object> callback);

    void sendCustomEvent(String params);

    void setAppletProcessHandler(IAppletProcessHandler appletProcessHandler);

    void setMainProcessCallHandler(MainProcessCallHandler mainProcessCallHandler);

    void updateFloatWindowConfig(FinAppConfig.UIConfig.FloatWindowConfig floatWindowConfig);
}
