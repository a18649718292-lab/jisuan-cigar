package com.huawei.hms.scankit.p;

import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p4 {
    private final int a;
    private final int b;

    public abstract p4 a(int i, int i2, int i3, int i4);

    public abstract byte[] a(int i, byte[] bArr);

    public abstract byte[] b();

    protected p4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int c() {
        return this.a;
    }

    public final int a() {
        return this.b;
    }

    public final String toString() {
        char c;
        int i = this.a;
        byte[] bArrA = new byte[i];
        StringBuilder sb = new StringBuilder(this.b * (i + 1));
        for (int i2 = 0; i2 < this.b; i2++) {
            bArrA = a(i2, bArrA);
            for (int i3 = 0; i3 < this.a; i3++) {
                int i4 = bArrA[i3] & UByte.MAX_VALUE;
                if (i4 < 64) {
                    c = '#';
                } else if (i4 < 128) {
                    c = '+';
                } else {
                    c = i4 < 192 ? '.' : ' ';
                }
                sb.append(c);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
