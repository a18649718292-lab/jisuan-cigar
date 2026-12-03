package com.finogeeks.lib.applet.api.network.websocket;

import android.util.Base64;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.f.d.f;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.i.domain.b;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.r3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebSocketModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "closeSocket", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "createSocketTask", "sendSocketMessage", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketManager;", "webSocketManager", "Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketManager;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebSocketModule extends BaseApi {
    private WebSocketManager a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.d$a */
    /* JADX INFO: compiled from: WebSocketModule.kt */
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
    public WebSocketModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        String socketId = jSONObject.optString("socketId");
        int iOptInt = jSONObject.optInt("code", 1000);
        if (iOptInt != 1000 && (3000 > iOptInt || 4999 < iOptInt)) {
            CallbackHandlerKt.fail(iCallback, "closeSocket:fail wcwss invalid code, the code must be either 1000, or between 3000 and 4999");
            return;
        }
        String reason = jSONObject.optString("reason");
        WebSocketManager webSocketManager = this.a;
        if (webSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webSocketManager");
        }
        Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
        String strC = webSocketManager.c(socketId, iOptInt, reason);
        if (strC != null) {
            CallbackHandlerKt.fail(iCallback, strC);
            return;
        }
        WebSocketManager webSocketManager2 = this.a;
        if (webSocketManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webSocketManager");
        }
        Intrinsics.checkExpressionValueIsNotNull(reason, "reason");
        webSocketManager2.a(socketId, new com.finogeeks.lib.applet.api.network.websocket.a(iOptInt, reason));
        iCallback.onSuccess(null);
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        DomainChecker domainChecker = this.b.v().getDomainChecker();
        if (domainChecker == null) {
            iCallback.onFail();
            return;
        }
        String url = jSONObject.optString(ImagesContract.URL);
        if (!u.e(url)) {
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            CallbackHandlerKt.illegalDomain(iCallback, url);
            return;
        }
        b bVarD = domainChecker.d(url);
        if (!bVarD.b()) {
            CallbackHandlerKt.illegalDomain(iCallback, "createSocketTask", bVarD);
            return;
        }
        String socketId = jSONObject.optString("socketId");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        String strA = RefererUtil.a(this.b.getC());
        if (strA.length() > 0) {
            jSONObject2.put("Referer", strA);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("protocols");
        long jCoerceAtLeast = RangesKt.coerceAtLeast(jSONObject.optLong(r3.J, 20000L), 0L);
        long jOptLong = jSONObject.optLong("timeout", 60000L);
        long j = jOptLong > 0 ? jOptLong : 60000L;
        try {
            WebSocketManager webSocketManager = this.a;
            if (webSocketManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webSocketManager");
            }
            Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            String strA2 = webSocketManager.a(socketId, url, jSONObject2, q.a(jSONArrayOptJSONArray), j, jCoerceAtLeast);
            if (strA2 == null) {
                iCallback.onSuccess(null);
            } else {
                CallbackHandlerKt.fail(iCallback, strA2);
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CallbackHandlerKt.fail(iCallback, message);
        }
    }

    private final void c(JSONObject jSONObject, ICallback iCallback) {
        String strB;
        String socketId = jSONObject.optString("socketId");
        String data = jSONObject.optString("data");
        if (jSONObject.optBoolean("isBase64")) {
            byte[] bArrDecode = Base64.decode(data, 0);
            WebSocketManager webSocketManager = this.a;
            if (webSocketManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webSocketManager");
            }
            Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
            f fVarA = f.a(bArrDecode, 0, bArrDecode.length);
            Intrinsics.checkExpressionValueIsNotNull(fVarA, "ByteString.of(base64, 0, base64.size)");
            strB = webSocketManager.b(socketId, fVarA);
        } else {
            WebSocketManager webSocketManager2 = this.a;
            if (webSocketManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webSocketManager");
            }
            Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            strB = webSocketManager2.b(socketId, data);
        }
        if (strB == null) {
            iCallback.onSuccess(null);
        } else {
            CallbackHandlerKt.fail(iCallback, strB);
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("WebSocketModule", "invoke event:" + event + ", param:" + param, null, 4, null);
        if (this.a == null) {
            this.a = new WebSocketManager(this.b);
        }
        int iHashCode = event.hashCode();
        if (iHashCode == -1734959508) {
            if (event.equals("sendSocketMessage")) {
                c(param, callback);
            }
        } else if (iHashCode == 167939979) {
            if (event.equals("closeSocket")) {
                a(param, callback);
            }
        } else if (iHashCode == 1856784820 && event.equals("createSocketTask")) {
            b(param, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        WebSocketManager webSocketManager = this.a;
        if (webSocketManager != null) {
            if (webSocketManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webSocketManager");
            }
            webSocketManager.a();
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"createSocketTask", "closeSocket", "sendSocketMessage"};
    }
}
