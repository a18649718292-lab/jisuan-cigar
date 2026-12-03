package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.net.Socket;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w8 {
    public static final /* synthetic */ boolean n = true;
    public final d9 a;
    public final p6 b;
    public final z8 c;
    public final t6 d;
    public final g7 e;
    public c9.a f;
    public c9.a g;
    public final c9 h;
    public y8 i;
    public boolean j;
    public x7 k;
    public int l;
    public int m;

    public w8(d9 d9Var, z8 z8Var, p6 p6Var, t6 t6Var, g7 g7Var) {
        this.a = d9Var;
        this.c = z8Var;
        this.b = p6Var;
        this.d = t6Var;
        this.e = g7Var;
        this.h = new c9(p6Var, z8Var.routeDatabase, t6Var, g7Var).a(d9Var.getRequest());
        this.l = 0;
        this.m = 0;
    }

    public w8(d9 d9Var, z8 z8Var, p6 p6Var, t6 t6Var, g7 g7Var, int i, int i2) {
        this(d9Var, z8Var, p6Var, t6Var, g7Var);
        this.l = i;
        this.m = i2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    private y8 a(int i, int i2, int i3, int i4, int i5, boolean z) throws Throwable {
        Socket socketC;
        Socket socketReleaseConnectionNoEvents;
        y8 y8Var;
        y8 y8Var2;
        x7 x7VarG;
        boolean z2;
        boolean z3;
        List<x7> listD;
        c9.a aVar;
        c9.a aVarF;
        synchronized (this.c) {
            if (this.a.isCanceled()) {
                throw new IOException("Canceled");
            }
            this.j = false;
            y8 y8Var3 = this.a.i;
            socketC = null;
            socketReleaseConnectionNoEvents = (this.a.i == null || !this.a.i.k) ? null : this.a.releaseConnectionNoEvents();
            if (this.a.i != null) {
                y8Var2 = this.a.i;
                y8Var = null;
            } else {
                y8Var = y8Var3;
                y8Var2 = null;
            }
            if (y8Var2 != null) {
                x7VarG = null;
                z2 = false;
            } else if (this.c.a(this.b, this.a, null, false)) {
                y8Var2 = this.a.i;
                x7VarG = null;
                z2 = true;
            } else {
                x7VarG = this.k;
                if (x7VarG != null) {
                    this.k = null;
                    c9.a aVar2 = this.g;
                    if (aVar2 != null) {
                        this.f = aVar2;
                    }
                } else if (f()) {
                    x7VarG = this.a.i.b();
                } else {
                    x7VarG = null;
                }
                z2 = false;
            }
        }
        f8.a(socketReleaseConnectionNoEvents);
        if (y8Var != null) {
            this.e.connectionReleased(this.d, y8Var);
        }
        if (z2) {
            this.e.connectionAcquired(this.d, y8Var2);
        }
        if (y8Var2 != null && (aVarF = this.a.i.f()) != null) {
            this.g = aVarF;
            return y8Var2;
        }
        if (x7VarG != null || ((aVar = this.f) != null && aVar.f())) {
            z3 = false;
        } else {
            this.f = this.h.b();
            z3 = true;
        }
        synchronized (this.c) {
            if (this.a.isCanceled()) {
                throw new IOException("Canceled");
            }
            if (z3) {
                listD = this.f.d();
                if (this.c.a(this.b, this.a, listD, false)) {
                    y8Var2 = this.a.i;
                    z2 = true;
                }
            } else {
                listD = null;
            }
            if (!z2) {
                if (x7VarG == null) {
                    x7VarG = this.f.g();
                }
                y8Var2 = new y8(this.c, x7VarG);
                y8Var2.a(this.f);
                if (this.f.a()) {
                    y8Var2.a(this.f.b(), this.l, i5, this.m);
                }
                this.i = y8Var2;
            }
        }
        if (!z2) {
            y8Var2.a(i, i2, i3, i4, i5, z, this.d, this.e);
            this.f.a(y8Var2.b());
            synchronized (this.c) {
                this.i = null;
                if (this.c.a(this.b, this.a, listD, true)) {
                    y8Var2.k = true;
                    socketC = y8Var2.c();
                    y8Var2 = this.a.i;
                    this.k = x7VarG;
                } else {
                    this.c.c(y8Var2);
                    this.a.acquireConnectionNoEvents(y8Var2);
                }
            }
            f8.a(socketC);
        }
        this.e.connectionAcquired(this.d, y8Var2);
        return y8Var2;
    }

    private y8 a(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) throws Throwable {
        while (true) {
            y8 y8VarA = a(i, i2, i3, i4, i5, z);
            synchronized (this.c) {
                if (y8VarA.m == 0 && !y8VarA.g()) {
                    return y8VarA;
                }
                if (y8VarA.a(z2)) {
                    return y8VarA;
                }
                y8VarA.h();
            }
        }
    }

    private boolean f() {
        y8 y8Var = this.a.i;
        return y8Var != null && y8Var.l == 0 && f8.a(y8Var.b().a().l(), this.b.l());
    }

    public g9 a(q7 q7Var, n7.a aVar, boolean z) {
        try {
            y8 y8VarA = a(aVar.d(), aVar.c(), aVar.b(), q7Var.v(), q7Var.p(), q7Var.B(), z);
            if (y8VarA.g() && y8VarA.m == 0) {
                m7 m7VarK = this.a.getRequest().k();
                q7Var.a(m7VarK.h(), m7VarK.n(), m7VarK.s());
            }
            return y8VarA.a(q7Var, aVar);
        } catch (b9 e) {
            e();
            throw e;
        } catch (IOException e2) {
            e();
            throw new b9(e2);
        }
    }

    public y8 a() {
        if (n || Thread.holdsLock(this.c)) {
            return this.i;
        }
        throw new AssertionError();
    }

    public void a(q7 q7Var, t7 t7Var) throws IOException {
        y8 y8Var;
        c9.a aVar;
        int iE = q7Var.e();
        int iA = q7Var.A();
        int iE2 = q7Var.E();
        int iV = q7Var.v();
        int iP = q7Var.p();
        boolean zB = q7Var.B();
        if (!t7Var.f()) {
            throw new IllegalArgumentException("a normal Request without http2ConnectionIndex");
        }
        if (Integer.parseInt(t7Var.a("Http2ConnectionIndex")) > this.c.a(this.b)) {
            if (this.k == null && ((aVar = this.f) == null || !aVar.f())) {
                this.f = this.h.b();
            }
            synchronized (this.c) {
                x7 x7VarG = this.f.g();
                this.k = x7VarG;
                y8Var = new y8(this.c, x7VarG);
                if (this.f.a()) {
                    y8Var.a(this.f.b(), this.l, iP, this.m);
                    y8Var.a(this.f);
                }
            }
            y8Var.a(iE, iA, iE2, iV, iP, zB, this.d, this.e);
            this.f.a(y8Var.b());
            y8Var.x = System.nanoTime();
            synchronized (this.c) {
                this.c.c(y8Var);
            }
        }
    }

    public c9.a b() {
        return this.f;
    }

    public boolean c() {
        synchronized (this.c) {
            boolean z = true;
            if (this.k != null) {
                return true;
            }
            if (f()) {
                this.k = this.a.i.b();
                return true;
            }
            c9.a aVar = this.f;
            if ((aVar == null || !aVar.f()) && !this.h.a()) {
                z = false;
            }
            return z;
        }
    }

    public boolean d() {
        boolean z;
        synchronized (this.c) {
            z = this.j;
        }
        return z;
    }

    public void e() {
        if (!n && Thread.holdsLock(this.c)) {
            throw new AssertionError();
        }
        synchronized (this.c) {
            this.j = true;
        }
    }
}
