package com.huawei.hms.network.ai;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.config.NetworkConfig;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    public static final String d = "WrappedRequest";
    public Request a;
    public long b = System.currentTimeMillis();
    public String c;

    public l(Request request) {
        this.a = request;
        this.c = a(request);
    }

    private String a(Request request) {
        try {
            return new URL(request.getUrl()).getHost();
        } catch (MalformedURLException e) {
            Logger.v(d, "get host fail :" + e);
            return b.g;
        }
    }

    public String a() {
        return this.c;
    }

    public long b() {
        return this.b;
    }

    public boolean c() {
        return new NetworkConfig(this.a.getOptions()).enableInnerConnectEmptyBody();
    }
}
