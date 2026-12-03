package com.finogeeks.lib.applet.p004e.k;

import com.finogeeks.lib.applet.p004e.e.c;

/* JADX INFO: compiled from: FrameHelper.java */
/* JADX INFO: loaded from: classes.dex */
class b {
    public static a a(String str) {
        return a((byte) 1, c.a(str));
    }

    public static a a(int i, String str) {
        byte[] bArrA;
        int length;
        if (str != null) {
            bArrA = c.a(str);
            length = bArrA.length + 2;
        } else {
            bArrA = null;
            length = 2;
        }
        byte[] bArr = new byte[length];
        bArr[0] = (byte) ((i >> 8) & 255);
        bArr[1] = (byte) (i & 255);
        if (bArrA != null) {
            System.arraycopy(bArrA, 0, bArr, 2, bArrA.length);
        }
        return a((byte) 8, bArr);
    }

    public static a a(byte[] bArr, int i) {
        return a((byte) 10, bArr, i);
    }

    private static a a(byte b, byte[] bArr) {
        return a(b, bArr, bArr.length);
    }

    private static a a(byte b, byte[] bArr, int i) {
        a aVar = new a();
        aVar.a = true;
        aVar.f = false;
        aVar.e = b;
        aVar.g = i;
        aVar.i = bArr;
        return aVar;
    }
}
