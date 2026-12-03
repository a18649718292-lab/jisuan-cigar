package com.finogeeks.lib.applet.f.c;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    @Nullable
    private Runnable c;

    @Nullable
    private ExecutorService d;
    private int a = 64;
    private int b = 20;
    private final Deque<z.a> e = new ArrayDeque();
    private final Deque<z.a> f = new ArrayDeque();
    private final Deque<z> g = new ArrayDeque();

    private void c() {
        if (this.f.size() < this.a && !this.e.isEmpty()) {
            Iterator<z.a> it = this.e.iterator();
            while (it.hasNext()) {
                z.a next = it.next();
                if (c(next) < this.b) {
                    it.remove();
                    this.f.add(next);
                    a().execute(next);
                }
                if (this.f.size() >= this.a) {
                    return;
                }
            }
        }
    }

    public synchronized ExecutorService a() {
        if (this.d == null) {
            this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), com.finogeeks.lib.applet.f.c.i0.c.a("OkHttp Dispatcher", false));
        }
        return this.d;
    }

    void b(z.a aVar) {
        a(this.f, aVar, true);
    }

    void b(z zVar) {
        a(this.g, zVar, false);
    }

    public synchronized int b() {
        return this.f.size() + this.g.size();
    }

    synchronized void a(z.a aVar) {
        if (this.f.size() < this.a && c(aVar) < this.b) {
            this.f.add(aVar);
            a().execute(aVar);
        } else {
            this.e.add(aVar);
        }
    }

    synchronized void a(z zVar) {
        this.g.add(zVar);
    }

    private <T> void a(Deque<T> deque, T t, boolean z) {
        int iB;
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                if (z) {
                    c();
                }
                iB = b();
                runnable = this.c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (iB != 0 || runnable == null) {
            return;
        }
        runnable.run();
    }

    private int c(z.a aVar) {
        int i = 0;
        for (z.a aVar2 : this.f) {
            if (!aVar2.c().f && aVar2.d().equals(aVar.d())) {
                i++;
            }
        }
        return i;
    }
}
