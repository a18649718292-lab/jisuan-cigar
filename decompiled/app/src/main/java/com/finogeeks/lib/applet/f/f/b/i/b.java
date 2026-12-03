package com.finogeeks.lib.applet.f.f.b.i;

/* JADX INFO: compiled from: ZipCryptoEngine.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final int[] b = new int[256];
    private final int[] a = new int[3];

    static {
        for (int i = 0; i < 256; i++) {
            int i2 = i;
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = i2 & 1;
                i2 >>>= 1;
                if (i4 == 1) {
                    i2 ^= -306674912;
                }
            }
            b[i] = i2;
        }
    }

    public void a(char[] cArr) {
        int[] iArr = this.a;
        iArr[0] = 305419896;
        iArr[1] = 591751049;
        iArr[2] = 878082192;
        for (char c : cArr) {
            a((byte) (c & 255));
        }
    }

    public void a(byte b2) {
        int[] iArr = this.a;
        iArr[0] = a(iArr[0], b2);
        int[] iArr2 = this.a;
        int i = iArr2[1] + (iArr2[0] & 255);
        iArr2[1] = i;
        int i2 = (i * 134775813) + 1;
        iArr2[1] = i2;
        iArr2[2] = a(iArr2[2], (byte) (i2 >> 24));
    }

    private int a(int i, byte b2) {
        return b[(i ^ b2) & 255] ^ (i >>> 8);
    }

    public byte a() {
        int i = this.a[2] | 2;
        return (byte) ((i * (i ^ 1)) >>> 8);
    }
}
