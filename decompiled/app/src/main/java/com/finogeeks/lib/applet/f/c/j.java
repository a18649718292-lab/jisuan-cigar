package com.finogeeks.lib.applet.f.c;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: ConnectionPool.java */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    private static final Executor g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.finogeeks.lib.applet.f.c.i0.c.a("OkHttp ConnectionPool", true));
    static final /* synthetic */ boolean h = true;
    private final int a;
    private final long b;
    private final Runnable c;
    private final Deque<com.finogeeks.lib.applet.f.c.i0.f.c> d;
    final com.finogeeks.lib.applet.f.c.i0.f.d e;
    boolean f;

    /* JADX INFO: compiled from: ConnectionPool.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long jA = j.this.a(System.nanoTime());
                if (jA == -1) {
                    return;
                }
                if (jA > 0) {
                    long j = jA / 1000000;
                    long j2 = jA - (1000000 * j);
                    synchronized (j.this) {
                        try {
                            j.this.wait(j, (int) j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    public j() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    @Nullable
    com.finogeeks.lib.applet.f.c.i0.f.c a(com.finogeeks.lib.applet.f.c.a aVar, com.finogeeks.lib.applet.f.c.i0.f.g gVar, e0 e0Var) {
        if (!h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.finogeeks.lib.applet.f.c.i0.f.c cVar : this.d) {
            if (cVar.a(aVar, e0Var)) {
                gVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    void b(com.finogeeks.lib.applet.f.c.i0.f.c cVar) {
        if (!h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.f) {
            this.f = true;
            g.execute(this.c);
        }
        this.d.add(cVar);
    }

    public j(int i, long j, TimeUnit timeUnit) {
        this.c = new a();
        this.d = new ArrayDeque();
        this.e = new com.finogeeks.lib.applet.f.c.i0.f.d();
        this.a = i;
        this.b = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
    }

    @Nullable
    Socket a(com.finogeeks.lib.applet.f.c.a aVar, com.finogeeks.lib.applet.f.c.i0.f.g gVar) {
        if (!h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.finogeeks.lib.applet.f.c.i0.f.c cVar : this.d) {
            if (cVar.a(aVar, null) && cVar.d() && cVar != gVar.c()) {
                return gVar.a(cVar);
            }
        }
        return null;
    }

    boolean a(com.finogeeks.lib.applet.f.c.i0.f.c cVar) {
        if (!h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!cVar.k && this.a != 0) {
            notifyAll();
            return false;
        }
        this.d.remove(cVar);
        return true;
    }

    long a(long j) {
        synchronized (this) {
            com.finogeeks.lib.applet.f.c.i0.f.c cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (com.finogeeks.lib.applet.f.c.i0.f.c cVar2 : this.d) {
                if (a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.o;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            long j4 = this.b;
            if (j2 < j4 && i <= this.a) {
                if (i > 0) {
                    return j4 - j2;
                }
                if (i2 > 0) {
                    return j4;
                }
                this.f = false;
                return -1L;
            }
            this.d.remove(cVar);
            com.finogeeks.lib.applet.f.c.i0.c.a(cVar.f());
            return 0L;
        }
    }

    private int a(com.finogeeks.lib.applet.f.c.i0.f.c cVar, long j) {
        List<Reference<com.finogeeks.lib.applet.f.c.i0.f.g>> list = cVar.n;
        int i = 0;
        while (i < list.size()) {
            Reference<com.finogeeks.lib.applet.f.c.i0.f.g> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                com.finogeeks.lib.applet.f.c.i0.j.f.c().a("A connection to " + cVar.e().a().k() + " was leaked. Did you forget to close a response body?", ((com.finogeeks.lib.applet.f.c.i0.f.g.a) reference).a);
                list.remove(i);
                cVar.k = true;
                if (list.isEmpty()) {
                    cVar.o = j - this.b;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
