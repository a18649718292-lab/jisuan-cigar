package com.finogeeks.lib.applet.api.network.websocket;

import com.finogeeks.lib.applet.f.d.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.r3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebSocketManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007JB\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cJ\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0006\u0010!\u001a\u00020\"J\"\u0010#\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J \u0010%\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0007H\u0016J\u0018\u0010'\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010'\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0018\u0010*\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010+\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0016\u0010,\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\bJ\u0018\u0010.\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010(\u001a\u00020)J\u0018\u0010.\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006/"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketManager;", "Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient$Callback;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "closeSucceedSocketMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/finogeeks/lib/applet/api/network/websocket/ClosedBean;", "webSocketClients", "", "Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient;", "getWebSocketClients", "()Ljava/util/List;", "webSocketClients$delegate", "Lkotlin/Lazy;", "closeSocket", "socketId", "code", "", "reason", "createSocketTask", ImagesContract.URL, "header", "Lorg/json/JSONObject;", "protocols", "", "timeout", "", r3.J, "getCloseBean", "isClosedSuccess", "", "onDestroy", "", "onSocketClose", "onSocketCompleted", "onSocketError", "errMsg", "onSocketMessage", "data", "Lcom/finogeeks/lib/applet/externallib/okio/ByteString;", "onSocketOpen", "removeClosedInfo", "saveClosedInfo", "bean", "sendSocketMessage", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class WebSocketManager implements WebSocketClient.a {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebSocketManager.class), "webSocketClients", "getWebSocketClients()Ljava/util/List;"))};
    private final Lazy a;
    private ConcurrentHashMap<String, com.finogeeks.lib.applet.api.network.websocket.a> b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.c$a */
    /* JADX INFO: compiled from: WebSocketManager.kt */
    static final class a implements Runnable {
        final /* synthetic */ String c;

        a(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebSocketManager.this.d(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.c$b */
    /* JADX INFO: compiled from: WebSocketManager.kt */
    static final class b extends Lambda implements Function0<List<WebSocketClient>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<WebSocketClient> invoke() {
            return new ArrayList();
        }
    }

    public WebSocketManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.a = LazyKt.lazy(b.b);
        this.b = new ConcurrentHashMap<>();
    }

    private final com.finogeeks.lib.applet.api.network.websocket.a b(String str) {
        com.finogeeks.lib.applet.api.network.websocket.a aVar = this.b.get(str);
        return aVar != null ? aVar : new com.finogeeks.lib.applet.api.network.websocket.a(1000, "");
    }

    private final List<WebSocketClient> b() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (List) lazy.getValue();
    }

    private final boolean c(String str) {
        return this.b.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) {
        this.b.remove(str);
    }

    public final void a(String socketId, com.finogeeks.lib.applet.api.network.websocket.a bean) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(bean, "bean");
        this.b.put(socketId, bean);
    }

    public final String b(String socketId, String data) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WebSocketClient) next).getC(), socketId));
        WebSocketClient webSocketClient = (WebSocketClient) next;
        if (webSocketClient != null) {
            if (webSocketClient.a(data)) {
                return null;
            }
            return "failed to send";
        }
        return "WebSocket with socketId " + socketId + " does not exist";
    }

    public final String c(String socketId, int i, String str) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WebSocketClient) next).getC(), socketId));
        WebSocketClient webSocketClient = (WebSocketClient) next;
        if (webSocketClient != null) {
            b().remove(webSocketClient);
            if (webSocketClient.a(i, str)) {
                return null;
            }
            return "failed to close";
        }
        return "WebSocket with socketId " + socketId + " does not exist";
    }

    public final String a(String socketId, String url, JSONObject jSONObject, List<String> list, long j, long j2) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WebSocketClient) next).getC(), socketId));
        WebSocketClient webSocketClient = (WebSocketClient) next;
        if (webSocketClient == null) {
            webSocketClient = new WebSocketClient(this.c, socketId, this);
        } else {
            b().remove(webSocketClient);
            webSocketClient.a(1000, "close last webSocket(socketId=" + socketId + ") when createSocketTask");
        }
        WebSocketClient webSocketClient2 = webSocketClient;
        String strA = webSocketClient2.a(url, jSONObject, list, j, j2);
        if (strA != null) {
            return strA;
        }
        b().add(webSocketClient2);
        return null;
    }

    @Override // com.finogeeks.lib.applet.api.network.websocket.WebSocketClient.a
    public void a(String socketId, JSONObject header) throws JSONException {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(header, "header");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("socketId", socketId);
        jSONObject.put("header", header);
        HostBase.sendToServiceJSBridge$default(this.c, "onSocketOpen", jSONObject.toString(), null, null, 12, null);
    }

    @Override // com.finogeeks.lib.applet.api.network.websocket.WebSocketClient.a
    public void a(String socketId, int i, String errMsg) throws JSONException {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
        JSONObject jSONObjectPut = new JSONObject().put("errCode", i).put("errMsg", errMsg).put("socketId", socketId);
        if (c(socketId)) {
            return;
        }
        HostBase.sendToServiceJSBridge$default(this.c, "onSocketError", jSONObjectPut.toString(), null, null, 12, null);
    }

    @Override // com.finogeeks.lib.applet.api.network.websocket.WebSocketClient.a
    public void a(String socketId) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        this.c.getL().runOnUiThread(new a(socketId));
    }

    @Override // com.finogeeks.lib.applet.api.network.websocket.WebSocketClient.a
    public void a(String socketId, String data) throws JSONException {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("socketId", socketId);
        jSONObject.put("data", data);
        HostBase.sendToServiceJSBridge$default(this.c, "onSocketMessage", jSONObject.toString(), null, null, 12, null);
    }

    @Override // com.finogeeks.lib.applet.api.network.websocket.WebSocketClient.a
    public void a(String socketId, f data) throws JSONException {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("socketId", socketId);
        jSONObject.put("data", data.a());
        jSONObject.put("isBase64", true);
        HostBase.sendToServiceJSBridge$default(this.c, "onSocketMessage", jSONObject.toString(), null, null, 12, null);
    }

    public final void a() {
        Iterator<T> it = b().iterator();
        while (it.hasNext()) {
            ((WebSocketClient) it.next()).a(1000, "applet destroy");
        }
        b().clear();
        this.b.clear();
    }

    public final String b(String socketId, f data) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WebSocketClient) next).getC(), socketId));
        WebSocketClient webSocketClient = (WebSocketClient) next;
        if (webSocketClient != null) {
            if (webSocketClient.a(data)) {
                return null;
            }
            return "failed to send";
        }
        return "WebSocket with socketId " + socketId + " does not exist";
    }

    @Override // com.finogeeks.lib.applet.api.network.websocket.WebSocketClient.a
    public void b(String socketId, int i, String str) throws JSONException {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("socketId", socketId);
        if (c(socketId)) {
            com.finogeeks.lib.applet.api.network.websocket.a aVarB = b(socketId);
            jSONObject.put("code", aVarB.a());
            jSONObject.put("reason", aVarB.b());
        } else {
            jSONObject.put("code", i);
            jSONObject.put("reason", str);
        }
        HostBase.sendToServiceJSBridge$default(this.c, "onSocketClose", jSONObject.toString(), null, null, 12, null);
    }
}
