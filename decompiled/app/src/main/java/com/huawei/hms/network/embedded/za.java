package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class za extends ac {
    public static final int h = 65536;
    public static final long i;
    public static final long j;

    @Nullable
    public static za k;
    public boolean e;

    @Nullable
    public za f;
    public long g;

    public class a implements yb {
        public final /* synthetic */ yb a;

        public a(yb ybVar) {
            this.a = ybVar;
        }

        @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            za.this.f();
            try {
                try {
                    this.a.close();
                    za.this.a(true);
                } catch (IOException e) {
                    throw za.this.a(e);
                }
            } catch (Throwable th) {
                za.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
        public void flush() throws IOException {
            za.this.f();
            try {
                try {
                    this.a.flush();
                    za.this.a(true);
                } catch (IOException e) {
                    throw za.this.a(e);
                }
            } catch (Throwable th) {
                za.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return za.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.a + ")";
        }

        @Override // com.huawei.hms.network.embedded.yb
        public void write(bb bbVar, long j) throws IOException {
            cc.a(bbVar.b, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                vb vbVar = bbVar.a;
                while (j2 < 65536) {
                    j2 += (long) (vbVar.c - vbVar.b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    vbVar = vbVar.f;
                }
                za.this.f();
                try {
                    try {
                        this.a.write(bbVar, j2);
                        j -= j2;
                        za.this.a(true);
                    } catch (IOException e) {
                        throw za.this.a(e);
                    }
                } catch (Throwable th) {
                    za.this.a(false);
                    throw th;
                }
            }
        }
    }

    public class b implements zb {
        public final /* synthetic */ zb a;

        public b(zb zbVar) {
            this.a = zbVar;
        }

        @Override // com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
        public void close() throws IOException {
            za.this.f();
            try {
                try {
                    this.a.close();
                    za.this.a(true);
                } catch (IOException e) {
                    throw za.this.a(e);
                }
            } catch (Throwable th) {
                za.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.zb
        public long read(bb bbVar, long j) throws IOException {
            za.this.f();
            try {
                try {
                    long j2 = this.a.read(bbVar, j);
                    za.this.a(true);
                    return j2;
                } catch (IOException e) {
                    throw za.this.a(e);
                }
            } catch (Throwable th) {
                za.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.zb, com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return za.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.a + ")";
        }
    }

    public static final class c extends Thread {
        public c() {
            super("Okio Watchdog");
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
                java.lang.Class<com.huawei.hms.network.embedded.za> r0 = com.huawei.hms.network.embedded.za.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                com.huawei.hms.network.embedded.za r1 = com.huawei.hms.network.embedded.za.h()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.huawei.hms.network.embedded.za r2 = com.huawei.hms.network.embedded.za.k     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.huawei.hms.network.embedded.za.k = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.timedOut()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.za.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        i = millis;
        j = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    private long a(long j2) {
        return this.g - j2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:16:0x003a, B:17:0x0040, B:19:0x0044, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:15:0x0034, B:28:0x0061, B:29:0x0066), top: B:33:0x0003 }] */
    public static synchronized void a(za zaVar, long j2, boolean z) {
        za zaVar2;
        za zaVar3;
        if (k == null) {
            k = new za();
            new c().start();
        }
        long jNanoTime = System.nanoTime();
        if (j2 == 0 || !z) {
            if (j2 == 0) {
                if (!z) {
                    throw new AssertionError();
                }
                zaVar.g = zaVar.c();
            }
            long jA = zaVar.a(jNanoTime);
            zaVar2 = k;
            while (true) {
                zaVar3 = zaVar2.f;
                if (zaVar3 != null || jA < zaVar3.a(jNanoTime)) {
                    break;
                    break;
                }
                zaVar2 = zaVar2.f;
            }
            zaVar.f = zaVar2.f;
            zaVar2.f = zaVar;
            if (zaVar2 == k) {
                za.class.notify();
            }
        } else {
            j2 = Math.min(j2, zaVar.c() - jNanoTime);
        }
        zaVar.g = j2 + jNanoTime;
        long jA2 = zaVar.a(jNanoTime);
        zaVar2 = k;
        while (true) {
            zaVar3 = zaVar2.f;
            if (zaVar3 != null) {
                break;
            } else {
                zaVar2 = zaVar2.f;
            }
        }
        zaVar.f = zaVar2.f;
        zaVar2.f = zaVar;
        if (zaVar2 == k) {
            za.class.notify();
        }
    }

    public static synchronized boolean a(za zaVar) {
        za zaVar2 = k;
        while (zaVar2 != null) {
            za zaVar3 = zaVar2.f;
            if (zaVar3 == zaVar) {
                zaVar2.f = zaVar.f;
                zaVar.f = null;
                return false;
            }
            zaVar2 = zaVar3;
        }
        return true;
    }

    @Nullable
    public static za h() throws InterruptedException {
        za zaVar = k.f;
        long jNanoTime = System.nanoTime();
        if (zaVar == null) {
            za.class.wait(i);
            if (k.f != null || System.nanoTime() - jNanoTime < j) {
                return null;
            }
            return k;
        }
        long jA = zaVar.a(jNanoTime);
        if (jA > 0) {
            long j2 = jA / 1000000;
            za.class.wait(j2, (int) (jA - (1000000 * j2)));
            return null;
        }
        k.f = zaVar.f;
        zaVar.f = null;
        return zaVar;
    }

    public final yb a(yb ybVar) {
        return new a(ybVar);
    }

    public final zb a(zb zbVar) {
        return new b(zbVar);
    }

    public final IOException a(IOException iOException) throws IOException {
        return !g() ? iOException : newTimeoutException(iOException);
    }

    public final void a(boolean z) throws IOException {
        if (g() && z) {
            throw newTimeoutException(null);
        }
    }

    public final void f() {
        if (this.e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jE = e();
        boolean zD = d();
        if (jE != 0 || zD) {
            this.e = true;
            a(this, jE, zD);
        }
    }

    public final boolean g() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return a(this);
    }

    public IOException newTimeoutException(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void timedOut() {
    }
}
