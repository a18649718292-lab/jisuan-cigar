package com.finogeeks.lib.applet.f.f.e.b;

import com.finogeeks.lib.applet.f.f.f.p;
import com.finogeeks.lib.applet.f.f.f.q;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: ZipOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends OutputStream {
    private d b;
    private char[] c;
    private p d;
    private c e;
    private com.finogeeks.lib.applet.f.f.f.j f;
    private com.finogeeks.lib.applet.f.f.f.k g;
    private com.finogeeks.lib.applet.f.f.d.a h = new com.finogeeks.lib.applet.f.f.d.a();
    private com.finogeeks.lib.applet.f.f.d.e i = new com.finogeeks.lib.applet.f.f.d.e();
    private CRC32 j = new CRC32();
    private com.finogeeks.lib.applet.f.f.i.e k = new com.finogeeks.lib.applet.f.f.i.e();
    private long l = 0;
    private Charset m;
    private boolean n;

    public k(OutputStream outputStream, char[] cArr, Charset charset, p pVar) throws IOException {
        charset = charset == null ? com.finogeeks.lib.applet.f.f.i.d.b : charset;
        d dVar = new d(outputStream);
        this.b = dVar;
        this.c = cArr;
        this.m = charset;
        this.d = a(pVar, dVar);
        this.n = false;
        d();
    }

    private void b() throws IOException {
        if (this.n) {
            throw new IOException("Stream is closed");
        }
    }

    private void c() {
        this.l = 0L;
        this.j.reset();
        this.e.close();
    }

    private void d() throws IOException {
        if (this.b.q()) {
            this.k.a((OutputStream) this.b, (int) com.finogeeks.lib.applet.f.f.d.c.SPLIT_ZIP.a());
        }
    }

    public void a(q qVar) throws IOException {
        d(qVar);
        b(qVar);
        this.e = c(qVar);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.d.f().b(this.b.c());
        this.i.a(this.d, this.b, this.m);
        this.b.close();
        this.n = true;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    private void b(q qVar) throws IOException {
        com.finogeeks.lib.applet.f.f.f.j jVarA = this.h.a(qVar, this.b.q(), this.b.a(), this.m, this.k);
        this.f = jVarA;
        jVarA.e(this.b.d());
        com.finogeeks.lib.applet.f.f.f.k kVarA = this.h.a(this.f);
        this.g = kVarA;
        this.i.a(this.d, kVarA, this.b, this.m);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        b();
        this.j.update(bArr, i, i2);
        this.e.write(bArr, i, i2);
        this.l += (long) i2;
    }

    private c c(q qVar) {
        return a(a(new j(this.b), qVar), qVar);
    }

    private void d(q qVar) {
        if (qVar.d() == com.finogeeks.lib.applet.f.f.f.r.d.STORE && qVar.h() < 0 && !a(qVar.k()) && qVar.u()) {
            throw new IllegalArgumentException("uncompressed size should be set for zip entries of compression type store");
        }
    }

    public com.finogeeks.lib.applet.f.f.f.j a() throws IOException {
        this.e.a();
        long jB = this.e.b();
        this.f.a(jB);
        this.g.a(jB);
        this.f.d(this.l);
        this.g.d(this.l);
        if (a(this.f)) {
            this.f.b(this.j.getValue());
            this.g.b(this.j.getValue());
        }
        this.d.g().add(this.g);
        this.d.e().a().add(this.f);
        if (this.g.q()) {
            this.i.a(this.g, this.b);
        }
        c();
        return this.f;
    }

    private p a(p pVar, d dVar) {
        if (pVar == null) {
            pVar = new p();
        }
        if (dVar.q()) {
            pVar.a(true);
            pVar.a(dVar.e());
        }
        return pVar;
    }

    private b a(j jVar, q qVar) throws com.finogeeks.lib.applet.f.f.c.a {
        if (!qVar.o()) {
            return new f(jVar, qVar, null);
        }
        char[] cArr = this.c;
        if (cArr != null && cArr.length != 0) {
            if (qVar.f() == com.finogeeks.lib.applet.f.f.f.r.e.AES) {
                return new a(jVar, qVar, this.c);
            }
            if (qVar.f() == com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD) {
                return new l(jVar, qVar, this.c);
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("Invalid encryption method");
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("password not set");
    }

    private c a(b bVar, q qVar) {
        if (qVar.d() == com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE) {
            return new e(bVar, qVar.c());
        }
        return new i(bVar);
    }

    private boolean a(com.finogeeks.lib.applet.f.f.f.j jVar) {
        if (jVar.s() && jVar.g().equals(com.finogeeks.lib.applet.f.f.f.r.e.AES)) {
            return jVar.b().c().equals(com.finogeeks.lib.applet.f.f.f.r.b.ONE);
        }
        return true;
    }

    private boolean a(String str) {
        return str.endsWith("/") || str.endsWith("\\");
    }
}
