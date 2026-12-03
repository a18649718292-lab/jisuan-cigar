package com.finogeeks.lib.applet.f.f.b;

import com.umeng.analytics.pro.dn;
import kotlin.UByte;

/* JADX INFO: compiled from: StandardDecrypter.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements d {
    private char[] a;
    private byte[] b;
    private byte[] c = new byte[4];
    private com.finogeeks.lib.applet.f.f.b.i.b d = new com.finogeeks.lib.applet.f.f.b.i.b();

    public g(char[] cArr, byte[] bArr, byte[] bArr2) throws com.finogeeks.lib.applet.f.f.c.a {
        this.a = cArr;
        this.b = bArr;
        a(bArr2);
    }

    @Override // com.finogeeks.lib.applet.f.f.b.d
    public int a(byte[] bArr, int i, int i2) throws com.finogeeks.lib.applet.f.f.c.a {
        if (i < 0 || i2 < 0) {
            throw new com.finogeeks.lib.applet.f.f.c.a("one of the input parameters were null in standard decrypt data");
        }
        for (int i3 = i; i3 < i + i2; i3++) {
            byte bA = (byte) (((bArr[i3] & UByte.MAX_VALUE) ^ this.d.a()) & 255);
            this.d.a(bA);
            bArr[i3] = bA;
        }
        return i2;
    }

    private void a(byte[] bArr) throws com.finogeeks.lib.applet.f.f.c.a {
        byte[] bArr2 = this.c;
        byte[] bArr3 = this.b;
        bArr2[3] = (byte) (bArr3[3] & UByte.MAX_VALUE);
        byte b = bArr3[3];
        byte b2 = (byte) ((b >> 8) & 255);
        bArr2[2] = b2;
        byte b3 = (byte) ((b >> dn.n) & 255);
        bArr2[1] = b3;
        byte b4 = (byte) ((b >> 24) & 255);
        int i = 0;
        bArr2[0] = b4;
        if (b2 <= 0 && b3 <= 0 && b4 <= 0) {
            char[] cArr = this.a;
            if (cArr != null && cArr.length > 0) {
                this.d.a(cArr);
                byte b5 = bArr[0];
                while (i < 12) {
                    com.finogeeks.lib.applet.f.f.b.i.b bVar = this.d;
                    bVar.a((byte) (bVar.a() ^ b5));
                    i++;
                    if (i != 12) {
                        b5 = bArr[i];
                    }
                }
                return;
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("Wrong password!", com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.WRONG_PASSWORD);
        }
        throw new IllegalStateException("Invalid CRC in File Header");
    }
}
