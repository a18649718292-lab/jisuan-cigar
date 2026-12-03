package com.finogeeks.lib.applet.rest;

import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.db.entity.DomainCrt;
import com.finogeeks.lib.applet.i.domain.d;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.host.Host;
import com.umeng.analytics.pro.f;
import java.lang.ref.WeakReference;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.k.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletHostnameVerifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u001a\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001c\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J1\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u001aR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00030\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/rest/FinAppletHostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "callback", "Lcom/finogeeks/lib/applet/rest/FinAppletHostnameVerifier$Callback;", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/rest/FinAppletHostnameVerifier$Callback;)V", "hostWeakRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getLocalCertificate", "Ljava/security/cert/X509Certificate;", "domainCrt", "Lcom/finogeeks/lib/applet/db/entity/DomainCrt;", "isStrongVerify", "", "domain", "", "verify", "hostname", "sslCertificate", "Landroid/net/http/SslCertificate;", f.aC, "Ljavax/net/ssl/SSLSession;", "verifyLocalCertificate", "localCertificate", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/db/entity/DomainCrt;Ljava/security/cert/X509Certificate;Z)Ljava/lang/Boolean;", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppletHostnameVerifier implements HostnameVerifier {
    private final WeakReference<Host> a;
    private final a b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.k.a$a */
    /* JADX INFO: compiled from: FinAppletHostnameVerifier.kt */
    public interface a {
        void a();

        void b();
    }

    public FinAppletHostnameVerifier(Host host, a aVar) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = aVar;
        this.a = new WeakReference<>(host);
    }

    private final boolean a(String str) {
        AppConfig x;
        List<String> domains;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        Host host = this.a.get();
        Object obj = null;
        if (host != null && (x = host.getX()) != null && (domains = x.getDomains()) != null) {
            for (Object obj2 : domains) {
                if (Intrinsics.areEqual((String) obj2, str)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (String) obj;
        }
        return obj != null;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String hostname, SSLSession session) {
        X509Certificate[] peerCertificateChain;
        a aVar;
        FinContext finContextV;
        if (session != null) {
            try {
                peerCertificateChain = session.getPeerCertificateChain();
            } catch (SSLPeerUnverifiedException e) {
                e.printStackTrace();
                peerCertificateChain = null;
            }
        } else {
            peerCertificateChain = null;
        }
        boolean z = true;
        if (peerCertificateChain == null || peerCertificateChain.length == 0) {
            return true;
        }
        Host host = this.a.get();
        d domainCrtChecker = (host == null || (finContextV = host.v()) == null) ? null : finContextV.getDomainCrtChecker();
        DomainCrt domainCrtA = domainCrtChecker != null ? domainCrtChecker.a(hostname) : null;
        boolean zA = a(hostname);
        if (zA) {
            if (domainCrtChecker == null) {
                a aVar2 = this.b;
                if (aVar2 != null) {
                    aVar2.a();
                }
                return false;
            }
            if (domainCrtA == null) {
                a aVar3 = this.b;
                if (aVar3 != null) {
                    aVar3.a();
                }
                return false;
            }
        } else if (domainCrtChecker == null || domainCrtA == null) {
            return true;
        }
        java.security.cert.X509Certificate x509CertificateA = a(domainCrtA);
        if (x509CertificateA == null) {
            a aVar4 = this.b;
            if (aVar4 != null) {
                aVar4.a();
            }
            return false;
        }
        Boolean boolA = a(hostname, domainCrtA, x509CertificateA, zA);
        if (boolA != null) {
            return boolA.booleanValue();
        }
        int length = peerCertificateChain.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (c.a(x509CertificateA, peerCertificateChain[i])) {
                break;
            }
            i++;
        }
        if (!z && (aVar = this.b) != null) {
            aVar.a();
        }
        return z;
    }

    public /* synthetic */ FinAppletHostnameVerifier(Host host, a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(host, (i & 2) != 0 ? null : aVar);
    }

    private final java.security.cert.X509Certificate a(DomainCrt domainCrt) {
        FinContext finContextV;
        d domainCrtChecker;
        Host host = this.a.get();
        return c.a((host == null || (finContextV = host.v()) == null || (domainCrtChecker = finContextV.getDomainCrtChecker()) == null) ? null : domainCrtChecker.a(domainCrt));
    }

    private final Boolean a(String str, DomainCrt domainCrt, java.security.cert.X509Certificate x509Certificate, boolean z) {
        if (!domainCrt.getExpired()) {
            if (com.finogeeks.lib.applet.f.c.i0.k.d.a.a(str, x509Certificate)) {
                return null;
            }
            a aVar = this.b;
            if (aVar != null) {
                aVar.a();
            }
            return false;
        }
        if (z) {
            a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.b();
                return false;
            }
            return false;
        }
        a aVar3 = this.b;
        if (aVar3 != null) {
            aVar3.b();
        }
        return true;
    }
}
