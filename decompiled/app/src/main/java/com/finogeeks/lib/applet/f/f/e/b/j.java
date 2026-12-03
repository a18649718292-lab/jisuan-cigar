package com.finogeeks.lib.applet.f.f.e.b;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ZipEntryOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class j extends OutputStream {
    private OutputStream c;
    private long b = 0;
    private boolean d = false;

    public j(OutputStream outputStream) {
        this.c = outputStream;
    }

    public void a() {
        this.d = true;
    }

    public long b() {
        return this.b;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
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
        if (!this.d) {
            this.c.write(bArr, i, i2);
            this.b += (long) i2;
            return;
        }
        throw new IllegalStateException("ZipEntryOutputStream is closed");
    }
}
