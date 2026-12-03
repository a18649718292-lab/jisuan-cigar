package com.huawei.hms.network.embedded;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class w3 extends x3 {
    public static final long g;
    public static final long h;

    @Nullable
    public static w3 i;
    public boolean d;

    @Nullable
    public w3 e;
    public long f;

    public static final class a extends Thread {
        public static final String a = "Watchdog";

        public a() {
            super(a);
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.timedOut();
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
                java.lang.Class<com.huawei.hms.network.embedded.w3> r0 = com.huawei.hms.network.embedded.w3.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L1c
                com.huawei.hms.network.embedded.w3 r1 = com.huawei.hms.network.embedded.w3.a()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.huawei.hms.network.embedded.w3 r2 = com.huawei.hms.network.embedded.w3.i     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.huawei.hms.network.embedded.w3.i = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.timedOut()     // Catch: java.lang.InterruptedException -> L1c
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L1c
            L1c:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                java.lang.String r1 = "Watchdog"
                com.huawei.hms.framework.common.Logger.i(r1, r0)
                goto L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.w3.a.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        g = millis;
        h = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    private long a(long j) {
        return this.f - j;
    }

    @Nullable
    public static w3 a() throws InterruptedException {
        w3 w3Var = i.e;
        long jNanoTime = System.nanoTime();
        if (w3Var == null) {
            w3.class.wait(g);
            if (i.e != null || System.nanoTime() - jNanoTime < h) {
                return null;
            }
            return i;
        }
        long jA = w3Var.a(jNanoTime);
        if (jA > 0) {
            long j = jA / 1000000;
            w3.class.wait(j, (int) (jA - (1000000 * j)));
            return null;
        }
        i.e = w3Var.e;
        w3Var.e = null;
        return w3Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:16:0x003a, B:17:0x0040, B:19:0x0044, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:15:0x0034, B:28:0x0061, B:29:0x0066), top: B:33:0x0003 }] */
    public static synchronized void a(w3 w3Var, long j, boolean z) {
        w3 w3Var2;
        w3 w3Var3;
        if (i == null) {
            i = new w3();
            new a().start();
        }
        long jNanoTime = System.nanoTime();
        if (j == 0 || !z) {
            if (j == 0) {
                if (!z) {
                    throw new AssertionError();
                }
                w3Var.f = w3Var.deadlineNanoTime();
            }
            long jA = w3Var.a(jNanoTime);
            w3Var2 = i;
            while (true) {
                w3Var3 = w3Var2.e;
                if (w3Var3 != null || jA < w3Var3.a(jNanoTime)) {
                    break;
                    break;
                }
                w3Var2 = w3Var2.e;
            }
            w3Var.e = w3Var2.e;
            w3Var2.e = w3Var;
            if (w3Var2 == i) {
                w3.class.notifyAll();
            }
        } else {
            j = Math.min(j, w3Var.deadlineNanoTime() - jNanoTime);
        }
        w3Var.f = j + jNanoTime;
        long jA2 = w3Var.a(jNanoTime);
        w3Var2 = i;
        while (true) {
            w3Var3 = w3Var2.e;
            if (w3Var3 != null) {
                break;
            } else {
                w3Var2 = w3Var2.e;
            }
        }
        w3Var.e = w3Var2.e;
        w3Var2.e = w3Var;
        if (w3Var2 == i) {
            w3.class.notifyAll();
        }
    }

    public static synchronized boolean a(w3 w3Var) {
        w3 w3Var2 = i;
        while (w3Var2 != null) {
            w3 w3Var3 = w3Var2.e;
            if (w3Var3 == w3Var) {
                w3Var2.e = w3Var.e;
                w3Var.e = null;
                return false;
            }
            w3Var2 = w3Var3;
        }
        return true;
    }

    public final void enter() {
        if (this.d) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            this.d = true;
            a(this, jTimeoutNanos, zHasDeadline);
        }
    }

    public final boolean exit() {
        if (!this.d) {
            return false;
        }
        this.d = false;
        return a(this);
    }

    public void timedOut() {
    }
}
