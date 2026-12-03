package com.huawei.hms.network.embedded;

import java.net.Proxy;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public class f4 implements d1.a {
    public a1 a;

    public f4(a1 a1Var) {
        this.a = a1Var;
    }

    @Override // com.huawei.hms.network.embedded.d1.a
    public String getChannel() {
        return x0.TYPE_URLCONNECTION;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.a.getHostnameVerifier();
    }

    public Proxy getProxy() {
        return this.a.getProxy();
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.a.getSslSocketFactory();
    }

    @Override // com.huawei.hms.network.embedded.d1.a
    public boolean isAvailable() {
        return true;
    }

    @Override // com.huawei.hms.network.embedded.d1.a
    public d1 newTask() {
        return new e4(this);
    }
}
