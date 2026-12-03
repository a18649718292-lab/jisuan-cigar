package com.finogeeks.lib.applet.f.c.i0.l;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.g0;
import com.finogeeks.lib.applet.f.c.h0;
import com.finogeeks.lib.applet.f.c.p;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.f.c.y;
import com.finogeeks.lib.applet.f.d.n;
import com.huawei.hms.network.embedded.ua;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: RealWebSocket.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g0, com.finogeeks.lib.applet.f.c.i0.l.c.a {
    private static final List<y> x = Collections.singletonList(y.HTTP_1_1);
    static final /* synthetic */ boolean y = true;
    private final a0 a;
    final h0 b;
    private final Random c;
    private final long d;
    private final String e;
    private com.finogeeks.lib.applet.f.c.e f;
    private final Runnable g;
    private com.finogeeks.lib.applet.f.c.i0.l.c h;
    private com.finogeeks.lib.applet.f.c.i0.l.d i;
    private ScheduledExecutorService j;
    private g k;
    private long n;
    private boolean o;
    private ScheduledFuture<?> p;
    private String r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private boolean w;
    private final ArrayDeque<com.finogeeks.lib.applet.f.d.f> l = new ArrayDeque<>();
    private final ArrayDeque<Object> m = new ArrayDeque<>();
    private int q = -1;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.c.i0.l.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RealWebSocket.java */
    class RunnableC0075a implements Runnable {
        RunnableC0075a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            do {
                try {
                } catch (IOException e) {
                    a.this.a(e, (c0) null);
                    return;
                }
            } while (a.this.d());
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.java */
    class b implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ a0 a;

        b(a0 a0Var) {
            this.a = a0Var;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e eVar, IOException iOException) {
            a.this.a(iOException, (c0) null);
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e eVar, c0 c0Var) {
            try {
                a.this.a(c0Var);
                com.finogeeks.lib.applet.f.c.i0.f.g gVarA = com.finogeeks.lib.applet.f.c.i0.a.a.a(eVar);
                gVarA.e();
                g gVarA2 = gVarA.c().a(gVarA);
                try {
                    a.this.b.a(a.this, c0Var);
                    a.this.a("OkHttp WebSocket " + this.a.g().m(), gVarA2);
                    gVarA.c().f().setSoTimeout(0);
                    a.this.c();
                } catch (Exception e) {
                    a.this.a(e, (c0) null);
                }
            } catch (ProtocolException e2) {
                a.this.a(e2, c0Var);
                com.finogeeks.lib.applet.f.c.i0.c.a(c0Var);
            }
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.java */
    final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.java */
    static final class d {
        final int a;
        final com.finogeeks.lib.applet.f.d.f b;
        final long c;

        d(int i, com.finogeeks.lib.applet.f.d.f fVar, long j) {
            this.a = i;
            this.b = fVar;
            this.c = j;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.java */
    static final class e {
        final int a;
        final com.finogeeks.lib.applet.f.d.f b;

        e(int i, com.finogeeks.lib.applet.f.d.f fVar) {
            this.a = i;
            this.b = fVar;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.java */
    private final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.e();
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.java */
    public static abstract class g implements Closeable {
        public final boolean b;
        public final com.finogeeks.lib.applet.f.d.e c;
        public final com.finogeeks.lib.applet.f.d.d d;

        public g(boolean z, com.finogeeks.lib.applet.f.d.e eVar, com.finogeeks.lib.applet.f.d.d dVar) {
            this.b = z;
            this.c = eVar;
            this.d = dVar;
        }
    }

    public a(a0 a0Var, h0 h0Var, Random random, long j) {
        if (!"GET".equals(a0Var.e())) {
            throw new IllegalArgumentException("Request must be GET: " + a0Var.e());
        }
        this.a = a0Var;
        this.b = h0Var;
        this.c = random;
        this.d = j;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.e = com.finogeeks.lib.applet.f.d.f.a(bArr).a();
        this.g = new RunnableC0075a();
    }

    private void f() {
        if (!y && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ScheduledExecutorService scheduledExecutorService = this.j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.g);
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.g0
    public a0 a() {
        return this.a;
    }

    public void b() {
        this.f.cancel();
    }

    public void c() throws IOException {
        while (this.q == -1) {
            this.h.a();
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.l.c.a
    public void d(com.finogeeks.lib.applet.f.d.f fVar) {
        this.b.a(this, fVar);
    }

    void e() {
        synchronized (this) {
            if (this.s) {
                return;
            }
            com.finogeeks.lib.applet.f.c.i0.l.d dVar = this.i;
            int i = this.w ? this.t : -1;
            this.t++;
            this.w = true;
            if (i == -1) {
                try {
                    dVar.a(com.finogeeks.lib.applet.f.d.f.f);
                    return;
                } catch (IOException e2) {
                    a(e2, (c0) null);
                    return;
                }
            }
            a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.d + "ms (after " + (i - 1) + " successful ping/pongs)"), (c0) null);
        }
    }

    public void a(x xVar) {
        x xVarA = xVar.t().a(p.a).b(x).a();
        a0 a0VarA = this.a.f().b("Upgrade", "websocket").b("Connection", "Upgrade").b("Sec-WebSocket-Key", this.e).b("Sec-WebSocket-Version", "13").a();
        com.finogeeks.lib.applet.f.c.e eVarA = com.finogeeks.lib.applet.f.c.i0.a.a.a(xVarA, a0VarA);
        this.f = eVarA;
        eVarA.a(new b(a0VarA));
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.l.c.a
    public void b(String str) {
        this.b.a(this, str);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x00a8, TRY_ENTER, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059 A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008d A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[Catch: all -> 0x00a8, TRY_LEAVE, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2 A[Catch: all -> 0x00a8, TRY_ENTER, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    boolean d() {
        g gVar;
        String str;
        int i;
        com.finogeeks.lib.applet.f.d.f fVar;
        synchronized (this) {
            if (this.s) {
                return false;
            }
            com.finogeeks.lib.applet.f.c.i0.l.d dVar = this.i;
            com.finogeeks.lib.applet.f.d.f fVarPoll = this.l.poll();
            Object obj = null;
            try {
                if (fVarPoll == null) {
                    Object objPoll = this.m.poll();
                    if (objPoll instanceof d) {
                        i = this.q;
                        str = this.r;
                        if (i != -1) {
                            gVar = this.k;
                            this.k = null;
                            this.j.shutdown();
                        } else {
                            this.p = this.j.schedule(new c(), ((d) objPoll).c, TimeUnit.MILLISECONDS);
                            gVar = null;
                        }
                        obj = objPoll;
                    } else {
                        if (objPoll == null) {
                            return false;
                        }
                        gVar = null;
                        str = null;
                        obj = objPoll;
                    }
                    if (fVarPoll != null) {
                        dVar.b(fVarPoll);
                    } else if (obj instanceof e) {
                        fVar = ((e) obj).b;
                        com.finogeeks.lib.applet.f.d.d dVarA = n.a(dVar.a(((e) obj).a, fVar.e()));
                        dVarA.a(fVar);
                        dVarA.close();
                        synchronized (this) {
                            this.n -= (long) fVar.e();
                        }
                    } else {
                        if (obj instanceof d) {
                            throw new AssertionError();
                        }
                        d dVar2 = (d) obj;
                        dVar.a(dVar2.a, dVar2.b);
                        if (gVar != null) {
                            this.b.a(this, i, str);
                        }
                    }
                    com.finogeeks.lib.applet.f.c.i0.c.a(gVar);
                    return true;
                }
                gVar = null;
                str = null;
                if (fVarPoll != null) {
                    dVar.b(fVarPoll);
                } else if (obj instanceof e) {
                    fVar = ((e) obj).b;
                    com.finogeeks.lib.applet.f.d.d dVarA2 = n.a(dVar.a(((e) obj).a, fVar.e()));
                    dVarA2.a(fVar);
                    dVarA2.close();
                    synchronized (this) {
                        this.n -= (long) fVar.e();
                    }
                } else {
                    if (obj instanceof d) {
                        throw new AssertionError();
                    }
                    d dVar3 = (d) obj;
                    dVar.a(dVar3.a, dVar3.b);
                    if (gVar != null) {
                        this.b.a(this, i, str);
                    }
                }
                com.finogeeks.lib.applet.f.c.i0.c.a(gVar);
                return true;
            } catch (Throwable th) {
                com.finogeeks.lib.applet.f.c.i0.c.a(gVar);
                throw th;
            }
            i = -1;
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.l.c.a
    public synchronized void b(com.finogeeks.lib.applet.f.d.f fVar) {
        this.v++;
        this.w = false;
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.l.c.a
    public synchronized void c(com.finogeeks.lib.applet.f.d.f fVar) {
        if (!this.s && (!this.o || !this.m.isEmpty())) {
            this.l.add(fVar);
            f();
            this.u++;
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.l.c.a
    public void b(int i, String str) {
        g gVar;
        if (i != -1) {
            synchronized (this) {
                if (this.q == -1) {
                    this.q = i;
                    this.r = str;
                    gVar = null;
                    if (this.o && this.m.isEmpty()) {
                        g gVar2 = this.k;
                        this.k = null;
                        ScheduledFuture<?> scheduledFuture = this.p;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.j.shutdown();
                        gVar = gVar2;
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.b.b(this, i, str);
                if (gVar != null) {
                    this.b.a(this, i, str);
                }
                return;
            } finally {
                com.finogeeks.lib.applet.f.c.i0.c.a(gVar);
            }
        }
        throw new IllegalArgumentException();
    }

    void a(c0 c0Var) throws ProtocolException {
        if (c0Var.d() == 101) {
            String strA = c0Var.a("Connection");
            if ("Upgrade".equalsIgnoreCase(strA)) {
                String strA2 = c0Var.a("Upgrade");
                if ("websocket".equalsIgnoreCase(strA2)) {
                    String strA3 = c0Var.a("Sec-WebSocket-Accept");
                    String strA4 = com.finogeeks.lib.applet.f.d.f.c(this.e + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").c().a();
                    if (strA4.equals(strA3)) {
                        return;
                    }
                    throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA4 + "' but was '" + strA3 + "'");
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strA2 + "'");
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strA + "'");
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + c0Var.d() + " " + c0Var.t() + "'");
    }

    public void a(String str, g gVar) {
        synchronized (this) {
            this.k = gVar;
            this.i = new com.finogeeks.lib.applet.f.c.i0.l.d(gVar.b, gVar.d, this.c);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, com.finogeeks.lib.applet.f.c.i0.c.a(str, false));
            this.j = scheduledThreadPoolExecutor;
            if (this.d != 0) {
                f fVar = new f();
                long j = this.d;
                scheduledThreadPoolExecutor.scheduleAtFixedRate(fVar, j, j, TimeUnit.MILLISECONDS);
            }
            if (!this.m.isEmpty()) {
                f();
            }
        }
        this.h = new com.finogeeks.lib.applet.f.c.i0.l.c(gVar.b, gVar.c, this);
    }

    @Override // com.finogeeks.lib.applet.f.c.g0
    public boolean a(String str) {
        if (str != null) {
            return a(com.finogeeks.lib.applet.f.d.f.c(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    @Override // com.finogeeks.lib.applet.f.c.g0
    public boolean a(com.finogeeks.lib.applet.f.d.f fVar) {
        if (fVar != null) {
            return a(fVar, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    private synchronized boolean a(com.finogeeks.lib.applet.f.d.f fVar, int i) {
        if (!this.s && !this.o) {
            if (this.n + ((long) fVar.e()) > ua.H) {
                a(1001, (String) null);
                return false;
            }
            this.n += (long) fVar.e();
            this.m.add(new e(i, fVar));
            f();
            return true;
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.f.c.g0
    public boolean a(int i, String str) {
        return a(i, str, 60000L);
    }

    synchronized boolean a(int i, String str, long j) {
        com.finogeeks.lib.applet.f.d.f fVarC;
        com.finogeeks.lib.applet.f.c.i0.l.b.b(i);
        if (str != null) {
            fVarC = com.finogeeks.lib.applet.f.d.f.c(str);
            if (fVarC.e() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: " + str);
            }
        } else {
            fVarC = null;
        }
        if (!this.s && !this.o) {
            this.o = true;
            this.m.add(new d(i, fVarC, j));
            f();
            return true;
        }
        return false;
    }

    public void a(Exception exc, @Nullable c0 c0Var) {
        synchronized (this) {
            if (this.s) {
                return;
            }
            this.s = true;
            g gVar = this.k;
            this.k = null;
            ScheduledFuture<?> scheduledFuture = this.p;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.j;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            try {
                this.b.a(this, exc, c0Var);
            } finally {
                com.finogeeks.lib.applet.f.c.i0.c.a(gVar);
            }
        }
    }
}
