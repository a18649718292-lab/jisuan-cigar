package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import com.huawei.hms.network.inner.api.InterceptorNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class p2 {
    public static final String h = "InterceptorExecutor";
    public final a1 a;
    public final g1 b;
    public final WebSocket c;
    public final z2 d;
    public h1.d e;
    public final w3 f;
    public RequestFinishedInfo g;
    public v3 requestContext = new v3();

    public class a extends w3 {
        public a() {
        }

        @Override // com.huawei.hms.network.embedded.w3
        public void timedOut() {
            p2.this.d.cancel();
            p2.this.b.cancel();
        }
    }

    public p2(Submit<ResponseBody> submit, a1 a1Var, h1.d dVar, WebSocket webSocket) {
        this.a = a1Var;
        this.e = dVar;
        this.c = webSocket;
        this.d = webSocket == null ? a1Var.getEventListenerFactory().create(submit) : z2.NONE;
        this.d.acquireClient(a1Var);
        this.b = new g1(this.requestContext, a1Var);
        a aVar = new a();
        this.f = aVar;
        aVar.timeout(dVar.getNetConfig().getCallTimeout(), TimeUnit.MILLISECONDS);
    }

    private IOException a(Throwable th) {
        if (th instanceof IOException) {
            return a((IOException) th);
        }
        IOException iOExceptionB = t0.b(th.getMessage(), th);
        this.f.exit();
        HianalyticsHelper.getInstance().reportException(th, CrashHianalyticsData.EVENT_ID_CRASH);
        return iOExceptionB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void a(T t) {
        if (this.b.getRequestTask() == null) {
            this.g = null;
        } else {
            RequestFinishedInfo requestFinishedInfo = this.b.getRequestTask().getRequestFinishedInfo();
            this.g = requestFinishedInfo;
            if (requestFinishedInfo instanceof r2) {
                if (t instanceof Response) {
                    ((r2) requestFinishedInfo).setResponse((Response) t);
                } else if (t instanceof Exception) {
                    ((r2) requestFinishedInfo).setException((Exception) t);
                }
                ((r2) this.g).setNetMsgId(g4.getInstance().getNetMsgIdFromRequest(this.e));
            }
        }
        this.requestContext.setRequestFinishedInfo(this.g);
    }

    public IOException a(@Nullable IOException iOException) {
        return !this.f.exit() ? iOException : t0.c("Timeout", iOException);
    }

    public void cancel() {
        this.d.cancel();
        this.b.cancel();
    }

    public Response<ResponseBody> execute() throws IOException {
        int callTimeout = this.e.getNetConfig().getCallTimeout();
        int connectTimeout = this.e.getNetConfig().getConnectTimeout();
        int readTimeout = this.e.getNetConfig().getReadTimeout();
        int writeTimeout = this.e.getNetConfig().getWriteTimeout();
        if (callTimeout != 0 && (callTimeout <= connectTimeout + readTimeout || callTimeout <= connectTimeout + writeTimeout)) {
            Logger.e(h, "callTimeout should be bigger than connectTimeout + readTimeout/writeTimeout. [callTimeout : " + callTimeout + ", connectTimeout : " + connectTimeout + ", readTimeout : " + readTimeout + ", writeTimeout : " + writeTimeout + "].");
        }
        this.d.callStart();
        this.e = g4.getInstance().traceRequestNetworkKitInEvent(request());
        this.f.enter();
        String channel = this.a.getFactory(this.e).getChannel();
        this.requestContext.setChannel(channel);
        this.requestContext.setRequest(request());
        this.a.getPolicyExecutor().beginRequest(this.requestContext);
        if ((this.a.getTrustManager() == null || this.a.getSslSocketFactory() == null) && !x0.TYPE_CRONET.equals(channel)) {
            throw t0.d("The trustManager or sslSocketFactory of httpClient is null");
        }
        this.d.acquireRequestStart();
        this.d.acquireRequestEnd(request());
        this.requestContext.setConnectTimeout(this.e.getNetConfig().getConnectTimeout());
        ArrayList arrayList = new ArrayList(this.a.getInterceptors());
        this.d.recordCpApplicationInterceptorNums(arrayList.size());
        ArrayList arrayList2 = new ArrayList(this.a.getNetworkInterceptors());
        this.d.recordCpNetworkInterceptorNums(arrayList2.size());
        for (NetworkService networkService : NetworkKitInnerImpl.getInstance().getAll()) {
            if (networkService instanceof InterceptorNetworkService) {
                InterceptorNetworkService interceptorNetworkService = (InterceptorNetworkService) networkService;
                boolean zIsNetworkInterceptor = interceptorNetworkService.isNetworkInterceptor();
                Interceptor interceptor = interceptorNetworkService.getInterceptor();
                if (zIsNetworkInterceptor) {
                    arrayList2.add(interceptor);
                } else {
                    arrayList.add(interceptor);
                }
            }
        }
        arrayList.add(this.b);
        if (this.c == null) {
            arrayList.add(new r1(this.a.getCache()));
            arrayList.add(new t3());
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new w0(this.c));
        try {
            Response<ResponseBody> responseProceed = new h1.b(new b1(this.a, this.requestContext, arrayList, this.d, 0, null)).proceed(request());
            a(responseProceed);
            this.requestContext.setResponse(responseProceed);
            this.a.getPolicyExecutor().endRequest(this.requestContext);
            this.d.callEnd(responseProceed);
            this.f.exit();
            Logger.i(h, "response code:" + responseProceed.getCode());
            return responseProceed;
        } catch (Throwable th) {
            IOException iOExceptionA = a(th);
            a(iOExceptionA);
            this.requestContext.setThrowable(iOExceptionA);
            this.a.getPolicyExecutor().endRequest(this.requestContext);
            this.d.callFailed(iOExceptionA);
            Logger.w(h, "request fail:", iOExceptionA);
            throw iOExceptionA;
        }
    }

    public a1 getClient() {
        return this.a;
    }

    public RequestFinishedInfo getFinishedInfo() {
        return this.g;
    }

    public WebSocket getWebSocket() {
        return this.c;
    }

    public boolean isCanceled() {
        return this.b.isCanceled();
    }

    public h1.d request() {
        return this.e;
    }
}
