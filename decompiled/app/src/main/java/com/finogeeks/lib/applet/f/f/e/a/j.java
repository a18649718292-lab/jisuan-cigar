package com.finogeeks.lib.applet.f.f.e.a;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ZipEntryInputStream.java */
/* JADX INFO: loaded from: classes.dex */
class j extends InputStream {
    private InputStream b;
    private long c = 0;
    private byte[] d = new byte[1];
    private long e;

    public j(InputStream inputStream, long j) {
        this.b = inputStream;
        this.e = j;
    }

    public int a(byte[] bArr) throws IOException {
        int iA = this.b.read(bArr);
        if (iA == bArr.length || (iA = a(bArr, iA)) == bArr.length) {
            return iA;
        }
        throw new IOException("Cannot read fully into byte buffer");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.d) == -1) {
            return -1;
        }
        return this.d[0];
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    private int a(byte[] bArr, int i) {
        int length = bArr.length - i;
        int i2 = 0;
        for (int i3 = 0; i < bArr.length && i2 != -1 && i3 < 15; i3++) {
            i2 += this.b.read(bArr, i, length);
            if (i2 > 0) {
                i += i2;
                length -= i2;
            }
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.e;
        if (j != -1) {
            long j2 = this.c;
            if (j2 >= j) {
                return -1;
            }
            long j3 = j - j2;
            if (i2 > j3) {
                i2 = (int) j3;
            }
        }
        int i3 = this.b.read(bArr, i, i2);
        if (i3 > 0) {
            this.c += (long) i3;
        }
        return i3;
    }
}
