package com.finogeeks.lib.applet.f.f.b;

import java.security.SecureRandom;
import kotlin.UByte;

/* JADX INFO: compiled from: StandardEncrypter.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements e {
    private com.finogeeks.lib.applet.f.f.b.i.b a = new com.finogeeks.lib.applet.f.f.b.i.b();
    private byte[] b = new byte[12];

    public h(char[] cArr, long j) throws com.finogeeks.lib.applet.f.f.c.a {
        a(cArr, j);
    }

    private void a(char[] cArr, long j) throws com.finogeeks.lib.applet.f.f.c.a {
        if (cArr == null || cArr.length <= 0) {
            throw new com.finogeeks.lib.applet.f.f.c.a("input password is null or empty, cannot initialize standard encrypter");
        }
        this.a.a(cArr);
        this.b = a(12);
        this.a.a(cArr);
        byte[] bArr = this.b;
        bArr[11] = (byte) (j >>> 24);
        bArr[10] = (byte) (j >>> 16);
        if (bArr.length < 12) {
            throw new com.finogeeks.lib.applet.f.f.c.a("invalid header bytes generated, cannot perform standard encryption");
        }
        a(bArr);
    }

    public int a(byte[] bArr) {
        bArr.getClass();
        return a(bArr, 0, bArr.length);
    }

    @Override // com.finogeeks.lib.applet.f.f.b.e
    public int a(byte[] bArr, int i, int i2) throws com.finogeeks.lib.applet.f.f.c.a {
        if (i2 < 0) {
            throw new com.finogeeks.lib.applet.f.f.c.a("invalid length specified to decrpyt data");
        }
        for (int i3 = i; i3 < i + i2; i3++) {
            bArr[i3] = a(bArr[i3]);
        }
        return i2;
    }

    protected byte a(byte b) {
        byte bA = (byte) ((this.a.a() & UByte.MAX_VALUE) ^ b);
        this.a.a(b);
        return bA;
    }

    protected byte[] a(int i) throws com.finogeeks.lib.applet.f.f.c.a {
        if (i > 0) {
            byte[] bArr = new byte[i];
            SecureRandom secureRandom = new SecureRandom();
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = a((byte) secureRandom.nextInt(256));
            }
            return bArr;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("size is either 0 or less than 0, cannot generate header for standard encryptor");
    }

    public byte[] a() {
        return this.b;
    }
}
