package com.huawei.hms.network.embedded;

import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import com.huawei.hms.network.httpclient.websocket.WebSocketListener;

/* JADX INFO: loaded from: classes2.dex */
public class j4 extends WebSocket {
    public WebSocket a;
    public Request b;
    public WebSocketListener c;

    public j4(Request request, WebSocketListener webSocketListener) {
        this.b = request;
        this.c = webSocketListener;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void cancel() {
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            webSocket.cancel();
        }
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean close(int i, String str) {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return false;
        }
        return webSocket.close(i, str);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean enableDynamicPing(int i) {
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            return webSocket.enableDynamicPing(i);
        }
        return false;
    }

    public Request getRequest() {
        return this.b;
    }

    public WebSocketListener getWebSocketListener() {
        return this.c;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public long queueSize() {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return 0L;
        }
        return webSocket.queueSize();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public Request request() {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return null;
        }
        return webSocket.request();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void resetPingInterval(long j) {
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            webSocket.resetPingInterval(j);
        }
    }

    public void resetPingIntervalOnReadPong(long j) {
        WebSocket webSocket = this.a;
        if (webSocket == null || !(webSocket instanceof i3)) {
            return;
        }
        ((i3) webSocket).resetPingIntervalOnReadPong(j);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(String str) {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return false;
        }
        return webSocket.send(str);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(byte[] bArr) {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return false;
        }
        return webSocket.send(bArr);
    }

    public void setProxy(WebSocket webSocket) {
        this.a = webSocket;
    }
}
