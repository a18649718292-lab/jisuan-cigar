package com.huawei.hms.network.embedded;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class s7 implements t6 {
    public final q7 a;
    public d9 b;
    public final t7 c;
    public final boolean d;
    public boolean e;

    public final class a extends d8 {
        public static final /* synthetic */ boolean f = true;
        public final u6 b;
        public boolean c;
        public volatile AtomicInteger d;

        public a(u6 u6Var) {
            super("OkHttp %s", s7.this.c());
            this.c = false;
            this.d = new AtomicInteger(0);
            this.b = u6Var;
        }

        public void a(a aVar) {
            this.d = aVar.d;
        }

        public void a(ExecutorService executorService) {
            if (!f && Thread.holdsLock(s7.this.a.j())) {
                throw new AssertionError();
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    s7.this.b.noMoreExchanges(interruptedIOException);
                    this.b.onFailure(s7.this, interruptedIOException);
                    s7.this.a.j().b(this);
                }
            } catch (Throwable th) {
                s7.this.a.j().b(this);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.d8
        public void b() {
            s7.this.b.timeoutEnter();
            boolean z = false;
            try {
                try {
                    try {
                        this.b.onResponse(s7.this, this.c ? s7.this.a() : s7.this.b());
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            ma.f().a(4, "Callback failure for " + s7.this.d(), e);
                        } else {
                            this.b.onFailure(s7.this, e);
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        s7.this.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.addSuppressed(th);
                            this.b.onFailure(s7.this, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    s7.this.a.j().b(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            s7.this.a.j().b(this);
        }

        public AtomicInteger c() {
            return this.d;
        }

        public q7 d() {
            return s7.this.a;
        }

        public boolean e() {
            return this.c;
        }

        public s7 f() {
            return s7.this;
        }

        public String g() {
            return s7.this.c.k().h();
        }

        public t7 h() {
            return s7.this.c;
        }

        public void i() {
            this.c = true;
        }
    }

    public s7(q7 q7Var, t7 t7Var, boolean z) {
        this.a = q7Var;
        this.c = t7Var;
        this.d = z;
    }

    public static s7 a(q7 q7Var, t7 t7Var, boolean z) {
        s7 s7Var = new s7(q7Var, t7Var, z);
        s7Var.b = new d9(q7Var, s7Var);
        return s7Var;
    }

    public v7 a() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new n9(this.a));
        arrayList.add(new x8(this.a));
        return new k9(arrayList, this.b, null, 0, this.c, this, this.a.e(), this.a.A(), this.a.E()).a(this.c);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
    public v7 b() throws Throwable {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a.r());
        arrayList.add(new n9(this.a));
        arrayList.add(new e9(this.a.i()));
        arrayList.add(new i8(this.a.s()));
        arrayList.add(new t8(this.a));
        if (!this.d) {
            arrayList.addAll(this.a.t());
        }
        arrayList.add(new f9(this.d));
        try {
            v7 v7VarA = new k9(arrayList, this.b, null, 0, this.c, this, this.a.e(), this.a.A(), this.a.E()).a(this.c);
            if (this.b.isCanceled()) {
                f8.a(v7VarA);
                throw new IOException("Canceled");
            }
            this.b.noMoreExchanges(null);
            return v7VarA;
        } catch (IOException e) {
            try {
                throw this.b.noMoreExchanges(e);
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.b.noMoreExchanges(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
            if (!z) {
                this.b.noMoreExchanges(null);
            }
            throw th;
        }
    }

    public String c() {
        return this.c.k().r();
    }

    @Override // com.huawei.hms.network.embedded.t6
    public void cancel() {
        this.b.cancel();
    }

    @Override // com.huawei.hms.network.embedded.t6
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public s7 m242clone() {
        return a(this.a, this.c, this.d);
    }

    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "canceled " : "");
        sb.append(this.d ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(c());
        return sb.toString();
    }

    @Override // com.huawei.hms.network.embedded.t6
    public void enqueue(u6 u6Var) {
        synchronized (this) {
            if (this.e) {
                throw new IllegalStateException("Already Executed");
            }
            this.e = true;
        }
        this.b.callStart();
        this.a.j().a(new a(u6Var));
    }

    @Override // com.huawei.hms.network.embedded.t6
    public v7 execute() throws IOException {
        synchronized (this) {
            if (this.e) {
                throw new IllegalStateException("Already Executed");
            }
            this.e = true;
        }
        this.b.timeoutEnter();
        this.b.callStart();
        try {
            this.a.j().a(this);
            return b();
        } finally {
            this.a.j().b(this);
        }
    }

    @Override // com.huawei.hms.network.embedded.t6
    public boolean isCanceled() {
        return this.b.isCanceled();
    }

    @Override // com.huawei.hms.network.embedded.t6
    public synchronized boolean isExecuted() {
        return this.e;
    }

    @Override // com.huawei.hms.network.embedded.t6
    public t7 request() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.t6
    public ac timeout() {
        return this.b.timeout();
    }
}
