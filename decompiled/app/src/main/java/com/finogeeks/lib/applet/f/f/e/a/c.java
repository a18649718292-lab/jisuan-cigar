package com.finogeeks.lib.applet.f.f.e.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: compiled from: DecompressedInputStream.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c extends InputStream {
    private b b;
    protected byte[] c = new byte[1];

    public c(b bVar) {
        this.b = bVar;
    }

    public void a(InputStream inputStream) {
        this.b.a(inputStream);
    }

    public void a(PushbackInputStream pushbackInputStream) {
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.c) == -1) {
            return -1;
        }
        return this.c[0];
    }

    protected byte[] a() {
        return this.b.b();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return this.b.read(bArr, i, i2);
    }
}
