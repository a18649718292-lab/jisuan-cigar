package com.finogeeks.mop.plugins.externallibs.brotli.dec;

import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public class BrotliInputStream extends InputStream {
    private byte[] a;
    private int b;
    private int c;
    private final j d;

    public BrotliInputStream(InputStream inputStream) {
        this(inputStream, 16384, null);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        j.a(this.d);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.c >= this.b) {
            byte[] bArr = this.a;
            int i = read(bArr, 0, bArr.length);
            this.b = i;
            this.c = 0;
            if (i == -1) {
                return -1;
            }
        }
        byte[] bArr2 = this.a;
        int i2 = this.c;
        this.c = i2 + 1;
        return bArr2[i2] & UByte.MAX_VALUE;
    }

    public BrotliInputStream(InputStream inputStream, int i, byte[] bArr) throws IOException {
        j jVar = new j();
        this.d = jVar;
        if (i <= 0) {
            throw new IllegalArgumentException("Bad buffer size:" + i);
        }
        if (inputStream == null) {
            throw new IllegalArgumentException("source is null");
        }
        this.a = new byte[i];
        this.b = 0;
        this.c = 0;
        try {
            j.a(jVar, inputStream);
            if (bArr != null) {
                d.a(jVar, bArr);
            }
        } catch (b e) {
            throw new IOException("Brotli decoder initialization failed", e);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IllegalArgumentException("Bad offset: " + i);
        }
        if (i2 >= 0) {
            int i3 = i + i2;
            if (i3 > bArr.length) {
                throw new IllegalArgumentException("Buffer overflow: " + i3 + " > " + bArr.length);
            }
            if (i2 == 0) {
                return 0;
            }
            int iMax = Math.max(this.b - this.c, 0);
            if (iMax != 0) {
                iMax = Math.min(iMax, i2);
                System.arraycopy(this.a, this.c, bArr, i, iMax);
                this.c += iMax;
                i += iMax;
                i2 -= iMax;
                if (i2 == 0) {
                    return iMax;
                }
            }
            try {
                this.d.Z = bArr;
                this.d.U = i;
                this.d.V = i2;
                this.d.W = 0;
                d.e(this.d);
                if (this.d.W == 0) {
                    return -1;
                }
                return this.d.W + iMax;
            } catch (b e) {
                throw new IOException("Brotli stream decoding failed", e);
            }
        }
        throw new IllegalArgumentException("Bad length: " + i2);
    }
}
