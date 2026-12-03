package com.finogeeks.lib.applet.f.f.b;

import java.security.SecureRandom;

/* JADX INFO: compiled from: AESEncrypter.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e {
    private char[] a;
    private com.finogeeks.lib.applet.f.f.f.r.a b;
    private com.finogeeks.lib.applet.f.f.b.i.a c;
    private com.finogeeks.lib.applet.f.f.b.f.a d;
    private boolean f;
    private byte[] i;
    private byte[] j;
    private byte[] k;
    private byte[] l;
    private SecureRandom e = new SecureRandom();
    private int g = 1;
    private int h = 0;

    public b(char[] cArr, com.finogeeks.lib.applet.f.f.f.r.a aVar) throws com.finogeeks.lib.applet.f.f.c.a {
        if (cArr == null || cArr.length == 0) {
            throw new com.finogeeks.lib.applet.f.f.c.a("input password is empty or null");
        }
        if (aVar != com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_128 && aVar != com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_256) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Invalid AES key strength");
        }
        this.a = cArr;
        this.b = aVar;
        this.f = false;
        this.j = new byte[16];
        this.i = new byte[16];
        d();
    }

    private void d() throws com.finogeeks.lib.applet.f.f.c.a {
        byte[] bArrA = a(this.b.d());
        this.l = bArrA;
        byte[] bArrA2 = c.a(bArrA, this.a, this.b);
        this.k = c.a(bArrA2, this.b);
        this.c = c.b(bArrA2, this.b);
        this.d = c.c(bArrA2, this.b);
    }

    @Override // com.finogeeks.lib.applet.f.f.b.e
    public int a(byte[] bArr, int i, int i2) throws com.finogeeks.lib.applet.f.f.c.a {
        int i3;
        if (this.f) {
            throw new com.finogeeks.lib.applet.f.f.c.a("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)");
        }
        if (i2 % 16 != 0) {
            this.f = true;
        }
        int i4 = i;
        while (true) {
            int i5 = i + i2;
            if (i4 >= i5) {
                return i2;
            }
            int i6 = i4 + 16;
            this.h = i6 <= i5 ? 16 : i5 - i4;
            c.a(this.i, this.g);
            this.c.a(this.i, this.j);
            int i7 = 0;
            while (true) {
                i3 = this.h;
                if (i7 < i3) {
                    int i8 = i4 + i7;
                    bArr[i8] = (byte) (bArr[i8] ^ this.j[i7]);
                    i7++;
                }
            }
            this.d.a(bArr, i4, i3);
            this.g++;
            i4 = i6;
        }
    }

    public byte[] b() {
        byte[] bArr = new byte[10];
        System.arraycopy(this.d.b(), 0, bArr, 0, 10);
        return bArr;
    }

    public byte[] c() {
        return this.l;
    }

    private byte[] a(int i) throws com.finogeeks.lib.applet.f.f.c.a {
        if (i != 8 && i != 16) {
            throw new com.finogeeks.lib.applet.f.f.c.a("invalid salt size, cannot generate salt");
        }
        int i2 = i == 8 ? 2 : i == 16 ? 4 : 0;
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i2; i3++) {
            int iNextInt = this.e.nextInt();
            int i4 = i3 * 4;
            bArr[i4] = (byte) (iNextInt >> 24);
            bArr[i4 + 1] = (byte) (iNextInt >> 16);
            bArr[i4 + 2] = (byte) (iNextInt >> 8);
            bArr[i4 + 3] = (byte) iNextInt;
        }
        return bArr;
    }

    public byte[] a() {
        return this.k;
    }
}
