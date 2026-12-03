package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class j3 implements d1 {
    public static final String g = "OkReqTsk";
    public q7 a;
    public t6 b;
    public h1.d c;
    public boolean d;
    public volatile boolean e;
    public z2 f;

    public j3(q7 q7Var) {
        this.a = q7Var;
    }

    private h1.f<ResponseBody> a(v7 v7Var) {
        w7 w7VarS = v7Var.s();
        String strA = v7Var.y().a(x0.KEY_CONTENT_TYPE);
        f1 f1VarBuild = null;
        o7 o7VarB = strA != null ? o7.b(strA) : null;
        if (w7VarS != null) {
            f1.b bVarCharSet = new f1.b().inputStream(w7VarS.s()).contentLength(w7VarS.v()).charSet(o7VarB != null ? o7VarB.a() : null);
            if (strA == null) {
                strA = "";
            }
            f1VarBuild = bVarCharSet.contentType(strA).build();
        }
        u0.b bVar = new u0.b();
        if (f1VarBuild != null) {
            bVar.body(new h1.g(f1VarBuild));
        }
        bVar.headers(a(v7Var.y())).code(v7Var.w()).message(v7Var.B()).url(v7Var.H().k().toString());
        return new h1.f<>(bVar.build());
    }

    private q7 a(h1.d dVar) {
        return b(dVar).a();
    }

    private Map<String, List<String>> a(j7 j7Var) {
        Headers.Builder builder = new Headers.Builder();
        int iD = j7Var.d();
        for (int i = 0; i < iD; i++) {
            builder.addLenient(j7Var.a(i), j7Var.b(i));
        }
        return builder.build().toMultimap();
    }

    private q7.c b(h1.d dVar) {
        return this.a.u().b(dVar.getNetConfig().getConnectTimeout(), TimeUnit.MILLISECONDS).f(dVar.getNetConfig().getReadTimeout(), TimeUnit.MILLISECONDS).e(dVar.getNetConfig().getPingInterval(), TimeUnit.MILLISECONDS).g(dVar.getNetConfig().getWriteTimeout(), TimeUnit.MILLISECONDS).c(dVar.getNetConfig().getConcurrentConnectDelay(), TimeUnit.MILLISECONDS).d(dVar.getNetConfig().getFirstIpv6ConcurrentConnectDelay(), TimeUnit.MILLISECONDS);
    }

    private q7 c(h1.d dVar) {
        int pingInterval = dVar.getNetConfig().getPingInterval();
        Logger.d(g, "enableDynamicPing:" + dVar.getNetConfig().enableDynamicPing());
        if (dVar.getNetConfig().enableDynamicPing() == 2) {
            pingInterval = r3.PING_TYPE_LOWER_CONSUMPTION_TIME;
        }
        return b(dVar).e(pingInterval, TimeUnit.MILLISECONDS).a(o3.getWebSocketEventFactory()).a();
    }

    @Override // com.huawei.hms.network.embedded.d1
    public void cancel() {
        this.e = true;
        t6 t6Var = this.b;
        if (t6Var != null) {
            t6Var.cancel();
        }
    }

    @Override // com.huawei.hms.network.embedded.d1
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public d1 m241clone() {
        return new j3(this.a);
    }

    @Override // com.huawei.hms.network.embedded.d1
    public h1.f<ResponseBody> execute(h1.d dVar, WebSocket webSocket) throws IOException {
        a4 a4Var;
        synchronized (this) {
            if (this.d) {
                throw new IllegalStateException("Already executed.");
            }
            this.d = true;
        }
        if (this.e && webSocket == null) {
            throw t0.a("Canceled");
        }
        this.c = dVar;
        t7.a aVar = new t7.a();
        String method = dVar.getMethod();
        if (dVar.getBody() != null) {
            if ("GET".equals(method)) {
                method = "POST";
            } else if (!j9.b(method)) {
                throw new ProtocolException(method + " does not support writing");
            }
            a4Var = new a4(dVar.getBody());
        } else {
            a4Var = null;
        }
        Headers headersOf = Headers.of(dVar.getHeaders());
        int size = headersOf.size();
        j7.a aVar2 = new j7.a();
        for (int i = 0; i < size; i++) {
            aVar2.a(headersOf.name(i), headersOf.value(i));
        }
        aVar.c(dVar.getUrl()).a(method, a4Var).a(aVar2.a()).a(dVar.getNetConfig().enableConcurrentConnect());
        q7 q7VarA = a(dVar);
        if (dVar.getNetConfig().enableSiteDetect()) {
            Logger.i(g, "the request has used the okhttp! SiteDetect");
            this.b = new n3(q7VarA, aVar.a(dVar.getTag()).a());
        } else if (dVar.getNetConfig().enableConnectEmptyBody() || dVar.getNetConfig().enableInnerConnectEmptyBody()) {
            Logger.i(g, "the request has used the okhttp! OnlyConnectCall");
            this.b = new m3(q7VarA, aVar.a());
        } else {
            if (webSocket != null) {
                Logger.i(g, "the request has used the okhttp! WebSocket");
                if (!(webSocket instanceof h1.i)) {
                    throw new ClassCastException("websocket can not cast to SafeApi.SafeWebSocket");
                }
                WebSocket webSocket2 = ((h1.i) webSocket).getWebSocket();
                if (!(webSocket2 instanceof j4)) {
                    throw new ClassCastException("websocket can not cast to WebSocketImpl");
                }
                j4 j4Var = (j4) webSocket2;
                i3 i3Var = new i3(aVar, dVar, j4Var, c(dVar));
                i3Var.connect();
                j4Var.setProxy(i3Var);
                i3Var.getWebSocketListenerAdapter().predictorModel();
                return i3Var.getWebSocketListenerAdapter().getResponse();
            }
            Logger.i(g, "the request has used the okhttp! ");
            this.b = q7VarA.a(aVar.a());
            g3 listener = g3.getFactory().getListener(this.b);
            if (listener != null) {
                listener.setRCEventListener(this.f);
            }
        }
        if (this.e) {
            throw t0.a("Canceled");
        }
        return a(this.b.execute());
    }

    @Override // com.huawei.hms.network.embedded.d1
    public e3 getConnectionInfo() {
        g3 listener = g3.getFactory().getListener(this.b);
        if (listener != null) {
            return listener.getConnectionInfo();
        }
        return null;
    }

    @Override // com.huawei.hms.network.embedded.d1
    public synchronized RequestFinishedInfo getRequestFinishedInfo() {
        g3 listener = g3.getFactory().getListener(this.b);
        if (listener == null) {
            return null;
        }
        return listener.getRequestFinishedInfo();
    }

    @Override // com.huawei.hms.network.embedded.d1
    public boolean isCanceled() {
        t6 t6Var;
        return this.e || ((t6Var = this.b) != null && t6Var.isCanceled());
    }

    @Override // com.huawei.hms.network.embedded.d1
    public synchronized boolean isExecuted() {
        return this.d;
    }

    @Override // com.huawei.hms.network.embedded.d1
    public h1.d request() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.d1
    public void setRcEventListener(z2 z2Var) {
        this.f = z2Var;
    }
}
