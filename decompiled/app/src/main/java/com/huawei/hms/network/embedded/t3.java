package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.util.PreConnectManager;

/* JADX INFO: loaded from: classes2.dex */
public class t3 extends Interceptor {
    public static final String a = "RouteInterceptor";
    public static final String b = "alt-svc";
    public static final String c = ";";
    public static final String d = "=";
    public static final String e = ",";

    private int a(String str, String str2) {
        Logger.v(a, "the quicFiled is %s-%s", str, str2);
        if (str != null && !str2.isEmpty()) {
            String[] strArrSplit = str.split(";");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(",")) {
                    for (String str3 : strArrSplit[i].split(",")) {
                        String[] strArrSplit2 = str3.split("=");
                        if (strArrSplit2.length == 2 && str2.equals(strArrSplit2[0].trim())) {
                            return a(strArrSplit2);
                        }
                    }
                } else {
                    String[] strArrSplit3 = strArrSplit[i].split("=");
                    if (strArrSplit3.length == 2 && str2.equals(strArrSplit3[0].trim())) {
                        return a(strArrSplit3);
                    }
                }
            }
        }
        return 0;
    }

    private int a(String[] strArr) {
        String strReplace = StringUtils.replace(StringUtils.replace(strArr[1].trim(), "\"", ""), ":", "");
        if (strReplace.length() <= 0) {
            return 0;
        }
        Logger.v(a, "the temport is %s", strReplace);
        return StringUtils.stringToInteger(strReplace, 0);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0158  */
    /* JADX WARN: Code duplicated, block: B:75:0x0169  */
    @Override // com.huawei.hms.network.httpclient.Interceptor
    public Response<ResponseBody> intercept(Interceptor.Chain chain) throws Throwable {
        RequestFinishedInfo.MetricsTime metricsRealTime;
        long secureConnectStartTime;
        RequestFinishedInfo requestFinishedInfo;
        if (!(chain instanceof h1.b)) {
            throw new ClassCastException("the classType has error!,please use SafeApi.SafeChain");
        }
        h1.b bVar = (h1.b) chain;
        d1 requestTask = bVar.getRequestTask();
        Request requestA = s3.getInstance().a((h1.d) chain.request());
        d3 d3Var = new d3(requestA.getUrl());
        String host = d3Var.getHost();
        int port = d3Var.getPort();
        z2 rCEventListener = bVar.getRCEventListener();
        rCEventListener.cpNetworkInterceptorReqStart();
        RequestFinishedInfo requestFinishedInfo2 = null;
        requestFinishedInfo2 = null;
        try {
            Response<ResponseBody> responseProceed = chain.proceed(requestA);
            if (requestTask != null) {
                requestFinishedInfo = requestTask.getRequestFinishedInfo();
                if (requestFinishedInfo != null) {
                    try {
                        Logger.v(a, "the net lib is %s", requestFinishedInfo.getNetworkSdkType());
                        Logger.v(a, "the protocol is %s", requestFinishedInfo.getMetrics().getProtocol());
                    } catch (Exception e2) {
                        e = e2;
                        requestFinishedInfo2 = requestFinishedInfo;
                        try {
                            if (requestTask instanceof j2) {
                                ((i2) requestTask.getRequestFinishedInfo()).setException(e);
                            }
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (requestFinishedInfo2 != null) {
                                metricsRealTime = requestFinishedInfo2.getMetricsRealTime();
                                secureConnectStartTime = metricsRealTime.getSecureConnectStartTime() - metricsRealTime.getConnectStartTime();
                                if (secureConnectStartTime <= 0) {
                                    secureConnectStartTime = metricsRealTime.getConnectEndTime() - metricsRealTime.getConnectStartTime();
                                }
                                s3.getInstance().a(secureConnectStartTime, host);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        requestFinishedInfo2 = requestFinishedInfo;
                        if (requestFinishedInfo2 != null) {
                            metricsRealTime = requestFinishedInfo2.getMetricsRealTime();
                            secureConnectStartTime = metricsRealTime.getSecureConnectStartTime() - metricsRealTime.getConnectStartTime();
                            if (secureConnectStartTime <= 0) {
                                secureConnectStartTime = metricsRealTime.getConnectEndTime() - metricsRealTime.getConnectStartTime();
                            }
                            s3.getInstance().a(secureConnectStartTime, host);
                        }
                        throw th;
                    }
                }
            } else {
                requestFinishedInfo = null;
            }
            Headers headersOf = responseProceed != null ? Headers.of(responseProceed.getHeaders()) : null;
            a1 realHttpclient = ((h1.b) chain).getRealHttpclient();
            if (headersOf != null && realHttpclient != null && realHttpclient.isHttpClientEnableQuic()) {
                String str = headersOf.get(b);
                String altSvcType = g2.getInstance().getAltSvcType();
                if (str != null && str.contains(altSvcType) && (requestTask instanceof j3)) {
                    Logger.i(a, "has alt-svc, try to use quic");
                    try {
                        port = a(str, altSvcType);
                        Logger.v(a, "the port is %s", Integer.valueOf(port));
                        g2.getInstance().updateQuicHints(host, port, true);
                    } catch (Exception e3) {
                        e = e3;
                        requestFinishedInfo2 = requestFinishedInfo;
                        if ((requestTask instanceof j2) && !requestTask.isCanceled() && requestTask.getRequestFinishedInfo().getException() == null) {
                            ((i2) requestTask.getRequestFinishedInfo()).setException(e);
                        }
                        throw e;
                    } catch (Throwable th3) {
                        th = th3;
                        requestFinishedInfo2 = requestFinishedInfo;
                        if (requestFinishedInfo2 != null) {
                            metricsRealTime = requestFinishedInfo2.getMetricsRealTime();
                            secureConnectStartTime = metricsRealTime.getSecureConnectStartTime() - metricsRealTime.getConnectStartTime();
                            if (secureConnectStartTime <= 0) {
                                secureConnectStartTime = metricsRealTime.getConnectEndTime() - metricsRealTime.getConnectStartTime();
                            }
                            s3.getInstance().a(secureConnectStartTime, host);
                        }
                        throw th;
                    }
                }
                if (str == null && (requestTask instanceof j2)) {
                    String host2 = NetworkUtil.getHost(responseProceed.getUrl());
                    Logger.i(a, "hasn't alt-svc, disable quic");
                    Logger.v(a, "Disable quic %s %d", host2, Integer.valueOf(port));
                    g2.getInstance().updateQuicHints(host2, port, false);
                    PreConnectManager.getInstance().connect(host, new PreConnectManager.ConnectCallBack());
                }
            }
            if (requestFinishedInfo != null) {
                RequestFinishedInfo.MetricsTime metricsRealTime2 = requestFinishedInfo.getMetricsRealTime();
                long secureConnectStartTime2 = metricsRealTime2.getSecureConnectStartTime() - metricsRealTime2.getConnectStartTime();
                if (secureConnectStartTime2 <= 0) {
                    secureConnectStartTime2 = metricsRealTime2.getConnectEndTime() - metricsRealTime2.getConnectStartTime();
                }
                s3.getInstance().a(secureConnectStartTime2, host);
            }
            rCEventListener.cpNetworkInterceptorResEnd();
            return responseProceed;
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
