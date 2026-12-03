package com.finogeeks.lib.applet.f.f.e.a;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: SplitInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends InputStream {
    protected RandomAccessFile b;
    protected File c;
    private boolean d;
    private int e;
    private byte[] f = new byte[1];

    public h(File file, boolean z, int i) {
        this.e = 0;
        this.b = new RandomAccessFile(file, com.finogeeks.lib.applet.f.f.f.r.f.READ.a());
        this.c = file;
        this.d = z;
        if (z) {
            this.e = i;
        }
    }

    protected abstract File a(int i);

    public void a(com.finogeeks.lib.applet.f.f.f.j jVar) throws IOException {
        if (this.d && this.e != jVar.u()) {
            c(jVar.u());
            this.e = jVar.u();
        }
        this.b.seek(jVar.x());
    }

    protected void c(int i) throws IOException {
        File fileA = a(i);
        if (fileA.exists()) {
            this.b.close();
            this.b = new RandomAccessFile(fileA, com.finogeeks.lib.applet.f.f.f.r.f.READ.a());
        } else {
            throw new FileNotFoundException("zip split file does not exist: " + fileA);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RandomAccessFile randomAccessFile = this.b;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f) == -1) {
            return -1;
        }
        return this.f[0];
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.b.read(bArr, i, i2);
        if ((i3 == i2 && i3 != -1) || !this.d) {
            return i3;
        }
        c(this.e + 1);
        this.e++;
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = this.b.read(bArr, i3, i2 - i3);
        return i4 > 0 ? i3 + i4 : i3;
    }
}
