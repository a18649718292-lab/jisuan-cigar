package com.finogeeks.lib.applet.p004e.k;

/* JADX INFO: compiled from: MaskingHelper.java */
/* JADX INFO: loaded from: classes.dex */
class c {
    public static void a(byte[] bArr, byte[] bArr2, int i, int i2) {
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            if (i2 <= 0) {
                return;
            }
            bArr2[i] = (byte) (bArr[i3 % bArr.length] ^ bArr2[i]);
            i++;
            i2 = i4;
            i3++;
        }
    }
}
