package com.finogeeks.lib.applet.api.openapi;

import android.content.Context;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.offlineweb.OfflineWebManager;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.c;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.sdk.api.IAppletToolManager;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DataReportModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/api/openapi/DataReportModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "reportApmMonitor", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "reportCustomData", "reportInternalData", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DataReportModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.d$a */
    /* JADX INFO: compiled from: DataReportModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataReportModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String lowerCase;
        if (q.a(jSONObject)) {
            iCallback.onFail();
            return;
        }
        String strOptString = jSONObject.optString("eventType");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            iCallback.onFail();
            return;
        }
        if (!Intrinsics.areEqual(strOptString, "ErrorType")) {
            return;
        }
        String strOptString2 = jSONObject.optString("eventName");
        if (strOptString2 == null || StringsKt.isBlank(strOptString2)) {
            iCallback.onFail();
            return;
        }
        long jOptLong = jSONObject.optLong("timestamp");
        if (jOptLong < 1) {
            jOptLong = System.currentTimeMillis();
        }
        long j = jOptLong;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
        FinAppInfo c = this.a.getC();
        Page pageR = this.a.r();
        String str = pageR != null ? pageR.K : null;
        if (str != null) {
            jSONObjectOptJSONObject.put("path", u.l(u.m(str)));
        }
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        String strA = c.a(context);
        if (strA == null) {
            lowerCase = "none";
        } else {
            lowerCase = strA.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        }
        jSONObjectOptJSONObject.put("net_name", lowerCase);
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String appId = c.getAppId();
        if (appId == null) {
            appId = "";
        }
        String appVersion = c.getAppVersion();
        Integer sequence = c.getSequence();
        Boolean boolIsGrayVersion = c.isGrayVersion();
        String frameworkVersion = c.getFrameworkVersion();
        String groupId = c.getGroupId();
        String apiServer = this.a.x().getApiServer();
        String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null;
        IEventRecorder.a.a(eventRecorder, appId, appVersion, sequence, boolIsGrayVersion, frameworkVersion, groupId, apiServer, EventKt.REPORT_EVENT_TYPE_JS_ERROR, strOptString2, j, string != null ? string : "", c.getFrom(), (IEventRecorder.c) null, 4096, (Object) null);
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        if (q.a(jSONObject)) {
            iCallback.onFail();
            return;
        }
        String strOptString = jSONObject.optString("eventId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            iCallback.onFail();
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("event_name", strOptString);
        long jOptLong = jSONObjectOptJSONObject.optLong("timestamp");
        if (jOptLong < 1) {
            jOptLong = System.currentTimeMillis();
        }
        long j = jOptLong;
        FinAppInfo c = this.a.getC();
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String appId = c.getAppId();
        if (appId == null) {
            appId = "";
        }
        String appVersion = c.getAppVersion();
        Integer sequence = c.getSequence();
        Boolean boolIsGrayVersion = c.isGrayVersion();
        String frameworkVersion = c.getFrameworkVersion();
        String groupId = c.getGroupId();
        String apiServer = this.a.x().getApiServer();
        String string = jSONObjectOptJSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "customData.toString()");
        IEventRecorder.a.a(eventRecorder, appId, appVersion, sequence, boolIsGrayVersion, frameworkVersion, groupId, apiServer, j, string, c.getFrom(), (IEventRecorder.c) null, 1024, (Object) null);
    }

    private final void c(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        OfflineWebManager b0;
        OfflineWebManager b1;
        OfflineWebManager b2;
        if (q.a(jSONObject)) {
            iCallback.onFail();
            return;
        }
        String strOptString = jSONObject.optString("eventId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            iCallback.onFail();
            return;
        }
        FinAppInfo c = this.a.getC();
        if (c.isOfflineWeb()) {
            Host host = this.a;
            if (host == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.AppHost");
            }
            AppHost appHost = (AppHost) host;
            String strOptString2 = jSONObject.optString("pagePath");
            String strOptString3 = jSONObject.optString("pageId");
            if (u.b((CharSequence) strOptString2) && (b2 = appHost.getB0()) != null) {
                b2.a(strOptString2);
            }
            if (u.b((CharSequence) strOptString3) && (b1 = appHost.getB0()) != null) {
                b1.b(strOptString3);
            }
            if (Intrinsics.areEqual(EventKt.REPORT_EVENT_TYPE_PAGE_SHOW, strOptString) && (b0 = appHost.getB0()) != null) {
                b0.a(System.currentTimeMillis());
            }
        }
        jSONObject.put("startType", this.a.getZ() ? EventKt.APPLET_START_TYPE_HOT : EventKt.APPLET_START_TYPE_COLD);
        IAppletToolManager appletToolManager = FinAppClient.INSTANCE.getAppletToolManager();
        String appId = c.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "appInfo.appId");
        appletToolManager.reportInternalEvent(appId, strOptString, jSONObject, c);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"reportApmMonitor", "reportEvent", "reportInternalEvent"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -746971728) {
            if (event.equals("reportApmMonitor")) {
                a(param, callback);
            }
        } else if (iHashCode == -270512698) {
            if (event.equals("reportEvent")) {
                b(param, callback);
            }
        } else if (iHashCode == 860182793 && event.equals("reportInternalEvent")) {
            c(param, callback);
        }
    }
}
