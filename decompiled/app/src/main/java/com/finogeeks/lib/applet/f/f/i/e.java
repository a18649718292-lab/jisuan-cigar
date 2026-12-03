package com.finogeeks.lib.applet.f.f.i;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import kotlin.UByte;

/* JADX INFO: compiled from: RawIO.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private byte[] a = new byte[2];
    private byte[] b = new byte[4];
    private byte[] c = new byte[8];

    public long a(RandomAccessFile randomAccessFile, int i) throws IOException {
        b(this.c);
        randomAccessFile.readFully(this.c, 0, i);
        return b(this.c, 0);
    }

    public long b(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.c);
        return b(this.c, 0);
    }

    public int c(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.a);
        return c(this.a, 0);
    }

    public long b(InputStream inputStream) throws com.finogeeks.lib.applet.f.f.c.a {
        byte[] bArr = this.c;
        a(inputStream, bArr, bArr.length);
        return b(this.c, 0);
    }

    public int c(InputStream inputStream) throws com.finogeeks.lib.applet.f.f.c.a {
        byte[] bArr = this.a;
        a(inputStream, bArr, bArr.length);
        return c(this.a, 0);
    }

    public long a(InputStream inputStream, int i) throws com.finogeeks.lib.applet.f.f.c.a {
        b(this.c);
        a(inputStream, this.c, i);
        return b(this.c, 0);
    }

    public long b(byte[] bArr, int i) {
        if (bArr.length - i < 8) {
            b(this.c);
        }
        System.arraycopy(bArr, i, this.c, 0, bArr.length < 8 ? bArr.length - i : 8);
        byte[] bArr2 = this.c;
        return ((long) (bArr2[0] & UByte.MAX_VALUE)) | (((((((((((((((long) (bArr2[7] & UByte.MAX_VALUE)) << 8) | ((long) (bArr2[6] & UByte.MAX_VALUE))) << 8) | ((long) (bArr2[5] & UByte.MAX_VALUE))) << 8) | ((long) (bArr2[4] & UByte.MAX_VALUE))) << 8) | ((long) (bArr2[3] & UByte.MAX_VALUE))) << 8) | ((long) (bArr2[2] & UByte.MAX_VALUE))) << 8) | ((long) (bArr2[1] & UByte.MAX_VALUE))) << 8);
    }

    public int c(byte[] bArr, int i) {
        return ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i] & UByte.MAX_VALUE);
    }

    public int a(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.b);
        return a(this.b);
    }

    public int a(InputStream inputStream) throws com.finogeeks.lib.applet.f.f.c.a {
        a(inputStream, this.b, 4);
        return a(this.b);
    }

    public int a(byte[] bArr) {
        return a(bArr, 0);
    }

    public int a(byte[] bArr, int i) {
        return ((((bArr[i + 3] & UByte.MAX_VALUE) << 8) | (bArr[i + 2] & UByte.MAX_VALUE)) << 16) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8);
    }

    public void a(OutputStream outputStream, int i) throws IOException {
        a(this.b, 0, i);
        outputStream.write(this.b);
    }

    public void a(byte[] bArr, int i, int i2) {
        bArr[i + 3] = (byte) (i2 >>> 24);
        bArr[i + 2] = (byte) (i2 >>> 16);
        bArr[i + 1] = (byte) (i2 >>> 8);
        bArr[i] = (byte) (i2 & 255);
    }

    public void a(OutputStream outputStream, long j) throws IOException {
        a(this.c, 0, j);
        outputStream.write(this.c);
    }

    public void a(byte[] bArr, int i, long j) {
        bArr[i + 7] = (byte) (j >>> 56);
        bArr[i + 6] = (byte) (j >>> 48);
        bArr[i + 5] = (byte) (j >>> 40);
        bArr[i + 4] = (byte) (j >>> 32);
        bArr[i + 3] = (byte) (j >>> 24);
        bArr[i + 2] = (byte) (j >>> 16);
        bArr[i + 1] = (byte) (j >>> 8);
        bArr[i] = (byte) (j & 255);
    }

    public void b(OutputStream outputStream, int i) throws IOException {
        b(this.a, 0, i);
        outputStream.write(this.a);
    }

    public void b(byte[] bArr, int i, int i2) {
        bArr[i + 1] = (byte) (i2 >>> 8);
        bArr[i] = (byte) (i2 & 255);
    }

    private void a(InputStream inputStream, byte[] bArr, int i) throws com.finogeeks.lib.applet.f.f.c.a {
        if (g.a(inputStream, bArr, 0, i) != i) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Could not fill buffer");
        }
    }

    private void b(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = 0;
        }
    }
}
