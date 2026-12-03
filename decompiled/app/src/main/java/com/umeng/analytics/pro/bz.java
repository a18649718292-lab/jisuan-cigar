package com.umeng.analytics.pro;

import com.sunmi.render.RenderConsts;

/* JADX INFO: compiled from: Errors.java */
/* JADX INFO: loaded from: classes2.dex */
public enum bz {
    UnKnownCode(5000),
    Timeout(RenderConsts.DIVIDING_SOLID),
    NetworkUnavailable(RenderConsts.DIVIDING_DOTTED),
    SSLException(5003),
    IOException(5004),
    UnKnownHostException(5005),
    HttpError(5006),
    EmptyResponse(5007),
    ErrorResponse(5008),
    ErrorMakeRequestBody(5009);

    private final int k;

    bz(int i) {
        this.k = i;
    }

    public String a() {
        if (this == UnKnownCode) {
            return b() + "--未知错误--";
        }
        if (this == Timeout) {
            return b() + "--连接超时--";
        }
        if (this == NetworkUnavailable) {
            return b() + "--网络不可用--";
        }
        if (this == SSLException) {
            return b() + "--SSL证书认证失败--";
        }
        if (this == IOException) {
            return b() + "--IO异常--";
        }
        if (this == HttpError) {
            return b() + "--服务端返回HTTP错误--";
        }
        if (this == EmptyResponse) {
            return b() + "--服务端返回数据为空--";
        }
        if (this == ErrorResponse) {
            return b() + "--服务端返回错误数据--";
        }
        if (this == ErrorMakeRequestBody) {
            return b() + "--请求报文构建错误--";
        }
        return "unknown";
    }

    private String b() {
        return "错误码：" + this.k + " 错误信息：";
    }
}
