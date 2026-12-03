package com.finogeeks.lib.applet.f.c.i0.e;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.i0.g.f;
import com.finogeeks.lib.applet.f.c.i0.g.h;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.y;
import com.finogeeks.lib.applet.f.d.e;
import com.finogeeks.lib.applet.f.d.n;
import com.finogeeks.lib.applet.f.d.t;
import com.finogeeks.lib.applet.f.d.v;
import com.huawei.hms.network.embedded.x0;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheInterceptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements u {
    final d a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.c.i0.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheInterceptor.java */
    class C0071a implements com.finogeeks.lib.applet.f.d.u {
        boolean b;
        final /* synthetic */ e c;
        final /* synthetic */ b d;
        final /* synthetic */ com.finogeeks.lib.applet.f.d.d e;

        C0071a(a aVar, e eVar, b bVar, com.finogeeks.lib.applet.f.d.d dVar) {
            this.c = eVar;
            this.d = bVar;
            this.e = dVar;
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            try {
                long jC = this.c.c(cVar, j);
                if (jC != -1) {
                    cVar.a(this.e.f(), cVar.v() - jC, jC);
                    this.e.i();
                    return jC;
                }
                if (!this.b) {
                    this.b = true;
                    this.e.close();
                }
                return -1L;
            } catch (IOException e) {
                if (!this.b) {
                    this.b = true;
                    this.d.a();
                }
                throw e;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.b && !com.finogeeks.lib.applet.f.c.i0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                this.b = true;
                this.d.a();
            }
            this.c.close();
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public v g() {
            return this.c.g();
        }
    }

    public a(d dVar) {
        this.a = dVar;
    }

    static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a aVar) {
        d dVar = this.a;
        c0 c0VarA = dVar != null ? dVar.a(aVar.a()) : null;
        c cVarA = new c.a(System.currentTimeMillis(), aVar.a(), c0VarA).a();
        a0 a0Var = cVarA.a;
        c0 c0Var = cVarA.b;
        d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.a(cVarA);
        }
        if (c0VarA != null && c0Var == null) {
            com.finogeeks.lib.applet.f.c.i0.c.a(c0VarA.a());
        }
        if (a0Var == null && c0Var == null) {
            return new c0.a().a(aVar.a()).a(y.HTTP_1_1).a(504).a("Unsatisfiable Request (only-if-cached)").a(com.finogeeks.lib.applet.f.c.i0.c.c).b(-1L).a(System.currentTimeMillis()).a();
        }
        if (a0Var == null) {
            return c0Var.u().a(a(c0Var)).a();
        }
        try {
            c0 c0VarA2 = aVar.a(a0Var);
            if (c0VarA2 == null && c0VarA != null) {
                com.finogeeks.lib.applet.f.c.i0.c.a(c0VarA.a());
            }
            if (c0Var != null) {
                if (c0VarA2.d() == 304) {
                    c0 c0VarA3 = c0Var.u().a(a(c0Var.q(), c0VarA2.q())).b(c0VarA2.y()).a(c0VarA2.w()).a(a(c0Var)).b(a(c0VarA2)).a();
                    c0VarA2.a().close();
                    this.a.a();
                    this.a.a(c0Var, c0VarA3);
                    return c0VarA3;
                }
                com.finogeeks.lib.applet.f.c.i0.c.a(c0Var.a());
            }
            c0 c0VarA4 = c0VarA2.u().a(a(c0Var)).b(a(c0VarA2)).a();
            if (this.a != null) {
                if (com.finogeeks.lib.applet.f.c.i0.g.e.b(c0VarA4) && c.a(c0VarA4, a0Var)) {
                    return a(this.a.a(c0VarA4), c0VarA4);
                }
                if (f.a(a0Var.e())) {
                    try {
                        this.a.b(a0Var);
                    } catch (IOException unused) {
                    }
                }
            }
            return c0VarA4;
        } catch (Throwable th) {
            if (c0VarA != null) {
                com.finogeeks.lib.applet.f.c.i0.c.a(c0VarA.a());
            }
            throw th;
        }
    }

    private static c0 a(c0 c0Var) {
        return (c0Var == null || c0Var.a() == null) ? c0Var : c0Var.u().a((d0) null).a();
    }

    private c0 a(b bVar, c0 c0Var) {
        t tVarD;
        if (bVar == null || (tVarD = bVar.d()) == null) {
            return c0Var;
        }
        return c0Var.u().a(new h(c0Var.a(x0.KEY_CONTENT_TYPE), c0Var.a().d(), n.a(new C0071a(this, c0Var.a().q(), bVar, n.a(tVarD))))).a();
    }

    private static s a(s sVar, s sVar2) {
        s.a aVar = new s.a();
        int iD = sVar.d();
        for (int i = 0; i < iD; i++) {
            String strA = sVar.a(i);
            String strB = sVar.b(i);
            if ((!"Warning".equalsIgnoreCase(strA) || !strB.startsWith("1")) && (a(strA) || !b(strA) || sVar2.a(strA) == null)) {
                com.finogeeks.lib.applet.f.c.i0.a.a.a(aVar, strA, strB);
            }
        }
        int iD2 = sVar2.d();
        for (int i2 = 0; i2 < iD2; i2++) {
            String strA2 = sVar2.a(i2);
            if (!a(strA2) && b(strA2)) {
                com.finogeeks.lib.applet.f.c.i0.a.a.a(aVar, strA2, sVar2.b(i2));
            }
        }
        return aVar.a();
    }

    static boolean a(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || x0.KEY_CONTENT_TYPE.equalsIgnoreCase(str);
    }
}
