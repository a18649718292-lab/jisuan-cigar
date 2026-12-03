package com.finogeeks.lib.applet.f.c.i0.g;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.p;
import com.finogeeks.lib.applet.f.c.u;
import java.util.List;

/* JADX INFO: compiled from: RealInterceptorChain.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements u.a {
    private final List<u> a;
    private final com.finogeeks.lib.applet.f.c.i0.f.g b;
    private final c c;
    private final com.finogeeks.lib.applet.f.c.i0.f.c d;
    private final int e;
    private final a0 f;
    private final com.finogeeks.lib.applet.f.c.e g;
    private final p h;
    private final int i;
    private final int j;
    private final int k;
    private int l;

    public g(List<u> list, com.finogeeks.lib.applet.f.c.i0.f.g gVar, c cVar, com.finogeeks.lib.applet.f.c.i0.f.c cVar2, int i, a0 a0Var, com.finogeeks.lib.applet.f.c.e eVar, p pVar, int i2, int i3, int i4) {
        this.a = list;
        this.d = cVar2;
        this.b = gVar;
        this.c = cVar;
        this.e = i;
        this.f = a0Var;
        this.g = eVar;
        this.h = pVar;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    @Override // com.finogeeks.lib.applet.f.c.u.a
    public a0 a() {
        return this.f;
    }

    @Override // com.finogeeks.lib.applet.f.c.u.a
    public int b() {
        return this.i;
    }

    @Override // com.finogeeks.lib.applet.f.c.u.a
    public int c() {
        return this.j;
    }

    @Override // com.finogeeks.lib.applet.f.c.u.a
    public int d() {
        return this.k;
    }

    @Override // com.finogeeks.lib.applet.f.c.u.a
    public com.finogeeks.lib.applet.f.c.i e() {
        return this.d;
    }

    public com.finogeeks.lib.applet.f.c.e f() {
        return this.g;
    }

    public p g() {
        return this.h;
    }

    public c h() {
        return this.c;
    }

    public com.finogeeks.lib.applet.f.c.i0.f.g i() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.f.c.u.a
    public c0 a(a0 a0Var) {
        return a(a0Var, this.b, this.c, this.d);
    }

    public c0 a(a0 a0Var, com.finogeeks.lib.applet.f.c.i0.f.g gVar, c cVar, com.finogeeks.lib.applet.f.c.i0.f.c cVar2) {
        if (this.e < this.a.size()) {
            this.l++;
            if (this.c != null && !this.d.a(a0Var.g())) {
                throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must retain the same host and port");
            }
            if (this.c != null && this.l > 1) {
                throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must call proceed() exactly once");
            }
            g gVar2 = new g(this.a, gVar, cVar, cVar2, this.e + 1, a0Var, this.g, this.h, this.i, this.j, this.k);
            u uVar = this.a.get(this.e);
            c0 c0VarA = uVar.a(gVar2);
            if (cVar != null && this.e + 1 < this.a.size() && gVar2.l != 1) {
                throw new IllegalStateException("network interceptor " + uVar + " must call proceed() exactly once");
            }
            if (c0VarA != null) {
                if (c0VarA.a() != null) {
                    return c0VarA;
                }
                throw new IllegalStateException("interceptor " + uVar + " returned a response with no body");
            }
            throw new NullPointerException("interceptor " + uVar + " returned null");
        }
        throw new AssertionError();
    }
}
