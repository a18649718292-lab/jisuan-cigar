package com.finogeeks.lib.applet.f.c.i0.g;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.d.n;
import com.finogeeks.lib.applet.f.d.t;
import java.net.ProtocolException;

/* JADX INFO: compiled from: CallServerInterceptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements u {
    private final boolean a;

    /* JADX INFO: compiled from: CallServerInterceptor.java */
    static final class a extends com.finogeeks.lib.applet.f.d.h {
        long c;

        a(t tVar) {
            super(tVar);
        }

        @Override // com.finogeeks.lib.applet.f.d.h, com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c cVar, long j) {
            super.b(cVar, j);
            this.c += j;
        }
    }

    public b(boolean z) {
        this.a = z;
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a aVar) throws ProtocolException {
        g gVar = (g) aVar;
        c cVarH = gVar.h();
        com.finogeeks.lib.applet.f.c.i0.f.g gVarI = gVar.i();
        com.finogeeks.lib.applet.f.c.i0.f.c cVar = (com.finogeeks.lib.applet.f.c.i0.f.c) gVar.e();
        a0 a0VarA = gVar.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        gVar.g().d(gVar.f());
        cVarH.a(a0VarA);
        gVar.g().a(gVar.f(), a0VarA);
        c0.a aVarA = null;
        if (f.b(a0VarA.e()) && a0VarA.a() != null) {
            if ("100-continue".equalsIgnoreCase(a0VarA.a("Expect"))) {
                cVarH.b();
                gVar.g().f(gVar.f());
                aVarA = cVarH.a(true);
            }
            if (aVarA == null) {
                gVar.g().c(gVar.f());
                a aVar2 = new a(cVarH.a(a0VarA, a0VarA.a().a()));
                com.finogeeks.lib.applet.f.d.d dVarA = n.a(aVar2);
                a0VarA.a().a(dVarA);
                dVarA.close();
                gVar.g().a(gVar.f(), aVar2.c);
            } else if (!cVar.d()) {
                gVarI.e();
            }
        }
        cVarH.a();
        if (aVarA == null) {
            gVar.g().f(gVar.f());
            aVarA = cVarH.a(false);
        }
        c0 c0VarA = aVarA.a(a0VarA).a(gVarI.c().c()).b(jCurrentTimeMillis).a(System.currentTimeMillis()).a();
        int iD = c0VarA.d();
        if (iD == 100) {
            c0VarA = cVarH.a(false).a(a0VarA).a(gVarI.c().c()).b(jCurrentTimeMillis).a(System.currentTimeMillis()).a();
            iD = c0VarA.d();
        }
        gVar.g().a(gVar.f(), c0VarA);
        c0 c0VarA2 = (this.a && iD == 101) ? c0VarA.u().a(com.finogeeks.lib.applet.f.c.i0.c.c).a() : c0VarA.u().a(cVarH.a(c0VarA)).a();
        if ("close".equalsIgnoreCase(c0VarA2.x().a("Connection")) || "close".equalsIgnoreCase(c0VarA2.a("Connection"))) {
            gVarI.e();
        }
        if ((iD != 204 && iD != 205) || c0VarA2.a().d() <= 0) {
            return c0VarA2;
        }
        throw new ProtocolException("HTTP " + iD + " had non-zero Content-Length: " + c0VarA2.a().d());
    }
}
