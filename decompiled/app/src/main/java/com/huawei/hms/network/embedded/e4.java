package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.base.common.MediaType;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class e4 implements d1 {
    public static final String g = "URLConnectionRequestTask";
    public f4 a;
    public h1.d b;
    public HttpURLConnection c;
    public c4 d = new c4();
    public volatile boolean e;
    public boolean f;

    public e4(f4 f4Var) {
        this.a = f4Var;
    }

    private Response<ResponseBody> a(c4 c4Var, HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (this.e) {
            httpURLConnection.disconnect();
            throw t0.a("Canceled");
        }
        c4Var.e();
        u0.b bVar = new u0.b();
        Map<String, List<String>> mapA = a(httpURLConnection.getHeaderFields());
        c4Var.a(mapA);
        c4Var.d();
        f1.b bVar2 = new f1.b();
        String contentType = httpURLConnection.getContentType();
        String url = null;
        MediaType mediaType = contentType != null ? MediaType.parse(contentType) : null;
        bVar2.inputStream(responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream()).contentLength(httpURLConnection.getContentLength()).contentType(contentType).charSet(mediaType != null ? mediaType.charset() : null);
        f1 f1VarBuild = bVar2.build();
        c4Var.b(f1VarBuild.getContentLength());
        if (this.b != null) {
            url = httpURLConnection.getURL() == null ? this.b.getUrl() : httpURLConnection.getURL().toString();
        }
        bVar.body(new h1.g(f1VarBuild)).code(responseCode).message(httpURLConnection.getResponseMessage()).url(url).headers(mapA);
        if (!this.e) {
            return bVar.build();
        }
        httpURLConnection.disconnect();
        throw t0.a("Canceled");
    }

    private HttpURLConnection a(c4 c4Var, h1.d dVar) throws IOException {
        URL url = new URL(dVar.getUrl());
        c4Var.b(url.getHost());
        HttpURLConnection httpURLConnectionA = a(url);
        c4Var.a(url.getHost(), "", "", this);
        c4Var.c();
        a(httpURLConnectionA, Headers.of(dVar.getHeaders()));
        httpURLConnectionA.setConnectTimeout(dVar.getNetConfig().getConnectTimeout());
        httpURLConnectionA.setReadTimeout(dVar.getNetConfig().getReadTimeout());
        httpURLConnectionA.setDoInput(true);
        httpURLConnectionA.setRequestMethod(dVar.getMethod());
        c4Var.b();
        if (dVar.getBody() != null) {
            c4Var.a();
            httpURLConnectionA.setDoOutput(true);
            httpURLConnectionA.setRequestProperty(x0.KEY_CONTENT_TYPE, dVar.getBody().contentType());
            OutputStream outputStream = null;
            try {
                if (dVar.getBody().contentLength() != -1) {
                    httpURLConnectionA.setFixedLengthStreamingMode((int) dVar.getBody().contentLength());
                }
                Logger.i(g, "maybe you should override the RequestBody's contentLength() ");
                outputStream = httpURLConnectionA.getOutputStream();
                dVar.getBody().writeTo(outputStream);
                outputStream.flush();
            } finally {
                IoUtils.closeSecure(outputStream);
            }
        }
        return httpURLConnectionA;
    }

    private HttpURLConnection a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) (this.a.getProxy() != null ? url.openConnection(this.a.getProxy()) : url.openConnection());
        if (!(httpURLConnection instanceof HttpsURLConnection)) {
            return httpURLConnection;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        httpsURLConnection.setSSLSocketFactory(this.a.getSslSocketFactory());
        httpsURLConnection.setHostnameVerifier(this.a.getHostnameVerifier());
        return httpsURLConnection;
    }

    private Map<String, List<String>> a(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            map2.put(TextUtils.isEmpty(entry.getKey()) ? "null" : entry.getKey(), entry.getValue());
        }
        return map2;
    }

    private void a(HttpURLConnection httpURLConnection, Headers headers) {
        if (httpURLConnection == null || headers == null) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < headers.size(); i++) {
            String strName = headers.name(i);
            httpURLConnection.addRequestProperty(strName, headers.value(i));
            if (!z && StringUtils.toLowerCase(strName).equals("user-agent")) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        httpURLConnection.addRequestProperty("User-Agent", j1.getUserAgent(ContextHolder.getAppContext()));
    }

    @Override // com.huawei.hms.network.embedded.d1
    public void cancel() {
        this.e = true;
    }

    @Override // com.huawei.hms.network.embedded.d1
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public d1 m237clone() {
        return new e4(this.a);
    }

    @Override // com.huawei.hms.network.embedded.d1
    public h1.f<ResponseBody> execute(h1.d dVar, WebSocket webSocket) throws Exception {
        Logger.i(g, "the request has used the URLConnection!");
        if (webSocket != null) {
            Logger.w(g, "URLConnection can't use websocket");
            throw t0.d("URLConnection can't use websocket");
        }
        this.d.a(dVar.getUrl());
        try {
            synchronized (this) {
                if (this.f) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f = true;
            }
            if (this.e) {
                throw t0.a("Canceled");
            }
            this.b = dVar;
            this.c = a(this.d, dVar);
            if (this.e) {
                this.c.disconnect();
                throw t0.a("Canceled");
            }
            h1.f<ResponseBody> fVar = new h1.f<>(a(this.d, this.c));
            this.d.a(fVar);
            return fVar;
        } catch (Exception e) {
            this.d.a(e);
            throw e;
        }
    }

    @Override // com.huawei.hms.network.embedded.d1
    public e3 getConnectionInfo() {
        return null;
    }

    @Override // com.huawei.hms.network.embedded.d1
    public RequestFinishedInfo getRequestFinishedInfo() {
        return this.d.getRequestFinishedInfo();
    }

    @Override // com.huawei.hms.network.embedded.d1
    public boolean isCanceled() {
        return this.e;
    }

    @Override // com.huawei.hms.network.embedded.d1
    public synchronized boolean isExecuted() {
        return this.f;
    }

    @Override // com.huawei.hms.network.embedded.d1
    public h1.d request() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.d1
    public void setRcEventListener(z2 z2Var) {
    }
}
