package com.finogeeks.lib.applet.f.f.e.a;

import com.finogeeks.lib.applet.f.f.b.d;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: compiled from: CipherInputStream.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b<T extends com.finogeeks.lib.applet.f.f.b.d> extends InputStream {
    private j b;
    private T c;
    private byte[] d;
    private byte[] e = new byte[1];
    private com.finogeeks.lib.applet.f.f.f.k f;

    public b(j jVar, com.finogeeks.lib.applet.f.f.f.k kVar, char[] cArr) {
        this.b = jVar;
        this.c = (T) a(kVar, cArr);
        this.f = kVar;
        if (com.finogeeks.lib.applet.f.f.i.g.a(kVar).equals(com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE)) {
            this.d = new byte[4096];
        }
    }

    protected int a(byte[] bArr) {
        return this.b.a(bArr);
    }

    protected abstract T a(com.finogeeks.lib.applet.f.f.f.k kVar, char[] cArr);

    protected void a(InputStream inputStream) {
    }

    public byte[] b() {
        return this.d;
    }

    public com.finogeeks.lib.applet.f.f.f.k c() {
        return this.f;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.e) == -1) {
            return -1;
        }
        return this.e[0] & UByte.MAX_VALUE;
    }

    private void a(byte[] bArr, int i) {
        byte[] bArr2 = this.d;
        if (bArr2 != null) {
            System.arraycopy(bArr, 0, bArr2, 0, i);
        }
    }

    public T a() {
        return this.c;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iA = com.finogeeks.lib.applet.f.f.i.g.a(this.b, bArr, i, i2);
        if (iA > 0) {
            a(bArr, iA);
            this.c.a(bArr, i, iA);
        }
        return iA;
    }
}
