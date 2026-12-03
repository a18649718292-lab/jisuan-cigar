package com.finogeeks.lib.applet.f.c.i0.g;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.e0;
import com.finogeeks.lib.applet.f.c.p;
import com.finogeeks.lib.applet.f.c.t;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.x;
import com.huawei.hms.network.embedded.q0;
import com.huawei.hms.network.embedded.x0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: RetryAndFollowUpInterceptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements u {
    private final x a;
    private final boolean b;
    private volatile com.finogeeks.lib.applet.f.c.i0.f.g c;
    private Object d;
    private volatile boolean e;

    public j(x xVar, boolean z) {
        this.a = xVar;
        this.b = z;
    }

    public void a() {
        this.e = true;
        com.finogeeks.lib.applet.f.c.i0.f.g gVar = this.c;
        if (gVar != null) {
            gVar.a();
        }
    }

    public boolean b() {
        return this.e;
    }

    public com.finogeeks.lib.applet.f.c.i0.f.g c() {
        return this.c;
    }

    public void a(Object obj) {
        this.d = obj;
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a aVar) throws IOException {
        a0 a0VarA = aVar.a();
        g gVar = (g) aVar;
        com.finogeeks.lib.applet.f.c.e eVarF = gVar.f();
        p pVarG = gVar.g();
        com.finogeeks.lib.applet.f.c.i0.f.g gVar2 = new com.finogeeks.lib.applet.f.c.i0.f.g(this.a.h(), a(a0VarA.g()), eVarF, pVarG, this.d);
        this.c = gVar2;
        c0 c0Var = null;
        int i = 0;
        while (!this.e) {
            try {
                try {
                    c0 c0VarA = gVar.a(a0VarA, gVar2, null, null);
                    if (c0Var != null) {
                        c0VarA = c0VarA.u().c(c0Var.u().a((d0) null).a()).a();
                    }
                    try {
                        a0 a0VarA2 = a(c0VarA, gVar2.g());
                        if (a0VarA2 == null) {
                            if (!this.b) {
                                gVar2.f();
                            }
                            return c0VarA;
                        }
                        com.finogeeks.lib.applet.f.c.i0.c.a(c0VarA.a());
                        int i2 = i + 1;
                        if (i2 <= 20) {
                            a0VarA2.a();
                            if (!a(c0VarA, a0VarA2.g())) {
                                gVar2.f();
                                gVar2 = new com.finogeeks.lib.applet.f.c.i0.f.g(this.a.h(), a(a0VarA2.g()), eVarF, pVarG, this.d);
                                this.c = gVar2;
                            } else if (gVar2.b() != null) {
                                throw new IllegalStateException("Closing the body of " + c0VarA + " didn't close its backing stream. Bad interceptor?");
                            }
                            c0Var = c0VarA;
                            a0VarA = a0VarA2;
                            i = i2;
                        } else {
                            gVar2.f();
                            throw new ProtocolException("Too many follow-up requests: " + i2);
                        }
                    } catch (IOException e) {
                        gVar2.f();
                        throw e;
                    }
                } catch (Throwable th) {
                    gVar2.a((IOException) null);
                    gVar2.f();
                    throw th;
                }
            } catch (com.finogeeks.lib.applet.f.c.i0.f.e e2) {
                if (!a(e2.b(), gVar2, false, a0VarA)) {
                    throw e2.a();
                }
            } catch (IOException e3) {
                if (!a(e3, gVar2, !(e3 instanceof com.finogeeks.lib.applet.f.c.i0.i.a), a0VarA)) {
                    throw e3;
                }
            }
        }
        gVar2.f();
        throw new IOException("Canceled");
    }

    private com.finogeeks.lib.applet.f.c.a a(t tVar) {
        SSLSocketFactory sSLSocketFactoryC;
        HostnameVerifier hostnameVerifierP;
        com.finogeeks.lib.applet.f.c.g gVarF;
        if (tVar.h()) {
            sSLSocketFactoryC = this.a.C();
            hostnameVerifierP = this.a.p();
            gVarF = this.a.f();
        } else {
            sSLSocketFactoryC = null;
            hostnameVerifierP = null;
            gVarF = null;
        }
        return new com.finogeeks.lib.applet.f.c.a(tVar.g(), tVar.k(), this.a.l(), this.a.B(), sSLSocketFactoryC, hostnameVerifierP, gVarF, this.a.x(), this.a.w(), this.a.v(), this.a.i(), this.a.y());
    }

    private boolean a(IOException iOException, com.finogeeks.lib.applet.f.c.i0.f.g gVar, boolean z, a0 a0Var) {
        gVar.a(iOException);
        if (!this.a.A()) {
            return false;
        }
        if (z) {
            a0Var.a();
        }
        return a(iOException, z) && gVar.d();
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private a0 a(c0 c0Var, e0 e0Var) throws ProtocolException {
        String strA;
        t tVarB;
        Proxy proxyW;
        if (c0Var != null) {
            int iD = c0Var.d();
            String strE = c0Var.x().e();
            if (iD == 307 || iD == 308) {
                if (!strE.equals("GET") && !strE.equals("HEAD")) {
                    return null;
                }
            } else {
                if (iD == 401) {
                    return this.a.e().a(e0Var, c0Var);
                }
                if (iD == 503) {
                    if ((c0Var.v() == null || c0Var.v().d() != 503) && a(c0Var, Integer.MAX_VALUE) == 0) {
                        return c0Var.x();
                    }
                    return null;
                }
                if (iD == 407) {
                    if (e0Var != null) {
                        proxyW = e0Var.b();
                    } else {
                        proxyW = this.a.w();
                    }
                    if (proxyW.type() == Proxy.Type.HTTP) {
                        return this.a.x().a(e0Var, c0Var);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (iD == 408) {
                    if (!this.a.A()) {
                        return null;
                    }
                    c0Var.x().a();
                    if ((c0Var.v() == null || c0Var.v().d() != 408) && a(c0Var, 0) <= 0) {
                        return c0Var.x();
                    }
                    return null;
                }
                switch (iD) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            }
            if (!this.a.n() || (strA = c0Var.a("Location")) == null || (tVarB = c0Var.x().g().b(strA)) == null) {
                return null;
            }
            if (!tVarB.n().equals(c0Var.x().g().n()) && !this.a.o()) {
                return null;
            }
            a0.a aVarF = c0Var.x().f();
            if (f.b(strE)) {
                boolean zD = f.d(strE);
                if (f.c(strE)) {
                    aVarF.a("GET", (b0) null);
                } else {
                    aVarF.a(strE, zD ? c0Var.x().a() : null);
                }
                if (!zD) {
                    aVarF.a("Transfer-Encoding");
                    aVarF.a("Content-Length");
                    aVarF.a(x0.KEY_CONTENT_TYPE);
                }
            }
            if (!a(c0Var, tVarB)) {
                aVarF.a("Authorization");
            }
            return aVarF.a(tVarB).a();
        }
        throw new IllegalStateException();
    }

    private int a(c0 c0Var, int i) {
        String strA = c0Var.a(q0.f);
        if (strA == null) {
            return i;
        }
        if (strA.matches("\\d+")) {
            return Integer.valueOf(strA).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean a(c0 c0Var, t tVar) {
        t tVarG = c0Var.x().g();
        return tVarG.g().equals(tVar.g()) && tVarG.k() == tVar.k() && tVarG.n().equals(tVar.n());
    }
}
