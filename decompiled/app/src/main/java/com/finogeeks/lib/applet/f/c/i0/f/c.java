package com.finogeeks.lib.applet.f.c.i0.f;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.e0;
import com.finogeeks.lib.applet.f.c.i;
import com.finogeeks.lib.applet.f.c.j;
import com.finogeeks.lib.applet.f.c.k;
import com.finogeeks.lib.applet.f.c.p;
import com.finogeeks.lib.applet.f.c.r;
import com.finogeeks.lib.applet.f.c.t;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.f.c.y;
import com.finogeeks.lib.applet.f.d.n;
import com.finogeeks.lib.applet.f.d.u;
import com.huawei.hms.network.embedded.y8;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: RealConnection.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends com.finogeeks.lib.applet.f.c.i0.i.g.h implements i {
    private final j b;
    private final e0 c;
    private Socket d;
    private Socket e;
    private r f;
    private y g;
    private com.finogeeks.lib.applet.f.c.i0.i.g h;
    private com.finogeeks.lib.applet.f.d.e i;
    private com.finogeeks.lib.applet.f.d.d j;
    public boolean k;
    public int l;
    public int m = 1;
    public final List<Reference<g>> n = new ArrayList();
    public long o = Long.MAX_VALUE;

    /* JADX INFO: compiled from: RealConnection.java */
    class a extends com.finogeeks.lib.applet.f.c.i0.l.a.g {
        final /* synthetic */ g e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c cVar, boolean z, com.finogeeks.lib.applet.f.d.e eVar, com.finogeeks.lib.applet.f.d.d dVar, g gVar) {
            super(z, eVar, dVar);
            this.e = gVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            g gVar = this.e;
            gVar.a(true, gVar.b(), -1L, null);
        }
    }

    public c(j jVar, e0 e0Var) {
        this.b = jVar;
        this.c = e0Var;
    }

    private a0 g() {
        return new a0.a().a(this.c.a().k()).b("Host", com.finogeeks.lib.applet.f.c.i0.c.a(this.c.a().k(), true)).b("Proxy-Connection", "Keep-Alive").b("User-Agent", com.finogeeks.lib.applet.f.c.i0.d.a()).a();
    }

    /* JADX WARN: Code duplicated, block: B:55:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:58:0x0137  */
    /* JADX WARN: Code duplicated, block: B:76:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:0: B:66:0x0085->B:78:?, LOOP_END, SYNTHETIC] */
    public void a(int i, int i2, int i3, int i4, boolean z, com.finogeeks.lib.applet.f.c.e eVar, p pVar) throws Throwable {
        if (this.g != null) {
            throw new IllegalStateException("already connected");
        }
        List<k> listB = this.c.a().b();
        b bVar = new b(listB);
        if (this.c.a().j() == null) {
            if (!listB.contains(k.i)) {
                throw new e(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strG = this.c.a().k().g();
            if (!com.finogeeks.lib.applet.f.c.i0.j.f.c().b(strG)) {
                throw new e(new UnknownServiceException("CLEARTEXT communication to " + strG + " not permitted by network security policy"));
            }
        } else if (this.c.a().e().contains(y.H2_PRIOR_KNOWLEDGE)) {
            throw new e(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        e eVar2 = null;
        while (true) {
            try {
                if (this.c.c()) {
                    a(i, i2, i3, eVar, pVar);
                    if (this.d == null) {
                        break;
                    }
                } else {
                    try {
                        a(i, i2, eVar, pVar);
                    } catch (IOException e) {
                        e = e;
                        com.finogeeks.lib.applet.f.c.i0.c.a(this.e);
                        com.finogeeks.lib.applet.f.c.i0.c.a(this.d);
                        this.e = null;
                        this.d = null;
                        this.i = null;
                        this.j = null;
                        this.f = null;
                        this.g = null;
                        this.h = null;
                        pVar.a(eVar, this.c.d(), this.c.b(), null, e);
                        if (eVar2 == null) {
                            eVar2 = new e(e);
                        } else {
                            eVar2.a(e);
                        }
                        if (z) {
                            throw eVar2;
                        }
                        if (bVar.a(e)) {
                            throw eVar2;
                        }
                    }
                }
                try {
                    a(bVar, i4, eVar, pVar);
                    pVar.a(eVar, this.c.d(), this.c.b(), this.g);
                    break;
                } catch (IOException e2) {
                    e = e2;
                    com.finogeeks.lib.applet.f.c.i0.c.a(this.e);
                    com.finogeeks.lib.applet.f.c.i0.c.a(this.d);
                    this.e = null;
                    this.d = null;
                    this.i = null;
                    this.j = null;
                    this.f = null;
                    this.g = null;
                    this.h = null;
                    pVar.a(eVar, this.c.d(), this.c.b(), null, e);
                    if (eVar2 == null) {
                        eVar2 = new e(e);
                    } else {
                        eVar2.a(e);
                    }
                    if (z) {
                        throw eVar2;
                    }
                    if (bVar.a(e)) {
                        throw eVar2;
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
        }
        if (this.c.c() && this.d == null) {
            throw new e(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        if (this.h != null) {
            synchronized (this.b) {
                this.m = this.h.b();
            }
        }
    }

    public void b() {
        com.finogeeks.lib.applet.f.c.i0.c.a(this.d);
    }

    public r c() {
        return this.f;
    }

    public boolean d() {
        return this.h != null;
    }

    public e0 e() {
        return this.c;
    }

    public Socket f() {
        return this.e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.c.a().k().g());
        sb.append(":");
        sb.append(this.c.a().k().k());
        sb.append(", proxy=");
        sb.append(this.c.b());
        sb.append(" hostAddress=");
        sb.append(this.c.d());
        sb.append(" cipherSuite=");
        r rVar = this.f;
        sb.append(rVar != null ? rVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }

    private void a(int i, int i2, int i3, com.finogeeks.lib.applet.f.c.e eVar, p pVar) throws IOException {
        a0 a0VarG = g();
        t tVarG = a0VarG.g();
        for (int i4 = 0; i4 < 21; i4++) {
            a(i, i2, eVar, pVar);
            a0VarG = a(i2, i3, a0VarG, tVarG);
            if (a0VarG == null) {
                return;
            }
            com.finogeeks.lib.applet.f.c.i0.c.a(this.d);
            this.d = null;
            this.j = null;
            this.i = null;
            pVar.a(eVar, this.c.d(), this.c.b(), null);
        }
    }

    private void a(int i, int i2, com.finogeeks.lib.applet.f.c.e eVar, p pVar) throws IOException {
        Proxy proxyB = this.c.b();
        try {
            this.d = (proxyB.type() == Proxy.Type.DIRECT || proxyB.type() == Proxy.Type.HTTP) ? this.c.a().i().createSocket() : new Socket(proxyB);
            pVar.a(eVar, this.c.d(), proxyB);
            this.d.setSoTimeout(i2);
            try {
                com.finogeeks.lib.applet.f.c.i0.j.f.c().a(this.d, this.c.d(), i);
                try {
                    this.i = n.a(n.b(this.d));
                    this.j = n.a(n.a(this.d));
                } catch (NullPointerException e) {
                    if (y8.y.equals(e.getMessage())) {
                        throw new IOException(e);
                    }
                }
            } catch (ConnectException e2) {
                ConnectException connectException = new ConnectException("Failed to connect to " + this.c.d());
                connectException.initCause(e2);
                throw connectException;
            }
        } catch (RuntimeException e3) {
            throw new IOException("Socket creation failed: " + e3.getMessage(), e3);
        }
    }

    private void a(b bVar, int i, com.finogeeks.lib.applet.f.c.e eVar, p pVar) throws Throwable {
        if (this.c.a().j() == null) {
            if (this.c.a().e().contains(y.H2_PRIOR_KNOWLEDGE)) {
                this.e = this.d;
                this.g = y.H2_PRIOR_KNOWLEDGE;
                a(i);
                return;
            } else {
                this.e = this.d;
                this.g = y.HTTP_1_1;
                return;
            }
        }
        pVar.g(eVar);
        a(bVar);
        pVar.a(eVar, this.f);
        if (this.g == y.HTTP_2) {
            a(i);
        }
    }

    private void a(int i) throws SocketException {
        this.e.setSoTimeout(0);
        com.finogeeks.lib.applet.f.c.i0.i.g gVarA = new com.finogeeks.lib.applet.f.c.i0.i.g.C0073g(true).a(this.e, this.c.a().k().g(), this.i, this.j).a(this).a(i).a();
        this.h = gVarA;
        gVarA.c();
    }

    private void a(b bVar) throws Throwable {
        com.finogeeks.lib.applet.f.c.a aVarA = this.c.a();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) aVarA.j().createSocket(this.d, aVarA.k().g(), aVarA.k().k(), true);
                try {
                    k kVarA = bVar.a(sSLSocket2);
                    if (kVarA.c()) {
                        com.finogeeks.lib.applet.f.c.i0.j.f.c().a(sSLSocket2, aVarA.k().g(), aVarA.e());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    r rVarA = r.a(session);
                    if (aVarA.d().verify(aVarA.k().g(), session)) {
                        aVarA.a().a(aVarA.k().g(), rVarA.b());
                        String strB = kVarA.c() ? com.finogeeks.lib.applet.f.c.i0.j.f.c().b(sSLSocket2) : null;
                        this.e = sSLSocket2;
                        this.i = n.a(n.b(sSLSocket2));
                        this.j = n.a(n.a(this.e));
                        this.f = rVarA;
                        this.g = strB != null ? y.a(strB) : y.HTTP_1_1;
                        if (sSLSocket2 != null) {
                            com.finogeeks.lib.applet.f.c.i0.j.f.c().a(sSLSocket2);
                            return;
                        }
                        return;
                    }
                    X509Certificate x509Certificate = (X509Certificate) rVarA.b().get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + aVarA.k().g() + " not verified:\n    certificate: " + com.finogeeks.lib.applet.f.c.g.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + com.finogeeks.lib.applet.f.c.i0.k.d.a(x509Certificate));
                } catch (AssertionError e) {
                    e = e;
                    if (!com.finogeeks.lib.applet.f.c.i0.c.a(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (RuntimeException e2) {
                    e = e2;
                    throw new IOException("TLS setup failed: " + e.getMessage(), e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        com.finogeeks.lib.applet.f.c.i0.j.f.c().a(sSLSocket);
                    }
                    com.finogeeks.lib.applet.f.c.i0.c.a((Socket) sSLSocket);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (AssertionError e3) {
            e = e3;
        } catch (RuntimeException e4) {
            e = e4;
        }
    }

    private a0 a(int i, int i2, a0 a0Var, t tVar) throws IOException {
        String str = "CONNECT " + com.finogeeks.lib.applet.f.c.i0.c.a(tVar, true) + " HTTP/1.1";
        while (true) {
            com.finogeeks.lib.applet.f.c.i0.h.a aVar = new com.finogeeks.lib.applet.f.c.i0.h.a(null, null, this.i, this.j);
            this.i.g().a(i, TimeUnit.MILLISECONDS);
            this.j.g().a(i2, TimeUnit.MILLISECONDS);
            aVar.a(a0Var.c(), str);
            aVar.a();
            c0 c0VarA = aVar.a(false).a(a0Var).a();
            long jA = com.finogeeks.lib.applet.f.c.i0.g.e.a(c0VarA);
            if (jA == -1) {
                jA = 0;
            }
            u uVarB = aVar.b(jA);
            com.finogeeks.lib.applet.f.c.i0.c.b(uVarB, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            uVarB.close();
            int iD = c0VarA.d();
            if (iD == 200) {
                if (this.i.f().m() && this.j.f().m()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iD == 407) {
                a0 a0VarA = this.c.a().g().a(this.c, c0VarA);
                if (a0VarA != null) {
                    if ("close".equalsIgnoreCase(c0VarA.a("Connection"))) {
                        return a0VarA;
                    }
                    a0Var = a0VarA;
                } else {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + c0VarA.d());
            }
        }
    }

    public boolean a(com.finogeeks.lib.applet.f.c.a aVar, @Nullable e0 e0Var) {
        if (this.n.size() >= this.m || this.k || !com.finogeeks.lib.applet.f.c.i0.a.a.a(this.c.a(), aVar)) {
            return false;
        }
        if (aVar.k().g().equals(e().a().k().g())) {
            return true;
        }
        if (this.h == null || e0Var == null || e0Var.b().type() != Proxy.Type.DIRECT || this.c.b().type() != Proxy.Type.DIRECT || !this.c.d().equals(e0Var.d()) || e0Var.a().d() != com.finogeeks.lib.applet.f.c.i0.k.d.a || !a(aVar.k())) {
            return false;
        }
        try {
            aVar.a().a(aVar.k().g(), c().b());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean a(t tVar) {
        if (tVar.k() != this.c.a().k().k()) {
            return false;
        }
        if (tVar.g().equals(this.c.a().k().g())) {
            return true;
        }
        return this.f != null && com.finogeeks.lib.applet.f.c.i0.k.d.a.a(tVar.g(), (X509Certificate) this.f.b().get(0));
    }

    public com.finogeeks.lib.applet.f.c.i0.g.c a(x xVar, com.finogeeks.lib.applet.f.c.u.a aVar, g gVar) throws SocketException {
        com.finogeeks.lib.applet.f.c.i0.i.g gVar2 = this.h;
        if (gVar2 != null) {
            return new com.finogeeks.lib.applet.f.c.i0.i.f(xVar, aVar, gVar, gVar2);
        }
        this.e.setSoTimeout(aVar.c());
        this.i.g().a(aVar.c(), TimeUnit.MILLISECONDS);
        this.j.g().a(aVar.d(), TimeUnit.MILLISECONDS);
        return new com.finogeeks.lib.applet.f.c.i0.h.a(xVar, gVar, this.i, this.j);
    }

    public com.finogeeks.lib.applet.f.c.i0.l.a.g a(g gVar) {
        return new a(this, true, this.i, this.j, gVar);
    }

    public boolean a(boolean z) {
        if (this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        com.finogeeks.lib.applet.f.c.i0.i.g gVar = this.h;
        if (gVar != null) {
            return !gVar.a();
        }
        if (z) {
            try {
                int soTimeout = this.e.getSoTimeout();
                try {
                    this.e.setSoTimeout(1);
                    if (this.i.m()) {
                        this.e.setSoTimeout(soTimeout);
                        return false;
                    }
                    this.e.setSoTimeout(soTimeout);
                    return true;
                } catch (Throwable th) {
                    this.e.setSoTimeout(soTimeout);
                    throw th;
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.i.g.h
    public void a(com.finogeeks.lib.applet.f.c.i0.i.i iVar) {
        iVar.a(com.finogeeks.lib.applet.f.c.i0.i.b.REFUSED_STREAM);
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.i.g.h
    public void a(com.finogeeks.lib.applet.f.c.i0.i.g gVar) {
        synchronized (this.b) {
            this.m = gVar.b();
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.i
    public y a() {
        return this.g;
    }
}
