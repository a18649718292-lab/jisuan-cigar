package com.finogeeks.lib.applet.f.c.i0.f;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.x;

/* JADX INFO: compiled from: ConnectInterceptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements u {
    public final x a;

    public a(x xVar) {
        this.a = xVar;
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a aVar) {
        com.finogeeks.lib.applet.f.c.i0.g.g gVar = (com.finogeeks.lib.applet.f.c.i0.g.g) aVar;
        a0 a0VarA = gVar.a();
        g gVarI = gVar.i();
        return gVar.a(a0VarA, gVarI, gVarI.a(this.a, aVar, !a0VarA.e().equals("GET")), gVarI.c());
    }
}
