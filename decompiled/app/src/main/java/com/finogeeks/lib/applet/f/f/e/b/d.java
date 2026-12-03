package com.finogeeks.lib.applet.f.f.e.b;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: CountingOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends OutputStream implements g {
    private OutputStream b;
    private long c = 0;

    public d(OutputStream outputStream) {
        this.b = outputStream;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.g
    public int a() {
        if (q()) {
            return ((h) this.b).a();
        }
        return 0;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.g
    public long b() {
        OutputStream outputStream = this.b;
        return outputStream instanceof h ? ((h) outputStream).b() : this.c;
    }

    public long c() {
        OutputStream outputStream = this.b;
        return outputStream instanceof h ? ((h) outputStream).b() : this.c;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    public long d() {
        OutputStream outputStream = this.b;
        return outputStream instanceof h ? ((h) outputStream).b() : this.c;
    }

    public long e() {
        if (q()) {
            return ((h) this.b).c();
        }
        return 0L;
    }

    public boolean q() {
        OutputStream outputStream = this.b;
        return (outputStream instanceof h) && ((h) outputStream).d();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public boolean a(int i) {
        if (q()) {
            return ((h) this.b).a(i);
        }
        return false;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.b.write(bArr, i, i2);
        this.c += (long) i2;
    }
}
