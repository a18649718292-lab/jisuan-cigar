package com.finogeeks.lib.applet.f.c.i0.i;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.f.c.y;
import com.finogeeks.lib.applet.f.d.t;
import com.huawei.hms.network.embedded.w9;
import com.huawei.hms.network.embedded.x0;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Http2Codec.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements com.finogeeks.lib.applet.f.c.i0.g.c {
    private static final com.finogeeks.lib.applet.f.d.f f;
    private static final com.finogeeks.lib.applet.f.d.f g;
    private static final com.finogeeks.lib.applet.f.d.f h;
    private static final com.finogeeks.lib.applet.f.d.f i;
    private static final com.finogeeks.lib.applet.f.d.f j;
    private static final com.finogeeks.lib.applet.f.d.f k;
    private static final com.finogeeks.lib.applet.f.d.f l;
    private static final com.finogeeks.lib.applet.f.d.f m;
    private static final List<com.finogeeks.lib.applet.f.d.f> n;
    private static final List<com.finogeeks.lib.applet.f.d.f> o;
    private final u.a a;
    final com.finogeeks.lib.applet.f.c.i0.f.g b;
    private final g c;
    private i d;
    private final y e;

    /* JADX INFO: compiled from: Http2Codec.java */
    class a extends com.finogeeks.lib.applet.f.d.i {
        boolean c;
        long d;

        a(com.finogeeks.lib.applet.f.d.u uVar) {
            super(uVar);
            this.c = false;
            this.d = 0L;
        }

        private void a(IOException iOException) {
            if (this.c) {
                return;
            }
            this.c = true;
            f fVar = f.this;
            fVar.b.a(false, fVar, this.d, iOException);
        }

        @Override // com.finogeeks.lib.applet.f.d.i, com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            try {
                long jC = a().c(cVar, j);
                if (jC > 0) {
                    this.d += jC;
                }
                return jC;
            } catch (IOException e) {
                a(e);
                throw e;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.i, com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            super.close();
            a(null);
        }
    }

    static {
        com.finogeeks.lib.applet.f.d.f fVarC = com.finogeeks.lib.applet.f.d.f.c(w9.h);
        f = fVarC;
        com.finogeeks.lib.applet.f.d.f fVarC2 = com.finogeeks.lib.applet.f.d.f.c("host");
        g = fVarC2;
        com.finogeeks.lib.applet.f.d.f fVarC3 = com.finogeeks.lib.applet.f.d.f.c(w9.j);
        h = fVarC3;
        com.finogeeks.lib.applet.f.d.f fVarC4 = com.finogeeks.lib.applet.f.d.f.c(w9.k);
        i = fVarC4;
        com.finogeeks.lib.applet.f.d.f fVarC5 = com.finogeeks.lib.applet.f.d.f.c(w9.l);
        j = fVarC5;
        com.finogeeks.lib.applet.f.d.f fVarC6 = com.finogeeks.lib.applet.f.d.f.c(w9.m);
        k = fVarC6;
        com.finogeeks.lib.applet.f.d.f fVarC7 = com.finogeeks.lib.applet.f.d.f.c(w9.n);
        l = fVarC7;
        com.finogeeks.lib.applet.f.d.f fVarC8 = com.finogeeks.lib.applet.f.d.f.c(w9.o);
        m = fVarC8;
        n = com.finogeeks.lib.applet.f.c.i0.c.a(fVarC, fVarC2, fVarC3, fVarC4, fVarC6, fVarC5, fVarC7, fVarC8, c.f, c.g, c.h, c.i);
        o = com.finogeeks.lib.applet.f.c.i0.c.a(fVarC, fVarC2, fVarC3, fVarC4, fVarC6, fVarC5, fVarC7, fVarC8);
    }

    public f(x xVar, u.a aVar, com.finogeeks.lib.applet.f.c.i0.f.g gVar, g gVar2) {
        this.a = aVar;
        this.b = gVar;
        this.c = gVar2;
        this.e = xVar.v().contains(y.H2_PRIOR_KNOWLEDGE) ? y.H2_PRIOR_KNOWLEDGE : y.HTTP_2;
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public t a(a0 a0Var, long j2) {
        return this.d.d();
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void b() {
        this.c.flush();
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void cancel() {
        i iVar = this.d;
        if (iVar != null) {
            iVar.b(b.CANCEL);
        }
    }

    public static List<c> b(a0 a0Var) {
        s sVarC = a0Var.c();
        ArrayList arrayList = new ArrayList(sVarC.d() + 4);
        arrayList.add(new c(c.f, a0Var.e()));
        arrayList.add(new c(c.g, com.finogeeks.lib.applet.f.c.i0.g.i.a(a0Var.g())));
        String strA = a0Var.a("Host");
        if (strA != null) {
            arrayList.add(new c(c.i, strA));
        }
        arrayList.add(new c(c.h, a0Var.g().n()));
        int iD = sVarC.d();
        for (int i2 = 0; i2 < iD; i2++) {
            com.finogeeks.lib.applet.f.d.f fVarC = com.finogeeks.lib.applet.f.d.f.c(sVarC.a(i2).toLowerCase(Locale.US));
            if (!n.contains(fVarC)) {
                arrayList.add(new c(fVarC, sVarC.b(i2)));
            }
        }
        return arrayList;
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void a(a0 a0Var) {
        if (this.d != null) {
            return;
        }
        i iVarA = this.c.a(b(a0Var), a0Var.a() != null);
        this.d = iVarA;
        iVarA.h().a(this.a.c(), TimeUnit.MILLISECONDS);
        this.d.l().a(this.a.d(), TimeUnit.MILLISECONDS);
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void a() {
        this.d.d().close();
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public c0.a a(boolean z) throws ProtocolException {
        c0.a aVarA = a(this.d.j(), this.e);
        if (z && com.finogeeks.lib.applet.f.c.i0.a.a.a(aVarA) == 100) {
            return null;
        }
        return aVarA;
    }

    public static c0.a a(List<c> list, y yVar) throws ProtocolException {
        s.a aVar = new s.a();
        int size = list.size();
        com.finogeeks.lib.applet.f.c.i0.g.k kVarA = null;
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = list.get(i2);
            if (cVar == null) {
                if (kVarA != null && kVarA.b == 100) {
                    aVar = new s.a();
                    kVarA = null;
                }
            } else {
                com.finogeeks.lib.applet.f.d.f fVar = cVar.a;
                String strH = cVar.b.h();
                if (fVar.equals(c.e)) {
                    kVarA = com.finogeeks.lib.applet.f.c.i0.g.k.a("HTTP/1.1 " + strH);
                } else if (!o.contains(fVar)) {
                    com.finogeeks.lib.applet.f.c.i0.a.a.a(aVar, fVar.h(), strH);
                }
            }
        }
        if (kVarA != null) {
            return new c0.a().a(yVar).a(kVarA.b).a(kVarA.c).a(aVar.a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public d0 a(c0 c0Var) {
        com.finogeeks.lib.applet.f.c.i0.f.g gVar = this.b;
        gVar.f.e(gVar.e);
        return new com.finogeeks.lib.applet.f.c.i0.g.h(c0Var.a(x0.KEY_CONTENT_TYPE), com.finogeeks.lib.applet.f.c.i0.g.e.a(c0Var), com.finogeeks.lib.applet.f.d.n.a(new a(this.d.e())));
    }
}
