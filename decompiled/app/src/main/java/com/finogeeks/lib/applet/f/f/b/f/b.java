package com.finogeeks.lib.applet.f.f.b.f;

import com.finogeeks.lib.applet.f.f.i.g;

/* JADX INFO: compiled from: PBKDF2Engine.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private c a;
    private d b;

    public b(c cVar) {
        this(cVar, null);
    }

    public b(c cVar, d dVar) {
        this.a = cVar;
        this.b = dVar;
    }

    public byte[] a(char[] cArr, int i) {
        cArr.getClass();
        a(g.a(cArr));
        if (i == 0) {
            i = this.b.a();
        }
        return a(this.b, this.a.c(), this.a.b(), i);
    }

    private void a(byte[] bArr) {
        if (this.b == null) {
            this.b = new a(this.a.a());
        }
        this.b.b(bArr);
    }

    private byte[] a(d dVar, byte[] bArr, int i, int i2) {
        byte[] bArr2 = bArr == null ? new byte[0] : bArr;
        int iA = dVar.a();
        int iA2 = a(i2, iA);
        int i3 = i2 - ((iA2 - 1) * iA);
        byte[] bArr3 = new byte[iA2 * iA];
        int i4 = 0;
        for (int i5 = 1; i5 <= iA2; i5++) {
            a(bArr3, i4, dVar, bArr2, i, i5);
            i4 += iA;
        }
        if (i3 >= iA) {
            return bArr3;
        }
        byte[] bArr4 = new byte[i2];
        System.arraycopy(bArr3, 0, bArr4, 0, i2);
        return bArr4;
    }

    private int a(int i, int i2) {
        return (i / i2) + (i % i2 > 0 ? 1 : 0);
    }

    private void a(byte[] bArr, int i, d dVar, byte[] bArr2, int i2, int i3) {
        int iA = dVar.a();
        byte[] bArr3 = new byte[iA];
        byte[] bArrA = new byte[bArr2.length + 4];
        System.arraycopy(bArr2, 0, bArrA, 0, bArr2.length);
        a(bArrA, bArr2.length, i3);
        for (int i4 = 0; i4 < i2; i4++) {
            bArrA = dVar.a(bArrA);
            a(bArr3, bArrA);
        }
        System.arraycopy(bArr3, 0, bArr, i, iA);
    }

    private void a(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
    }

    protected void a(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 / 16777216);
        bArr[i + 1] = (byte) (i2 / 65536);
        bArr[i + 2] = (byte) (i2 / 256);
        bArr[i + 3] = (byte) i2;
    }
}
