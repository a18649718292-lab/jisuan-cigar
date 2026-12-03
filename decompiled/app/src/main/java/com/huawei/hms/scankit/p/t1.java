package com.huawei.hms.scankit.p;

import com.dothantech.data.DzTagObject;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.umeng.analytics.pro.bt;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t1 {
    private static final String[] b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    private static final String[] c = {"CTRL_PS", " ", bt.at, "b", bt.aD, "d", "e", "f", "g", bt.aE, bt.aA, "j", "k", "l", "m", "n", "o", bt.av, "q", "r", bt.az, bt.aG, bt.aF, bt.aC, "w", "x", "y", bt.aB, "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    private static final String[] d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", PolicyNetworkService.ProfileConstants.SEPARATOR, "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    private static final String[] e = {"", "\r", DzTagObject.XmlSerializerNewLine, ". ", ", ", ": ", "!", "\"", "#", "$", "%", ContainerUtils.FIELD_DELIMITER, "'", "(", ")", "*", "+", ",", com.huawei.hms.network.ai.a0.n, ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    private static final String[] f = {"CTRL_PS", " ", "0", "1", "2", com.huawei.hms.network.ai.b.q, "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};
    private g a;

    private enum a {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    private static int a(int i, boolean z) {
        return ((z ? 88 : 112) + (i * 16)) * i;
    }

    private boolean[] b(boolean[] zArr) throws com.huawei.hms.scankit.p.a {
        int i;
        o3 o3Var;
        g gVar = this.a;
        if (gVar != null) {
            if (gVar.f() <= 2) {
                o3Var = o3.j;
                i = 6;
            } else {
                i = 8;
                if (this.a.f() <= 8) {
                    o3Var = o3.n;
                } else if (this.a.f() <= 22) {
                    o3Var = o3.i;
                    i = 10;
                } else {
                    o3Var = o3.h;
                    i = 12;
                }
            }
            int iE = this.a.e();
            int length = zArr.length / i;
            if (length >= iE) {
                int length2 = zArr.length % i;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    iArr[i2] = a(zArr, length2, i);
                    i2++;
                    length2 += i;
                }
                try {
                    new p6(o3Var).a(iArr, length - iE);
                    return a(iE, i, iArr);
                } catch (com.huawei.hms.scankit.p.a e2) {
                    throw com.huawei.hms.scankit.p.a.a(e2.getMessage());
                }
            }
            throw com.huawei.hms.scankit.p.a.a();
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = a(zArr, i * 8);
        }
        return bArr;
    }

    public x1 a(g gVar, Map map) throws com.huawei.hms.scankit.p.a {
        this.a = gVar;
        boolean[] zArrB = b(a(gVar.a()));
        x1 x1Var = new x1(a(zArrB), a(zArrB, map), null, null);
        x1Var.a(zArrB.length);
        return x1Var;
    }

    private boolean[] a(int i, int i2, int[] iArr) throws com.huawei.hms.scankit.p.a {
        int i3 = 1 << i2;
        int i4 = i3 - 1;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = iArr[i6];
            if (i7 == 0 || i7 == i4) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            if (i7 == 1 || i7 == i3 - 2) {
                i5++;
            }
        }
        boolean[] zArr = new boolean[(i * i2) - i5];
        int i8 = 0;
        for (int i9 = 0; i9 < i; i9++) {
            int i10 = iArr[i9];
            if (i10 == 1 || i10 == i3 - 2) {
                Arrays.fill(zArr, i8, (i8 + i2) - 1, i10 > 1);
                i8 += i2 - 1;
            } else {
                int i11 = i2 - 1;
                while (i11 >= 0) {
                    int i12 = i8 + 1;
                    zArr[i8] = ((1 << i11) & i10) != 0;
                    i11--;
                    i8 = i12;
                }
            }
        }
        return zArr;
    }

    private static StringBuilder a(boolean[] zArr, a aVar, a aVar2) {
        int length = zArr.length;
        StringBuilder sb = new StringBuilder(20);
        int i = 0;
        while (i < length) {
            if (aVar2 != a.BINARY) {
                int i2 = aVar2 == a.DIGIT ? 4 : 5;
                if (length - i < i2) {
                    break;
                }
                int iA = a(zArr, i, i2);
                i += i2;
                String strA = a(aVar2, iA);
                if (strA.startsWith("CTRL_")) {
                    aVar = a(strA.charAt(5));
                    if (strA.charAt(6) != 'L') {
                        a aVar3 = aVar2;
                        aVar2 = aVar;
                        aVar = aVar3;
                    }
                } else {
                    sb.append(strA);
                }
                aVar2 = aVar;
            } else {
                if (length - i < 5) {
                    break;
                }
                int iA2 = a(zArr, i, 5);
                int i3 = i + 5;
                if (iA2 == 0) {
                    if (length - i3 < 11) {
                        break;
                    }
                    iA2 = a(zArr, i3, 11) + 31;
                    i3 = i + 16;
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= iA2) {
                        i = i3;
                        break;
                    }
                    if (length - i3 < 8) {
                        i = length;
                        break;
                    }
                    sb.append((char) a(zArr, i3, 8));
                    i3 += 8;
                    i4++;
                }
                aVar2 = aVar;
            }
        }
        return sb;
    }

    private boolean[] a(s sVar) {
        g gVar = this.a;
        boolean z = gVar != null && gVar.g();
        g gVar2 = this.a;
        int iF = gVar2 != null ? gVar2.f() : 0;
        int i = (z ? 11 : 14) + (iF * 4);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[a(iF, z)];
        int i2 = 2;
        if (z) {
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = (i6 / 15) + i6;
                iArr[(i4 - i6) - 1] = (i5 - i7) - 1;
                iArr[i4 + i6] = i7 + i5 + 1;
            }
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < iF) {
            int i10 = ((iF - i8) * 4) + (z ? 9 : 12);
            int i11 = i8 * 2;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 * 2;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = sVar.b(iArr[i16], iArr[i17]);
                    int i18 = i12 - i15;
                    zArr[(i10 * 2) + i9 + i14 + i15] = sVar.b(iArr[i17], iArr[i18]);
                    int i19 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = sVar.b(iArr[i18], iArr[i19]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = sVar.b(iArr[i19], iArr[i16]);
                    i15++;
                    z = z;
                    i2 = 2;
                }
                i13++;
                i2 = 2;
            }
            i9 += i10 * 8;
            i8++;
            i2 = 2;
        }
        return zArr;
    }

    private static String a(a aVar, int i) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return b[i];
        }
        if (iOrdinal == 1) {
            return c[i];
        }
        if (iOrdinal == 2) {
            return d[i];
        }
        if (iOrdinal == 3) {
            return f[i];
        }
        if (iOrdinal != 4) {
            throw new IllegalStateException("Bad table");
        }
        return e[i];
    }

    private static String a(boolean[] zArr, Map map) throws com.huawei.hms.scankit.p.a {
        a aVar = a.UPPER;
        StringBuilder sbA = a(zArr, aVar, aVar);
        int length = sbA.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) sbA.charAt(i);
        }
        try {
            return new String(bArr, c7.a(bArr, map));
        } catch (UnsupportedEncodingException unused) {
            throw com.huawei.hms.scankit.p.a.a();
        }
    }

    private static a a(char c2) {
        if (c2 == 'B') {
            return a.BINARY;
        }
        if (c2 == 'D') {
            return a.DIGIT;
        }
        if (c2 == 'P') {
            return a.PUNCT;
        }
        if (c2 == 'L') {
            return a.LOWER;
        }
        if (c2 != 'M') {
            return a.UPPER;
        }
        return a.MIXED;
    }

    private static byte a(boolean[] zArr, int i) {
        int iA;
        int length = zArr.length - i;
        if (length >= 8) {
            iA = a(zArr, i, 8);
        } else {
            iA = a(zArr, i, length) << (8 - length);
        }
        return (byte) iA;
    }

    private static int a(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }
}
