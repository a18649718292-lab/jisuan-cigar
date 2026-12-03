package com.dothantech.h.b.a;

import com.huawei.hms.network.embedded.g4;
import java.util.Arrays;

/* JADX INFO: compiled from: ASCIIEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements f {
    static boolean a(char c) {
        return c >= '0' && c <= '9';
    }

    static boolean b(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    static boolean c(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    static boolean e(char c) {
        return c >= ' ' && c <= '^';
    }

    private static boolean g(char c) {
        return c >= 128 && c <= 255;
    }

    private static boolean h(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    a() {
    }

    @Override // com.dothantech.h.b.a.f
    public final void a(g gVar) {
        String strA = gVar.a();
        int i = gVar.a;
        int length = strA.length();
        int i2 = i;
        while (i2 < length && a(strA.charAt(i2))) {
            i2++;
        }
        if (i2 - i >= 2) {
            char cCharAt = gVar.a().charAt(gVar.a);
            char cCharAt2 = gVar.a().charAt(gVar.a + 1);
            if (a(cCharAt) && a(cCharAt2)) {
                gVar.a((char) (((cCharAt - '0') * 10) + (cCharAt2 - '0') + 130));
                gVar.a += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + cCharAt + cCharAt2);
            }
        }
        char cB = gVar.b();
        int iA = a(gVar.a(), gVar.a, 0);
        if (iA == 0) {
            if (g(cB)) {
                gVar.a((char) 235);
                gVar.a((char) (cB - 127));
                gVar.a++;
                return;
            } else {
                gVar.a((char) (cB + 1));
                gVar.a++;
                return;
            }
        }
        if (iA == 1) {
            gVar.a((char) 230);
            gVar.b(1);
            return;
        }
        if (iA == 2) {
            gVar.a((char) 239);
            gVar.b(2);
            return;
        }
        if (iA == 3) {
            gVar.a((char) 238);
            gVar.b(3);
        } else if (iA == 4) {
            gVar.a((char) 240);
            gVar.b(4);
        } else if (iA == 5) {
            gVar.a((char) 231);
            gVar.b(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iA);
        }
    }

    public static String a(String str, l lVar, com.dothantech.h.b bVar, com.dothantech.h.b bVar2, boolean z) {
        c cVar = new c();
        int iE = 0;
        f[] fVarArr = {new a(), cVar, new m(), new n(), new e(), new b()};
        g gVar = new g(str);
        gVar.a(lVar);
        gVar.a(bVar, bVar2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            gVar.a((char) 236);
            gVar.a(2);
            gVar.a += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            gVar.a((char) 237);
            gVar.a(2);
            gVar.a += 7;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            int i = gVar.a;
            int iA = 0;
            while (gVar.g()) {
                char cB = gVar.b();
                gVar.a++;
                iA = cVar.a(cB, sb);
                if (sb.length() % 3 == 0) {
                    i = gVar.a;
                    iE = sb.length();
                }
            }
            if (iE != sb.length()) {
                int iD = gVar.d() + ((sb.length() / 3) << 1) + 1;
                gVar.c(iD);
                int iF = gVar.i().f() - iD;
                int length = sb.length() % 3;
                if ((length == 2 && iF != 2) || (length == 1 && (iA > 3 || iF != 1))) {
                    sb.setLength(iE);
                    gVar.a = i;
                }
            }
            if (sb.length() > 0) {
                gVar.a((char) 230);
            }
            cVar.b(gVar, sb);
            iE = gVar.e();
            gVar.f();
        }
        while (gVar.g()) {
            fVarArr[iE].a(gVar);
            if (gVar.e() >= 0) {
                iE = gVar.e();
                gVar.f();
            }
        }
        int iD2 = gVar.d();
        gVar.j();
        int iF2 = gVar.i().f();
        if (iD2 < iF2 && iE != 0 && iE != 5 && iE != 4) {
            gVar.a((char) 254);
        }
        StringBuilder sbC = gVar.c();
        if (sbC.length() < iF2) {
            sbC.append((char) 129);
        }
        while (sbC.length() < iF2) {
            int length2 = ((sbC.length() + 1) * 149) % 253;
            int i2 = length2 + 130;
            if (i2 > 254) {
                i2 = length2 - 124;
            }
            sbC.append((char) i2);
        }
        return gVar.c().toString();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0247  */
    /* JADX WARN: Code duplicated, block: B:116:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0258  */
    /* JADX WARN: Code duplicated, block: B:123:0x0264 A[LOOP:1: B:118:0x0256->B:123:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0262 A[SYNTHETIC] */
    static int a(CharSequence charSequence, int i, int i2) {
        int i3;
        float[] fArr;
        int i4;
        int iMin;
        int i5 = i;
        int i6 = 4;
        byte b = 0;
        if (i5 < charSequence.length()) {
            int i7 = 6;
            i3 = 5;
            char c = 2;
            int i8 = 1;
            if (i2 == 0) {
                fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
            } else {
                fArr = new float[6];
                fArr[0] = 1.0f;
                fArr[1] = 2.0f;
                fArr[2] = 2.0f;
                fArr[3] = 2.0f;
                fArr[4] = 2.0f;
                fArr[5] = 2.25f;
                fArr[i2] = 0.0f;
            }
            byte[] bArr = new byte[6];
            int[] iArr = new int[6];
            int i9 = 0;
            while (true) {
                int i10 = i5 + i9;
                if (i10 == charSequence.length()) {
                    Arrays.fill(bArr, b);
                    Arrays.fill(iArr, (int) b);
                    int iA = a(fArr, iArr, Integer.MAX_VALUE, bArr);
                    int i11 = 0;
                    for (int i12 = 0; i12 < i7; i12++) {
                        i11 += bArr[i12];
                    }
                    if (iArr[b] == iA) {
                        i4 = 3;
                        i3 = 0;
                    } else {
                        if (i11 == i8) {
                            if (bArr[i3] <= 0) {
                                if (bArr[i6] > 0) {
                                    i4 = 3;
                                    i3 = 4;
                                } else if (bArr[c] > 0) {
                                    i4 = 3;
                                    i3 = 2;
                                } else if (bArr[3] > 0) {
                                    i4 = 3;
                                    i3 = 3;
                                }
                            }
                        }
                        i4 = 3;
                        i3 = 1;
                    }
                } else {
                    char cCharAt = charSequence.charAt(i10);
                    i9++;
                    if (a(cCharAt)) {
                        fArr[b] = fArr[b] + 0.5f;
                    } else if (g(cCharAt)) {
                        float fCeil = (float) Math.ceil(fArr[b]);
                        fArr[b] = fCeil;
                        fArr[b] = fCeil + 2.0f;
                    } else {
                        float fCeil2 = (float) Math.ceil(fArr[b]);
                        fArr[b] = fCeil2;
                        fArr[b] = fCeil2 + 1.0f;
                    }
                    if (b(cCharAt)) {
                        fArr[i8] = fArr[i8] + 0.6666667f;
                    } else if (g(cCharAt)) {
                        fArr[i8] = fArr[i8] + 2.6666667f;
                    } else {
                        fArr[i8] = fArr[i8] + 1.3333334f;
                    }
                    if (c(cCharAt)) {
                        fArr[c] = fArr[c] + 0.6666667f;
                    } else if (g(cCharAt)) {
                        fArr[c] = fArr[c] + 2.6666667f;
                    } else {
                        fArr[c] = fArr[c] + 1.3333334f;
                    }
                    if (d(cCharAt)) {
                        fArr[3] = fArr[3] + 0.6666667f;
                    } else if (g(cCharAt)) {
                        fArr[3] = fArr[3] + 4.3333335f;
                    } else {
                        fArr[3] = fArr[3] + 3.3333333f;
                    }
                    if (e(cCharAt)) {
                        fArr[i6] = fArr[i6] + 0.75f;
                    } else if (g(cCharAt)) {
                        fArr[i6] = fArr[i6] + 4.25f;
                    } else {
                        fArr[i6] = fArr[i6] + 3.25f;
                    }
                    fArr[5] = fArr[5] + 1.0f;
                    if (i9 >= i6) {
                        Arrays.fill(bArr, b);
                        Arrays.fill(iArr, (int) b);
                        a(fArr, iArr, Integer.MAX_VALUE, bArr);
                        if (iArr[b] < a(iArr[5], iArr[i8], iArr[c], iArr[3], iArr[i6])) {
                            i4 = 3;
                            i3 = 0;
                        } else {
                            int i13 = iArr[5];
                            if (i13 < iArr[b] || i13 + 1 < a(iArr[1], iArr[2], iArr[3], iArr[i6])) {
                                i4 = 3;
                                i3 = 5;
                            } else if (iArr[i6] + 1 < a(iArr[5], iArr[1], iArr[2], iArr[3], iArr[0])) {
                                i4 = 3;
                                i3 = 4;
                            } else if (iArr[2] + 1 < a(iArr[5], iArr[1], iArr[4], iArr[3], iArr[0])) {
                                i4 = 3;
                                i3 = 2;
                            } else {
                                if (iArr[3] + 1 >= a(iArr[5], iArr[1], iArr[4], iArr[2], iArr[0])) {
                                    if (iArr[1] + 1 < a(iArr[0], iArr[5], iArr[4], iArr[2])) {
                                        int i14 = iArr[1];
                                        int i15 = iArr[3];
                                        if (i14 >= i15) {
                                            if (i14 == i15) {
                                                int i16 = i5 + i9 + 1;
                                                while (true) {
                                                    if (i16 < charSequence.length()) {
                                                        char cCharAt2 = charSequence.charAt(i16);
                                                        if (!h(cCharAt2)) {
                                                            if (d(cCharAt2)) {
                                                                i16++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i4 = 3;
                                        i3 = 1;
                                    }
                                }
                                i4 = 3;
                                i3 = 3;
                            }
                        }
                    }
                    i6 = 4;
                    b = 0;
                    i7 = 6;
                    i3 = 5;
                    c = 2;
                    i8 = 1;
                }
                if (i2 != i4 && i3 == i4) {
                    int iMin2 = Math.min(i5 + 3, charSequence.length());
                    while (i5 < iMin2) {
                        if (!d(charSequence.charAt(i5))) {
                            return 0;
                        }
                        i5++;
                    }
                } else if (i2 == 4 && i3 == 4) {
                    iMin = Math.min(i5 + 4, charSequence.length());
                    while (i5 < iMin) {
                        if (!e(charSequence.charAt(i5))) {
                            return 0;
                        }
                        i5++;
                    }
                }
                return i3;
            }
        }
        i3 = i2;
        i4 = 3;
        if (i2 != i4) {
            if (i2 == 4) {
                iMin = Math.min(i5 + 4, charSequence.length());
                while (i5 < iMin) {
                    if (!e(charSequence.charAt(i5))) {
                        return 0;
                    }
                    i5++;
                }
            }
        } else if (i2 == 4) {
            iMin = Math.min(i5 + 4, charSequence.length());
            while (i5 < iMin) {
                if (!e(charSequence.charAt(i5))) {
                    return 0;
                }
                i5++;
            }
        }
        return i3;
    }

    private static int a(int i, int i2, int i3, int i4, int i5) {
        return Math.min(a(i, i2, i3, i4), i5);
    }

    private static int a(int i, int i2, int i3, int i4) {
        return Math.min(i, Math.min(i2, Math.min(i3, i4)));
    }

    private static int a(float[] fArr, int[] iArr, int i, byte[] bArr) {
        for (int i2 = 0; i2 < 6; i2++) {
            int iCeil = (int) Math.ceil(fArr[i2]);
            iArr[i2] = iCeil;
            if (i > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i = iCeil;
            }
            if (i == iCeil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    static boolean d(char c) {
        if (h(c) || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    static void f(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + g4.l);
    }
}
