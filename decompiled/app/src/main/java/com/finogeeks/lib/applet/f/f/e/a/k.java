package com.finogeeks.lib.applet.f.f.e.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import kotlin.UByte;

/* JADX INFO: compiled from: ZipInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends InputStream {
    private PushbackInputStream b;
    private c c;
    private char[] e;
    private com.finogeeks.lib.applet.f.f.f.k f;
    private byte[] h;
    private Charset j;
    private com.finogeeks.lib.applet.f.f.d.b d = new com.finogeeks.lib.applet.f.f.d.b();
    private CRC32 g = new CRC32();
    private boolean i = false;

    public k(InputStream inputStream, char[] cArr, Charset charset) {
        charset = charset == null ? com.finogeeks.lib.applet.f.f.i.d.b : charset;
        this.b = new PushbackInputStream(inputStream, 4096);
        this.e = cArr;
        this.j = charset;
    }

    private void b() throws IOException {
        if (!this.f.q() || this.i) {
            return;
        }
        com.finogeeks.lib.applet.f.f.f.e eVarA = this.d.a(this.b, a(this.f.h()));
        this.f.a(eVarA.b());
        this.f.d(eVarA.d());
        this.f.b(eVarA.c());
    }

    private c c(com.finogeeks.lib.applet.f.f.f.k kVar) {
        return a(a(new j(this.b, a(kVar)), kVar), kVar);
    }

    private void d() {
        this.f = null;
        this.g.reset();
    }

    private void e(com.finogeeks.lib.applet.f.f.f.k kVar) throws IOException {
        if (a(kVar.j()) || kVar.d() != com.finogeeks.lib.applet.f.f.f.r.d.STORE || kVar.n() >= 0) {
            return;
        }
        throw new IOException("Invalid local file header for: " + kVar.j() + ". Uncompressed size has to be set for entry of compression type store which is not a directory");
    }

    public com.finogeeks.lib.applet.f.f.f.k a(com.finogeeks.lib.applet.f.f.f.j jVar) throws IOException {
        if (this.f != null) {
            c();
        }
        com.finogeeks.lib.applet.f.f.f.k kVarA = this.d.a(this.b, this.j);
        this.f = kVarA;
        if (kVarA == null) {
            return null;
        }
        e(kVarA);
        this.g.reset();
        if (jVar != null) {
            this.f.b(jVar.e());
            this.f.a(jVar.c());
            this.f.d(jVar.n());
            this.i = true;
        } else {
            this.i = false;
        }
        this.c = c(this.f);
        return this.f;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c cVar = this.c;
        if (cVar != null) {
            cVar.close();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = new byte[1];
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & UByte.MAX_VALUE;
    }

    private boolean d(com.finogeeks.lib.applet.f.f.f.k kVar) {
        return kVar.s() && com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD.equals(kVar.g());
    }

    private void c() {
        if (this.f.r() || this.f.c() == 0) {
            return;
        }
        if (this.h == null) {
            this.h = new byte[512];
        }
        while (read(this.h) != -1) {
        }
    }

    private void e() throws com.finogeeks.lib.applet.f.f.c.a {
        if ((this.f.g() == com.finogeeks.lib.applet.f.f.f.r.e.AES && this.f.b().c().equals(com.finogeeks.lib.applet.f.f.f.r.b.TWO)) || this.f.e() == this.g.getValue()) {
            return;
        }
        com.finogeeks.lib.applet.f.f.c.a.EnumC0085a enumC0085a = com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.CHECKSUM_MISMATCH;
        if (d(this.f)) {
            enumC0085a = com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.WRONG_PASSWORD;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Reached end of entry, but crc verification failed for " + this.f.j(), enumC0085a);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 < 0) {
            throw new IllegalArgumentException("Negative read length");
        }
        if (i2 == 0) {
            return 0;
        }
        if (this.f == null) {
            return -1;
        }
        try {
            int i3 = this.c.read(bArr, i, i2);
            if (i3 == -1) {
                a();
            } else {
                this.g.update(bArr, i, i3);
            }
            return i3;
        } catch (IOException e) {
            if (e.getCause() != null && (e.getCause() instanceof DataFormatException) && d(this.f)) {
                throw new com.finogeeks.lib.applet.f.f.c.a(e.getMessage(), e.getCause(), com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.WRONG_PASSWORD);
            }
            throw e;
        }
    }

    private int b(com.finogeeks.lib.applet.f.f.f.k kVar) {
        if (!kVar.s()) {
            return 0;
        }
        if (kVar.g().equals(com.finogeeks.lib.applet.f.f.f.r.e.AES)) {
            return kVar.b().b().d() + 12;
        }
        return kVar.g().equals(com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD) ? 12 : 0;
    }

    private void a() throws IOException {
        this.c.a(this.b);
        this.c.a((InputStream) this.b);
        b();
        e();
        d();
    }

    private b a(j jVar, com.finogeeks.lib.applet.f.f.f.k kVar) throws com.finogeeks.lib.applet.f.f.c.a {
        if (!kVar.s()) {
            return new e(jVar, kVar, this.e);
        }
        if (kVar.g() == com.finogeeks.lib.applet.f.f.f.r.e.AES) {
            return new a(jVar, kVar, this.e);
        }
        if (kVar.g() == com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD) {
            return new l(jVar, kVar, this.e);
        }
        throw new com.finogeeks.lib.applet.f.f.c.a(String.format("Entry [%s] Strong Encryption not supported", kVar.j()), com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.UNSUPPORTED_ENCRYPTION);
    }

    private c a(b bVar, com.finogeeks.lib.applet.f.f.f.k kVar) {
        if (com.finogeeks.lib.applet.f.f.i.g.a(kVar) == com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE) {
            return new d(bVar);
        }
        return new i(bVar);
    }

    private boolean a(List<com.finogeeks.lib.applet.f.f.f.i> list) {
        if (list == null) {
            return false;
        }
        Iterator<com.finogeeks.lib.applet.f.f.f.i> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().c() == com.finogeeks.lib.applet.f.f.d.c.ZIP64_EXTRA_FIELD_SIGNATURE.a()) {
                return true;
            }
        }
        return false;
    }

    private boolean a(String str) {
        return str.endsWith("/") || str.endsWith("\\");
    }

    private long a(com.finogeeks.lib.applet.f.f.f.k kVar) {
        if (com.finogeeks.lib.applet.f.f.i.g.a(kVar).equals(com.finogeeks.lib.applet.f.f.f.r.d.STORE)) {
            return kVar.n();
        }
        if (!kVar.q() || this.i) {
            return kVar.c() - ((long) b(kVar));
        }
        return -1L;
    }
}
