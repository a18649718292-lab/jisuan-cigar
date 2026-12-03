package com.finogeeks.lib.applet.f.c;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: RealCall.java */
/* JADX INFO: loaded from: classes.dex */
final class z implements e {
    final x b;
    final com.finogeeks.lib.applet.f.c.i0.g.j c;
    private p d;
    final a0 e;
    final boolean f;
    private boolean g;

    /* JADX INFO: compiled from: RealCall.java */
    final class a extends com.finogeeks.lib.applet.f.c.i0.b {
        private final f c;

        a(f fVar) {
            super("OkHttp %s", z.this.f());
            this.c = fVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        protected void b() {
            RuntimeException e;
            boolean z;
            boolean z2 = false;
            try {
                try {
                    c0 c0VarE = z.this.e();
                    z = true;
                    try {
                        if (z.this.c.b()) {
                            this.c.onFailure(z.this, new IOException("Canceled"));
                        } else {
                            this.c.onResponse(z.this, c0VarE);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        z2 = true;
                        if (z2) {
                            com.finogeeks.lib.applet.f.c.i0.j.f.c().a(4, "Callback failure for " + z.this.h(), e);
                        } else {
                            z.this.d.a(z.this, e);
                            this.c.onFailure(z.this, e);
                        }
                    } catch (RuntimeException e3) {
                        e = e3;
                        IOException iOException = new IOException("Unexpected exception in " + z.this.h(), e);
                        if (z) {
                            com.finogeeks.lib.applet.f.c.i0.j.f.c().a(4, "Callback failure for " + z.this.h(), e);
                        } else {
                            z.this.d.a(z.this, iOException);
                            this.c.onFailure(z.this, iOException);
                        }
                    }
                } finally {
                    z.this.b.k().b(this);
                }
            } catch (IOException e4) {
                e = e4;
            } catch (RuntimeException e5) {
                e = e5;
                z = false;
            }
        }

        z c() {
            return z.this;
        }

        String d() {
            return z.this.e.g().g();
        }
    }

    private z(x xVar, a0 a0Var, boolean z) {
        this.b = xVar;
        this.e = a0Var;
        this.f = z;
        this.c = new com.finogeeks.lib.applet.f.c.i0.g.j(xVar, z);
    }

    private void i() {
        this.c.a(com.finogeeks.lib.applet.f.c.i0.j.f.c().a("response.body().close()"));
    }

    @Override // com.finogeeks.lib.applet.f.c.e
    public boolean b() {
        return this.c.b();
    }

    @Override // com.finogeeks.lib.applet.f.c.e
    public c0 c() {
        synchronized (this) {
            if (this.g) {
                throw new IllegalStateException("Already Executed");
            }
            this.g = true;
        }
        i();
        this.d.b(this);
        try {
            try {
                this.b.k().a(this);
                c0 c0VarE = e();
                if (c0VarE == null) {
                    throw new IOException("Canceled");
                }
                this.b.k().b(this);
                return c0VarE;
            } catch (IOException e) {
                this.d.a(this, e);
                throw e;
            }
        } catch (Throwable th) {
            this.b.k().b(this);
            throw th;
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.e
    public void cancel() {
        this.c.a();
    }

    @Override // com.finogeeks.lib.applet.f.c.e
    public synchronized boolean d() {
        return this.g;
    }

    c0 e() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.q());
        arrayList.add(this.c);
        arrayList.add(new com.finogeeks.lib.applet.f.c.i0.g.a(this.b.j()));
        arrayList.add(new com.finogeeks.lib.applet.f.c.i0.e.a(this.b.r()));
        arrayList.add(new com.finogeeks.lib.applet.f.c.i0.f.a(this.b));
        if (!this.f) {
            arrayList.addAll(this.b.s());
        }
        arrayList.add(new com.finogeeks.lib.applet.f.c.i0.g.b(this.f));
        return new com.finogeeks.lib.applet.f.c.i0.g.g(arrayList, null, null, null, 0, this.e, this, this.d, this.b.g(), this.b.z(), this.b.D()).a(this.e);
    }

    String f() {
        return this.e.g().m();
    }

    com.finogeeks.lib.applet.f.c.i0.f.g g() {
        return this.c.c();
    }

    String h() {
        StringBuilder sb = new StringBuilder();
        sb.append(b() ? "canceled " : "");
        sb.append(this.f ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(f());
        return sb.toString();
    }

    static z a(x xVar, a0 a0Var, boolean z) {
        z zVar = new z(xVar, a0Var, z);
        zVar.d = xVar.m().a(zVar);
        return zVar;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public z m207clone() {
        return a(this.b, this.e, this.f);
    }

    @Override // com.finogeeks.lib.applet.f.c.e
    public a0 a() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.f.c.e
    public void a(f fVar) {
        synchronized (this) {
            if (!this.g) {
                this.g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        i();
        this.d.b(this);
        this.b.k().a(new a(fVar));
    }
}
