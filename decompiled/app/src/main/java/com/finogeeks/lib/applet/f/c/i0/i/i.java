package com.finogeeks.lib.applet.f.c.i0.i;

import com.finogeeks.lib.applet.f.d.t;
import com.finogeeks.lib.applet.f.d.u;
import com.finogeeks.lib.applet.f.d.v;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Http2Stream.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    static final /* synthetic */ boolean l = true;
    long b;
    final int c;
    final g d;
    private List<com.finogeeks.lib.applet.f.c.i0.i.c> e;
    private boolean f;
    private final b g;
    final a h;
    long a = 0;
    final c i = new c();
    final c j = new c();
    com.finogeeks.lib.applet.f.c.i0.i.b k = null;

    /* JADX INFO: compiled from: Http2Stream.java */
    final class a implements t {
        static final /* synthetic */ boolean f = true;
        private final com.finogeeks.lib.applet.f.d.c b = new com.finogeeks.lib.applet.f.d.c();
        boolean c;
        boolean d;

        a() {
        }

        private void a(boolean z) throws IOException {
            long jMin;
            synchronized (i.this) {
                i.this.j.g();
                while (i.this.b <= 0 && !this.d && !this.c && i.this.k == null) {
                    try {
                        i.this.k();
                    } catch (Throwable th) {
                        i.this.j.k();
                        throw th;
                    }
                }
                i.this.j.k();
                i.this.b();
                jMin = Math.min(i.this.b, this.b.v());
                i.this.b -= jMin;
            }
            i.this.j.g();
            try {
                i.this.d.a(i.this.c, z && jMin == this.b.v(), this.b, jMin);
            } finally {
                i.this.j.k();
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            if (!f && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            this.b.b(cVar, j);
            while (this.b.v() >= 16384) {
                a(false);
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!f && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                if (this.c) {
                    return;
                }
                if (!i.this.h.d) {
                    if (this.b.v() > 0) {
                        while (this.b.v() > 0) {
                            a(true);
                        }
                    } else {
                        i iVar = i.this;
                        iVar.d.a(iVar.c, true, (com.finogeeks.lib.applet.f.d.c) null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.c = true;
                }
                i.this.d.flush();
                i.this.a();
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
        public void flush() throws IOException {
            if (!f && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                i.this.b();
            }
            while (this.b.v() > 0) {
                a(false);
                i.this.d.flush();
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public v g() {
            return i.this.j;
        }
    }

    /* JADX INFO: compiled from: Http2Stream.java */
    class c extends com.finogeeks.lib.applet.f.d.a {
        c() {
        }

        @Override // com.finogeeks.lib.applet.f.d.a
        protected IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.finogeeks.lib.applet.f.d.a
        protected void i() {
            i.this.b(com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL);
        }

        public void k() throws IOException {
            if (h()) {
                throw b((IOException) null);
            }
        }
    }

    i(int i, g gVar, boolean z, boolean z2, List<com.finogeeks.lib.applet.f.c.i0.i.c> list) {
        if (gVar == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.c = i;
        this.d = gVar;
        this.b = gVar.p.c();
        b bVar = new b(gVar.o.c());
        this.g = bVar;
        a aVar = new a();
        this.h = aVar;
        bVar.f = z2;
        aVar.d = z;
    }

    public void a(com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        if (d(bVar)) {
            this.d.b(this.c, bVar);
        }
    }

    public void b(com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        if (d(bVar)) {
            this.d.c(this.c, bVar);
        }
    }

    public int c() {
        return this.c;
    }

    public t d() {
        synchronized (this) {
            if (!this.f && !f()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public u e() {
        return this.g;
    }

    public boolean f() {
        return this.d.b == ((this.c & 1) == 1);
    }

    public synchronized boolean g() {
        if (this.k != null) {
            return false;
        }
        b bVar = this.g;
        if (bVar.f || bVar.e) {
            a aVar = this.h;
            if ((aVar.d || aVar.c) && this.f) {
                return false;
            }
        }
        return true;
    }

    public v h() {
        return this.i;
    }

    void i() {
        boolean zG;
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.g.f = true;
            zG = g();
            notifyAll();
        }
        if (zG) {
            return;
        }
        this.d.d(this.c);
    }

    public synchronized List<com.finogeeks.lib.applet.f.c.i0.i.c> j() {
        List<com.finogeeks.lib.applet.f.c.i0.i.c> list;
        if (!f()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.i.g();
        while (this.e == null && this.k == null) {
            try {
                k();
            } catch (Throwable th) {
                this.i.k();
                throw th;
            }
        }
        this.i.k();
        list = this.e;
        if (list == null) {
            throw new n(this.k);
        }
        this.e = null;
        return list;
    }

    void k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public v l() {
        return this.j;
    }

    /* JADX INFO: compiled from: Http2Stream.java */
    private final class b implements u {
        static final /* synthetic */ boolean h = true;
        private final com.finogeeks.lib.applet.f.d.c b = new com.finogeeks.lib.applet.f.d.c();
        private final com.finogeeks.lib.applet.f.d.c c = new com.finogeeks.lib.applet.f.d.c();
        private final long d;
        boolean e;
        boolean f;

        b(long j) {
            this.d = j;
        }

        private void a(long j) {
            if (!h && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            i.this.d.a(j);
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws n {
            com.finogeeks.lib.applet.f.c.i0.i.b bVar;
            long jC;
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            synchronized (i.this) {
                a();
                if (this.e) {
                    throw new IOException("stream closed");
                }
                bVar = i.this.k;
                if (this.c.v() > 0) {
                    com.finogeeks.lib.applet.f.d.c cVar2 = this.c;
                    jC = cVar2.c(cVar, Math.min(j, cVar2.v()));
                    i.this.a += jC;
                } else {
                    jC = -1;
                }
                if (bVar == null && i.this.a >= i.this.d.o.c() / 2) {
                    i.this.d.a(i.this.c, i.this.a);
                    i.this.a = 0L;
                }
            }
            if (jC != -1) {
                a(jC);
                return jC;
            }
            if (bVar == null) {
                return -1L;
            }
            throw new n(bVar);
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long jV;
            synchronized (i.this) {
                this.e = true;
                jV = this.c.v();
                this.c.e();
                i.this.notifyAll();
            }
            if (jV > 0) {
                a(jV);
            }
            i.this.a();
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public v g() {
            return i.this.i;
        }

        private void a() throws IOException {
            i.this.i.g();
            while (this.c.v() == 0 && !this.f && !this.e && i.this.k == null) {
                try {
                    i.this.k();
                } catch (Throwable th) {
                    i.this.i.k();
                    throw th;
                }
            }
            i.this.i.k();
        }

        void a(com.finogeeks.lib.applet.f.d.e eVar, long j) throws EOFException {
            boolean z;
            boolean z2;
            boolean z3;
            if (!h && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (i.this) {
                    z = this.f;
                    z2 = true;
                    z3 = this.c.v() + j > this.d;
                }
                if (z3) {
                    eVar.skip(j);
                    i.this.b(com.finogeeks.lib.applet.f.c.i0.i.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    eVar.skip(j);
                    return;
                }
                long jC = eVar.c(this.b, j);
                if (jC != -1) {
                    j -= jC;
                    synchronized (i.this) {
                        if (this.c.v() != 0) {
                            z2 = false;
                        }
                        this.c.a((u) this.b);
                        if (z2) {
                            i.this.notifyAll();
                        }
                    }
                } else {
                    throw new EOFException();
                }
            }
        }
    }

    synchronized void c(com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        if (this.k == null) {
            this.k = bVar;
            notifyAll();
        }
    }

    void a(List<com.finogeeks.lib.applet.f.c.i0.i.c> list) {
        boolean zG;
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            zG = true;
            this.f = true;
            if (this.e == null) {
                this.e = list;
                zG = g();
                notifyAll();
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.e);
                arrayList.add(null);
                arrayList.addAll(list);
                this.e = arrayList;
            }
        }
        if (zG) {
            return;
        }
        this.d.d(this.c);
    }

    void b() throws IOException {
        a aVar = this.h;
        if (!aVar.c) {
            if (!aVar.d) {
                com.finogeeks.lib.applet.f.c.i0.i.b bVar = this.k;
                if (bVar != null) {
                    throw new n(bVar);
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    private boolean d(com.finogeeks.lib.applet.f.c.i0.i.b bVar) {
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.g.f && this.h.d) {
                return false;
            }
            this.k = bVar;
            notifyAll();
            this.d.d(this.c);
            return true;
        }
    }

    void a(com.finogeeks.lib.applet.f.d.e eVar, int i) throws EOFException {
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.g.a(eVar, i);
    }

    void a() {
        boolean z;
        boolean zG;
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.g.f && this.g.e && (this.h.d || this.h.c);
            zG = g();
        }
        if (z) {
            a(com.finogeeks.lib.applet.f.c.i0.i.b.CANCEL);
        } else {
            if (zG) {
                return;
            }
            this.d.d(this.c);
        }
    }

    void a(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }
}
