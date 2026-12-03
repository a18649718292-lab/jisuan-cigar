package com.finogeeks.lib.applet.api.network;

import android.app.Application;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.d.filestore.BackgroundFetchStore;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.BackgroundFetchData;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: BackgroundFetchHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0010J%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/BackgroundFetchHandler;", "", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "getBackgroundFetchData", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/db/filestore/BackgroundFetchStore;", "getBackgroundFetchStore", "()Lcom/finogeeks/lib/applet/db/filestore/BackgroundFetchStore;", "getBackgroundFetchToken", "setBackgroundFetchToken", "Landroid/app/Application;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundFetchHandler {
    private final Application a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.d$a */
    /* JADX INFO: compiled from: BackgroundFetchHandler.kt */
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

    public BackgroundFetchHandler(Application application, Host host) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = application;
        this.b = host;
    }

    private final BackgroundFetchStore a() {
        String apiServer = this.b.getC().getFinStoreConfig().getApiServer();
        String appId = this.b.getAppConfig().getAppId();
        String userId = this.b.getFinAppConfig().getUserId();
        FLog.d$default("BackgroundFetchHandler", "getBackgroundFetchStore: apiUrl: " + apiServer + " ; appId: " + appId + " ; userId: " + userId, null, 4, null);
        StoreManager storeManagerB = b();
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        return storeManagerB.a(apiServer, appId, userId);
    }

    private final StoreManager b() {
        return StoreManager.a.a(StoreManager.n, this.a, false, 2, null);
    }

    public final void c(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString(BackgroundFetchData.TOKEN);
        if (strOptString == null || strOptString.length() == 0) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "token is invalid"));
            return;
        }
        a().c(new BackgroundFetchData(BackgroundFetchData.TOKEN, null, strOptString, 0L, 10, null));
        callback.onSuccess(null);
    }

    public final void b(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        BackgroundFetchData backgroundFetchDataE = a().e(BackgroundFetchData.TOKEN);
        String token = backgroundFetchDataE != null ? backgroundFetchDataE.getToken() : null;
        if (token == null || token.length() == 0) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "token not found"));
            return;
        }
        JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(event);
        jSONObjectApiOk.put(BackgroundFetchData.TOKEN, backgroundFetchDataE != null ? backgroundFetchDataE.getToken() : null);
        callback.onSuccess(jSONObjectApiOk);
    }

    public final void a(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString("fetchType");
        if (Intrinsics.areEqual(strOptString, BackgroundFetchData.PERIODIC) || Intrinsics.areEqual(strOptString, BackgroundFetchData.PRE)) {
            BackgroundFetchData backgroundFetchDataE = a().e(strOptString);
            String fetchedData = backgroundFetchDataE != null ? backgroundFetchDataE.getFetchedData() : null;
            if (fetchedData == null || fetchedData.length() == 0) {
                callback.onFail(CallbackHandlerKt.apiFail(event, "data not found"));
                return;
            }
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(event);
            FinAppInfo.StartParams startParams = this.b.v().getStartParams();
            jSONObjectApiOk.put("fetchedData", backgroundFetchDataE != null ? backgroundFetchDataE.getFetchedData() : null);
            jSONObjectApiOk.put("timeStamp", backgroundFetchDataE != null ? Long.valueOf(backgroundFetchDataE.getTimeStamp()) : null);
            jSONObjectApiOk.put("path", startParams != null ? startParams.pageURL : null);
            jSONObjectApiOk.put(SearchIntents.EXTRA_QUERY, startParams != null ? startParams.launchParams : null);
            jSONObjectApiOk.put(com.umeng.ccg.a.j, startParams != null ? startParams.scene : null);
            callback.onSuccess(jSONObjectApiOk);
            return;
        }
        callback.onFail(CallbackHandlerKt.apiFail(event, "invalid fetchType"));
    }
}
