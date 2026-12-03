package com.finogeeks.lib.applet.f.f.b;

/* JADX INFO: compiled from: AesCipherUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static byte[] a(byte[] bArr, char[] cArr, com.finogeeks.lib.applet.f.f.f.r.a aVar) throws com.finogeeks.lib.applet.f.f.c.a {
        com.finogeeks.lib.applet.f.f.b.f.b bVar = new com.finogeeks.lib.applet.f.f.b.f.b(new com.finogeeks.lib.applet.f.f.b.f.c("HmacSHA1", "ISO-8859-1", bArr, 1000));
        int iA = aVar.a();
        int iB = aVar.b();
        int i = iA + iB + 2;
        byte[] bArrA = bVar.a(cArr, i);
        if (bArrA == null || bArrA.length != i) {
            throw new com.finogeeks.lib.applet.f.f.c.a(String.format("Derived Key invalid for Key Length [%d] MAC Length [%d]", Integer.valueOf(iA), Integer.valueOf(iB)));
        }
        return bArrA;
    }

    public static com.finogeeks.lib.applet.f.f.b.i.a b(byte[] bArr, com.finogeeks.lib.applet.f.f.f.r.a aVar) {
        int iA = aVar.a();
        byte[] bArr2 = new byte[iA];
        System.arraycopy(bArr, 0, bArr2, 0, iA);
        return new com.finogeeks.lib.applet.f.f.b.i.a(bArr2);
    }

    public static com.finogeeks.lib.applet.f.f.b.f.a c(byte[] bArr, com.finogeeks.lib.applet.f.f.f.r.a aVar) {
        int iB = aVar.b();
        byte[] bArr2 = new byte[iB];
        System.arraycopy(bArr, aVar.a(), bArr2, 0, iB);
        com.finogeeks.lib.applet.f.f.b.f.a aVar2 = new com.finogeeks.lib.applet.f.f.b.f.a("HmacSHA1");
        aVar2.b(bArr2);
        return aVar2;
    }

    public static byte[] a(byte[] bArr, com.finogeeks.lib.applet.f.f.f.r.a aVar) {
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, aVar.a() + aVar.b(), bArr2, 0, 2);
        return bArr2;
    }

    public static void a(byte[] bArr, int i) {
        bArr[0] = (byte) i;
        bArr[1] = (byte) (i >> 8);
        bArr[2] = (byte) (i >> 16);
        bArr[3] = (byte) (i >> 24);
        for (int i2 = 4; i2 <= 15; i2++) {
            bArr[i2] = 0;
        }
    }
}
