package com.finogeeks.mop.plugins.externallibs.brotli.dec;

import kotlin.UByte;

/* JADX INFO: compiled from: IntReader.java */
/* JADX INFO: loaded from: classes2.dex */
final class h {
    private byte[] a;
    private int[] b;

    h() {
    }

    static void a(h hVar, byte[] bArr, int[] iArr) {
        hVar.a = bArr;
        hVar.b = iArr;
    }

    static void a(h hVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr = hVar.b;
            byte[] bArr = hVar.a;
            int i3 = i2 * 4;
            iArr[i2] = ((bArr[i3 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i3] & UByte.MAX_VALUE) | ((bArr[i3 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i3 + 2] & UByte.MAX_VALUE) << 16);
        }
    }
}
