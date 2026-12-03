package com.finogeeks.lib.applet.f.c;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: ResponseBody.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements Closeable {
    private Reader b;

    /* JADX INFO: compiled from: ResponseBody.java */
    static class a extends d0 {
        final /* synthetic */ v c;
        final /* synthetic */ long d;
        final /* synthetic */ com.finogeeks.lib.applet.f.d.e e;

        a(v vVar, long j, com.finogeeks.lib.applet.f.d.e eVar) {
            this.c = vVar;
            this.d = j;
            this.e = eVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public long d() {
            return this.d;
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        @Nullable
        public v e() {
            return this.c;
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public com.finogeeks.lib.applet.f.d.e q() {
            return this.e;
        }
    }

    /* JADX INFO: compiled from: ResponseBody.java */
    static final class b extends Reader {
        private final com.finogeeks.lib.applet.f.d.e b;
        private final Charset c;
        private boolean d;
        private Reader e;

        b(com.finogeeks.lib.applet.f.d.e eVar, Charset charset) {
            this.b = eVar;
            this.c = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.d = true;
            Reader reader = this.e;
            if (reader != null) {
                reader.close();
            } else {
                this.b.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (this.d) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.e;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.b.p(), com.finogeeks.lib.applet.f.c.i0.c.a(this.b, this.c));
                this.e = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i, i2);
        }
    }

    private Charset s() {
        v vVarE = e();
        return vVarE != null ? vVarE.a(com.finogeeks.lib.applet.f.c.i0.c.i) : com.finogeeks.lib.applet.f.c.i0.c.i;
    }

    public final InputStream a() {
        return q().p();
    }

    public final byte[] b() throws IOException {
        long jD = d();
        if (jD > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jD);
        }
        com.finogeeks.lib.applet.f.d.e eVarQ = q();
        try {
            byte[] bArrK = eVarQ.k();
            com.finogeeks.lib.applet.f.c.i0.c.a(eVarQ);
            if (jD == -1 || jD == bArrK.length) {
                return bArrK;
            }
            throw new IOException("Content-Length (" + jD + ") and stream length (" + bArrK.length + ") disagree");
        } catch (Throwable th) {
            com.finogeeks.lib.applet.f.c.i0.c.a(eVarQ);
            throw th;
        }
    }

    public final Reader c() {
        Reader reader = this.b;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(q(), s());
        this.b = bVar;
        return bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.finogeeks.lib.applet.f.c.i0.c.a(q());
    }

    public abstract long d();

    @Nullable
    public abstract v e();

    public abstract com.finogeeks.lib.applet.f.d.e q();

    public final String r() {
        com.finogeeks.lib.applet.f.d.e eVarQ = q();
        try {
            return eVarQ.a(com.finogeeks.lib.applet.f.c.i0.c.a(eVarQ, s()));
        } finally {
            com.finogeeks.lib.applet.f.c.i0.c.a(eVarQ);
        }
    }

    public static d0 a(@Nullable v vVar, byte[] bArr) {
        return a(vVar, bArr.length, new com.finogeeks.lib.applet.f.d.c().write(bArr));
    }

    public static d0 a(@Nullable v vVar, long j, com.finogeeks.lib.applet.f.d.e eVar) {
        if (eVar != null) {
            return new a(vVar, j, eVar);
        }
        throw new NullPointerException("source == null");
    }
}
