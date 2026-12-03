package com.finogeeks.lib.applet.f.f.e.b;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: CompressedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c extends OutputStream {
    private b b;

    public c(b bVar) {
        this.b = bVar;
    }

    protected void a() {
        this.b.a();
    }

    public long b() {
        return this.b.c();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.b.write(bArr, i, i2);
    }
}
