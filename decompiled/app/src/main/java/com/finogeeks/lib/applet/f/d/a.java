package com.finogeeks.lib.applet.f.d;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: AsyncTimeout.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends v {
    private static final long h;
    private static final long i;

    @Nullable
    static a j;
    private boolean e;

    @Nullable
    private a f;
    private long g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTimeout.java */
    class C0078a implements t {
        final /* synthetic */ t b;

        C0078a(t tVar) {
            this.b = tVar;
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            w.a(cVar.c, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                q qVar = cVar.b;
                while (j2 < 65536) {
                    j2 += (long) (qVar.c - qVar.b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    qVar = qVar.f;
                }
                a.this.g();
                try {
                    try {
                        this.b.b(cVar, j2);
                        j -= j2;
                        a.this.a(true);
                    } catch (IOException e) {
                        throw a.this.a(e);
                    }
                } catch (Throwable th) {
                    a.this.a(false);
                    throw th;
                }
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a.this.g();
            try {
                try {
                    this.b.close();
                    a.this.a(true);
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
        public void flush() throws IOException {
            a.this.g();
            try {
                try {
                    this.b.flush();
                    a.this.a(true);
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public v g() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.b + ")";
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.java */
    class b implements u {
        final /* synthetic */ u b;

        b(u uVar) {
            this.b = uVar;
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            a.this.g();
            try {
                try {
                    long jC = this.b.c(cVar, j);
                    a.this.a(true);
                    return jC;
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                try {
                    this.b.close();
                    a.this.a(true);
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public v g() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.b + ")";
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.java */
    private static final class c extends Thread {
        c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.i();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<com.finogeeks.lib.applet.f.d.a> r0 = com.finogeeks.lib.applet.f.d.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                com.finogeeks.lib.applet.f.d.a r1 = com.finogeeks.lib.applet.f.d.a.j()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.finogeeks.lib.applet.f.d.a r2 = com.finogeeks.lib.applet.f.d.a.j     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.finogeeks.lib.applet.f.d.a.j = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.i()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.f.d.a.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        h = millis;
        i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    private static synchronized void a(a aVar, long j2, boolean z) {
        if (j == null) {
            j = new a();
            new c().start();
        }
        long jNanoTime = System.nanoTime();
        if (j2 != 0 && z) {
            aVar.g = Math.min(j2, aVar.c() - jNanoTime) + jNanoTime;
        } else if (j2 != 0) {
            aVar.g = j2 + jNanoTime;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            aVar.g = aVar.c();
        }
        long jB = aVar.b(jNanoTime);
        a aVar2 = j;
        while (true) {
            a aVar3 = aVar2.f;
            if (aVar3 == null || jB < aVar3.b(jNanoTime)) {
                break;
                break;
            }
            aVar2 = aVar2.f;
        }
        aVar.f = aVar2.f;
        aVar2.f = aVar;
        if (aVar2 == j) {
            a.class.notify();
        }
    }

    private long b(long j2) {
        return this.g - j2;
    }

    @Nullable
    static a j() throws InterruptedException {
        a aVar = j.f;
        if (aVar == null) {
            long jNanoTime = System.nanoTime();
            a.class.wait(h);
            if (j.f != null || System.nanoTime() - jNanoTime < i) {
                return null;
            }
            return j;
        }
        long jB = aVar.b(System.nanoTime());
        if (jB > 0) {
            long j2 = jB / 1000000;
            a.class.wait(j2, (int) (jB - (1000000 * j2)));
            return null;
        }
        j.f = aVar.f;
        aVar.f = null;
        return aVar;
    }

    public final void g() {
        if (this.e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jF = f();
        boolean zD = d();
        if (jF != 0 || zD) {
            this.e = true;
            a(this, jF, zD);
        }
    }

    public final boolean h() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return a(this);
    }

    protected void i() {
    }

    protected IOException b(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private static synchronized boolean a(a aVar) {
        a aVar2 = j;
        while (aVar2 != null) {
            a aVar3 = aVar2.f;
            if (aVar3 == aVar) {
                aVar2.f = aVar.f;
                aVar.f = null;
                return false;
            }
            aVar2 = aVar3;
        }
        return true;
    }

    public final t a(t tVar) {
        return new C0078a(tVar);
    }

    public final u a(u uVar) {
        return new b(uVar);
    }

    final void a(boolean z) throws IOException {
        if (h() && z) {
            throw b((IOException) null);
        }
    }

    final IOException a(IOException iOException) {
        return !h() ? iOException : b(iOException);
    }
}
