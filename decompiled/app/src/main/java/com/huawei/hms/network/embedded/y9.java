package com.huawei.hms.network.embedded;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class y9 {
    public static final /* synthetic */ boolean m = true;
    public long a = 0;
    public long b;
    public final int c;
    public final v9 d;
    public final Deque<j7> e;
    public boolean f;
    public final b g;
    public final a h;
    public final c i;
    public final c j;

    @Nullable
    public r9 k;

    @Nullable
    public IOException l;

    public final class a implements yb {
        public static final long f = 16384;
        public static final /* synthetic */ boolean g = true;
        public final bb a = new bb();
        public j7 b;
        public boolean c;
        public boolean d;

        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0062  */
        private void a(boolean z) throws IOException {
            long jMin;
            boolean z2;
            synchronized (y9.this) {
                y9.this.j.f();
                while (y9.this.b <= 0 && !this.d && !this.c && y9.this.k == null) {
                    try {
                        y9.this.m();
                    } catch (Throwable th) {
                        y9.this.j.i();
                        throw th;
                    }
                }
                y9.this.j.i();
                y9.this.b();
                jMin = Math.min(y9.this.b, this.a.B());
                y9.this.b -= jMin;
            }
            y9.this.j.f();
            if (z) {
                try {
                    if (jMin == this.a.B()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } finally {
                    y9.this.j.i();
                }
            } else {
                z2 = false;
            }
            y9.this.d.a(y9.this.c, z2, this.a, jMin);
        }

        @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            if (!g && Thread.holdsLock(y9.this)) {
                throw new AssertionError();
            }
            synchronized (y9.this) {
                if (this.c) {
                    return;
                }
                if (!y9.this.h.d) {
                    boolean z = this.a.B() > 0;
                    if (this.b != null) {
                        while (this.a.B() > 0) {
                            a(false);
                        }
                        y9 y9Var = y9.this;
                        y9Var.d.a(y9Var.c, true, f8.a(this.b));
                    } else if (z) {
                        while (this.a.B() > 0) {
                            a(true);
                        }
                    } else {
                        y9 y9Var2 = y9.this;
                        y9Var2.d.a(y9Var2.c, true, (bb) null, 0L);
                    }
                }
                synchronized (y9.this) {
                    this.c = true;
                }
                y9.this.d.flush();
                y9.this.a();
            }
        }

        @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
        public void flush() throws IOException {
            if (!g && Thread.holdsLock(y9.this)) {
                throw new AssertionError();
            }
            synchronized (y9.this) {
                y9.this.b();
            }
            while (this.a.B() > 0) {
                a(false);
                y9.this.d.flush();
            }
        }

        @Override // com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return y9.this.j;
        }

        @Override // com.huawei.hms.network.embedded.yb
        public void write(bb bbVar, long j) throws IOException {
            if (!g && Thread.holdsLock(y9.this)) {
                throw new AssertionError();
            }
            this.a.write(bbVar, j);
            while (this.a.B() >= 16384) {
                a(false);
            }
        }
    }

    public final class b implements zb {
        public static final /* synthetic */ boolean h = true;
        public final bb a = new bb();
        public final bb b = new bb();
        public final long c;
        public j7 d;
        public boolean e;
        public boolean f;

        public b(long j) {
            this.c = j;
        }

        private void a(long j) {
            if (!h && Thread.holdsLock(y9.this)) {
                throw new AssertionError();
            }
            y9.this.d.k(j);
        }

        public void a(db dbVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long jB;
            if (!h && Thread.holdsLock(y9.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (y9.this) {
                    z = this.f;
                    z2 = true;
                    z3 = this.b.B() + j > this.c;
                }
                if (z3) {
                    dbVar.skip(j);
                    y9.this.a(r9.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    dbVar.skip(j);
                    return;
                }
                long j2 = dbVar.read(this.a, j);
                if (j2 == -1) {
                    throw new EOFException();
                }
                j -= j2;
                synchronized (y9.this) {
                    if (this.e) {
                        jB = this.a.B();
                        this.a.s();
                    } else {
                        if (this.b.B() != 0) {
                            z2 = false;
                        }
                        this.b.a((zb) this.a);
                        if (z2) {
                            y9.this.notifyAll();
                        }
                        jB = 0;
                    }
                }
                if (jB > 0) {
                    a(jB);
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
        public void close() throws IOException {
            long jB;
            synchronized (y9.this) {
                this.e = true;
                jB = this.b.B();
                this.b.s();
                y9.this.notifyAll();
            }
            if (jB > 0) {
                a(jB);
            }
            y9.this.a();
        }

        /* JADX WARN: Code duplicated, block: B:35:0x009e  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x00a4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
        @Override // com.huawei.hms.network.embedded.zb
        public long read(bb bbVar, long j) throws Throwable {
            Throwable daVar;
            long j2;
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            while (true) {
                synchronized (y9.this) {
                    y9.this.i.f();
                    try {
                        if (y9.this.k != null) {
                            daVar = y9.this.l != null ? y9.this.l : new da(y9.this.k);
                        } else {
                            daVar = null;
                        }
                        if (this.e) {
                            throw new IOException("stream closed");
                        }
                        if (this.b.B() > 0) {
                            bb bbVar2 = this.b;
                            j2 = bbVar2.read(bbVar, Math.min(j, bbVar2.B()));
                            y9.this.a += j2;
                            if (daVar != null || y9.this.a < y9.this.d.t.c() / 2) {
                                break;
                                break;
                            }
                            y9.this.d.a(y9.this.c, y9.this.a);
                            y9.this.a = 0L;
                            break;
                        }
                        if (this.f || daVar != null) {
                            j2 = -1;
                            break;
                        }
                        y9.this.m();
                        y9.this.i.i();
                    } catch (Throwable th) {
                        y9.this.i.i();
                        throw th;
                    }
                }
                if (j2 != -1) {
                    a(j2);
                    return j2;
                }
                if (daVar == null) {
                    return -1L;
                }
                throw daVar;
            }
            y9.this.i.i();
            if (j2 != -1) {
                a(j2);
                return j2;
            }
            if (daVar == null) {
                return -1L;
            }
            throw daVar;
        }

        @Override // com.huawei.hms.network.embedded.zb, com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return y9.this.i;
        }
    }

    public class c extends za {
        public c() {
        }

        public void i() throws IOException {
            if (g()) {
                throw newTimeoutException(null);
            }
        }

        @Override // com.huawei.hms.network.embedded.za
        public IOException newTimeoutException(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.huawei.hms.network.embedded.za
        public void timedOut() {
            y9.this.a(r9.CANCEL);
            y9.this.d.v();
        }
    }

    public y9(int i, v9 v9Var, boolean z, boolean z2, @Nullable j7 j7Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.i = new c();
        this.j = new c();
        if (v9Var == null) {
            throw new NullPointerException("connection == null");
        }
        this.c = i;
        this.d = v9Var;
        this.b = v9Var.u.c();
        b bVar = new b(v9Var.t.c());
        this.g = bVar;
        a aVar = new a();
        this.h = aVar;
        bVar.f = z2;
        aVar.d = z;
        if (j7Var != null) {
            arrayDeque.add(j7Var);
        }
        if (h() && j7Var != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!h() && j7Var == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    private boolean b(r9 r9Var, @Nullable IOException iOException) {
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.g.f && this.h.d) {
                return false;
            }
            this.k = r9Var;
            this.l = iOException;
            notifyAll();
            this.d.f(this.c);
            return true;
        }
    }

    public void a() throws IOException {
        boolean z;
        boolean zI;
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.g.f && this.g.e && (this.h.d || this.h.c);
            zI = i();
        }
        if (z) {
            a(r9.CANCEL, (IOException) null);
        } else {
            if (zI) {
                return;
            }
            this.d.f(this.c);
        }
    }

    public void a(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public void a(db dbVar, int i) throws IOException {
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.g.a(dbVar, i);
    }

    public void a(j7 j7Var) {
        synchronized (this) {
            if (this.h.d) {
                throw new IllegalStateException("already finished");
            }
            if (j7Var.d() == 0) {
                throw new IllegalArgumentException("trailers.size() == 0");
            }
            this.h.b = j7Var;
        }
    }

    public void a(j7 j7Var, boolean z) {
        boolean zI;
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.f && z) {
                this.g.d = j7Var;
            } else {
                this.f = true;
                this.e.add(j7Var);
            }
            if (z) {
                this.g.f = true;
            }
            zI = i();
            notifyAll();
        }
        if (zI) {
            return;
        }
        this.d.f(this.c);
    }

    public void a(r9 r9Var) {
        if (b(r9Var, null)) {
            this.d.c(this.c, r9Var);
        }
    }

    public void a(r9 r9Var, @Nullable IOException iOException) throws IOException {
        if (b(r9Var, iOException)) {
            this.d.b(this.c, r9Var);
        }
    }

    public void a(List<s9> list, boolean z, boolean z2) throws IOException {
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (list == null) {
            throw new NullPointerException("headers == null");
        }
        synchronized (this) {
            this.f = true;
            if (z) {
                this.h.d = true;
            }
        }
        if (!z2) {
            synchronized (this.d) {
                z2 = this.d.s == 0;
            }
        }
        this.d.a(this.c, z, list);
        if (z2) {
            this.d.flush();
        }
    }

    public void b() throws IOException {
        a aVar = this.h;
        if (aVar.c) {
            throw new IOException("stream closed");
        }
        if (aVar.d) {
            throw new IOException("stream finished");
        }
        r9 r9Var = this.k;
        if (r9Var != null) {
            IOException iOException = this.l;
            if (iOException == null) {
                throw new da(r9Var);
            }
        }
    }

    public synchronized void b(r9 r9Var) {
        if (this.k == null) {
            this.k = r9Var;
            notifyAll();
        }
    }

    public v9 c() {
        return this.d;
    }

    public synchronized r9 d() {
        return this.k;
    }

    public int e() {
        return this.c;
    }

    public yb f() {
        synchronized (this) {
            if (!this.f && !h()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public zb g() {
        return this.g;
    }

    public boolean h() {
        return this.d.a == ((this.c & 1) == 1);
    }

    public synchronized boolean i() {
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

    public ac j() {
        return this.i;
    }

    public synchronized j7 k() throws IOException {
        this.i.f();
        while (this.e.isEmpty() && this.k == null) {
            try {
                m();
            } catch (Throwable th) {
                this.i.i();
                throw th;
            }
        }
        this.i.i();
        if (this.e.isEmpty()) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            throw new da(this.k);
        }
        return this.e.removeFirst();
    }

    public synchronized j7 l() throws IOException {
        r9 r9Var = this.k;
        if (r9Var != null) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            throw new da(r9Var);
        }
        b bVar = this.g;
        if (!bVar.f || !bVar.a.i() || !this.g.b.i()) {
            throw new IllegalStateException("too early; can't read the trailers yet");
        }
        return this.g.d != null ? this.g.d : f8.c;
    }

    public void m() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public ac n() {
        return this.j;
    }
}
