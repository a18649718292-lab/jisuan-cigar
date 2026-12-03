package com.finogeeks.lib.applet.sdk.api;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuItem;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionConfig;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: IAppletHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001#J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0016\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0017H&J\u001e\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H'J<\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\"\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler;", "", "chooseAvatar", "", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler$IAppletCallback;", "contact", "", "json", "Lorg/json/JSONObject;", "feedback", "bundle", "Landroid/os/Bundle;", "getGrayAppletVersionConfigs", "", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionConfig;", "appId", "", "getJSSDKConfig", "getPhoneNumber", "getRegisteredMoreMenuItems", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", "getUserInfo", "", "getWebViewCookie", "launchApp", "appParameter", "onNavigationBarCloseButtonClicked", "onRegisteredMoreMenuItemClicked", "path", "menuItemId", Performance.EntryName.APP_INFO, "bitmap", "Landroid/graphics/Bitmap;", "shareAppMessage", "IAppletCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAppletHandler {

    /* JADX INFO: compiled from: IAppletHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0014\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler$IAppletCallback;", "", "onCancel", "", "onFailure", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "Lorg/json/JSONObject;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface IAppletCallback {

        /* JADX INFO: compiled from: IAppletHandler.kt */
        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
        public static final class DefaultImpls {
            public static /* synthetic */ void onSuccess$default(IAppletCallback iAppletCallback, JSONObject jSONObject, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
                }
                if ((i & 1) != 0) {
                    jSONObject = null;
                }
                iAppletCallback.onSuccess(jSONObject);
            }
        }

        void onCancel();

        void onFailure();

        void onSuccess(JSONObject result);
    }

    void chooseAvatar(IAppletCallback callback);

    boolean contact(JSONObject json);

    boolean feedback(Bundle bundle);

    List<GrayAppletVersionConfig> getGrayAppletVersionConfigs(String appId);

    void getJSSDKConfig(JSONObject json, IAppletCallback callback);

    void getPhoneNumber(IAppletCallback callback);

    List<MoreMenuItem> getRegisteredMoreMenuItems(String appId);

    Map<String, String> getUserInfo();

    Map<String, String> getWebViewCookie(String appId);

    boolean launchApp(String appParameter);

    @Deprecated(message = "Use IAppletLifecycleObserver.onClose() instead.")
    void onNavigationBarCloseButtonClicked(String appId);

    void onRegisteredMoreMenuItemClicked(String appId, String path, String menuItemId, String appInfo, Bitmap bitmap, IAppletCallback callback);

    void shareAppMessage(String appInfo, Bitmap bitmap, IAppletCallback callback);
}
