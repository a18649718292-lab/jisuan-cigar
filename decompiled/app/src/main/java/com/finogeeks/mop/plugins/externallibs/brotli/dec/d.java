package com.finogeeks.mop.plugins.externallibs.brotli.dec;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.UByte;

/* JADX INFO: compiled from: Decode.java */
/* JADX INFO: loaded from: classes2.dex */
final class d {
    private static final int[] a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    private static final int[] b = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    private static final int[] c = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    private static final int[] d = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    private static int a(a aVar) {
        if (a.a(aVar, 1) == 0) {
            return 0;
        }
        int iA = a.a(aVar, 3);
        if (iA == 0) {
            return 1;
        }
        return a.a(aVar, iA) + (1 << iA);
    }

    private static int b(int[] iArr, int i, a aVar) {
        long j = aVar.f;
        int i2 = aVar.g;
        int i3 = (int) (j >>> i2);
        int i4 = i + (i3 & 255);
        int i5 = iArr[i4];
        int i6 = i5 >> 16;
        int i7 = i5 & 65535;
        if (i6 <= 8) {
            aVar.g = i2 + i6;
            return i7;
        }
        int i8 = i4 + i7 + ((i3 & ((1 << i6) - 1)) >>> 8);
        aVar.g = i2 + (iArr[i8] >> 16) + 8;
        return iArr[i8] & 65535;
    }

    private static void c(j jVar) {
        a(jVar, 2);
        jVar.C = jVar.p[5] << 2;
    }

    private static void d(j jVar) {
        a(jVar, 0);
        int i = jVar.p[1];
        jVar.B = i << 6;
        jVar.v = jVar.A[jVar.B] & UByte.MAX_VALUE;
        jVar.w = jVar.k.c[jVar.v];
        byte b2 = jVar.z[i];
        int[] iArr = c.b;
        jVar.D = iArr[b2];
        jVar.E = iArr[b2 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:161:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[LOOP:2: B:48:0x013d->B:191:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0315 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:? A[LOOP:4: B:108:0x02e9->B:196:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x013d A[LOOP:2: B:48:0x013d->B:191:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:50:0x0143  */
    /* JADX WARN: Code duplicated, block: B:52:0x014c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0180  */
    /* JADX WARN: Code duplicated, block: B:59:0x0195  */
    /* JADX WARN: Code duplicated, block: B:61:0x019e  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e8 A[LOOP:5: B:57:0x018f->B:65:0x01e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x020a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0214  */
    /* JADX WARN: Code duplicated, block: B:79:0x0230  */
    /* JADX WARN: Code duplicated, block: B:80:0x0232  */
    /* JADX WARN: Code duplicated, block: B:83:0x0247  */
    /* JADX WARN: Code duplicated, block: B:86:0x027b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0281  */
    /* JADX WARN: Code duplicated, block: B:91:0x0288  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a0  */
    static void e(j jVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iB;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = jVar.a;
        if (i19 == 0) {
            throw new IllegalStateException("Can't decompress until initialized");
        }
        if (i19 == 11) {
            throw new IllegalStateException("Can't decompress after close");
        }
        a aVar = jVar.c;
        int i20 = jVar.Q - 1;
        byte[] bArr = jVar.d;
        while (true) {
            int i21 = jVar.a;
            if (i21 == 10) {
                if (i21 == 10) {
                    if (jVar.g < 0) {
                        throw new b("Invalid metablock length");
                    }
                    a.d(aVar);
                    a.a(jVar.c, true);
                    return;
                }
                return;
            }
            if (i21 != 12) {
                int i22 = 0;
                switch (i21) {
                    case 1:
                        if (jVar.g < 0) {
                            throw new b("Invalid metablock length");
                        }
                        h(jVar);
                        i20 = jVar.Q - 1;
                        bArr = jVar.d;
                        break;
                        break;
                    case 2:
                        g(jVar);
                        jVar.a = 3;
                        if (jVar.g <= 0) {
                            jVar.a = 1;
                        } else {
                            a.f(aVar);
                            if (jVar.n[1] == 0) {
                                b(jVar);
                            }
                            int[] iArr = jVar.n;
                            iArr[1] = iArr[1] - 1;
                            a.b(aVar);
                            int iB2 = b(jVar.l.b, jVar.F, aVar);
                            i18 = iB2 >>> 6;
                            jVar.G = 0;
                            if (i18 >= 2) {
                                i18 -= 2;
                                jVar.G = -1;
                            }
                            int i23 = i.g[i18] + ((iB2 >>> 3) & 7);
                            int i24 = i.h[i18] + (iB2 & 7);
                            jVar.y = i.c[i23] + a.a(aVar, i.d[i23]);
                            jVar.M = i.e[i24] + a.a(aVar, i.f[i24]);
                            jVar.x = 0;
                            jVar.a = 6;
                            if (jVar.u) {
                                while (jVar.x < jVar.y) {
                                    a.f(aVar);
                                    if (jVar.n[0] == 0) {
                                        d(jVar);
                                    }
                                    int[] iArr2 = jVar.n;
                                    iArr2[0] = iArr2[0] - 1;
                                    a.b(aVar);
                                    bArr[jVar.r] = (byte) b(jVar.k.b, jVar.w, aVar);
                                    jVar.x++;
                                    i17 = jVar.r;
                                    jVar.r = i17 + 1;
                                    if (i17 == i20) {
                                        jVar.b = 6;
                                        jVar.Y = jVar.Q;
                                        jVar.X = 0;
                                        jVar.a = 12;
                                    }
                                }
                            } else {
                                int i25 = jVar.r;
                                i6 = bArr[(i25 - 1) & i20] & UByte.MAX_VALUE;
                                i7 = bArr[(i25 - 2) & i20] & UByte.MAX_VALUE;
                                while (jVar.x < jVar.y) {
                                    a.f(aVar);
                                    if (jVar.n[0] == 0) {
                                        d(jVar);
                                    }
                                    byte[] bArr2 = jVar.A;
                                    int i26 = jVar.B;
                                    int[] iArr3 = c.a;
                                    int i27 = bArr2[i26 + (iArr3[jVar.E + i7] | iArr3[jVar.D + i6])] & UByte.MAX_VALUE;
                                    int[] iArr4 = jVar.n;
                                    iArr4[0] = iArr4[0] - 1;
                                    a.b(aVar);
                                    g gVar = jVar.k;
                                    iB = b(gVar.b, gVar.c[i27], aVar);
                                    i8 = jVar.r;
                                    bArr[i8] = (byte) iB;
                                    jVar.x++;
                                    jVar.r = i8 + 1;
                                    if (i8 == i20) {
                                        jVar.b = 6;
                                        jVar.Y = jVar.Q;
                                        jVar.X = 0;
                                        jVar.a = 12;
                                    } else {
                                        int i28 = i6;
                                        i6 = iB;
                                        i7 = i28;
                                    }
                                }
                            }
                            if (jVar.a != 6) {
                                continue;
                            } else {
                                jVar.g -= jVar.y;
                                if (jVar.g <= 0) {
                                    jVar.a = 3;
                                } else {
                                    if (jVar.G < 0) {
                                        a.f(aVar);
                                        if (jVar.n[2] == 0) {
                                            c(jVar);
                                        }
                                        int[] iArr5 = jVar.n;
                                        iArr5[2] = iArr5[2] - 1;
                                        a.b(aVar);
                                        g gVar2 = jVar.m;
                                        int[] iArr6 = gVar2.b;
                                        int[] iArr7 = gVar2.c;
                                        byte[] bArr3 = jVar.H;
                                        int i29 = jVar.C;
                                        i13 = jVar.M;
                                        if (i13 > 4) {
                                            i14 = 3;
                                        } else {
                                            i14 = i13 - 2;
                                        }
                                        jVar.G = b(iArr6, iArr7[bArr3[i29 + i14] & UByte.MAX_VALUE], aVar);
                                        i15 = jVar.G;
                                        i16 = jVar.I;
                                        if (i15 >= i16) {
                                            jVar.G = i15 - i16;
                                            int i30 = jVar.G;
                                            int i31 = jVar.J & i30;
                                            jVar.G = i30 >>> jVar.K;
                                            int i32 = jVar.G;
                                            int i33 = (i32 >>> 1) + 1;
                                            jVar.G = i16 + i31 + ((((((i32 & 1) + 2) << i33) - 4) + a.a(aVar, i33)) << jVar.K);
                                        }
                                    }
                                    jVar.L = a(jVar.G, jVar.q, jVar.t);
                                    if (jVar.L < 0) {
                                        throw new b("Negative distance");
                                    }
                                    i9 = jVar.s;
                                    i10 = jVar.O;
                                    if (i9 != i10 || (i12 = jVar.r) >= i10) {
                                        jVar.s = jVar.O;
                                    } else {
                                        jVar.s = i12;
                                    }
                                    jVar.N = jVar.r;
                                    i11 = jVar.L;
                                    if (i11 > jVar.s) {
                                        jVar.a = 9;
                                    } else {
                                        if (jVar.G > 0) {
                                            int[] iArr8 = jVar.q;
                                            int i34 = jVar.t;
                                            iArr8[i34 & 3] = i11;
                                            jVar.t = i34 + 1;
                                        }
                                        if (jVar.M > jVar.g) {
                                            throw new b("Invalid backward reference");
                                        }
                                        jVar.x = 0;
                                        jVar.a = 7;
                                        int i35 = jVar.r;
                                        i = (i35 - jVar.L) & i20;
                                        i2 = jVar.M - jVar.x;
                                        if (i + i2 < i20 || i35 + i2 >= i20) {
                                            while (true) {
                                                i3 = jVar.x;
                                                if (i3 < jVar.M) {
                                                    i4 = jVar.r;
                                                    bArr[i4] = bArr[(i4 - jVar.L) & i20];
                                                    jVar.g--;
                                                    jVar.x = i3 + 1;
                                                    jVar.r = i4 + 1;
                                                    if (i4 == i20) {
                                                        i5 = 7;
                                                        jVar.b = 7;
                                                        jVar.Y = jVar.Q;
                                                        jVar.X = 0;
                                                        jVar.a = 12;
                                                    }
                                                }
                                            }
                                            if (jVar.a == i5) {
                                                jVar.a = 3;
                                            }
                                        } else {
                                            while (i22 < i2) {
                                                bArr[i35] = bArr[i];
                                                i22++;
                                                i35++;
                                                i++;
                                            }
                                            jVar.x += i2;
                                            jVar.g -= i2;
                                            jVar.r += i2;
                                        }
                                        i5 = 7;
                                        if (jVar.a == i5) {
                                            jVar.a = 3;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        if (jVar.g <= 0) {
                            jVar.a = 1;
                        } else {
                            a.f(aVar);
                            if (jVar.n[1] == 0) {
                                b(jVar);
                            }
                            int[] iArr9 = jVar.n;
                            iArr9[1] = iArr9[1] - 1;
                            a.b(aVar);
                            int iB3 = b(jVar.l.b, jVar.F, aVar);
                            i18 = iB3 >>> 6;
                            jVar.G = 0;
                            if (i18 >= 2) {
                                i18 -= 2;
                                jVar.G = -1;
                            }
                            int i210 = i.g[i18] + ((iB3 >>> 3) & 7);
                            int i211 = i.h[i18] + (iB3 & 7);
                            jVar.y = i.c[i210] + a.a(aVar, i.d[i210]);
                            jVar.M = i.e[i211] + a.a(aVar, i.f[i211]);
                            jVar.x = 0;
                            jVar.a = 6;
                            if (jVar.u) {
                                while (jVar.x < jVar.y) {
                                    a.f(aVar);
                                    if (jVar.n[0] == 0) {
                                        d(jVar);
                                    }
                                    int[] iArr10 = jVar.n;
                                    iArr10[0] = iArr10[0] - 1;
                                    a.b(aVar);
                                    bArr[jVar.r] = (byte) b(jVar.k.b, jVar.w, aVar);
                                    jVar.x++;
                                    i17 = jVar.r;
                                    jVar.r = i17 + 1;
                                    if (i17 == i20) {
                                        jVar.b = 6;
                                        jVar.Y = jVar.Q;
                                        jVar.X = 0;
                                        jVar.a = 12;
                                    }
                                }
                            } else {
                                int i212 = jVar.r;
                                i6 = bArr[(i212 - 1) & i20] & UByte.MAX_VALUE;
                                i7 = bArr[(i212 - 2) & i20] & UByte.MAX_VALUE;
                                while (jVar.x < jVar.y) {
                                    a.f(aVar);
                                    if (jVar.n[0] == 0) {
                                        d(jVar);
                                    }
                                    byte[] bArr4 = jVar.A;
                                    int i213 = jVar.B;
                                    int[] iArr11 = c.a;
                                    int i214 = bArr4[i213 + (iArr11[jVar.E + i7] | iArr11[jVar.D + i6])] & UByte.MAX_VALUE;
                                    int[] iArr12 = jVar.n;
                                    iArr12[0] = iArr12[0] - 1;
                                    a.b(aVar);
                                    g gVar3 = jVar.k;
                                    iB = b(gVar3.b, gVar3.c[i214], aVar);
                                    i8 = jVar.r;
                                    bArr[i8] = (byte) iB;
                                    jVar.x++;
                                    jVar.r = i8 + 1;
                                    if (i8 == i20) {
                                        jVar.b = 6;
                                        jVar.Y = jVar.Q;
                                        jVar.X = 0;
                                        jVar.a = 12;
                                    } else {
                                        int i215 = i6;
                                        i6 = iB;
                                        i7 = i215;
                                    }
                                }
                            }
                            if (jVar.a != 6) {
                                continue;
                            } else {
                                jVar.g -= jVar.y;
                                if (jVar.g <= 0) {
                                    jVar.a = 3;
                                } else {
                                    if (jVar.G < 0) {
                                        a.f(aVar);
                                        if (jVar.n[2] == 0) {
                                            c(jVar);
                                        }
                                        int[] iArr13 = jVar.n;
                                        iArr13[2] = iArr13[2] - 1;
                                        a.b(aVar);
                                        g gVar4 = jVar.m;
                                        int[] iArr14 = gVar4.b;
                                        int[] iArr15 = gVar4.c;
                                        byte[] bArr5 = jVar.H;
                                        int i216 = jVar.C;
                                        i13 = jVar.M;
                                        if (i13 > 4) {
                                            i14 = 3;
                                        } else {
                                            i14 = i13 - 2;
                                        }
                                        jVar.G = b(iArr14, iArr15[bArr5[i216 + i14] & UByte.MAX_VALUE], aVar);
                                        i15 = jVar.G;
                                        i16 = jVar.I;
                                        if (i15 >= i16) {
                                            jVar.G = i15 - i16;
                                            int i36 = jVar.G;
                                            int i37 = jVar.J & i36;
                                            jVar.G = i36 >>> jVar.K;
                                            int i38 = jVar.G;
                                            int i39 = (i38 >>> 1) + 1;
                                            jVar.G = i16 + i37 + ((((((i38 & 1) + 2) << i39) - 4) + a.a(aVar, i39)) << jVar.K);
                                        }
                                    }
                                    jVar.L = a(jVar.G, jVar.q, jVar.t);
                                    if (jVar.L < 0) {
                                        throw new b("Negative distance");
                                    }
                                    i9 = jVar.s;
                                    i10 = jVar.O;
                                    if (i9 != i10) {
                                        jVar.s = jVar.O;
                                    } else {
                                        jVar.s = jVar.O;
                                    }
                                    jVar.N = jVar.r;
                                    i11 = jVar.L;
                                    if (i11 > jVar.s) {
                                        jVar.a = 9;
                                    } else {
                                        if (jVar.G > 0) {
                                            int[] iArr16 = jVar.q;
                                            int i310 = jVar.t;
                                            iArr16[i310 & 3] = i11;
                                            jVar.t = i310 + 1;
                                        }
                                        if (jVar.M > jVar.g) {
                                            throw new b("Invalid backward reference");
                                        }
                                        jVar.x = 0;
                                        jVar.a = 7;
                                        int i311 = jVar.r;
                                        i = (i311 - jVar.L) & i20;
                                        i2 = jVar.M - jVar.x;
                                        if (i + i2 < i20) {
                                            while (true) {
                                                i3 = jVar.x;
                                                if (i3 < jVar.M) {
                                                    i4 = jVar.r;
                                                    bArr[i4] = bArr[(i4 - jVar.L) & i20];
                                                    jVar.g--;
                                                    jVar.x = i3 + 1;
                                                    jVar.r = i4 + 1;
                                                    if (i4 == i20) {
                                                        i5 = 7;
                                                        jVar.b = 7;
                                                        jVar.Y = jVar.Q;
                                                        jVar.X = 0;
                                                        jVar.a = 12;
                                                    }
                                                } else {
                                                    i5 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i3 = jVar.x;
                                                if (i3 < jVar.M) {
                                                    i4 = jVar.r;
                                                    bArr[i4] = bArr[(i4 - jVar.L) & i20];
                                                    jVar.g--;
                                                    jVar.x = i3 + 1;
                                                    jVar.r = i4 + 1;
                                                    if (i4 == i20) {
                                                        i5 = 7;
                                                        jVar.b = 7;
                                                        jVar.Y = jVar.Q;
                                                        jVar.X = 0;
                                                        jVar.a = 12;
                                                    }
                                                } else {
                                                    i5 = 7;
                                                }
                                            }
                                        }
                                        if (jVar.a == i5) {
                                            jVar.a = 3;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 4:
                        while (jVar.g > 0) {
                            a.f(aVar);
                            a.a(aVar, 8);
                            jVar.g--;
                        }
                        jVar.a = 1;
                        break;
                    case 5:
                        a(jVar);
                        break;
                    case 6:
                        if (jVar.u) {
                            while (jVar.x < jVar.y) {
                                a.f(aVar);
                                if (jVar.n[0] == 0) {
                                    d(jVar);
                                }
                                int[] iArr17 = jVar.n;
                                iArr17[0] = iArr17[0] - 1;
                                a.b(aVar);
                                bArr[jVar.r] = (byte) b(jVar.k.b, jVar.w, aVar);
                                jVar.x++;
                                i17 = jVar.r;
                                jVar.r = i17 + 1;
                                if (i17 == i20) {
                                    jVar.b = 6;
                                    jVar.Y = jVar.Q;
                                    jVar.X = 0;
                                    jVar.a = 12;
                                }
                            }
                        } else {
                            int i217 = jVar.r;
                            i6 = bArr[(i217 - 1) & i20] & UByte.MAX_VALUE;
                            i7 = bArr[(i217 - 2) & i20] & UByte.MAX_VALUE;
                            while (jVar.x < jVar.y) {
                                a.f(aVar);
                                if (jVar.n[0] == 0) {
                                    d(jVar);
                                }
                                byte[] bArr6 = jVar.A;
                                int i218 = jVar.B;
                                int[] iArr18 = c.a;
                                int i219 = bArr6[i218 + (iArr18[jVar.E + i7] | iArr18[jVar.D + i6])] & UByte.MAX_VALUE;
                                int[] iArr19 = jVar.n;
                                iArr19[0] = iArr19[0] - 1;
                                a.b(aVar);
                                g gVar5 = jVar.k;
                                iB = b(gVar5.b, gVar5.c[i219], aVar);
                                i8 = jVar.r;
                                bArr[i8] = (byte) iB;
                                jVar.x++;
                                jVar.r = i8 + 1;
                                if (i8 == i20) {
                                    jVar.b = 6;
                                    jVar.Y = jVar.Q;
                                    jVar.X = 0;
                                    jVar.a = 12;
                                } else {
                                    int i2110 = i6;
                                    i6 = iB;
                                    i7 = i2110;
                                }
                            }
                        }
                        if (jVar.a != 6) {
                            continue;
                        } else {
                            jVar.g -= jVar.y;
                            if (jVar.g <= 0) {
                                jVar.a = 3;
                            } else {
                                if (jVar.G < 0) {
                                    a.f(aVar);
                                    if (jVar.n[2] == 0) {
                                        c(jVar);
                                    }
                                    int[] iArr110 = jVar.n;
                                    iArr110[2] = iArr110[2] - 1;
                                    a.b(aVar);
                                    g gVar6 = jVar.m;
                                    int[] iArr111 = gVar6.b;
                                    int[] iArr112 = gVar6.c;
                                    byte[] bArr7 = jVar.H;
                                    int i2111 = jVar.C;
                                    i13 = jVar.M;
                                    if (i13 > 4) {
                                        i14 = 3;
                                    } else {
                                        i14 = i13 - 2;
                                    }
                                    jVar.G = b(iArr111, iArr112[bArr7[i2111 + i14] & UByte.MAX_VALUE], aVar);
                                    i15 = jVar.G;
                                    i16 = jVar.I;
                                    if (i15 >= i16) {
                                        jVar.G = i15 - i16;
                                        int i312 = jVar.G;
                                        int i313 = jVar.J & i312;
                                        jVar.G = i312 >>> jVar.K;
                                        int i314 = jVar.G;
                                        int i315 = (i314 >>> 1) + 1;
                                        jVar.G = i16 + i313 + ((((((i314 & 1) + 2) << i315) - 4) + a.a(aVar, i315)) << jVar.K);
                                    }
                                }
                                jVar.L = a(jVar.G, jVar.q, jVar.t);
                                if (jVar.L < 0) {
                                    throw new b("Negative distance");
                                }
                                i9 = jVar.s;
                                i10 = jVar.O;
                                if (i9 != i10) {
                                    jVar.s = jVar.O;
                                } else {
                                    jVar.s = jVar.O;
                                }
                                jVar.N = jVar.r;
                                i11 = jVar.L;
                                if (i11 > jVar.s) {
                                    jVar.a = 9;
                                } else {
                                    if (jVar.G > 0) {
                                        int[] iArr113 = jVar.q;
                                        int i316 = jVar.t;
                                        iArr113[i316 & 3] = i11;
                                        jVar.t = i316 + 1;
                                    }
                                    if (jVar.M > jVar.g) {
                                        throw new b("Invalid backward reference");
                                    }
                                    jVar.x = 0;
                                    jVar.a = 7;
                                    int i317 = jVar.r;
                                    i = (i317 - jVar.L) & i20;
                                    i2 = jVar.M - jVar.x;
                                    if (i + i2 < i20) {
                                        while (true) {
                                            i3 = jVar.x;
                                            if (i3 < jVar.M) {
                                                i4 = jVar.r;
                                                bArr[i4] = bArr[(i4 - jVar.L) & i20];
                                                jVar.g--;
                                                jVar.x = i3 + 1;
                                                jVar.r = i4 + 1;
                                                if (i4 == i20) {
                                                    i5 = 7;
                                                    jVar.b = 7;
                                                    jVar.Y = jVar.Q;
                                                    jVar.X = 0;
                                                    jVar.a = 12;
                                                }
                                            } else {
                                                i5 = 7;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i3 = jVar.x;
                                            if (i3 < jVar.M) {
                                                i4 = jVar.r;
                                                bArr[i4] = bArr[(i4 - jVar.L) & i20];
                                                jVar.g--;
                                                jVar.x = i3 + 1;
                                                jVar.r = i4 + 1;
                                                if (i4 == i20) {
                                                    i5 = 7;
                                                    jVar.b = 7;
                                                    jVar.Y = jVar.Q;
                                                    jVar.X = 0;
                                                    jVar.a = 12;
                                                }
                                            } else {
                                                i5 = 7;
                                            }
                                        }
                                    }
                                    if (jVar.a == i5) {
                                        jVar.a = 3;
                                    }
                                }
                            }
                        }
                        break;
                    case 7:
                        int i318 = jVar.r;
                        i = (i318 - jVar.L) & i20;
                        i2 = jVar.M - jVar.x;
                        if (i + i2 < i20) {
                            while (true) {
                                i3 = jVar.x;
                                if (i3 < jVar.M) {
                                    i4 = jVar.r;
                                    bArr[i4] = bArr[(i4 - jVar.L) & i20];
                                    jVar.g--;
                                    jVar.x = i3 + 1;
                                    jVar.r = i4 + 1;
                                    if (i4 == i20) {
                                        i5 = 7;
                                        jVar.b = 7;
                                        jVar.Y = jVar.Q;
                                        jVar.X = 0;
                                        jVar.a = 12;
                                    }
                                } else {
                                    i5 = 7;
                                }
                            }
                        } else {
                            while (true) {
                                i3 = jVar.x;
                                if (i3 < jVar.M) {
                                    i4 = jVar.r;
                                    bArr[i4] = bArr[(i4 - jVar.L) & i20];
                                    jVar.g--;
                                    jVar.x = i3 + 1;
                                    jVar.r = i4 + 1;
                                    if (i4 == i20) {
                                        i5 = 7;
                                        jVar.b = 7;
                                        jVar.Y = jVar.Q;
                                        jVar.X = 0;
                                        jVar.a = 12;
                                    }
                                } else {
                                    i5 = 7;
                                }
                            }
                        }
                        if (jVar.a == i5) {
                            jVar.a = 3;
                        }
                        break;
                    case 8:
                        int i40 = jVar.Q;
                        System.arraycopy(bArr, i40, bArr, 0, jVar.N - i40);
                        jVar.a = 3;
                        break;
                    case 9:
                        int i41 = jVar.M;
                        if (i41 < 4 || i41 > 24) {
                            throw new b("Invalid backward reference");
                        }
                        int i42 = e.a[i41];
                        int i43 = (jVar.L - jVar.s) - 1;
                        int i44 = e.b[i41];
                        int i45 = ((1 << i44) - 1) & i43;
                        int i46 = i43 >>> i44;
                        int i47 = i42 + (i45 * i41);
                        if (i46 >= k.d.length) {
                            throw new b("Invalid backward reference");
                        }
                        int iA = k.a(bArr, jVar.N, e.a(), i47, jVar.M, k.d[i46]);
                        jVar.N += iA;
                        jVar.r += iA;
                        jVar.g -= iA;
                        int i48 = jVar.N;
                        int i49 = jVar.Q;
                        if (i48 < i49) {
                            jVar.a = 3;
                        } else {
                            jVar.b = 8;
                            jVar.Y = i49;
                            jVar.X = 0;
                            jVar.a = 12;
                        }
                        break;
                        break;
                    default:
                        throw new b("Unexpected state " + jVar.a);
                }
            } else {
                if (!i(jVar)) {
                    return;
                }
                int i50 = jVar.r;
                int i51 = jVar.O;
                if (i50 >= i51) {
                    jVar.s = i51;
                }
                jVar.r &= i20;
                jVar.a = jVar.b;
            }
        }
    }

    private static void f(j jVar) {
        int i;
        int i2 = jVar.P;
        long j = i2;
        long j2 = jVar.R;
        if (j > j2) {
            while (true) {
                int i3 = i2 >> 1;
                if (i3 <= ((int) j2) + jVar.S.length) {
                    break;
                } else {
                    i2 = i3;
                }
            }
            if (!jVar.h && i2 < 16384 && jVar.P >= 16384) {
                i2 = 16384;
            }
        }
        int i4 = jVar.Q;
        if (i2 <= i4) {
            return;
        }
        byte[] bArr = new byte[i2 + 37];
        byte[] bArr2 = jVar.d;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, 0, i4);
        } else {
            byte[] bArr3 = jVar.S;
            if (bArr3.length != 0) {
                int length = bArr3.length;
                int i5 = jVar.O;
                if (length > i5) {
                    i = length - i5;
                    length = i5;
                } else {
                    i = 0;
                }
                System.arraycopy(jVar.S, i, bArr, 0, length);
                jVar.r = length;
                jVar.T = length;
            }
        }
        jVar.d = bArr;
        jVar.Q = i2;
    }

    private static void g(j jVar) {
        int[] iArr;
        int i;
        a aVar = jVar.c;
        for (int i2 = 0; i2 < 3; i2++) {
            jVar.o[i2] = a(aVar) + 1;
            jVar.n[i2] = 268435456;
            int i3 = jVar.o[i2];
            if (i3 > 1) {
                int i4 = i2 * 1080;
                a(i3 + 2, jVar.e, i4, aVar);
                a(26, jVar.f, i4, aVar);
                jVar.n[i2] = a(jVar.f, i4, aVar);
            }
        }
        a.f(aVar);
        jVar.K = a.a(aVar, 2);
        int iA = a.a(aVar, 4);
        int i5 = jVar.K;
        jVar.I = (iA << i5) + 16;
        jVar.J = (1 << i5) - 1;
        int i6 = jVar.I + (48 << i5);
        jVar.z = new byte[jVar.o[0]];
        int i7 = 0;
        while (true) {
            iArr = jVar.o;
            i = iArr[0];
            if (i7 >= i) {
                break;
            }
            int iMin = Math.min(i7 + 96, i);
            while (i7 < iMin) {
                jVar.z[i7] = (byte) (a.a(aVar, 2) << 1);
                i7++;
            }
            a.f(aVar);
        }
        jVar.A = new byte[i << 6];
        int iA2 = a(iArr[0] << 6, jVar.A, aVar);
        jVar.u = true;
        for (int i8 = 0; i8 < (jVar.o[0] << 6); i8++) {
            if (jVar.A[i8] != (i8 >> 6)) {
                jVar.u = false;
                break;
            }
        }
        int[] iArr2 = jVar.o;
        jVar.H = new byte[iArr2[2] << 2];
        int iA3 = a(iArr2[2] << 2, jVar.H, aVar);
        g.a(jVar.k, 256, iA2);
        g.a(jVar.l, TypedValues.TransitionType.TYPE_AUTO_TRANSITION, jVar.o[1]);
        g.a(jVar.m, i6, iA3);
        g.a(jVar.k, aVar);
        g.a(jVar.l, aVar);
        g.a(jVar.m, aVar);
        jVar.B = 0;
        jVar.C = 0;
        int[] iArr3 = c.b;
        byte[] bArr = jVar.z;
        jVar.D = iArr3[bArr[0]];
        jVar.E = iArr3[bArr[0] + 1];
        jVar.v = 0;
        jVar.w = jVar.k.c[0];
        jVar.F = jVar.l.c[0];
        int[] iArr4 = jVar.p;
        iArr4[4] = 1;
        iArr4[2] = 1;
        iArr4[0] = 1;
        iArr4[5] = 0;
        iArr4[3] = 0;
        iArr4[1] = 0;
    }

    private static void h(j jVar) {
        a aVar = jVar.c;
        if (jVar.h) {
            jVar.b = 10;
            jVar.Y = jVar.r;
            jVar.X = 0;
            jVar.a = 12;
            return;
        }
        g gVar = jVar.k;
        gVar.b = null;
        gVar.c = null;
        g gVar2 = jVar.l;
        gVar2.b = null;
        gVar2.c = null;
        g gVar3 = jVar.m;
        gVar3.b = null;
        gVar3.c = null;
        a.f(aVar);
        a(aVar, jVar);
        if (jVar.g != 0 || jVar.j) {
            if (jVar.i || jVar.j) {
                a.d(aVar);
                jVar.a = jVar.j ? 4 : 5;
            } else {
                jVar.a = 2;
            }
            if (jVar.j) {
                return;
            }
            jVar.R += (long) jVar.g;
            if (jVar.Q < jVar.P) {
                f(jVar);
            }
        }
    }

    private static boolean i(j jVar) {
        int i = jVar.T;
        if (i != 0) {
            jVar.X += i;
            jVar.T = 0;
        }
        int iMin = Math.min(jVar.V - jVar.W, jVar.Y - jVar.X);
        if (iMin != 0) {
            System.arraycopy(jVar.d, jVar.X, jVar.Z, jVar.U + jVar.W, iMin);
            jVar.W += iMin;
            jVar.X += iMin;
        }
        return jVar.W < jVar.V;
    }

    private static void a(a aVar, j jVar) {
        jVar.h = a.a(aVar, 1) == 1;
        jVar.g = 0;
        jVar.i = false;
        jVar.j = false;
        if (!jVar.h || a.a(aVar, 1) == 0) {
            int iA = a.a(aVar, 2) + 4;
            if (iA == 7) {
                jVar.j = true;
                if (a.a(aVar, 1) == 0) {
                    int iA2 = a.a(aVar, 2);
                    if (iA2 == 0) {
                        return;
                    }
                    for (int i = 0; i < iA2; i++) {
                        int iA3 = a.a(aVar, 8);
                        if (iA3 == 0 && i + 1 == iA2 && iA2 > 1) {
                            throw new b("Exuberant nibble");
                        }
                        jVar.g = (iA3 << (i * 8)) | jVar.g;
                    }
                } else {
                    throw new b("Corrupted reserved bit");
                }
            } else {
                for (int i2 = 0; i2 < iA; i2++) {
                    int iA4 = a.a(aVar, 4);
                    if (iA4 == 0 && i2 + 1 == iA && iA > 4) {
                        throw new b("Exuberant nibble");
                    }
                    jVar.g = (iA4 << (i2 * 4)) | jVar.g;
                }
            }
            jVar.g++;
            if (jVar.h) {
                return;
            }
            jVar.i = a.a(aVar, 1) == 1;
        }
    }

    private static void b(j jVar) {
        a(jVar, 1);
        jVar.F = jVar.l.c[jVar.p[3]];
    }

    private static int a(int[] iArr, int i, a aVar) {
        a.b(aVar);
        int iB = b(iArr, i, aVar);
        return i.a[iB] + a.a(aVar, i.b[iB]);
    }

    private static int a(int i, int[] iArr, int i2) {
        return i < 16 ? iArr[(i2 + b[i]) & 3] + c[i] : i - 15;
    }

    private static void a(int[] iArr, int i) {
        int i2 = iArr[i];
        while (i > 0) {
            iArr[i] = iArr[i - 1];
            i--;
        }
        iArr[0] = i2;
    }

    private static void a(byte[] bArr, int i) {
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = bArr[i3] & UByte.MAX_VALUE;
            bArr[i3] = (byte) iArr[i4];
            if (i4 != 0) {
                a(iArr, i4);
            }
        }
    }

    private static void a(int[] iArr, int i, int[] iArr2, a aVar) {
        int i2;
        int[] iArr3 = new int[32];
        f.a(iArr3, 0, 5, iArr, 18);
        int i3 = 8;
        int i4 = 0;
        int i5 = 32768;
        int i6 = 0;
        loop0: while (true) {
            int i7 = 0;
            while (true) {
                if (i4 >= i || i5 <= 0) {
                    break loop0;
                }
                a.f(aVar);
                a.b(aVar);
                long j = aVar.f;
                int i8 = aVar.g;
                int i9 = ((int) (j >>> i8)) & 31;
                aVar.g = i8 + (iArr3[i9] >> 16);
                i2 = iArr3[i9] & 65535;
                if (i2 < 16) {
                    break;
                }
                int i10 = i2 - 14;
                int i11 = i2 == 16 ? i3 : 0;
                if (i6 != i11) {
                    i6 = i11;
                    i7 = 0;
                }
                int iA = (i7 > 0 ? (i7 - 2) << i10 : i7) + a.a(aVar, i10) + 3;
                int i12 = iA - i7;
                if (i4 + i12 > i) {
                    throw new b("symbol + repeatDelta > numSymbols");
                }
                int i13 = 0;
                while (i13 < i12) {
                    iArr2[i4] = i6;
                    i13++;
                    i4++;
                }
                if (i6 != 0) {
                    i5 -= i12 << (15 - i6);
                }
                i7 = iA;
            }
            i4++;
            iArr2[i4] = i2;
            if (i2 != 0) {
                i5 -= 32768 >> i2;
                i3 = i2;
            }
        }
        if (i5 == 0) {
            l.a(iArr2, i4, i - i4);
            return;
        }
        throw new b("Unused space");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    static void a(int i, int[] iArr, int i2, a aVar) {
        int i3;
        int i4;
        int i5;
        a.f(aVar);
        int[] iArr2 = new int[i];
        int iA = a.a(aVar, 2);
        boolean z = false;
        if (iA == 1) {
            int i6 = i - 1;
            int[] iArr3 = new int[4];
            int iA2 = a.a(aVar, 2) + 1;
            int i7 = 0;
            while (i6 != 0) {
                i6 >>= 1;
                i7++;
            }
            for (int i8 = 0; i8 < iA2; i8++) {
                int iA3 = a.a(aVar, i7) % i;
                iArr3[i8] = iA3;
                iArr2[iA3] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (iA2 == 1) {
                z = true;
            } else if (iA2 == 2) {
                int i9 = iArr3[0];
                int i10 = iArr3[1];
                z = i9 != i10;
                iArr2[i10] = 1;
            } else if (iA2 != 3) {
                int i11 = iArr3[0];
                int i12 = iArr3[1];
                boolean z2 = (i11 == i12 || i11 == (i4 = iArr3[2]) || i11 == (i5 = iArr3[3]) || i12 == i4 || i12 == i5 || i4 == i5) ? false : true;
                if (a.a(aVar, 1) == 1) {
                    iArr2[iArr3[2]] = 3;
                    iArr2[iArr3[3]] = 3;
                } else {
                    iArr2[iArr3[0]] = 2;
                }
                z = z2;
            } else {
                int i13 = iArr3[0];
                int i14 = iArr3[1];
                if (i13 != i14 && i13 != (i3 = iArr3[2]) && i14 != i3) {
                    z = true;
                }
            }
        } else {
            int[] iArr4 = new int[18];
            int i15 = 32;
            int i16 = 0;
            while (iA < 18 && i15 > 0) {
                int i17 = a[iA];
                a.b(aVar);
                long j = aVar.f;
                int i18 = aVar.g;
                int i19 = ((int) (j >>> i18)) & 15;
                int[] iArr5 = d;
                aVar.g = i18 + (iArr5[i19] >> 16);
                int i20 = iArr5[i19] & 65535;
                iArr4[i17] = i20;
                if (i20 != 0) {
                    i15 -= 32 >> i20;
                    i16++;
                }
                iA++;
            }
            z = i16 == 1 || i15 == 0;
            a(iArr4, i, iArr2, aVar);
        }
        if (z) {
            f.a(iArr, i2, 8, iArr2, i);
            return;
        }
        throw new b("Can't readHuffmanCode");
    }

    private static int a(int i, byte[] bArr, a aVar) {
        a.f(aVar);
        int iA = a(aVar) + 1;
        if (iA == 1) {
            l.a(bArr, 0, i);
            return iA;
        }
        int iA2 = a.a(aVar, 1) == 1 ? a.a(aVar, 4) + 1 : 0;
        int[] iArr = new int[1080];
        a(iA + iA2, iArr, 0, aVar);
        int i2 = 0;
        while (i2 < i) {
            a.f(aVar);
            a.b(aVar);
            int iB = b(iArr, 0, aVar);
            if (iB == 0) {
                bArr[i2] = 0;
            } else if (iB <= iA2) {
                for (int iA3 = (1 << iB) + a.a(aVar, iB); iA3 != 0; iA3--) {
                    if (i2 < i) {
                        bArr[i2] = 0;
                        i2++;
                    } else {
                        throw new b("Corrupted context map");
                    }
                }
            } else {
                bArr[i2] = (byte) (iB - iA2);
            }
            i2++;
        }
        if (a.a(aVar, 1) == 1) {
            a(bArr, i);
        }
        return iA;
    }

    private static void a(j jVar, int i) {
        int i2;
        a aVar = jVar.c;
        int[] iArr = jVar.p;
        int i3 = i * 2;
        a.b(aVar);
        int i4 = i * 1080;
        int iB = b(jVar.e, i4, aVar);
        jVar.n[i] = a(jVar.f, i4, aVar);
        if (iB == 1) {
            i2 = iArr[i3 + 1] + 1;
        } else {
            i2 = iB == 0 ? iArr[i3] : iB - 2;
        }
        int i5 = jVar.o[i];
        if (i2 >= i5) {
            i2 -= i5;
        }
        int i6 = i3 + 1;
        iArr[i3] = iArr[i6];
        iArr[i6] = i2;
    }

    private static void a(j jVar) {
        a aVar = jVar.c;
        byte[] bArr = jVar.d;
        int i = jVar.g;
        if (i <= 0) {
            a.g(aVar);
            jVar.a = 1;
            return;
        }
        int iMin = Math.min(jVar.Q - jVar.r, i);
        a.a(aVar, bArr, jVar.r, iMin);
        jVar.g -= iMin;
        jVar.r += iMin;
        int i2 = jVar.r;
        int i3 = jVar.Q;
        if (i2 == i3) {
            jVar.b = 5;
            jVar.Y = i3;
            jVar.X = 0;
            jVar.a = 12;
            return;
        }
        a.g(aVar);
        jVar.a = 1;
    }

    static void a(j jVar, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        jVar.S = bArr;
    }
}
