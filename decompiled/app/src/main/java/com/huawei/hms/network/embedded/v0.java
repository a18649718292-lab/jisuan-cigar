package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.Callback;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class v0 extends Submit<ResponseBody> {
    public static final String c = "BuildInSubmit";
    public final p2 a;
    public boolean b;

    public class a implements Runnable {
        public Callback<ResponseBody> a;

        public a(Callback<ResponseBody> callback) {
            this.a = callback;
        }

        public Submit<ResponseBody> get() {
            return v0.this;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoCloseable autoCloseable = null;
            try {
                Response<ResponseBody> responseExecute = v0.this.a.execute();
                if (v0.this.isCanceled()) {
                    throw t0.a("Canceled");
                }
                this.a.onResponse(get(), responseExecute);
            } catch (IOException e) {
                if (0 != 0) {
                    try {
                        autoCloseable.close();
                    } catch (IOException unused) {
                        Logger.w(v0.c, "close response catch IOException", e);
                    }
                }
                if (0 != 0) {
                    Logger.w(v0.c, "catch Exception", e);
                } else {
                    this.a.onFailure(get(), e);
                }
            }
        }
    }

    public v0(a1 a1Var, h1.d dVar, WebSocket webSocket) {
        this.a = new p2(this, a1Var, dVar, webSocket);
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public void cancel() {
        this.a.cancel();
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    /* JADX INFO: renamed from: clone */
    public Submit<ResponseBody> mo239clone() {
        return new v0(this.a.getClient(), this.a.request(), this.a.getWebSocket());
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public void enqueue(Callback<ResponseBody> callback) {
        if (callback == null) {
            throw new NullPointerException("callback cannot be null");
        }
        synchronized (this) {
            if (this.b) {
                throw new IllegalStateException("Already Executed");
            }
            this.b = true;
        }
        e1.getInstance().execute(new a(new h1.a(callback)));
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public Response<ResponseBody> execute() throws IOException {
        synchronized (this) {
            if (this.b) {
                throw new IllegalStateException("Already Executed");
            }
            this.b = true;
        }
        return this.a.execute();
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public RequestFinishedInfo getRequestFinishedInfo() {
        return this.a.getFinishedInfo();
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public boolean isCanceled() {
        return this.a.isCanceled();
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public synchronized boolean isExecuted() {
        return this.b;
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public h1.d request() {
        return this.a.request();
    }
}
