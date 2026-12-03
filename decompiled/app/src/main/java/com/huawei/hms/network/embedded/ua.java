package com.huawei.hms.network.embedded;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.Deflater;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class ua implements z7, wa.a {
    public static final List<r7> G = Collections.singletonList(r7.HTTP_1_1);
    public static final long H = 16777216;
    public static final long I = 60000;
    public static final int J = 1000;
    public static final int K = 1200000;
    public static final String L = "Sec-WebSocket-Extensions";
    public static final String M = "permessage-deflate";
    public static final String N = "client_no_context_takeover";
    public static final String O = "server_no_context_takeover";
    public static final int P = 4;
    public static final /* synthetic */ boolean Q = true;
    public boolean B;
    public bb C;
    public bb D;
    public Deflater E;
    public fb F;
    public final t7 a;
    public final a8 b;
    public final Random c;
    public long d;
    public final String e;
    public ScheduledFuture<?> f;
    public t6 g;
    public final Runnable h;
    public wa i;
    public xa j;
    public ScheduledExecutorService k;
    public f l;
    public long o;
    public boolean p;
    public ScheduledFuture<?> q;
    public String s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public long y;
    public final ArrayDeque<eb> m = new ArrayDeque<>();
    public final ArrayDeque<Object> n = new ArrayDeque<>();
    public int r = -1;
    public LinkedList<Long> z = new LinkedList<>();
    public boolean A = false;

    public class a implements u6 {
        public final /* synthetic */ t7 a;

        public a(t7 t7Var) {
            this.a = t7Var;
        }

        @Override // com.huawei.hms.network.embedded.u6
        public void onFailure(t6 t6Var, IOException iOException) {
            ua.this.a(iOException, (v7) null);
        }

        @Override // com.huawei.hms.network.embedded.u6
        public void onResponse(t6 t6Var, v7 v7Var) {
            v8 v8VarA = c8.a.a(v7Var);
            try {
                ua.this.a(v7Var, v8VarA);
                f fVarG = v8VarA.g();
                ua.this.a(v7Var);
                try {
                    ua.this.a("OkHttp WebSocket " + this.a.k().r(), fVarG);
                    ua.this.b.onOpen(ua.this, v7Var);
                    ua.this.e();
                } catch (Exception e) {
                    ua.this.a(e, (v7) null);
                }
            } catch (IOException e2) {
                if (v8VarA != null) {
                    v8VarA.m();
                }
                ua.this.a(e2, v7Var);
                f8.a(v7Var);
            }
        }
    }

    public final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ua.this.cancel();
        }
    }

    public static final class c {
        public final int a;
        public final eb b;
        public final long c;

        public c(int i, eb ebVar, long j) {
            this.a = i;
            this.b = ebVar;
            this.c = j;
        }
    }

    public static final class d {
        public final int a;
        public final eb b;

        public d(int i, eb ebVar) {
            this.a = i;
            this.b = ebVar;
        }
    }

    public final class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ua.this.l();
        }
    }

    public static abstract class f implements Closeable {
        public final boolean a;
        public final db b;
        public final cb c;

        public f(boolean z, db dbVar, cb cbVar) {
            this.a = z;
            this.b = dbVar;
            this.c = cbVar;
        }
    }

    public ua(t7 t7Var, a8 a8Var, Random random, long j) {
        if (!"GET".equals(t7Var.h())) {
            throw new IllegalArgumentException("Request must be GET: " + t7Var.h());
        }
        this.a = t7Var;
        this.b = a8Var;
        this.c = random;
        this.d = j;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.e = eb.e(bArr).b();
        this.h = new Runnable() { // from class: com.huawei.hms.network.embedded.ua$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.n();
            }
        };
    }

    private synchronized boolean a(eb ebVar, int i) {
        if (!this.t && !this.p) {
            if (this.A) {
                try {
                    ebVar = f(ebVar);
                } catch (Exception e2) {
                    ma.f().a(5, e2.getMessage(), e2);
                    a(e2, (v7) null);
                }
            }
            if (ebVar == null) {
                return false;
            }
            if (this.o + ((long) ebVar.j()) > H) {
                a(1001, (String) null);
                return false;
            }
            this.o += (long) ebVar.j();
            this.n.add(new d(i, ebVar));
            o();
            return true;
        }
        return false;
    }

    private eb f(eb ebVar) throws IOException {
        if (this.B) {
            this.E.reset();
        }
        this.C.a(ebVar);
        fb fbVar = this.F;
        bb bbVar = this.C;
        fbVar.write(bbVar, bbVar.B());
        this.F.flush();
        eb ebVarR = this.D.r();
        return ebVarR.a(0, ebVarR.j() - 4);
    }

    private synchronized void m() {
        if (this.A) {
            f8.a(this.C);
            f8.a(this.D);
            f8.a(this.F);
            this.A = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        do {
            try {
            } catch (IOException e2) {
                a(e2, (v7) null);
                return;
            }
        } while (k());
    }

    private void o() {
        if (!Q && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ScheduledExecutorService scheduledExecutorService = this.k;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.h);
        }
    }

    @Override // com.huawei.hms.network.embedded.z7
    public synchronized long a() {
        return this.o;
    }

    public void a(int i, TimeUnit timeUnit) throws InterruptedException {
        this.k.awaitTermination(i, timeUnit);
    }

    public void a(long j) {
        if (j < 1000 || j > 1200000 || this.f == null) {
            ma.f().a(5, "WebSocket resetPingInterval param " + j + " error. The interval ranges are [1000,1200000]ms", (Throwable) null);
            return;
        }
        this.d = j;
        try {
            b();
            ScheduledExecutorService scheduledExecutorService = this.k;
            e eVar = new e();
            long j2 = this.d;
            this.f = scheduledExecutorService.scheduleAtFixedRate(eVar, j2, j2, TimeUnit.MILLISECONDS);
        } catch (RuntimeException e2) {
            ma.f().a(4, "Start new websocket interval ping error", e2);
        }
    }

    @Override // com.huawei.hms.network.embedded.wa.a
    public synchronized void a(eb ebVar) {
        this.w++;
        this.x = false;
        if (this.y != 0) {
            this.z.add(Long.valueOf(System.currentTimeMillis() - this.y));
            if (this.z.size() > 5) {
                this.z.remove(0);
            }
        }
        this.b.onReadPong(this.d, this.z);
    }

    public void a(q7 q7Var) {
        q7 q7VarA = q7Var.u().b(G).a();
        t7 t7VarA = this.a.i().b("Upgrade", "websocket").b("Connection", "Upgrade").b("Sec-WebSocket-Key", this.e).b("Sec-WebSocket-Version", "13").a();
        t6 t6VarA = c8.a.a(q7VarA, t7VarA);
        this.g = t6VarA;
        t6VarA.enqueue(new a(t7VarA));
    }

    public void a(v7 v7Var) {
        if (v7Var.b(L) != null && v7Var.b(L).contains(M)) {
            this.A = true;
            if (v7Var.b(L).contains(N) && v7Var.b(L).contains(O)) {
                this.B = true;
            }
        }
        if (this.A) {
            this.C = new bb();
            this.D = new bb();
            Deflater deflater = new Deflater(-1, true);
            this.E = deflater;
            this.F = new fb((cb) this.D, deflater);
        }
    }

    public void a(v7 v7Var, @Nullable v8 v8Var) throws IOException {
        if (v7Var.w() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + v7Var.w() + " " + v7Var.B() + "'");
        }
        String strB = v7Var.b("Connection");
        if (!"Upgrade".equalsIgnoreCase(strB)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strB + "'");
        }
        String strB2 = v7Var.b("Upgrade");
        if (!"websocket".equalsIgnoreCase(strB2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strB2 + "'");
        }
        String strB3 = v7Var.b("Sec-WebSocket-Accept");
        String strB4 = eb.d(this.e + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").g().b();
        if (strB4.equals(strB3)) {
            if (v8Var == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strB4 + "' but was '" + strB3 + "'");
    }

    public void a(Exception exc, @Nullable v7 v7Var) {
        synchronized (this) {
            if (this.t) {
                return;
            }
            this.t = true;
            f fVar = this.l;
            this.l = null;
            ScheduledFuture<?> scheduledFuture = this.q;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.k;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            try {
                ma.f().a(5, "failWebSocket", exc);
                this.b.onFailure(this, exc, v7Var);
            } finally {
                f8.a(fVar);
                m();
            }
        }
    }

    @Override // com.huawei.hms.network.embedded.wa.a
    public void a(String str) throws IOException {
        this.b.onMessage(this, str);
    }

    public void a(String str, f fVar) throws IOException {
        synchronized (this) {
            this.l = fVar;
            this.j = new xa(fVar.a, fVar.c, this.c, this.A);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, f8.a(str, false));
            this.k = scheduledThreadPoolExecutor;
            if (this.d != 0) {
                e eVar = new e();
                long j = this.d;
                this.f = scheduledThreadPoolExecutor.scheduleAtFixedRate(eVar, j, j, TimeUnit.MILLISECONDS);
            }
            if (!this.n.isEmpty()) {
                o();
            }
        }
        this.i = new wa(fVar.a, fVar.b, this, this.A, this.B);
    }

    @Override // com.huawei.hms.network.embedded.z7
    public boolean a(int i, String str) {
        return a(i, str, 60000L);
    }

    public synchronized boolean a(int i, String str, long j) {
        eb ebVarD;
        va.b(i);
        if (str != null) {
            ebVarD = eb.d(str);
            if (ebVarD.j() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: " + str);
            }
        } else {
            ebVarD = null;
        }
        if (!this.t && !this.p) {
            this.p = true;
            this.n.add(new c(i, ebVarD, j));
            o();
            return true;
        }
        return false;
    }

    public void b() {
        this.f.cancel(true);
        ma.f().a(4, "After sentPingCount = " + this.u + " receivedPongCount = " + this.w + " reset the ping interver to " + this.d, (Throwable) null);
        this.u = 0;
        this.w = 0;
        this.v = 0;
    }

    @Override // com.huawei.hms.network.embedded.wa.a
    public void b(int i, String str) {
        f fVar;
        if (i == -1) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            if (this.r != -1) {
                throw new IllegalStateException("already closed");
            }
            this.r = i;
            this.s = str;
            fVar = null;
            if (this.p && this.n.isEmpty()) {
                f fVar2 = this.l;
                this.l = null;
                ScheduledFuture<?> scheduledFuture = this.q;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.k.shutdown();
                fVar = fVar2;
            }
        }
        try {
            this.b.onClosing(this, i, str);
            if (fVar != null) {
                this.b.onClosed(this, i, str);
            }
        } finally {
            m();
            f8.a(fVar);
        }
    }

    @Override // com.huawei.hms.network.embedded.z7
    public boolean b(eb ebVar) {
        if (ebVar != null) {
            return a(ebVar, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    @Override // com.huawei.hms.network.embedded.z7
    public boolean b(String str) {
        if (str != null) {
            return a(eb.d(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    public t6 c() {
        return this.g;
    }

    @Override // com.huawei.hms.network.embedded.wa.a
    public synchronized void c(eb ebVar) {
        if (!this.t && (!this.p || !this.n.isEmpty())) {
            this.m.add(ebVar);
            o();
            this.v++;
        }
    }

    @Override // com.huawei.hms.network.embedded.z7
    public void cancel() {
        this.g.cancel();
    }

    public LinkedList<Long> d() {
        return this.z;
    }

    @Override // com.huawei.hms.network.embedded.wa.a
    public void d(eb ebVar) throws IOException {
        this.b.onMessage(this, ebVar);
    }

    public void e() throws IOException {
        while (this.r == -1) {
            this.i.a();
        }
    }

    public synchronized boolean e(eb ebVar) {
        if (!this.t && (!this.p || !this.n.isEmpty())) {
            this.m.add(ebVar);
            o();
            return true;
        }
        return false;
    }

    public boolean f() throws IOException {
        try {
            this.i.a();
            return this.r == -1;
        } catch (Exception e2) {
            a(e2, (v7) null);
            return false;
        }
    }

    public synchronized int g() {
        return this.v;
    }

    public synchronized int h() {
        return this.w;
    }

    public synchronized int i() {
        return this.u;
    }

    public void j() throws InterruptedException {
        ScheduledFuture<?> scheduledFuture = this.q;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.k.shutdown();
        this.k.awaitTermination(10L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x00a8, TRY_ENTER, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059 A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008d A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[Catch: all -> 0x00a8, TRY_LEAVE, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2 A[Catch: all -> 0x00a8, TRY_ENTER, TryCatch #1 {all -> 0x00a8, blocks: (B:24:0x0055, B:25:0x0059, B:27:0x005d, B:28:0x0079, B:34:0x0088, B:35:0x0089, B:37:0x008d, B:39:0x0098, B:42:0x00a2, B:43:0x00a7, B:29:0x007a, B:30:0x0084), top: B:52:0x0053, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean k() throws IOException {
        f fVar;
        String str;
        int i;
        eb ebVar;
        synchronized (this) {
            if (this.t) {
                return false;
            }
            xa xaVar = this.j;
            eb ebVarPoll = this.m.poll();
            Object obj = null;
            try {
                if (ebVarPoll == null) {
                    Object objPoll = this.n.poll();
                    if (objPoll instanceof c) {
                        i = this.r;
                        str = this.s;
                        if (i != -1) {
                            fVar = this.l;
                            this.l = null;
                            this.k.shutdown();
                        } else {
                            this.q = this.k.schedule(new b(), ((c) objPoll).c, TimeUnit.MILLISECONDS);
                            fVar = null;
                        }
                        obj = objPoll;
                    } else {
                        if (objPoll == null) {
                            return false;
                        }
                        fVar = null;
                        str = null;
                        obj = objPoll;
                    }
                    if (ebVarPoll != null) {
                        xaVar.b(ebVarPoll);
                    } else if (obj instanceof d) {
                        ebVar = ((d) obj).b;
                        cb cbVarA = ob.a(xaVar.a(((d) obj).a, ebVar.j()));
                        cbVarA.a(ebVar);
                        cbVarA.close();
                        synchronized (this) {
                            this.o -= (long) ebVar.j();
                        }
                    } else {
                        if (obj instanceof c) {
                            throw new AssertionError();
                        }
                        c cVar = (c) obj;
                        xaVar.a(cVar.a, cVar.b);
                        if (fVar != null) {
                            this.b.onClosed(this, i, str);
                        }
                    }
                    f8.a(fVar);
                    return true;
                }
                fVar = null;
                str = null;
                if (ebVarPoll != null) {
                    xaVar.b(ebVarPoll);
                } else if (obj instanceof d) {
                    ebVar = ((d) obj).b;
                    cb cbVarA2 = ob.a(xaVar.a(((d) obj).a, ebVar.j()));
                    cbVarA2.a(ebVar);
                    cbVarA2.close();
                    synchronized (this) {
                        this.o -= (long) ebVar.j();
                    }
                } else {
                    if (obj instanceof c) {
                        throw new AssertionError();
                    }
                    c cVar2 = (c) obj;
                    xaVar.a(cVar2.a, cVar2.b);
                    if (fVar != null) {
                        this.b.onClosed(this, i, str);
                    }
                }
                f8.a(fVar);
                return true;
            } catch (Throwable th) {
                f8.a(fVar);
                throw th;
            }
            i = -1;
        }
    }

    public void l() {
        synchronized (this) {
            if (this.t) {
                return;
            }
            xa xaVar = this.j;
            int i = this.x ? this.u : -1;
            this.u++;
            this.x = true;
            if (i == -1) {
                try {
                    xaVar.a(eb.f);
                    this.y = System.currentTimeMillis();
                    return;
                } catch (IOException e2) {
                    a(e2, (v7) null);
                    return;
                }
            }
            a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.d + "ms (after " + (i - 1) + " successful ping/pongs)"), (v7) null);
        }
    }

    @Override // com.huawei.hms.network.embedded.z7
    public t7 request() {
        return this.a;
    }
}
