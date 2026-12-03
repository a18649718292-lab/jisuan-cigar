package com.dothantech.h.d.b;

/* JADX INFO: compiled from: BlockPair.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    private final byte[] a;
    private final byte[] b;

    a(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final byte[] a() {
        return this.a;
    }

    public final byte[] b() {
        return this.b;
    }

    static int a(com.dothantech.c.a aVar) {
        return a(aVar, true) + a(aVar, false);
    }

    static int b(com.dothantech.c.a aVar) {
        byte[][] bArrF = aVar.f();
        int iE = aVar.e();
        int iD = aVar.d();
        int i = 0;
        for (int i2 = 0; i2 < iD; i2++) {
            for (int i3 = 0; i3 < iE; i3++) {
                byte[] bArr = bArrF[i2];
                int i4 = i3 + 6;
                if (i4 < iE && bArr[i3] == 1 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 1 && bArr[i3 + 3] == 1 && bArr[i3 + 4] == 1 && bArr[i3 + 5] == 0 && bArr[i4] == 1 && (a(bArr, i3 - 4, i3) || a(bArr, i3 + 7, i3 + 11))) {
                    i++;
                }
                int i5 = i2 + 6;
                if (i5 < iD && bArrF[i2][i3] == 1 && bArrF[i2 + 1][i3] == 0 && bArrF[i2 + 2][i3] == 1 && bArrF[i2 + 3][i3] == 1 && bArrF[i2 + 4][i3] == 1 && bArrF[i2 + 5][i3] == 0 && bArrF[i5][i3] == 1 && (a(bArrF, i3, i2 - 4, i2) || a(bArrF, i3, i2 + 7, i2 + 11))) {
                    i++;
                }
            }
        }
        return i * 40;
    }

    private static boolean a(byte[] bArr, int i, int i2) {
        if (i < 0 || bArr.length < i2) {
            return false;
        }
        while (i < i2) {
            if (bArr[i] == 1) {
                return false;
            }
            i++;
        }
        return true;
    }

    private static boolean a(byte[][] bArr, int i, int i2, int i3) {
        if (i2 < 0 || bArr.length < i3) {
            return false;
        }
        while (i2 < i3) {
            if (bArr[i2][i] == 1) {
                return false;
            }
            i2++;
        }
        return true;
    }

    private static int a(com.dothantech.c.a aVar, boolean z) {
        int iD = z ? aVar.d() : aVar.e();
        int iE = z ? aVar.e() : aVar.d();
        byte[][] bArrF = aVar.f();
        int i = 0;
        for (int i2 = 0; i2 < iD; i2++) {
            byte b = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < iE; i4++) {
                byte b2 = z ? bArrF[i2][i4] : bArrF[i4][i2];
                if (b2 == b) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += i3 - 2;
                    }
                    b = b2;
                    i3 = 1;
                }
            }
            if (i3 >= 5) {
                i += i3 - 2;
            }
        }
        return i;
    }
}
