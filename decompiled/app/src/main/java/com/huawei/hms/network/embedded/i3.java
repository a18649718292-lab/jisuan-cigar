package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.util.Random;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class i3 extends WebSocket implements k4 {
    public static final String e = "OkHttpWebSocketProxy";
    public ua a;
    public Request b;
    public q7 c;
    public p3 d;

    public i3(t7.a aVar, h1.d dVar, WebSocket webSocket, q7 q7Var) {
        if (!(webSocket instanceof j4)) {
            throw new ClassCastException("websocket can not cast to WebSocketImpl");
        }
        this.d = new p3(webSocket, ((j4) webSocket).getWebSocketListener(), dVar);
        this.a = new ua(aVar.a(), this.d, new Random(), q7Var.v());
        this.b = dVar;
        this.c = q7Var;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void cancel() {
        this.a.cancel();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean close(int i, @Nullable String str) {
        return this.a.a(i, str);
    }

    @Override // com.huawei.hms.network.embedded.k4
    public void connect() {
        this.a.a(this.c);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean enableDynamicPing(int i) {
        return this.d.enableDynamicPing(i);
    }

    public p3 getWebSocketListenerAdapter() {
        return this.d;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public long queueSize() {
        return this.a.a();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public Request request() {
        return this.b;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void resetPingInterval(long j) {
        Request request = this.b;
        if (request != null) {
            int iEnableDynamicPing = ((h1.d) request).getNetConfig().enableDynamicPing();
            if (iEnableDynamicPing != 0) {
                Logger.w(e, "Cannot reset pinginterval,dynamicPing is enable " + iEnableDynamicPing);
            } else {
                this.a.a(j);
                Logger.v(e, "resetPingInterval " + j);
            }
        }
    }

    public void resetPingIntervalOnReadPong(long j) {
        this.a.a(j);
        Logger.v(e, "resetPingIntervalOnReadPong " + j);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(String str) {
        return this.a.b(str);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(byte[] bArr) {
        eb ebVarE = eb.e(bArr);
        this.d.onSend();
        return this.a.b(ebVarE);
    }
}
