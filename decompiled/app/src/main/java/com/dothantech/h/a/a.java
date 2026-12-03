package com.dothantech.h.a;

import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: compiled from: BitArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Cloneable {
    private static final int[] a = new int[0];
    private int[] b;
    private int c;

    public a() {
        this.c = 0;
        this.b = a;
    }

    private a(int[] iArr, int i) {
        this.b = iArr;
        this.c = i;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return (this.c + 7) / 8;
    }

    private void b(int i) {
        if (i > (this.b.length << 5)) {
            int[] iArr = new int[(((int) Math.ceil(i / 0.75f)) + 31) / 32];
            int[] iArr2 = this.b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.b = iArr;
        }
    }

    public final boolean a(int i) {
        return ((1 << (i & 31)) & this.b[i / 32]) != 0;
    }

    public final void a(boolean z) {
        b(this.c + 1);
        if (z) {
            int[] iArr = this.b;
            int i = this.c;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.c++;
    }

    public final void a(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i3 = this.c;
        b(i3 + i2);
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            if (((1 << i4) & i) != 0) {
                int[] iArr = this.b;
                int i5 = i3 / 32;
                iArr[i5] = iArr[i5] | (1 << (i3 & 31));
            }
            i3++;
        }
        this.c = i3;
    }

    public final void a(a aVar) {
        int i = aVar.c;
        b(this.c + i);
        for (int i2 = 0; i2 < i; i2++) {
            a(aVar.a(i2));
        }
    }

    public final void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        b(this.c + (bArr.length << 3));
        for (byte b : bArr) {
            a(b & UByte.MAX_VALUE, 8);
        }
    }

    public final void b(a aVar) {
        if (this.c != aVar.c) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i = 0;
        while (true) {
            int[] iArr = this.b;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = iArr[i] ^ aVar.b[i];
            i++;
        }
    }

    public final void a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (a(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i4] = (byte) i5;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.c == aVar.c && Arrays.equals(this.b, aVar.b);
    }

    public final int hashCode() {
        return (this.c * 31) + Arrays.hashCode(this.b);
    }

    public final String toString() {
        int i = this.c;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.c; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(a(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    public final /* synthetic */ Object clone() {
        return new a((int[]) this.b.clone(), this.c);
    }
}
