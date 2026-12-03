package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.d.u;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: OkHttpCall.java */
/* JADX INFO: loaded from: classes.dex */
final class h<T> implements com.finogeeks.lib.applet.f.e.b<T> {
    private final n<T, ?> b;

    @Nullable
    private final Object[] c;
    private volatile boolean d;

    @Nullable
    private com.finogeeks.lib.applet.f.c.e e;

    @Nullable
    private Throwable f;
    private boolean g;

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class b extends d0 {
        private final d0 c;
        IOException d;

        /* JADX INFO: compiled from: OkHttpCall.java */
        class a extends com.finogeeks.lib.applet.f.d.i {
            a(u uVar) {
                super(uVar);
            }

            @Override // com.finogeeks.lib.applet.f.d.i, com.finogeeks.lib.applet.f.d.u
            public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
                try {
                    return super.c(cVar, j);
                } catch (IOException e) {
                    b.this.d = e;
                    throw e;
                }
            }
        }

        b(d0 d0Var) {
            this.c = d0Var;
        }

        @Override // com.finogeeks.lib.applet.f.c.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.c.close();
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public long d() {
            return this.c.d();
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public v e() {
            return this.c.e();
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public com.finogeeks.lib.applet.f.d.e q() {
            return com.finogeeks.lib.applet.f.d.n.a(new a(this.c.q()));
        }

        void s() throws IOException {
            IOException iOException = this.d;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class c extends d0 {
        private final v c;
        private final long d;

        c(v vVar, long j) {
            this.c = vVar;
            this.d = j;
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public long d() {
            return this.d;
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public v e() {
            return this.c;
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public com.finogeeks.lib.applet.f.d.e q() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    h(n<T, ?> nVar, @Nullable Object[] objArr) {
        this.b = nVar;
        this.c = objArr;
    }

    private com.finogeeks.lib.applet.f.c.e c() {
        com.finogeeks.lib.applet.f.c.e eVarA = this.b.a.a(this.b.a(this.c));
        if (eVarA != null) {
            return eVarA;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // com.finogeeks.lib.applet.f.e.b
    public synchronized a0 a() {
        com.finogeeks.lib.applet.f.c.e eVar = this.e;
        if (eVar != null) {
            return eVar.a();
        }
        Throwable th = this.f;
        if (th != null) {
            if (th instanceof IOException) {
                throw new RuntimeException("Unable to create request.", th);
            }
            throw ((RuntimeException) th);
        }
        try {
            com.finogeeks.lib.applet.f.c.e eVarC = c();
            this.e = eVarC;
            return eVarC.a();
        } catch (IOException e) {
            this.f = e;
            throw new RuntimeException("Unable to create request.", e);
        } catch (RuntimeException e2) {
            this.f = e2;
            throw e2;
        }
    }

    @Override // com.finogeeks.lib.applet.f.e.b
    public boolean b() {
        boolean z = true;
        if (this.d) {
            return true;
        }
        synchronized (this) {
            com.finogeeks.lib.applet.f.c.e eVar = this.e;
            if (eVar == null || !eVar.b()) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    class a implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ d a;

        a(d dVar) {
            this.a = dVar;
        }

        private void a(Throwable th) {
            try {
                this.a.onFailure(h.this, th);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e eVar, IOException iOException) {
            try {
                this.a.onFailure(h.this, iOException);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e eVar, c0 c0Var) {
            try {
                a(h.this.a(c0Var));
            } catch (Throwable th) {
                a(th);
            }
        }

        private void a(l<T> lVar) {
            try {
                this.a.onResponse(h.this, lVar);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.finogeeks.lib.applet.f.e.b
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public h<T> m210clone() {
        return new h<>(this.b, this.c);
    }

    @Override // com.finogeeks.lib.applet.f.e.b
    public void a(d<T> dVar) {
        com.finogeeks.lib.applet.f.c.e eVar;
        Throwable th;
        o.a(dVar, "callback == null");
        synchronized (this) {
            if (!this.g) {
                this.g = true;
                eVar = this.e;
                th = this.f;
                if (eVar == null && th == null) {
                    try {
                        com.finogeeks.lib.applet.f.c.e eVarC = c();
                        this.e = eVarC;
                        eVar = eVarC;
                    } catch (Throwable th2) {
                        th = th2;
                        this.f = th;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            dVar.onFailure(this, th);
            return;
        }
        if (this.d) {
            eVar.cancel();
        }
        eVar.a(new a(dVar));
    }

    l<T> a(c0 c0Var) throws IOException {
        d0 d0VarA = c0Var.a();
        c0 c0VarA = c0Var.u().a(new c(d0VarA.e(), d0VarA.d())).a();
        int iD = c0VarA.d();
        if (iD < 200 || iD >= 300) {
            try {
                return l.a(o.a(d0VarA), c0VarA);
            } finally {
                d0VarA.close();
            }
        }
        if (iD != 204 && iD != 205) {
            b bVar = new b(d0VarA);
            try {
                return l.a(this.b.a(bVar), c0VarA);
            } catch (RuntimeException e) {
                bVar.s();
                throw e;
            }
        }
        d0VarA.close();
        return l.a((Object) null, c0VarA);
    }
}
