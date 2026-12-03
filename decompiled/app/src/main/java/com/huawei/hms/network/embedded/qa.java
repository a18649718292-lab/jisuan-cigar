package com.huawei.hms.network.embedded;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qa {
    public static qa a(X509TrustManager x509TrustManager) {
        return ma.f().a(x509TrustManager);
    }

    public static qa a(X509Certificate... x509CertificateArr) {
        return new oa(new pa(x509CertificateArr));
    }

    public abstract List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;
}
