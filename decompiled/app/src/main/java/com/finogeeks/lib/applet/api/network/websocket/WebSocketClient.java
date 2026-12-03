package com.finogeeks.lib.applet.api.network.websocket;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.g0;
import com.finogeeks.lib.applet.f.c.h0;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.f.d.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.StethoWebSocketFactory;
import com.finogeeks.lib.applet.rest.FinAppletHostnameVerifier;
import com.finogeeks.lib.applet.utils.OkHttpUtil;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.r3;
import com.umeng.analytics.pro.bt;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebSocketClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002-.B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR#\u0010&\u001a\n !*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "socketId", "Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient$Callback;", "callback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient$Callback;)V", "", "code", "reason", "", "close", "(ILjava/lang/String;)Z", ImagesContract.URL, "Lorg/json/JSONObject;", "header", "", "protocols", "", "timeout", r3.J, "newWebSocket", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/util/List;JJ)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/externallib/okio/ByteString;", "data", "sendMessage", "(Lcom/finogeeks/lib/applet/externallib/okio/ByteString;)Z", "(Ljava/lang/String;)Z", "Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient$Callback;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "okHttpClient$delegate", "Lkotlin/Lazy;", "getOkHttpClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "okHttpClient", "Ljava/lang/String;", "getSocketId", "()Ljava/lang/String;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;", "webSocket", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebSocketClient {
    private final Lazy a;
    private g0 b;
    private final String c;
    private final a d;
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebSocketClient.class), "okHttpClient", "getOkHttpClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    public static final b l = new b(null);
    private static final b.a f = new b.a(1004, "open fail:_code:22_msg:Invalid argument", "连接异常-IP格式错误");
    private static final b.a g = new b.a(1004, "open fail: _code:113,_msg:No route to host", "连接异常-IP格式正确，但是IP无效");
    private static final b.a h = new b.a(1004, "open fail:_code:23,_msg:The total timed out", "连接异常-超时(IP对,端口错)");
    private static final b.a i = new b.a(1004, "open fail: _code:8,_msg:TLS handshake failed", "连接异常-SSL证书错误，wss格式不支持");
    private static final b.a j = new b.a(1006, "", "连接异常-服务器断连");
    private static final b.a k = new b.a(1006, "abnormal closure", "连接异常");

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.b$a */
    /* JADX INFO: compiled from: WebSocketClient.kt */
    public interface a {
        void a(String str);

        void a(String str, int i, String str2);

        void a(String str, f fVar);

        void a(String str, String str2);

        void a(String str, JSONObject jSONObject);

        void b(String str, int i, String str2);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.b$b */
    /* JADX INFO: compiled from: WebSocketClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient$Companion;", "", "()V", "CONNECT_EXCEPTION", "Lcom/finogeeks/lib/applet/api/network/websocket/WebSocketClient$Companion$WebSocketErr;", "CONNECT_NO_ROUTE_EXCEPTION", "ERR_CODE", "", "OTHER_EXCEPTION", "SERVER_SOCKET_EXCEPTION", "SSL_EXCEPTION", "TAG", "", "TIMEOUT_EXCEPTION", "convert", bt.aG, "", "WebSocketErr", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.b$b$a */
        /* JADX INFO: compiled from: WebSocketClient.kt */
        public static final class a {
            private final int a;
            private final String b;
            private final String c;

            public a(int i, String errMsg, String desc) {
                Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
                Intrinsics.checkParameterIsNotNull(desc, "desc");
                this.a = i;
                this.b = errMsg;
                this.c = desc;
            }

            public final int a() {
                return this.a;
            }

            public final String b() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.a == aVar.a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c);
            }

            public int hashCode() {
                int i = this.a * 31;
                String str = this.b;
                int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.c;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "WebSocketErr(errCode=" + this.a + ", errMsg=" + this.b + ", desc=" + this.c + ")";
            }
        }

        private b() {
        }

        public final a a(Throwable t) {
            String message;
            Intrinsics.checkParameterIsNotNull(t, "t");
            Boolean boolValueOf = null;
            if (t instanceof ConnectException) {
                Throwable cause = t.getCause();
                if (cause != null && (message = cause.getMessage()) != null) {
                    boolValueOf = Boolean.valueOf(StringsKt.contains$default((CharSequence) message, (CharSequence) "No route to host", false, 2, (Object) null));
                }
                return Intrinsics.areEqual((Object) boolValueOf, (Object) true) ? WebSocketClient.g : WebSocketClient.f;
            }
            if (t instanceof SocketTimeoutException) {
                return WebSocketClient.h;
            }
            if (t instanceof SSLException) {
                return WebSocketClient.i;
            }
            if (!(t instanceof SocketException)) {
                return WebSocketClient.k;
            }
            String message2 = t.getMessage();
            return Intrinsics.areEqual((Object) (message2 != null ? Boolean.valueOf(StringsKt.contains$default((CharSequence) message2, (CharSequence) "Connection reset", false, 2, (Object) null)) : null), (Object) true) ? WebSocketClient.j : WebSocketClient.k;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.b$d */
    /* JADX INFO: compiled from: WebSocketClient.kt */
    static final class d extends Lambda implements Function0<x> {
        final /* synthetic */ Host b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Host host) {
            super(0);
            this.b = host;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            x.b bVarA = new x.b().d(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).a(100L, TimeUnit.SECONDS);
            Intrinsics.checkExpressionValueIsNotNull(bVarA, "OkHttpClient.Builder()\n …ut(100, TimeUnit.SECONDS)");
            x.b bVarA2 = t.b(bVarA).a(new FinAppletHostnameVerifier(this.b, null, 2, null));
            if (this.b.getFinAppConfig().isIgnoreWebviewCertAuth()) {
                t.a(bVarA2);
            }
            return bVarA2.a();
        }
    }

    public WebSocketClient(Host host, String socketId, a callback) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.c = socketId;
        this.d = callback;
        this.a = LazyKt.lazy(new d(host));
    }

    private final x h() {
        Lazy lazy = this.a;
        KProperty kProperty = e[0];
        return (x) lazy.getValue();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final String a(String url, JSONObject jSONObject, List<String> list, long j2, long j3) {
        x okHttpClient;
        Intrinsics.checkParameterIsNotNull(url, "url");
        x.b bVarT = h().t();
        if (j2 > 0) {
            bVarT.a(j2, TimeUnit.MILLISECONDS);
            bVarT.c(j2, TimeUnit.MILLISECONDS);
            bVarT.d(j2, TimeUnit.MILLISECONDS);
        }
        if (j3 >= 0) {
            bVarT.b(j3, TimeUnit.MILLISECONDS);
        }
        if (bVarT != null) {
            okHttpClient = bVarT.a();
        } else {
            okHttpClient = h();
        }
        a0.a aVarB = new a0.a().b(url);
        if (jSONObject != null) {
            aVarB.a(s.a(OkHttpUtil.d.a(jSONObject)));
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            if (!arrayList.isEmpty()) {
                aVarB.a("Sec-WebSocket-Protocol", CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
            }
        }
        a0 request = aVarB.a();
        Intrinsics.checkExpressionValueIsNotNull(okHttpClient, "okHttpClient");
        StethoWebSocketFactory stethoWebSocketFactory = new StethoWebSocketFactory(okHttpClient);
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        this.b = stethoWebSocketFactory.a(request, new c());
        return null;
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.q.b$c */
    /* JADX INFO: compiled from: WebSocketClient.kt */
    public static final class c extends h0 {
        c() {
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, c0 response) throws JSONException {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(response, "response");
            FLog.d$default("WebSocketClient", "onOpen response=" + response, null, 4, null);
            s sVarQ = response.q();
            JSONObject jSONObject = new JSONObject();
            int iD = sVarQ.d();
            for (int i = 0; i < iD; i++) {
                jSONObject.put(sVarQ.a(i), sVarQ.b(i));
            }
            WebSocketClient.this.d.a(WebSocketClient.this.getC(), jSONObject);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void b(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.d$default("WebSocketClient", "onClosing code=" + i + ", reason=" + reason, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, String text) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(text, "text");
            FLog.d$default("WebSocketClient", "onMessage text=" + text, null, 4, null);
            WebSocketClient.this.d.a(WebSocketClient.this.getC(), text);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, f bytes) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(bytes, "bytes");
            FLog.d$default("WebSocketClient", "onMessage bytes=" + bytes, null, 4, null);
            WebSocketClient.this.d.a(WebSocketClient.this.getC(), bytes);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.d$default("WebSocketClient", "onClosed code=" + i + ", reason=" + reason, null, 4, null);
            WebSocketClient.this.d.b(WebSocketClient.this.getC(), i, reason);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, Throwable t, c0 c0Var) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(t, "t");
            StringBuilder sb = new StringBuilder("onFailure error=");
            sb.append(t);
            sb.append(", response=");
            sb.append(c0Var != null ? c0Var.toString() : null);
            FLog.d$default("WebSocketClient", sb.toString(), null, 4, null);
            b.a aVarA = WebSocketClient.l.a(t);
            if (aVarA.a() != 1004) {
                WebSocketClient.this.d.b(WebSocketClient.this.getC(), aVarA.a(), aVarA.b());
            } else {
                WebSocketClient.this.d.a(WebSocketClient.this.getC(), aVarA.a(), aVarA.b());
            }
            WebSocketClient.this.d.a(WebSocketClient.this.getC());
            FLog.d$default("WebSocketClient", "onFailure error= " + aVarA, null, 4, null);
        }
    }

    public final boolean a(int i2, String str) {
        g0 g0Var = this.b;
        if (g0Var != null) {
            return g0Var.a(i2, str);
        }
        return false;
    }

    public final boolean a(String data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        g0 g0Var = this.b;
        if (g0Var != null) {
            return g0Var.a(data);
        }
        return false;
    }

    public final boolean a(f data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        g0 g0Var = this.b;
        if (g0Var != null) {
            return g0Var.a(data);
        }
        return false;
    }
}
