package com.finogeeks.lib.applet.p004e.k;

import com.umeng.analytics.pro.dn;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Frame.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public byte e;
    public boolean f;
    public long g;
    public byte[] h;
    public byte[] i;

    a() {
    }

    private static byte b(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return (byte) i;
        }
        throw new EOFException();
    }

    public void a(BufferedInputStream bufferedInputStream) throws IOException {
        a(b(bufferedInputStream));
        byte b = b(bufferedInputStream);
        this.f = (b & ByteCompanionObject.MIN_VALUE) != 0;
        this.g = a((byte) (b & ByteCompanionObject.MAX_VALUE), bufferedInputStream);
        this.h = this.f ? a((InputStream) bufferedInputStream) : null;
        int i = (int) this.g;
        byte[] bArr = new byte[i];
        this.i = bArr;
        a(bufferedInputStream, bArr, 0, i);
        c.a(this.h, this.i, 0, (int) this.g);
    }

    public void a(BufferedOutputStream bufferedOutputStream) throws IOException {
        bufferedOutputStream.write(a());
        byte[] bArrA = a(this.g);
        if (this.f) {
            bArrA[0] = (byte) (bArrA[0] | ByteCompanionObject.MIN_VALUE);
        }
        bufferedOutputStream.write(bArrA, 0, bArrA.length);
        if (!this.f) {
            bufferedOutputStream.write(this.i, 0, (int) this.g);
            return;
        }
        throw new UnsupportedOperationException("Writing masked data not implemented");
    }

    private void a(byte b) {
        this.a = (b & ByteCompanionObject.MIN_VALUE) != 0;
        this.b = (b & 64) != 0;
        this.c = (b & 32) != 0;
        this.d = (b & dn.n) != 0;
        this.e = (byte) (b & dn.m);
    }

    private byte a() {
        byte b = this.a ? (byte) 128 : (byte) 0;
        if (this.b) {
            b = (byte) (b | 64);
        }
        if (this.c) {
            b = (byte) (b | 32);
        }
        if (this.d) {
            b = (byte) (b | dn.n);
        }
        return (byte) (b | (this.e & dn.m));
    }

    private long a(byte b, InputStream inputStream) throws IOException {
        if (b <= 125) {
            return b;
        }
        if (b == 126) {
            return ((b(inputStream) & UByte.MAX_VALUE) << 8) | (b(inputStream) & UByte.MAX_VALUE);
        }
        if (b != 127) {
            throw new IOException("Unexpected length byte: " + ((int) b));
        }
        long jB = 0;
        for (int i = 0; i < 8; i++) {
            jB = (jB << 8) | ((long) (b(inputStream) & UByte.MAX_VALUE));
        }
        return jB;
    }

    private static byte[] a(long j) {
        if (j <= 125) {
            return new byte[]{(byte) j};
        }
        if (j <= 65535) {
            return new byte[]{126, (byte) ((j >> 8) & 255), (byte) (j & 255)};
        }
        return new byte[]{ByteCompanionObject.MAX_VALUE, (byte) ((j >> 56) & 255), (byte) ((j >> 48) & 255), (byte) ((j >> 40) & 255), (byte) ((j >> 32) & 255), (byte) ((j >> 24) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 8) & 255), (byte) (j & 255)};
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4];
        a(inputStream, bArr, 0, 4);
        return bArr;
    }

    private static void a(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        while (i2 > 0) {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 -= i3;
            i += i3;
        }
    }
}
