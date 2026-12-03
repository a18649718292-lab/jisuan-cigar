package com.finogeeks.lib.applet.api.file;

import android.app.Application;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.d.filestore.RequestCacheManagerStore;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.RequestCache;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RequestCacheHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/api/file/RequestCacheHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/db/filestore/RequestCacheManagerStore;", "getRequestCacheManagerStore", "()Lcom/finogeeks/lib/applet/db/filestore/RequestCacheManagerStore;", "", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "handleAddCache", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "handleClearCaches", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "handleDeleteCache", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "handleDeleteCaches", "handleGetCache", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class RequestCacheHandler {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.e$a */
    /* JADX INFO: compiled from: RequestCacheHandler.kt */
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

    public RequestCacheHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final StoreManager b() {
        StoreManager.a aVar = StoreManager.n;
        Application application = this.a.getL().getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "host.activity.application");
        return StoreManager.a.a(aVar, application, false, 2, null);
    }

    public final String a(String event, JSONObject param) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String cacheId = param.optString("cacheId");
        RequestCacheManagerStore requestCacheManagerStoreA = a();
        Intrinsics.checkExpressionValueIsNotNull(cacheId, "cacheId");
        RequestCache requestCacheE = requestCacheManagerStoreA.e(cacheId);
        if (requestCacheE == null) {
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(event);
            jSONObjectApiOk.put("data", new JSONObject());
            String string = jSONObjectApiOk.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "apiOk(event).apply {\n   …t())\n        }.toString()");
            return string;
        }
        long createTime = requestCacheE.getCreateTime();
        long maxAge = requestCacheE.getMaxAge();
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cacheId", requestCacheE.getCacheId());
        jSONObject.put(c0.e, requestCacheE.getCreateTime());
        jSONObject.put("maxAge", requestCacheE.getMaxAge());
        jSONObject.put("ruleId", requestCacheE.getRuleId());
        boolean z = jCurrentTimeMillis > createTime + maxAge;
        FLog.d$default("RequestCacheModule", "isCacheExpired: " + z + " ;  cacheData: " + CommonKt.getGSon().toJson(requestCacheE), null, 4, null);
        JSONObject jSONObjectApiOk2 = CallbackHandlerKt.apiOk(event);
        if (!z) {
            jSONObject.put("data", requestCacheE.getData());
        }
        jSONObjectApiOk2.put("data", jSONObject);
        String string2 = jSONObjectApiOk2.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "apiOk(event).apply {\n   …  })\n        }.toString()");
        return string2;
    }

    public final void b(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("cacheIds");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String cacheId = jSONArrayOptJSONArray.optString(i);
                RequestCacheManagerStore requestCacheManagerStoreA = a();
                Intrinsics.checkExpressionValueIsNotNull(cacheId, "cacheId");
                requestCacheManagerStoreA.c(cacheId);
            }
        }
        callback.onSuccess(null);
    }

    public final void a(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString("data");
        if (strOptString == null || strOptString.length() == 0) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "data is invalid"));
            return;
        }
        String cacheId = param.optString("cacheId");
        long jOptLong = param.optLong(c0.e);
        long jOptLong2 = param.optLong("maxAge");
        String ruleId = param.optString("ruleId");
        Intrinsics.checkExpressionValueIsNotNull(cacheId, "cacheId");
        Intrinsics.checkExpressionValueIsNotNull(ruleId, "ruleId");
        a().c(new RequestCache(cacheId, jOptLong, jOptLong2, strOptString, ruleId));
        callback.onSuccess(null);
    }

    public final void a(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String cacheId = param.optString("cacheId");
        RequestCacheManagerStore requestCacheManagerStoreA = a();
        Intrinsics.checkExpressionValueIsNotNull(cacheId, "cacheId");
        requestCacheManagerStoreA.c(cacheId);
        callback.onSuccess(null);
    }

    public final void a(ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a().a();
        callback.onSuccess(null);
    }

    private final RequestCacheManagerStore a() {
        StoreManager storeManagerB = b();
        String apiServer = this.a.getC().getFinStoreConfig().getApiServer();
        String appId = this.a.getAppConfig().getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "host.appConfig.appId");
        return storeManagerB.b(apiServer, appId, this.a.getFinAppConfig().getUserId());
    }
}
