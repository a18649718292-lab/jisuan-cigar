package com.finogeeks.lib.applet.sdk.api;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppletConfigHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AppletConfigHandler;", "", "()V", "getJSSDKConfig", "", "json", "Lorg/json/JSONObject;", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler$IAppletCallback;", "getWebViewCookie", "", "", "appId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class AppletConfigHandler {
    public void getJSSDKConfig(JSONObject json, IAppletHandler.IAppletCallback callback) {
        Intrinsics.checkParameterIsNotNull(json, "json");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
    }

    public Map<String, String> getWebViewCookie(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return null;
    }
}
