package com.finogeeks.lib.applet.f.f.b;

import java.util.Arrays;

/* JADX INFO: compiled from: AESDecrypter.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d {
    private com.finogeeks.lib.applet.f.f.f.a a;
    private char[] b;
    private com.finogeeks.lib.applet.f.f.b.i.a c;
    private com.finogeeks.lib.applet.f.f.b.f.a d;
    private int e = 1;
    private byte[] f = new byte[16];
    private byte[] g = new byte[16];

    public a(com.finogeeks.lib.applet.f.f.f.a aVar, char[] cArr, byte[] bArr, byte[] bArr2) throws com.finogeeks.lib.applet.f.f.c.a {
        this.a = aVar;
        this.b = cArr;
        a(bArr, bArr2);
    }

    private void a(byte[] bArr, byte[] bArr2) throws com.finogeeks.lib.applet.f.f.c.a {
        char[] cArr = this.b;
        if (cArr == null || cArr.length <= 0) {
            throw new com.finogeeks.lib.applet.f.f.c.a("empty or null password provided for AES decryption");
        }
        com.finogeeks.lib.applet.f.f.f.r.a aVarB = this.a.b();
        byte[] bArrA = c.a(bArr, this.b, aVarB);
        if (!Arrays.equals(bArr2, c.a(bArrA, aVarB))) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Wrong Password", com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.WRONG_PASSWORD);
        }
        this.c = c.b(bArrA, aVarB);
        this.d = c.c(bArrA, aVarB);
    }

    @Override // com.finogeeks.lib.applet.f.f.b.d
    public int a(byte[] bArr, int i, int i2) {
        int i3 = i;
        while (true) {
            int i4 = i + i2;
            if (i3 >= i4) {
                return i2;
            }
            int i5 = i3 + 16;
            int i6 = i5 <= i4 ? 16 : i4 - i3;
            this.d.a(bArr, i3, i6);
            c.a(this.f, this.e);
            this.c.a(this.f, this.g);
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = i3 + i7;
                bArr[i8] = (byte) (bArr[i8] ^ this.g[i7]);
            }
            this.e++;
            i3 = i5;
        }
    }

    public byte[] a() {
        return this.d.b();
    }
}
