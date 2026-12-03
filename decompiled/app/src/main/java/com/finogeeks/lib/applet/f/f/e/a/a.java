package com.finogeeks.lib.applet.f.f.e.a;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: AesCipherInputStream.java */
/* JADX INFO: loaded from: classes.dex */
class a extends b<com.finogeeks.lib.applet.f.f.b.a> {
    private byte[] g;
    private byte[] h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;

    public a(j jVar, com.finogeeks.lib.applet.f.f.f.k kVar, char[] cArr) {
        super(jVar, kVar, cArr);
        this.g = new byte[1];
        this.h = new byte[16];
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
    }

    private void b(byte[] bArr) throws IOException {
        if (c().q() && com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE.equals(com.finogeeks.lib.applet.f.f.i.g.a(c()))) {
            return;
        }
        byte[] bArr2 = new byte[10];
        System.arraycopy(a().a(), 0, bArr2, 0, 10);
        if (!Arrays.equals(bArr, bArr2)) {
            throw new IOException("Reached end of data for this entry, but aes verification failed");
        }
    }

    private void c(int i) {
        int i2 = this.i + i;
        this.i = i2;
        if (i2 >= 15) {
            this.i = 15;
        }
    }

    private byte[] d() {
        byte[] bArr = new byte[2];
        a(bArr);
        return bArr;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.b, java.io.InputStream
    public int read() {
        if (read(this.g) == -1) {
            return -1;
        }
        return this.g[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.e.a.b
    public com.finogeeks.lib.applet.f.f.b.a a(com.finogeeks.lib.applet.f.f.f.k kVar, char[] cArr) {
        return new com.finogeeks.lib.applet.f.f.b.a(kVar.b(), cArr, a(kVar), d());
    }

    private void a(byte[] bArr, int i) {
        int i2 = this.k;
        int i3 = this.j;
        if (i2 >= i3) {
            i2 = i3;
        }
        this.n = i2;
        System.arraycopy(this.h, this.i, bArr, i, i2);
        c(this.n);
        a(this.n);
        int i4 = this.m;
        int i5 = this.n;
        this.m = i4 + i5;
        this.k -= i5;
        this.l += i5;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.b, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.b, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        this.k = i2;
        this.l = i;
        this.m = 0;
        if (this.j != 0) {
            a(bArr, i);
            int i3 = this.m;
            if (i3 == i2) {
                return i3;
            }
        }
        if (this.k < 16) {
            byte[] bArr2 = this.h;
            int i4 = super.read(bArr2, 0, bArr2.length);
            this.o = i4;
            this.i = 0;
            if (i4 == -1) {
                this.j = 0;
                int i5 = this.m;
                if (i5 > 0) {
                    return i5;
                }
                return -1;
            }
            this.j = i4;
            a(bArr, this.l);
            int i6 = this.m;
            if (i6 == i2) {
                return i6;
            }
        }
        int i7 = this.l;
        int i8 = this.k;
        int i9 = super.read(bArr, i7, i8 - (i8 % 16));
        if (i9 == -1) {
            int i10 = this.m;
            if (i10 > 0) {
                return i10;
            }
            return -1;
        }
        return i9 + this.m;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.b
    protected void a(InputStream inputStream) throws IOException {
        b(b(inputStream));
    }

    private byte[] a(com.finogeeks.lib.applet.f.f.f.k kVar) throws IOException {
        if (kVar.b() != null) {
            byte[] bArr = new byte[kVar.b().b().d()];
            a(bArr);
            return bArr;
        }
        throw new IOException("invalid aes extra data record");
    }

    protected byte[] b(InputStream inputStream) throws com.finogeeks.lib.applet.f.f.c.a {
        byte[] bArr = new byte[10];
        if (com.finogeeks.lib.applet.f.f.i.g.a(inputStream, bArr) == 10) {
            return bArr;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Invalid AES Mac bytes. Could not read sufficient data");
    }

    private void a(int i) {
        int i2 = this.j - i;
        this.j = i2;
        if (i2 <= 0) {
            this.j = 0;
        }
    }
}
