package com.finogeeks.lib.applet.f.c.i0.g;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.l;
import com.finogeeks.lib.applet.f.c.m;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.d.n;
import com.huawei.hms.network.embedded.j2;
import com.huawei.hms.network.embedded.x0;
import java.util.List;

/* JADX INFO: compiled from: BridgeInterceptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements u {
    private final m a;

    public a(m mVar) {
        this.a = mVar;
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a aVar) {
        a0 a0VarA = aVar.a();
        a0.a aVarF = a0VarA.f();
        b0 b0VarA = a0VarA.a();
        if (b0VarA != null) {
            v vVarB = b0VarA.b();
            if (vVarB != null) {
                aVarF.b(x0.KEY_CONTENT_TYPE, vVarB.toString());
            }
            long jA = b0VarA.a();
            if (jA != -1) {
                aVarF.b("Content-Length", Long.toString(jA));
                aVarF.a("Transfer-Encoding");
            } else {
                aVarF.b("Transfer-Encoding", "chunked");
                aVarF.a("Content-Length");
            }
        }
        boolean z = false;
        if (a0VarA.a("Host") == null) {
            aVarF.b("Host", com.finogeeks.lib.applet.f.c.i0.c.a(a0VarA.g(), false));
        }
        if (a0VarA.a("Connection") == null) {
            aVarF.b("Connection", "Keep-Alive");
        }
        if (a0VarA.a(j2.v) == null && a0VarA.a("Range") == null) {
            aVarF.b(j2.v, "gzip");
            z = true;
        }
        List<l> listA = this.a.a(a0VarA.g());
        if (!listA.isEmpty()) {
            aVarF.b("Cookie", a(listA));
        }
        if (a0VarA.a("User-Agent") == null) {
            aVarF.b("User-Agent", com.finogeeks.lib.applet.f.c.i0.d.a());
        }
        c0 c0VarA = aVar.a(aVarF.a());
        e.a(this.a, a0VarA.g(), c0VarA.q());
        c0.a aVarA = c0VarA.u().a(a0VarA);
        if (z && "gzip".equalsIgnoreCase(c0VarA.a("Content-Encoding")) && e.b(c0VarA)) {
            com.finogeeks.lib.applet.f.d.l lVar = new com.finogeeks.lib.applet.f.d.l(c0VarA.a().q());
            aVarA.a(c0VarA.q().c().b("Content-Encoding").b("Content-Length").a());
            aVarA.a(new h(c0VarA.a(x0.KEY_CONTENT_TYPE), -1L, n.a(lVar)));
        }
        return aVarA.a();
    }

    private String a(List<l> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            l lVar = list.get(i);
            sb.append(lVar.e());
            sb.append('=');
            sb.append(lVar.i());
        }
        return sb.toString();
    }
}
