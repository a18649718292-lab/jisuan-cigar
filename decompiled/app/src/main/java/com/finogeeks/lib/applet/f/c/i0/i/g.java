package com.finogeeks.lib.applet.f.c.i0.i;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Http2Connection.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Closeable {
    private static final ExecutorService v = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.finogeeks.lib.applet.f.c.i0.c.a("OkHttp Http2Connection", true));
    static final /* synthetic */ boolean w = true;
    final boolean b;
    final h c;
    final String e;
    int f;
    int g;
    boolean h;
    private final ScheduledExecutorService i;
    private final ExecutorService j;
    final l k;
    private boolean l;
    long n;
    final m p;
    boolean q;
    final Socket r;
    final com.finogeeks.lib.applet.f.c.i0.i.j s;
    final j t;
    final Set<Integer> u;
    final Map<Integer, com.finogeeks.lib.applet.f.c.i0.i.i> d = new LinkedHashMap();
    long m = 0;
    m o = new m();

    /* JADX INFO: compiled from: Http2Connection.java */
    class a extends com.finogeeks.lib.applet.f.c.i0.b {
        final /* synthetic */ int c;
        final /* synthetic */ com.finogeeks.lib.applet.f.c.i0.i.b d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i, com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
            super(str, objArr);
            this.c = i;
            this.d = bVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        public void b() {
            try {
                g.this.b(this.c, this.d);
            } catch (IOException unused) {
                g.this.e();
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class b extends com.finogeeks.lib.applet.f.c.i0.b {
        final /* synthetic */ int c;
        final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.c = i;
            this.d = j;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        public void b() {
            try {
                g.this.s.a(this.c, this.d);
            } catch (IOException unused) {
                g.this.e();
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class c extends com.finogeeks.lib.applet.f.c.i0.b {
        final /* synthetic */ int c;
        final /* synthetic */ List d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.c = i;
            this.d = list;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        public void b() {
            if (g.this.k.a(this.c, this.d)) {
                try {
                    g.this.s.a(this.c, com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL);
                    synchronized (g.this) {
                        try {
                            g.this.u.remove(Integer.valueOf(this.c));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class d extends com.finogeeks.lib.applet.f.c.i0.b {
        final /* synthetic */ int c;
        final /* synthetic */ List d;
        final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i, List list, boolean z) {
            super(str, objArr);
            this.c = i;
            this.d = list;
            this.e = z;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        public void b() {
            boolean zA = g.this.k.a(this.c, this.d, this.e);
            if (zA) {
                try {
                    g.this.s.a(this.c, com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zA || this.e) {
                synchronized (g.this) {
                    try {
                        g.this.u.remove(Integer.valueOf(this.c));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class e extends com.finogeeks.lib.applet.f.c.i0.b {
        final /* synthetic */ int c;
        final /* synthetic */ com.finogeeks.lib.applet.f.d.c d;
        final /* synthetic */ int e;
        final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Object[] objArr, int i, com.finogeeks.lib.applet.f.d.c cVar, int i2, boolean z) {
            super(str, objArr);
            this.c = i;
            this.d = cVar;
            this.e = i2;
            this.f = z;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        public void b() {
            try {
                boolean zA = g.this.k.a(this.c, this.d, this.e, this.f);
                if (zA) {
                    g.this.s.a(this.c, com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL);
                }
                if (zA || this.f) {
                    synchronized (g.this) {
                        g.this.u.remove(Integer.valueOf(this.c));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class f extends com.finogeeks.lib.applet.f.c.i0.b {
        final /* synthetic */ int c;
        final /* synthetic */ com.finogeeks.lib.applet.f.c.i0.i.b d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i, com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
            super(str, objArr);
            this.c = i;
            this.d = bVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        public void b() {
            g.this.k.a(this.c, this.d);
            synchronized (g.this) {
                g.this.u.remove(Integer.valueOf(this.c));
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    public static abstract class h {
        public static final h a = new a();

        /* JADX INFO: compiled from: Http2Connection.java */
        static class a extends h {
            a() {
            }

            @Override // com.finogeeks.lib.applet.f.c.i0.i.g.h
            public void a(com.finogeeks.lib.applet.f.c.i0.i.i iVar) {
                iVar.a(com.finogeeks.lib.applet.f.c.i0.i.b.REFUSED_STREAM);
            }
        }

        public void a(g gVar) {
        }

        public abstract void a(com.finogeeks.lib.applet.f.c.i0.i.i iVar);
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    final class i extends com.finogeeks.lib.applet.f.c.i0.b {
        final boolean c;
        final int d;
        final int e;

        i(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", g.this.e, Integer.valueOf(i), Integer.valueOf(i2));
            this.c = z;
            this.d = i;
            this.e = i2;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        public void b() {
            g.this.a(this.c, this.d, this.e);
        }
    }

    g(C0073g c0073g) {
        m mVar = new m();
        this.p = mVar;
        this.q = false;
        this.u = new LinkedHashSet();
        this.k = c0073g.f;
        boolean z = c0073g.g;
        this.b = z;
        this.c = c0073g.e;
        this.g = z ? 1 : 2;
        if (c0073g.g) {
            this.g += 2;
        }
        if (c0073g.g) {
            this.o.a(7, 16777216);
        }
        String str = c0073g.b;
        this.e = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, com.finogeeks.lib.applet.f.c.i0.c.a(com.finogeeks.lib.applet.f.c.i0.c.a("OkHttp %s Writer", str), false));
        this.i = scheduledThreadPoolExecutor;
        if (c0073g.h != 0) {
            i iVar = new i(false, 0, 0);
            long j2 = c0073g.h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, j2, j2, TimeUnit.MILLISECONDS);
        }
        this.j = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.finogeeks.lib.applet.f.c.i0.c.a(com.finogeeks.lib.applet.f.c.i0.c.a("OkHttp %s Push Observer", str), true));
        mVar.a(7, 65535);
        mVar.a(5, 16384);
        this.n = mVar.c();
        this.r = c0073g.a;
        this.s = new com.finogeeks.lib.applet.f.c.i0.i.j(c0073g.d, z);
        this.t = new j(new com.finogeeks.lib.applet.f.c.i0.i.h(c0073g.c, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            a(com.finogeeks.lib.applet.f.c.i0.i.b.PROTOCOL_ERROR, com.finogeeks.lib.applet.f.c.i0.i.b.PROTOCOL_ERROR);
        } catch (IOException unused) {
        }
    }

    void c(int i2, com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        try {
            this.i.execute(new a("OkHttp %s stream %d", new Object[]{this.e, Integer.valueOf(i2)}, i2, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    boolean c(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(com.finogeeks.lib.applet.f.c.i0.i.b.NO_ERROR, com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL);
    }

    public void flush() {
        this.s.flush();
    }

    public synchronized int b() {
        return this.p.b(Integer.MAX_VALUE);
    }

    public void c() {
        a(true);
    }

    synchronized com.finogeeks.lib.applet.f.c.i0.i.i d(int i2) {
        com.finogeeks.lib.applet.f.c.i0.i.i iVarRemove;
        iVarRemove = this.d.remove(Integer.valueOf(i2));
        notifyAll();
        return iVarRemove;
    }

    private com.finogeeks.lib.applet.f.c.i0.i.i b(int i2, List<com.finogeeks.lib.applet.f.c.i0.i.c> list, boolean z) {
        int i3;
        com.finogeeks.lib.applet.f.c.i0.i.i iVar;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.s) {
            synchronized (this) {
                if (this.g > 1073741823) {
                    a(com.finogeeks.lib.applet.f.c.i0.i.b.REFUSED_STREAM);
                }
                if (!this.h) {
                    i3 = this.g;
                    this.g = i3 + 2;
                    iVar = new com.finogeeks.lib.applet.f.c.i0.i.i(i3, this, z3, false, list);
                    z2 = !z || this.n == 0 || iVar.b == 0;
                    if (iVar.g()) {
                        this.d.put(Integer.valueOf(i3), iVar);
                    }
                } else {
                    throw new com.finogeeks.lib.applet.f.c.i0.i.a();
                }
            }
            if (i2 == 0) {
                this.s.a(z3, i3, i2, list);
            } else if (!this.b) {
                this.s.a(i2, i3, list);
            } else {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
            }
        }
        if (z2) {
            this.s.flush();
        }
        return iVar;
    }

    synchronized com.finogeeks.lib.applet.f.c.i0.i.i a(int i2) {
        return this.d.get(Integer.valueOf(i2));
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.c.i0.i.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http2Connection.java */
    public static class C0073g {
        Socket a;
        String b;
        com.finogeeks.lib.applet.f.d.e c;
        com.finogeeks.lib.applet.f.d.d d;
        h e = h.a;
        l f = l.a;
        boolean g;
        int h;

        public C0073g(boolean z) {
            this.g = z;
        }

        public C0073g a(Socket socket, String str, com.finogeeks.lib.applet.f.d.e eVar, com.finogeeks.lib.applet.f.d.d dVar) {
            this.a = socket;
            this.b = str;
            this.c = eVar;
            this.d = dVar;
            return this;
        }

        public C0073g a(h hVar) {
            this.e = hVar;
            return this;
        }

        public C0073g a(int i) {
            this.h = i;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }

    synchronized void a(long j2) {
        long j3 = this.m + j2;
        this.m = j3;
        if (j3 >= this.o.c() / 2) {
            a(0, this.m);
            this.m = 0L;
        }
    }

    public com.finogeeks.lib.applet.f.c.i0.i.i a(List<com.finogeeks.lib.applet.f.c.i0.i.c> list, boolean z) {
        return b(0, list, z);
    }

    public void a(int i2, boolean z, com.finogeeks.lib.applet.f.d.c cVar, long j2) {
        long j3;
        int iMin;
        long j4;
        if (j2 == 0) {
            this.s.a(z, i2, cVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        j3 = this.n;
                        if (j3 <= 0) {
                            if (this.d.containsKey(Integer.valueOf(i2))) {
                                wait();
                            } else {
                                throw new IOException("stream closed");
                            }
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j2, j3), this.s.b());
                j4 = iMin;
                this.n -= j4;
            }
            j2 -= j4;
            this.s.a(z && j2 == 0, i2, cVar, iMin);
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class j extends com.finogeeks.lib.applet.f.c.i0.b implements com.finogeeks.lib.applet.f.c.i0.i.h.b {
        final com.finogeeks.lib.applet.f.c.i0.i.h c;

        /* JADX INFO: compiled from: Http2Connection.java */
        class a extends com.finogeeks.lib.applet.f.c.i0.b {
            final /* synthetic */ com.finogeeks.lib.applet.f.c.i0.i.i c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, com.finogeeks.lib.applet.f.c.i0.i.i iVar) {
                super(str, objArr);
                this.c = iVar;
            }

            @Override // com.finogeeks.lib.applet.f.c.i0.b
            public void b() {
                try {
                    g.this.c.a(this.c);
                } catch (IOException e) {
                    com.finogeeks.lib.applet.f.c.i0.j.f.c().a(4, "Http2Connection.Listener failure for " + g.this.e, e);
                    try {
                        this.c.a(com.finogeeks.lib.applet.f.c.i0.i.b.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* JADX INFO: compiled from: Http2Connection.java */
        class b extends com.finogeeks.lib.applet.f.c.i0.b {
            b(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // com.finogeeks.lib.applet.f.c.i0.b
            public void b() {
                g gVar = g.this;
                gVar.c.a(gVar);
            }
        }

        /* JADX INFO: compiled from: Http2Connection.java */
        class c extends com.finogeeks.lib.applet.f.c.i0.b {
            final /* synthetic */ m c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr, m mVar) {
                super(str, objArr);
                this.c = mVar;
            }

            @Override // com.finogeeks.lib.applet.f.c.i0.b
            public void b() {
                try {
                    g.this.s.a(this.c);
                } catch (IOException unused) {
                    g.this.e();
                }
            }
        }

        j(com.finogeeks.lib.applet.f.c.i0.i.h hVar) {
            super("OkHttp %s", g.this.e);
            this.c = hVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a() {
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(int i, int i2, int i3, boolean z) {
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(boolean z, int i, com.finogeeks.lib.applet.f.d.e eVar, int i2) throws IOException {
            if (g.this.c(i)) {
                g.this.a(i, eVar, i2, z);
                return;
            }
            com.finogeeks.lib.applet.f.c.i0.i.i iVarA = g.this.a(i);
            if (iVarA == null) {
                g.this.c(i, com.finogeeks.lib.applet.f.c.i0.i.b.PROTOCOL_ERROR);
                long j = i2;
                g.this.a(j);
                eVar.skip(j);
                return;
            }
            iVarA.a(eVar, i2);
            if (z) {
                iVarA.i();
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.b
        protected void b() throws Throwable {
            Throwable th;
            com.finogeeks.lib.applet.f.c.i0.i.b bVar;
            com.finogeeks.lib.applet.f.c.i0.i.b bVar2 = com.finogeeks.lib.applet.f.c.i0.i.b.INTERNAL_ERROR;
            try {
                try {
                    this.c.a(this);
                    while (this.c.a(false, (com.finogeeks.lib.applet.f.c.i0.i.h.b) this)) {
                    }
                    bVar = com.finogeeks.lib.applet.f.c.i0.i.b.NO_ERROR;
                    try {
                        try {
                            g.this.a(bVar, com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL);
                        } catch (IOException unused) {
                            bVar = com.finogeeks.lib.applet.f.c.i0.i.b.PROTOCOL_ERROR;
                            g.this.a(bVar, com.finogeeks.lib.applet.f.c.i0.i.b.PROTOCOL_ERROR);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            g.this.a(bVar, bVar2);
                        } catch (IOException unused2) {
                        }
                        com.finogeeks.lib.applet.f.c.i0.c.a(this.c);
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                g.this.a(bVar, bVar2);
                com.finogeeks.lib.applet.f.c.i0.c.a(this.c);
                throw th;
            }
            com.finogeeks.lib.applet.f.c.i0.c.a(this.c);
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(boolean z, int i, int i2, List<com.finogeeks.lib.applet.f.c.i0.i.c> list) {
            if (g.this.c(i)) {
                g.this.a(i, list, z);
                return;
            }
            synchronized (g.this) {
                com.finogeeks.lib.applet.f.c.i0.i.i iVarA = g.this.a(i);
                if (iVarA == null) {
                    if (g.this.h) {
                        return;
                    }
                    if (i <= g.this.f) {
                        return;
                    }
                    if (i % 2 == g.this.g % 2) {
                        return;
                    }
                    com.finogeeks.lib.applet.f.c.i0.i.i iVar = new com.finogeeks.lib.applet.f.c.i0.i.i(i, g.this, false, z, list);
                    g.this.f = i;
                    g.this.d.put(Integer.valueOf(i), iVar);
                    g.v.execute(new a("OkHttp %s stream %d", new Object[]{g.this.e, Integer.valueOf(i)}, iVar));
                    return;
                }
                iVarA.a(list);
                if (z) {
                    iVarA.i();
                }
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(int i, com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
            if (g.this.c(i)) {
                g.this.a(i, bVar);
                return;
            }
            com.finogeeks.lib.applet.f.c.i0.i.i iVarD = g.this.d(i);
            if (iVarD != null) {
                iVarD.c(bVar);
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(boolean z, m mVar) {
            com.finogeeks.lib.applet.f.c.i0.i.i[] iVarArr;
            long j;
            int i;
            synchronized (g.this) {
                int iC = g.this.p.c();
                if (z) {
                    g.this.p.a();
                }
                g.this.p.a(mVar);
                a(mVar);
                int iC2 = g.this.p.c();
                iVarArr = null;
                if (iC2 == -1 || iC2 == iC) {
                    j = 0;
                } else {
                    j = iC2 - iC;
                    if (!g.this.q) {
                        g.this.q = true;
                    }
                    if (!g.this.d.isEmpty()) {
                        iVarArr = (com.finogeeks.lib.applet.f.c.i0.i.i[]) g.this.d.values().toArray(new com.finogeeks.lib.applet.f.c.i0.i.i[g.this.d.size()]);
                    }
                }
                g.v.execute(new b("OkHttp %s settings", g.this.e));
            }
            if (iVarArr == null || j == 0) {
                return;
            }
            for (com.finogeeks.lib.applet.f.c.i0.i.i iVar : iVarArr) {
                synchronized (iVar) {
                    iVar.a(j);
                }
            }
        }

        private void a(m mVar) {
            try {
                g.this.i.execute(new c("OkHttp %s ACK Settings", new Object[]{g.this.e}, mVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(boolean z, int i, int i2) {
            if (!z) {
                try {
                    g.this.i.execute(g.this.new i(true, i, i2));
                } catch (RejectedExecutionException unused) {
                }
            } else {
                synchronized (g.this) {
                    g.this.l = false;
                    g.this.notifyAll();
                }
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(int i, com.finogeeks.lib.applet.f.c.i0.i.b bVar, com.finogeeks.lib.applet.f.d.f fVar) {
            com.finogeeks.lib.applet.f.c.i0.i.i[] iVarArr;
            fVar.e();
            synchronized (g.this) {
                iVarArr = (com.finogeeks.lib.applet.f.c.i0.i.i[]) g.this.d.values().toArray(new com.finogeeks.lib.applet.f.c.i0.i.i[g.this.d.size()]);
                g.this.h = true;
            }
            for (com.finogeeks.lib.applet.f.c.i0.i.i iVar : iVarArr) {
                if (iVar.c() > i && iVar.f()) {
                    iVar.c(com.finogeeks.lib.applet.f.c.i0.i.b.REFUSED_STREAM);
                    g.this.d(iVar.c());
                }
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(int i, long j) {
            if (i == 0) {
                synchronized (g.this) {
                    g.this.n += j;
                    g.this.notifyAll();
                }
                return;
            }
            com.finogeeks.lib.applet.f.c.i0.i.i iVarA = g.this.a(i);
            if (iVarA != null) {
                synchronized (iVarA) {
                    iVarA.a(j);
                }
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.h.b
        public void a(int i, int i2, List<com.finogeeks.lib.applet.f.c.i0.i.c> list) {
            g.this.a(i2, list);
        }
    }

    void a(int i2, long j2) {
        try {
            this.i.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.e, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    void b(int i2, com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        this.s.a(i2, bVar);
    }

    void a(boolean z, int i2, int i3) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.l;
                this.l = true;
            }
            if (z2) {
                e();
                return;
            }
        }
        try {
            this.s.a(z, i2, i3);
        } catch (IOException unused) {
            e();
        }
    }

    public void a(com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        synchronized (this.s) {
            synchronized (this) {
                if (this.h) {
                    return;
                }
                this.h = true;
                this.s.a(this.f, bVar, com.finogeeks.lib.applet.f.c.i0.c.a);
            }
        }
    }

    void a(com.finogeeks.lib.applet.f.c.i0.i.b bVar, com.finogeeks.lib.applet.f.c.i0.i.b bVar2) throws IOException {
        if (!w && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        com.finogeeks.lib.applet.f.c.i0.i.i[] iVarArr = null;
        try {
            a(bVar);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            if (!this.d.isEmpty()) {
                iVarArr = (com.finogeeks.lib.applet.f.c.i0.i.i[]) this.d.values().toArray(new com.finogeeks.lib.applet.f.c.i0.i.i[this.d.size()]);
                this.d.clear();
            }
        }
        if (iVarArr != null) {
            for (com.finogeeks.lib.applet.f.c.i0.i.i iVar : iVarArr) {
                try {
                    iVar.a(bVar2);
                } catch (IOException e3) {
                    if (e != null) {
                        e = e3;
                    }
                }
            }
        }
        try {
            this.s.close();
        } catch (IOException e4) {
            if (e == null) {
                e = e4;
            }
        }
        try {
            this.r.close();
        } catch (IOException e5) {
            e = e5;
        }
        this.i.shutdown();
        this.j.shutdown();
        if (e != null) {
            throw e;
        }
    }

    void a(boolean z) {
        if (z) {
            this.s.a();
            this.s.b(this.o);
            int iC = this.o.c();
            if (iC != 65535) {
                this.s.a(0, iC - 65535);
            }
        }
        new Thread(this.t).start();
    }

    public synchronized boolean a() {
        return this.h;
    }

    void a(int i2, List<com.finogeeks.lib.applet.f.c.i0.i.c> list) {
        synchronized (this) {
            if (this.u.contains(Integer.valueOf(i2))) {
                c(i2, com.finogeeks.lib.applet.f.c.i0.i.b.PROTOCOL_ERROR);
                return;
            }
            this.u.add(Integer.valueOf(i2));
            try {
                a(new c("OkHttp %s Push Request[%s]", new Object[]{this.e, Integer.valueOf(i2)}, i2, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    void a(int i2, List<com.finogeeks.lib.applet.f.c.i0.i.c> list, boolean z) {
        try {
            a(new d("OkHttp %s Push Headers[%s]", new Object[]{this.e, Integer.valueOf(i2)}, i2, list, z));
        } catch (RejectedExecutionException unused) {
        }
    }

    void a(int i2, com.finogeeks.lib.applet.f.d.e eVar, int i3, boolean z) throws IOException {
        com.finogeeks.lib.applet.f.d.c cVar = new com.finogeeks.lib.applet.f.d.c();
        long j2 = i3;
        eVar.h(j2);
        eVar.c(cVar, j2);
        if (cVar.v() == j2) {
            a(new e("OkHttp %s Push Data[%s]", new Object[]{this.e, Integer.valueOf(i2)}, i2, cVar, i3, z));
            return;
        }
        throw new IOException(cVar.v() + " != " + i3);
    }

    void a(int i2, com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        a(new f("OkHttp %s Push Reset[%s]", new Object[]{this.e, Integer.valueOf(i2)}, i2, bVar));
    }

    private synchronized void a(com.finogeeks.lib.applet.f.c.i0.b bVar) {
        if (!a()) {
            this.j.execute(bVar);
        }
    }
}
