package com.finogeeks.lib.applet.api.performance;

import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.network.embedded.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.w.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PerformanceModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\"\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\r\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u0012J!\u0010\u0013\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/api/performance/PerformanceModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "addPerformance", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "enablePerformanceObserver", "getPerformanceEntries", "(Lorg/json/JSONObject;)Ljava/lang/String;", "preloadWebView", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "setPerformanceBufferSize", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PerformanceModule extends SyncApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.w.a$a */
    /* JADX INFO: compiled from: PerformanceModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.w.a$b */
    /* JADX INFO: compiled from: PerformanceModule.kt */
    public static final class b extends TypeToken<List<? extends Performance>> {
        b() {
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformanceModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("performances");
        if (jSONArrayOptJSONArray == null) {
            if (iCallback != null) {
                iCallback.onFail();
                return;
            }
            return;
        }
        try {
            List performance = (List) CommonKt.getGSon().fromJson(jSONArrayOptJSONArray.toString(), new b().getType());
            Intrinsics.checkExpressionValueIsNotNull(performance, "performance");
            Iterator it = performance.iterator();
            while (it.hasNext()) {
                this.a.v().getPerformanceManager().addPerformance((Performance) it.next());
            }
            if (iCallback != null) {
                iCallback.onSuccess(null);
            }
        } catch (Exception e) {
            FLog.e("PerformanceModule", null, e);
            if (iCallback != null) {
                String localizedMessage = e.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "";
                }
                CallbackHandlerKt.fail(iCallback, localizedMessage);
            }
        }
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean(k.g);
        List<String> listA = q.a(jSONObject.optJSONArray("entryTypes"));
        if (listA == null) {
            listA = CollectionsKt.emptyList();
        }
        this.a.v().getPerformanceManager().enablePerformanceObserver(zOptBoolean, listA);
        if (iCallback != null) {
            iCallback.onSuccess(null);
        }
    }

    private final void c(JSONObject jSONObject, ICallback iCallback) {
        this.a.v().getPerformanceManager().setPerformanceBufferSize(jSONObject.optInt("size", 30));
        if (iCallback != null) {
            iCallback.onSuccess(null);
        }
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (Intrinsics.areEqual(event, "getPerformanceEntries")) {
            return a(param);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        int iHashCode = event.hashCode();
        if (iHashCode == -859225905) {
            if (event.equals("addPerformance")) {
                a(param, callback);
            }
        } else if (iHashCode == 171949423) {
            if (event.equals("setPerformanceBufferSize")) {
                c(param, callback);
            }
        } else {
            if (iHashCode != 987904432) {
                if (iHashCode == 1794428067 && event.equals("enablePerformanceObserver")) {
                    b(param, callback);
                    return;
                }
                return;
            }
            if (event.equals("preloadWebview")) {
                a(callback);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"addPerformance", "getPerformanceEntries", "enablePerformanceObserver", "setPerformanceBufferSize", "preloadWebview"};
    }

    private final String a(JSONObject jSONObject) {
        String name = jSONObject.optString("name");
        String entryType = jSONObject.optString("entryType");
        List<Performance> performanceList = this.a.v().getPerformanceManager().getPerformanceList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : performanceList) {
            Performance performance = (Performance) obj;
            if (!performance.isInnerEntry()) {
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                if (name.length() == 0 || Intrinsics.areEqual(performance.getName(), name)) {
                    Intrinsics.checkExpressionValueIsNotNull(entryType, "entryType");
                    if (entryType.length() == 0 || Intrinsics.areEqual(performance.getEntryType(), entryType)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        try {
            return "{\"data\":" + CommonKt.getGSon().toJson(arrayList) + '}';
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"data\":[]}";
        }
    }

    private final void a(ICallback iCallback) {
        this.a.v().getWebViewManager().a(this.a.getC(), AppConfig.HANDLE_WEB_VIEW_PRELOAD_MANUAL);
        if (iCallback != null) {
            iCallback.onSuccess(null);
        }
    }
}
