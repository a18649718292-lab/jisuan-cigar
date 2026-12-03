package com.finogeeks.lib.applet.f.c.i0.l;

/* JADX INFO: compiled from: WebSocketProtocol.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    static void a(com.finogeeks.lib.applet.f.d.c.C0079c c0079c, byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = c0079c.f;
            int i2 = c0079c.g;
            int i3 = c0079c.h;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
        } while (c0079c.a() != -1);
    }

    static void b(int i) {
        String strA = a(i);
        if (strA != null) {
            throw new IllegalArgumentException(strA);
        }
    }

    static String a(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): " + i;
        }
        if ((i < 1004 || i > 1006) && (i < 1012 || i > 2999)) {
            return null;
        }
        return "Code " + i + " is reserved and may not be used.";
    }
}
