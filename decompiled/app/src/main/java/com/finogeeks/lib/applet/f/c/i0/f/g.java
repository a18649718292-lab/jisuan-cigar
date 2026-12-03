package com.finogeeks.lib.applet.f.c.i0.f;

import com.finogeeks.lib.applet.f.c.e0;
import com.finogeeks.lib.applet.f.c.i0.i.n;
import com.finogeeks.lib.applet.f.c.j;
import com.finogeeks.lib.applet.f.c.p;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.x;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* JADX INFO: compiled from: StreamAllocation.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    static final /* synthetic */ boolean o = true;
    public final com.finogeeks.lib.applet.f.c.a a;
    private f.a b;
    private e0 c;
    private final j d;
    public final com.finogeeks.lib.applet.f.c.e e;
    public final p f;
    private final Object g;
    private final f h;
    private int i;
    private c j;
    private boolean k;
    private boolean l;
    private boolean m;
    private com.finogeeks.lib.applet.f.c.i0.g.c n;

    /* JADX INFO: compiled from: StreamAllocation.java */
    public static final class a extends WeakReference<g> {
        public final Object a;

        a(g gVar, Object obj) {
            super(gVar);
            this.a = obj;
        }
    }

    public g(j jVar, com.finogeeks.lib.applet.f.c.a aVar, com.finogeeks.lib.applet.f.c.e eVar, p pVar, Object obj) {
        this.d = jVar;
        this.a = aVar;
        this.e = eVar;
        this.f = pVar;
        this.h = new f(aVar, i(), eVar, pVar);
        this.g = obj;
    }

    private Socket h() {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        c cVar = this.j;
        if (cVar == null || !cVar.k) {
            return null;
        }
        return a(false, false, true);
    }

    private d i() {
        return com.finogeeks.lib.applet.f.c.i0.a.a.a(this.d);
    }

    public com.finogeeks.lib.applet.f.c.i0.g.c a(x xVar, u.a aVar, boolean z) {
        try {
            com.finogeeks.lib.applet.f.c.i0.g.c cVarA = a(aVar.b(), aVar.c(), aVar.d(), xVar.u(), xVar.A(), z).a(xVar, aVar, this);
            synchronized (this.d) {
                this.n = cVarA;
            }
            return cVarA;
        } catch (IOException e) {
            throw new e(e);
        }
    }

    public com.finogeeks.lib.applet.f.c.i0.g.c b() {
        com.finogeeks.lib.applet.f.c.i0.g.c cVar;
        synchronized (this.d) {
            cVar = this.n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.j;
    }

    public boolean d() {
        f.a aVar;
        return this.c != null || ((aVar = this.b) != null && aVar.b()) || this.h.a();
    }

    public void e() {
        c cVar;
        Socket socketA;
        synchronized (this.d) {
            cVar = this.j;
            socketA = a(true, false, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.finogeeks.lib.applet.f.c.i0.c.a(socketA);
        if (cVar != null) {
            this.f.b(this.e, cVar);
        }
    }

    public void f() {
        c cVar;
        Socket socketA;
        synchronized (this.d) {
            cVar = this.j;
            socketA = a(false, true, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.finogeeks.lib.applet.f.c.i0.c.a(socketA);
        if (cVar != null) {
            this.f.b(this.e, cVar);
            this.f.a(this.e);
        }
    }

    public e0 g() {
        return this.c;
    }

    public String toString() {
        c cVarC = c();
        return cVarC != null ? cVarC.toString() : this.a.toString();
    }

    private void b(c cVar) {
        int size = cVar.n.size();
        for (int i = 0; i < size; i++) {
            if (cVar.n.get(i).get() == this) {
                cVar.n.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private c a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            c cVarA = a(i, i2, i3, i4, z);
            synchronized (this.d) {
                if (cVarA.l == 0) {
                    return cVarA;
                }
                if (cVarA.a(z2)) {
                    return cVarA;
                }
                e();
            }
        }
    }

    private c a(int i, int i2, int i3, int i4, boolean z) throws Throwable {
        c cVar;
        Socket socketH;
        c cVar2;
        Socket socketA;
        e0 e0VarC;
        boolean z2;
        boolean z3;
        f.a aVar;
        synchronized (this.d) {
            if (!this.l) {
                if (this.n == null) {
                    if (!this.m) {
                        cVar = this.j;
                        socketH = h();
                        cVar2 = this.j;
                        socketA = null;
                        if (cVar2 != null) {
                            cVar = null;
                        } else {
                            cVar2 = null;
                        }
                        if (!this.k) {
                            cVar = null;
                        }
                        if (cVar2 == null) {
                            com.finogeeks.lib.applet.f.c.i0.a.a.a(this.d, this.a, this, null);
                            c cVar3 = this.j;
                            if (cVar3 != null) {
                                cVar2 = cVar3;
                                z2 = true;
                                e0VarC = null;
                            } else {
                                e0VarC = this.c;
                            }
                        } else {
                            e0VarC = null;
                        }
                        z2 = false;
                    } else {
                        throw new IOException("Canceled");
                    }
                } else {
                    throw new IllegalStateException("codec != null");
                }
            } else {
                throw new IllegalStateException("released");
            }
        }
        com.finogeeks.lib.applet.f.c.i0.c.a(socketH);
        if (cVar != null) {
            this.f.b(this.e, cVar);
        }
        if (z2) {
            this.f.a(this.e, cVar2);
        }
        if (cVar2 != null) {
            return cVar2;
        }
        if (e0VarC != null || ((aVar = this.b) != null && aVar.b())) {
            z3 = false;
        } else {
            this.b = this.h.b();
            z3 = true;
        }
        synchronized (this.d) {
            if (this.m) {
                throw new IOException("Canceled");
            }
            if (z3) {
                List<e0> listA = this.b.a();
                int size = listA.size();
                for (int i5 = 0; i5 < size; i5++) {
                    e0 e0Var = listA.get(i5);
                    com.finogeeks.lib.applet.f.c.i0.a.a.a(this.d, this.a, this, e0Var);
                    c cVar4 = this.j;
                    if (cVar4 != null) {
                        this.c = e0Var;
                        cVar2 = cVar4;
                        z2 = true;
                        break;
                    }
                }
            }
            if (!z2) {
                if (e0VarC == null) {
                    e0VarC = this.b.c();
                }
                this.c = e0VarC;
                this.i = 0;
                cVar2 = new c(this.d, e0VarC);
                a(cVar2, false);
            }
        }
        if (z2) {
            this.f.a(this.e, cVar2);
            return cVar2;
        }
        cVar2.a(i, i2, i3, i4, z, this.e, this.f);
        i().a(cVar2.e());
        synchronized (this.d) {
            this.k = true;
            com.finogeeks.lib.applet.f.c.i0.a.a.b(this.d, cVar2);
            if (cVar2.d()) {
                socketA = com.finogeeks.lib.applet.f.c.i0.a.a.a(this.d, this.a, this);
                cVar2 = this.j;
            }
        }
        com.finogeeks.lib.applet.f.c.i0.c.a(socketA);
        this.f.a(this.e, cVar2);
        return cVar2;
    }

    public void a(boolean z, com.finogeeks.lib.applet.f.c.i0.g.c cVar, long j, IOException iOException) {
        c cVar2;
        Socket socketA;
        boolean z2;
        this.f.b(this.e, j);
        synchronized (this.d) {
            if (cVar != null) {
                if (cVar == this.n) {
                    if (!z) {
                        this.j.l++;
                    }
                    cVar2 = this.j;
                    socketA = a(z, false, true);
                    if (this.j != null) {
                        cVar2 = null;
                    }
                    z2 = this.l;
                }
            }
            throw new IllegalStateException("expected " + this.n + " but was " + cVar);
        }
        com.finogeeks.lib.applet.f.c.i0.c.a(socketA);
        if (cVar2 != null) {
            this.f.b(this.e, cVar2);
        }
        if (iOException != null) {
            this.f.a(this.e, iOException);
        } else if (z2) {
            this.f.a(this.e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    private Socket a(boolean z, boolean z2, boolean z3) {
        Socket socketF;
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (z3) {
            this.n = null;
        }
        if (z2) {
            this.l = true;
        }
        c cVar = this.j;
        if (cVar == null) {
            return null;
        }
        if (z) {
            cVar.k = true;
        }
        if (this.n != null) {
            return null;
        }
        if (!this.l && !this.j.k) {
            return null;
        }
        b(this.j);
        if (this.j.n.isEmpty()) {
            this.j.o = System.nanoTime();
            if (com.finogeeks.lib.applet.f.c.i0.a.a.a(this.d, this.j)) {
                socketF = this.j.f();
            } else {
                socketF = null;
            }
        } else {
            socketF = null;
        }
        this.j = null;
        return socketF;
    }

    public void a() {
        com.finogeeks.lib.applet.f.c.i0.g.c cVar;
        c cVar2;
        synchronized (this.d) {
            this.m = true;
            cVar = this.n;
            cVar2 = this.j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    public void a(IOException iOException) {
        c cVar;
        boolean z;
        Socket socketA;
        synchronized (this.d) {
            cVar = null;
            if (iOException instanceof n) {
                com.finogeeks.lib.applet.f.c.i0.i.b bVar = ((n) iOException).b;
                if (bVar == com.finogeeks.lib.applet.f.c.i0.i.b.REFUSED_STREAM) {
                    int i = this.i + 1;
                    this.i = i;
                    if (i > 1) {
                        this.c = null;
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (bVar != com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL) {
                    this.c = null;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                c cVar2 = this.j;
                if (cVar2 == null || (cVar2.d() && !(iOException instanceof com.finogeeks.lib.applet.f.c.i0.i.a))) {
                    z = false;
                } else {
                    if (this.j.l == 0) {
                        e0 e0Var = this.c;
                        if (e0Var != null && iOException != null) {
                            this.h.a(e0Var, iOException);
                        }
                        this.c = null;
                    }
                    z = true;
                }
            }
            c cVar3 = this.j;
            socketA = a(z, false, true);
            if (this.j == null && this.k) {
                cVar = cVar3;
            }
        }
        com.finogeeks.lib.applet.f.c.i0.c.a(socketA);
        if (cVar != null) {
            this.f.b(this.e, cVar);
        }
    }

    public void a(c cVar, boolean z) {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.j == null) {
            this.j = cVar;
            this.k = z;
            cVar.n.add(new a(this, this.g));
            return;
        }
        throw new IllegalStateException();
    }

    public Socket a(c cVar) {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.n == null && this.j.n.size() == 1) {
            Reference<g> reference = this.j.n.get(0);
            Socket socketA = a(true, false, false);
            this.j = cVar;
            cVar.n.add(reference);
            return socketA;
        }
        throw new IllegalStateException();
    }
}
