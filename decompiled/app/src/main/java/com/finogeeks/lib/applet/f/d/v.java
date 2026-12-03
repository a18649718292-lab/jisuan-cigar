package com.finogeeks.lib.applet.f.d;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Timeout.java */
/* JADX INFO: loaded from: classes.dex */
public class v {
    public static final v d = new a();
    private boolean a;
    private long b;
    private long c;

    /* JADX INFO: compiled from: Timeout.java */
    static class a extends v {
        a() {
        }

        @Override // com.finogeeks.lib.applet.f.d.v
        public v a(long j) {
            return this;
        }

        @Override // com.finogeeks.lib.applet.f.d.v
        public v a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // com.finogeeks.lib.applet.f.d.v
        public void e() {
        }
    }

    public v a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.c = timeUnit.toNanos(j);
        return this;
    }

    public v b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.a;
    }

    public void e() throws InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long f() {
        return this.c;
    }

    public v a(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public v a() {
        this.a = false;
        return this;
    }
}
