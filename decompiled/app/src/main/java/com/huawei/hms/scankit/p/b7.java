package com.huawei.hms.scankit.p;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class b7 {
    static final b7 e = new b7(i7.b, 0, 0, 0);
    private final int a;
    private final i7 b;
    private final int c;
    private final int d;

    public String toString() {
        String[] strArr = c4.b;
        if (w7.a(strArr, this.a)) {
            return String.format(Locale.ENGLISH, "%s bits=%d bytes=%d", strArr[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private b7(i7 i7Var, int i, int i2, int i3) {
        this.b = i7Var;
        this.a = i;
        this.c = i2;
        this.d = i3;
    }

    int c() {
        return this.a;
    }

    b7 a(int i) {
        int i2;
        i7 i7VarA = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int i5 = c4.c[i3][0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            i7VarA = i7VarA.a(i6, i7);
            i4 += i7;
            i3 = 0;
        }
        int i8 = this.c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        b7 b7Var = new b7(i7VarA, i3, i8 + 1, i4 + i2);
        return b7Var.c == 2078 ? b7Var.b(i + 1) : b7Var;
    }

    b7 b(int i) {
        int i2 = this.c;
        return i2 == 0 ? this : new b7(this.b.b(i - i2, i2), this.a, 0, this.d);
    }

    int a() {
        return this.c;
    }

    int b() {
        return this.d;
    }

    b7 b(int i, int i2) {
        i7 i7VarA = this.b;
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        if (i3 >= 0) {
            int[][] iArr = c4.e;
            if (i3 < iArr.length && i > 0) {
                int[] iArr2 = iArr[i3];
                if (i < iArr2.length) {
                    i7VarA = i7VarA.a(iArr2[i], i4);
                }
            }
        }
        return new b7(i7VarA.a(i2, 5), this.a, 0, this.d + i4 + 5);
    }

    boolean a(b7 b7Var) {
        int i;
        int i2 = this.d + (c4.c[this.a][b7Var.a] >> 16);
        int i3 = b7Var.c;
        if (i3 > 0 && ((i = this.c) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= b7Var.d;
    }

    b7 a(int i, int i2) {
        int i3 = this.d;
        i7 i7VarA = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = c4.c[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            i7VarA = i7VarA.a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new b7(i7VarA.a(i2, i8), i, 0, i3 + i8);
    }

    r a(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (i7 i7VarA = b(bArr.length).b; i7VarA != null; i7VarA = i7VarA.a()) {
            linkedList.addFirst(i7VarA);
        }
        r rVar = new r();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((i7) it.next()).a(rVar, bArr);
        }
        return rVar;
    }
}
