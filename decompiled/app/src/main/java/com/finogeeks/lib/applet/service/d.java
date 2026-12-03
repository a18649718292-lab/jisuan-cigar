package com.finogeeks.lib.applet.service;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.eclipsesource.v8.V8;
import com.finogeeks.lib.applet.canvas.FinCanvasManager;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.actions.SearchIntents;
import com.google.gson.JsonElement;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InjectJSToWindow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001aq\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u001c\u001a\u0018\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\"\u001aw\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010$\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010%¨\u0006&"}, d2 = {"createAccountInfo", "Lorg/json/JSONObject;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "createUserInfoExt", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "getInjectToWindowJS", "", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "isUseNativeLiveComponent", "", "tcValue", "pageCountLimit", "", "isEnableAppletDebug", "startParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "menuButtonBoundingClientRect", "userInfoExt", "accountInfo", "isSupportTextAreaLineHeight", "(Landroid/content/Context;ZLjava/lang/String;IZLcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Lcom/finogeeks/lib/applet/config/AppConfig;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/Boolean;)Ljava/lang/String;", "getInjectToWindowJSForH5", "externalH5", "(ZLjava/lang/Integer;)Ljava/lang/String;", "getLaunchParamsForWindow", "params", "injectJSIntoJ2V8Window", "", "v8", "Lcom/eclipsesource/v8/V8;", "injectJSToWindow", "html", "(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;IZLcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Lcom/finogeeks/lib/applet/config/AppConfig;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/Boolean;)Ljava/lang/String;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class d {

    /* JADX INFO: compiled from: InjectJSToWindow.kt */
    static final class a extends Lambda implements Function1<String, String> {
        final /* synthetic */ AppConfig b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AppConfig appConfig) {
            super(1);
            this.b = appConfig;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            String rootPath = this.b.getRootPath();
            Intrinsics.checkExpressionValueIsNotNull(rootPath, "appConfig.rootPath");
            return rootPath;
        }
    }

    public static final String a(Context context, String html, boolean z, String str, int i, boolean z2, FinAppInfo.StartParams startParams, AppConfig appConfig, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Boolean bool) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(html, "html");
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        return StringsKt.replaceFirst$default(html, "<head>", "<head>\n  " + ("<script>" + a(context, z, str, i, z2, startParams, appConfig, jSONObject, jSONObject2, jSONObject3, bool) + "</script>"), false, 4, (Object) null);
    }

    private static final String a(Context context, boolean z, String str, int i, boolean z2, FinAppInfo.StartParams startParams, AppConfig appConfig, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Boolean bool) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("window.__fcjs_liveComponetUseNative = true; ");
        }
        if (str != null && !StringsKt.isBlank(str)) {
            sb.append("window.isSupportFinclipTongceng = " + str + "; ");
        }
        String string = com.finogeeks.lib.applet.modules.common.c.a(com.finogeeks.lib.applet.modules.common.c.b(context)).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "getWeakNetworkInfo(currentStatus).toString()");
        sb.append("window.__fcjs_user_data_path ='finfile://usr'; window.isSupportFinclipWebsocket='true'; ");
        sb.append("window.__enableDebug = " + z2 + "; ");
        sb.append("window.__fcjs_environment = 'miniprogram'; window.__fcjs_viewBase64ToTempFilePath = true; ");
        sb.append("window._launchOption = " + a(startParams, appConfig) + "; ");
        sb.append("window.__pageCountLimit = " + i + "; ");
        sb.append("window.__networkStatus = " + string + "; ");
        if ((context instanceof FinAppHomeActivity) && !((FinAppHomeActivity) context).isDestroyed()) {
            sb.append("window.isNewCanvasSupported = '" + FinCanvasManager.f.a((Activity) context).getB() + "';");
        }
        if (jSONObject != null) {
            sb.append("__fcjs_menuButtonBoundingClientRect = " + jSONObject + "; ");
        }
        if (jSONObject2 != null) {
            sb.append("window.__ext_user_info = " + jSONObject2 + "; ");
        }
        if (jSONObject3 != null) {
            sb.append("window.__accountInfo = " + jSONObject3 + "; ");
        }
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            sb.append("window.isSupportTextAreaLineHeight = true; ");
        }
        String string2 = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "builder.toString()");
        FLog.d$default("InjectJSToWindow", "script:" + string2, null, 4, null);
        return string2;
    }

    public static final String a(FinAppInfo.StartParams startParams, AppConfig appConfig) throws JSONException {
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        JSONObject jSONObject = new JSONObject();
        if (startParams == null) {
            String rootPath = appConfig.getRootPath();
            Intrinsics.checkExpressionValueIsNotNull(rootPath, "appConfig.rootPath");
            jSONObject.put("path", StringsKt.removeSuffix(rootPath, (CharSequence) ".html"));
            String string = jSONObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "json.toString()");
            return string;
        }
        jSONObject.put("path", StringsKt.removeSuffix(u.a(startParams.pageURL, new a(appConfig)), (CharSequence) ".html"));
        String str = startParams.launchParams;
        if (str != null && !StringsKt.isBlank(str)) {
            String str2 = startParams.launchParams;
            Intrinsics.checkExpressionValueIsNotNull(str2, "params.launchParams");
            Object[] array = new Regex(ContainerUtils.FIELD_DELIMITER).split(str2, 0).toArray(new String[0]);
            if (array != null) {
                JSONObject jSONObject2 = new JSONObject();
                for (String str3 : (String[]) array) {
                    if (StringsKt.indexOf$default((CharSequence) str3, "=", 0, false, 6, (Object) null) > 0) {
                        List<String> listSplit = new Regex("=").split(str3, 0);
                        jSONObject2.put(listSplit.get(0), listSplit.get(1));
                    }
                }
                jSONObject.put(SearchIntents.EXTRA_QUERY, jSONObject2);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        JsonElement jsonElement = startParams.referrerInfo;
        if (jsonElement != null) {
            jSONObject.put("referrerInfo", jsonElement);
        }
        String string2 = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "json.toString()");
        return string2;
    }

    public static final void a(Host host, V8 v8) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        FragmentActivity f0 = host.getL();
        v8.add("__fcjs_user_data_path", "finfile://usr");
        v8.add("isSupportFinclipWebsocket", "true");
        v8.add("__pageCountLimit", host.getFinAppConfig().getPageCountLimit());
        v8.add("__enableDebug", com.finogeeks.lib.applet.i.a.c.a(f0, host.getFinAppConfig(), host.getC()));
        v8.add("_launchOption", a(host.v().getStartParams(), host.getAppConfig()));
        String string = com.finogeeks.lib.applet.modules.common.c.a(com.finogeeks.lib.applet.modules.common.c.b(f0)).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "getWeakNetworkInfo(currentStatus).toString()");
        v8.add("__networkStatus", string);
        if (!f0.isDestroyed()) {
            v8.add("isNewCanvasSupported", FinCanvasManager.f.a(f0).getB());
        }
        if (host instanceof AppHost) {
            MeasureManager c0 = ((AppHost) host).getC0();
            JSONObject jSONObjectC = c0 != null ? c0.c() : null;
            if (jSONObjectC != null) {
                v8.add("__fcjs_menuButtonBoundingClientRect", jSONObjectC.toString());
            }
        }
        v8.add("__ext_user_info", a(host).toString());
        v8.add("__accountInfo", a(host.getC()).toString());
    }

    public static final String a(boolean z, Integer num) {
        StringBuilder sb = new StringBuilder("javascript:window.__fcjs_environment = 'miniprogram'; javascript:if(!window.FinChatJSBridge) { window.FinChatJSBridge = {subscribeHandler: function() {}}}; ");
        if (z) {
            sb.append("javascript:window.__fcjs_user_data_path = 'finfile://usr'; ");
            sb.append("javascript:window.__pageCountLimit = " + num + "; ");
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
        StringBuilder sb2 = new StringBuilder("script(");
        sb2.append(z ? "external " : "");
        sb2.append("h5):");
        sb2.append(string);
        FLog.d$default("InjectJSToWindow", sb2.toString(), null, 4, null);
        return string;
    }

    public static final JSONObject a(Host host) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        JSONObject jSONObject = new JSONObject();
        String userId = host.getFinAppConfig().getUserId();
        String phone = host.getFinAppConfig().getPhone();
        String apiServer = host.x().getApiServer();
        String channel = host.getFinAppConfig().getChannel();
        jSONObject.put("apiServer", apiServer);
        jSONObject.put("appId", host.getAppId());
        if (u.b((CharSequence) userId)) {
            jSONObject.put("userId", userId);
        }
        if (u.b((CharSequence) phone)) {
            jSONObject.put("phone", phone);
        }
        if (u.b((CharSequence) channel)) {
            jSONObject.put("channel", channel);
        } else {
            jSONObject.put("channel", host.getL().getPackageName());
        }
        return jSONObject;
    }

    public static final JSONObject a(FinAppInfo finAppInfo) throws JSONException {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", finAppInfo.getAppId());
        jSONObject.put("nickname", finAppInfo.getAppTitle());
        jSONObject.put("icon", finAppInfo.getAppAvatar());
        return jSONObject;
    }
}
