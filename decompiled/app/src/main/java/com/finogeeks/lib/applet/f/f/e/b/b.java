package com.finogeeks.lib.applet.f.f.e.b;

import com.finogeeks.lib.applet.f.f.b.e;
import com.finogeeks.lib.applet.f.f.f.q;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: CipherOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b<T extends com.finogeeks.lib.applet.f.f.b.e> extends OutputStream {
    private j b;
    private T c;

    public b(j jVar, q qVar, char[] cArr) {
        this.b = jVar;
        this.c = (T) a(jVar, qVar, cArr);
    }

    protected abstract T a(OutputStream outputStream, q qVar, char[] cArr);

    public void a(byte[] bArr) throws IOException {
        this.b.write(bArr);
    }

    protected T b() {
        return this.c;
    }

    public long c() {
        return this.b.b();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.b.write(i);
    }

    public void a() {
        this.b.a();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.b.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.c.a(bArr, i, i2);
        this.b.write(bArr, i, i2);
    }
}
