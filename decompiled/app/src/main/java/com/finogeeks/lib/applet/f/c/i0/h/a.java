package com.finogeeks.lib.applet.f.c.i0.h;

import android.support.v4.media.session.PlaybackStateCompat;
import com.dothantech.data.DzTagObject;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.i0.g.h;
import com.finogeeks.lib.applet.f.c.i0.g.i;
import com.finogeeks.lib.applet.f.c.i0.g.k;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.f.d.j;
import com.finogeeks.lib.applet.f.d.n;
import com.finogeeks.lib.applet.f.d.t;
import com.finogeeks.lib.applet.f.d.u;
import com.finogeeks.lib.applet.f.d.v;
import com.huawei.hms.network.embedded.x0;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Http1Codec.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.finogeeks.lib.applet.f.c.i0.g.c {
    final x a;
    final com.finogeeks.lib.applet.f.c.i0.f.g b;
    final com.finogeeks.lib.applet.f.d.e c;
    final com.finogeeks.lib.applet.f.d.d d;
    int e = 0;
    private long f = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    /* JADX INFO: compiled from: Http1Codec.java */
    private abstract class b implements u {
        protected final j b;
        protected boolean c;
        protected long d;

        private b() {
            this.b = new j(a.this.c.g());
            this.d = 0L;
        }

        protected final void a(boolean z, IOException iOException) {
            a aVar = a.this;
            int i = aVar.e;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                throw new IllegalStateException("state: " + a.this.e);
            }
            aVar.a(this.b);
            a aVar2 = a.this;
            aVar2.e = 6;
            com.finogeeks.lib.applet.f.c.i0.f.g gVar = aVar2.b;
            if (gVar != null) {
                gVar.a(!z, aVar2, this.d, iOException);
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            try {
                long jC = a.this.c.c(cVar, j);
                if (jC > 0) {
                    this.d += jC;
                }
                return jC;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public v g() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    private final class c implements t {
        private final j b;
        private boolean c;

        c() {
            this.b = new j(a.this.d.g());
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c cVar, long j) {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            a.this.d.b(j);
            a.this.d.b(DzTagObject.XmlSerializerNewLine);
            a.this.d.b(cVar, j);
            a.this.d.b(DzTagObject.XmlSerializerNewLine);
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.c) {
                return;
            }
            this.c = true;
            a.this.d.b("0\r\n\r\n");
            a.this.a(this.b);
            a.this.e = 3;
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
        public synchronized void flush() {
            if (this.c) {
                return;
            }
            a.this.d.flush();
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public v g() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    private class d extends b {
        private final com.finogeeks.lib.applet.f.c.t f;
        private long g;
        private boolean h;

        d(com.finogeeks.lib.applet.f.c.t tVar) {
            super();
            this.g = -1L;
            this.h = true;
            this.f = tVar;
        }

        private void a() throws ProtocolException {
            if (this.g != -1) {
                a.this.c.j();
            }
            try {
                this.g = a.this.c.o();
                String strTrim = a.this.c.j().trim();
                if (this.g < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.g + strTrim + "\"");
                }
                if (this.g == 0) {
                    this.h = false;
                    com.finogeeks.lib.applet.f.c.i0.g.e.a(a.this.a.j(), this.f, a.this.e());
                    a(true, null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.h.a.b, com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            if (!this.h) {
                return -1L;
            }
            long j2 = this.g;
            if (j2 == 0 || j2 == -1) {
                a();
                if (!this.h) {
                    return -1L;
                }
            }
            long jC = super.c(cVar, Math.min(j, this.g));
            if (jC != -1) {
                this.g -= jC;
                return jC;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.c) {
                return;
            }
            if (this.h && !com.finogeeks.lib.applet.f.c.i0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.c = true;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    private final class e implements t {
        private final j b;
        private boolean c;
        private long d;

        e(long j) {
            this.b = new j(a.this.d.g());
            this.d = j;
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c cVar, long j) throws ProtocolException {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            com.finogeeks.lib.applet.f.c.i0.c.a(cVar.v(), 0L, j);
            if (j <= this.d) {
                a.this.d.b(cVar, j);
                this.d -= j;
            } else {
                throw new ProtocolException("expected " + this.d + " bytes but received " + j);
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws ProtocolException {
            if (this.c) {
                return;
            }
            this.c = true;
            if (this.d > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.a(this.b);
            a.this.e = 3;
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
        public void flush() {
            if (this.c) {
                return;
            }
            a.this.d.flush();
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public v g() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    private class f extends b {
        private long f;

        f(a aVar, long j) {
            super();
            this.f = j;
            if (j == 0) {
                a(true, null);
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.h.a.b, com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.f;
            if (j2 == 0) {
                return -1L;
            }
            long jC = super.c(cVar, Math.min(j2, j));
            if (jC == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j3 = this.f - jC;
            this.f = j3;
            if (j3 == 0) {
                a(true, null);
            }
            return jC;
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.c) {
                return;
            }
            if (this.f != 0 && !com.finogeeks.lib.applet.f.c.i0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.c = true;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    private class g extends b {
        private boolean f;

        g(a aVar) {
            super();
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.h.a.b, com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            if (this.f) {
                return -1L;
            }
            long jC = super.c(cVar, j);
            if (jC != -1) {
                return jC;
            }
            this.f = true;
            a(true, null);
            return -1L;
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.c) {
                return;
            }
            if (!this.f) {
                a(false, null);
            }
            this.c = true;
        }
    }

    public a(x xVar, com.finogeeks.lib.applet.f.c.i0.f.g gVar, com.finogeeks.lib.applet.f.d.e eVar, com.finogeeks.lib.applet.f.d.d dVar) {
        this.a = xVar;
        this.b = gVar;
        this.c = eVar;
        this.d = dVar;
    }

    private String f() {
        String strG = this.c.g(this.f);
        this.f -= (long) strG.length();
        return strG;
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public t a(a0 a0Var, long j) {
        if ("chunked".equalsIgnoreCase(a0Var.a("Transfer-Encoding"))) {
            return c();
        }
        if (j != -1) {
            return a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void b() {
        this.d.flush();
    }

    public t c() {
        if (this.e == 1) {
            this.e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.e);
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void cancel() {
        com.finogeeks.lib.applet.f.c.i0.f.c cVarC = this.b.c();
        if (cVarC != null) {
            cVarC.b();
        }
    }

    public u d() {
        if (this.e != 4) {
            throw new IllegalStateException("state: " + this.e);
        }
        com.finogeeks.lib.applet.f.c.i0.f.g gVar = this.b;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.e = 5;
        gVar.e();
        return new g(this);
    }

    public s e() {
        s.a aVar = new s.a();
        while (true) {
            String strF = f();
            if (strF.length() == 0) {
                return aVar.a();
            }
            com.finogeeks.lib.applet.f.c.i0.a.a.a(aVar, strF);
        }
    }

    public u b(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new f(this, j);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void a(a0 a0Var) {
        a(a0Var.c(), i.a(a0Var, this.b.c().e().b().type()));
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public d0 a(c0 c0Var) {
        com.finogeeks.lib.applet.f.c.i0.f.g gVar = this.b;
        gVar.f.e(gVar.e);
        String strA = c0Var.a(x0.KEY_CONTENT_TYPE);
        if (!com.finogeeks.lib.applet.f.c.i0.g.e.b(c0Var)) {
            return new h(strA, 0L, n.a(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(c0Var.a("Transfer-Encoding"))) {
            return new h(strA, -1L, n.a(a(c0Var.x().g())));
        }
        long jA = com.finogeeks.lib.applet.f.c.i0.g.e.a(c0Var);
        if (jA != -1) {
            return new h(strA, jA, n.a(b(jA)));
        }
        return new h(strA, -1L, n.a(d()));
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public void a() {
        this.d.flush();
    }

    public void a(s sVar, String str) {
        if (this.e == 0) {
            this.d.b(str).b(DzTagObject.XmlSerializerNewLine);
            int iD = sVar.d();
            for (int i = 0; i < iD; i++) {
                this.d.b(sVar.a(i)).b(": ").b(sVar.b(i)).b(DzTagObject.XmlSerializerNewLine);
            }
            this.d.b(DzTagObject.XmlSerializerNewLine);
            this.e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.e);
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.g.c
    public c0.a a(boolean z) throws IOException {
        int i = this.e;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.e);
        }
        try {
            k kVarA = k.a(f());
            c0.a aVarA = new c0.a().a(kVarA.a).a(kVarA.b).a(kVarA.c).a(e());
            if (z && kVarA.b == 100) {
                return null;
            }
            if (kVarA.b == 100) {
                this.e = 3;
                return aVarA;
            }
            this.e = 4;
            return aVarA;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.b);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    public t a(long j) {
        if (this.e == 1) {
            this.e = 2;
            return new e(j);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public u a(com.finogeeks.lib.applet.f.c.t tVar) {
        if (this.e == 4) {
            this.e = 5;
            return new d(tVar);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    void a(j jVar) {
        v vVarG = jVar.g();
        jVar.a(v.d);
        vVarG.a();
        vVarG.b();
    }
}
