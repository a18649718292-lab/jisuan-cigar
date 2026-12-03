package com.huawei.hms.scankit.p;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class r1 {
    private static final char[] a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    private static final char[] b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    private static final BigInteger[] c;

    private enum a {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(bigIntegerValueOf);
            i++;
        }
    }

    private static boolean a(int i) {
        return i == 901 || i == 924 || i == 902 || i == 928 || i == 923 || i == 922;
    }

    private static a[] f(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        a aVar3;
        int i = iArr2[1];
        if (i < 29) {
            iArr2[2] = a[i];
        } else {
            if (i == 29 || i == 900) {
                aVar3 = a.ALPHA;
            } else if (i == 913) {
                sb.append((char) iArr[iArr2[0]]);
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
            return new a[]{aVar3, aVar2};
        }
        aVar3 = aVar2;
        return new a[]{aVar3, aVar2};
    }

    private static a[] b(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        a aVar3;
        int i = iArr2[1];
        if (i < 26) {
            iArr2[2] = (char) (i + 65);
        } else {
            if (i == 26) {
                iArr2[2] = 32;
            } else if (i == 900) {
                aVar3 = a.ALPHA;
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
            return new a[]{aVar3, aVar2};
        }
        aVar3 = aVar2;
        return new a[]{aVar3, aVar2};
    }

    private static a[] e(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        int i = iArr2[1];
        if (i < 29) {
            iArr2[2] = a[i];
        } else if (i == 29 || i == 900) {
            aVar = a.ALPHA;
        } else if (i == 913) {
            sb.append((char) iArr[iArr2[0]]);
        } else {
            throw com.huawei.hms.scankit.p.a.a();
        }
        return new a[]{aVar, aVar2};
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    private static a[] d(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        int i = iArr2[1];
        if (i < 25) {
            iArr2[2] = b[i];
        } else if (i == 900) {
            aVar = a.ALPHA;
        } else if (i != 913) {
            switch (i) {
                case 25:
                    aVar = a.PUNCT;
                    break;
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    aVar = a.LOWER;
                    break;
                case 28:
                    aVar = a.ALPHA;
                    break;
                case 29:
                    aVar2 = aVar;
                    aVar = a.PUNCT_SHIFT;
                    break;
                default:
                    throw com.huawei.hms.scankit.p.a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new a[]{aVar, aVar2};
    }

    private static a[] c(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        a aVar3;
        int i = iArr2[1];
        if (i < 26) {
            iArr2[2] = (char) (i + 97);
        } else if (i == 900) {
            aVar = a.ALPHA;
        } else if (i != 913) {
            switch (i) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    aVar3 = a.ALPHA_SHIFT;
                    aVar2 = aVar;
                    aVar = aVar3;
                    break;
                case 28:
                    aVar = a.MIXED;
                    break;
                case 29:
                    aVar3 = a.PUNCT_SHIFT;
                    aVar2 = aVar;
                    aVar = aVar3;
                    break;
                default:
                    throw com.huawei.hms.scankit.p.a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new a[]{aVar, aVar2};
    }

    private static int a(int i, int[] iArr, Charset charset, int i2, StringBuilder sb) {
        int iA;
        int i3;
        int i4;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i5 = 0;
        long j = 0;
        boolean z = false;
        if (i == 901) {
            int[] iArr2 = new int[6];
            int i6 = i2 + 1;
            int i7 = iArr[i2];
            while (true) {
                i4 = iArr[0];
                if (i6 < i4 && !z) {
                    int i8 = i5 + 1;
                    iArr2[i5] = i7;
                    j = (j * 900) + ((long) i7);
                    int i9 = i6 + 1;
                    i7 = iArr[i6];
                    if (i7 != 928) {
                        switch (i7) {
                            case 900:
                            case 901:
                            case 902:
                                break;
                            default:
                                switch (i7) {
                                    case 922:
                                    case 923:
                                    case 924:
                                        break;
                                    default:
                                        if (i8 % 5 != 0 || i8 <= 0) {
                                            i6 = i9;
                                            i5 = i8;
                                        } else {
                                            for (int i10 = 0; i10 < 6; i10++) {
                                                byteArrayOutputStream.write((byte) (j >> ((5 - i10) * 8)));
                                            }
                                            j = 0;
                                            i6 = i9;
                                            i5 = 0;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    z = true;
                    i5 = i8;
                }
            }
            if (i6 == i4 && i7 < 900) {
                iArr2[i5] = i7;
                i5++;
            }
            for (i3 = 0; i3 < i5; i3++) {
                byteArrayOutputStream.write((byte) iArr2[i3]);
            }
            iA = i6;
        } else {
            iA = i == 924 ? a(i2, iArr, false, 0, 0L, byteArrayOutputStream) : i2;
        }
        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return iA;
    }

    private static int b(int[] iArr, int i, StringBuilder sb) throws com.huawei.hms.scankit.p.a {
        int i2 = (iArr[0] - i) * 2;
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        boolean z = false;
        int i3 = 0;
        while (i < iArr[0] && !z) {
            int i4 = i + 1;
            int i5 = iArr[i];
            if (i5 < 900) {
                iArr2[i3] = i5 / 30;
                iArr2[i3 + 1] = i5 % 30;
                i3 += 2;
            } else if (i5 == 900) {
                iArr2[i3] = 900;
                i3++;
            } else if (i5 == 913) {
                iArr2[i3] = 913;
                i += 2;
                iArr3[i3] = iArr[i4];
                i3++;
            } else {
                if (!a(i5)) {
                    throw com.huawei.hms.scankit.p.a.a();
                }
                z = true;
            }
            i = i4;
        }
        a(iArr2, iArr3, i3, sb);
        return i;
    }

    private static int a(int i, int[] iArr, boolean z, int i2, long j, ByteArrayOutputStream byteArrayOutputStream) throws com.huawei.hms.scankit.p.a {
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i4 < 900) {
                i2++;
                j = (j * 900) + ((long) i4);
                i = i3;
            } else {
                if (i4 != 928) {
                    switch (i4) {
                        default:
                            switch (i4) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    throw com.huawei.hms.scankit.p.a.a();
                            }
                        case 900:
                        case 901:
                        case 902:
                            z = true;
                            break;
                    }
                }
                z = true;
            }
            if (i2 % 5 == 0 && i2 > 0) {
                for (int i5 = 0; i5 < 6; i5++) {
                    byteArrayOutputStream.write((byte) (j >> ((5 - i5) * 8)));
                }
                j = 0;
                i2 = 0;
            }
        }
        return i;
    }

    private static a[] a(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        int i = iArr2[1];
        if (i < 26) {
            iArr2[2] = (char) (i + 65);
        } else if (i == 900) {
            aVar = a.ALPHA;
        } else if (i != 913) {
            switch (i) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    aVar = a.LOWER;
                    break;
                case 28:
                    aVar = a.MIXED;
                    break;
                case 29:
                    aVar2 = aVar;
                    aVar = a.PUNCT_SHIFT;
                    break;
                default:
                    throw com.huawei.hms.scankit.p.a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new a[]{aVar, aVar2};
    }

    static x1 a(int[] iArr, String str, Map map) throws com.huawei.hms.scankit.p.a {
        int i;
        int iA;
        StringBuilder sb = new StringBuilder(iArr.length * 2);
        Charset charset = StandardCharsets.ISO_8859_1;
        int i2 = iArr[1];
        s5 s5Var = new s5();
        Charset charsetForName = charset;
        int i3 = i2;
        int i4 = 2;
        while (true) {
            int i5 = iArr[0];
            if (i4 > i5 || (i4 == i5 && sb.length() > 0)) {
                break;
            }
            if (i3 == 927) {
                iA = i4 + 1;
                charsetForName = Charset.forName(o0.a(iArr[i4]).name());
            } else {
                iA = a(sb, i3, iArr, i4, charsetForName, s5Var);
            }
            if (iA < iArr.length) {
                i4 = iA + 1;
                i3 = iArr[iA];
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (sb.length() != 0) {
            if (charsetForName == StandardCharsets.ISO_8859_1) {
                int length = sb.length();
                byte[] bArr = new byte[length];
                for (i = 0; i < length; i++) {
                    bArr[i] = (byte) sb.charAt(i);
                }
                try {
                    x1 x1Var = new x1(null, new String(bArr, c7.a(bArr, map)), null, str);
                    x1Var.a(s5Var);
                    return x1Var;
                } catch (UnsupportedEncodingException unused) {
                    throw com.huawei.hms.scankit.p.a.a();
                }
            }
            x1 x1Var2 = new x1(null, sb.toString(), null, str);
            x1Var2.a(s5Var);
            return x1Var2;
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    static int a(int[] iArr, int i, s5 s5Var) throws com.huawei.hms.scankit.p.a {
        int i2 = 0;
        if (i + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            while (i2 < 2) {
                iArr2[i2] = iArr[i];
                i2++;
                i++;
            }
            try {
                s5Var.c(Integer.parseInt(a(iArr2, 2)));
                StringBuilder sb = new StringBuilder();
                int iB = b(iArr, i, sb);
                s5Var.b(sb.toString());
                int i3 = iArr[iB] == 923 ? iB + 1 : -1;
                a(iB, iArr, s5Var);
                if (i3 != -1) {
                    int i4 = iB - i3;
                    if (s5Var.a()) {
                        i4--;
                    }
                    s5Var.a(Arrays.copyOfRange(iArr, i3, i4 + i3));
                }
                return iB;
            } catch (Exception unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static int a(int[] iArr, int i, StringBuilder sb) throws com.huawei.hms.scankit.p.a {
        int[] iArr2 = new int[15];
        boolean z = false;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = iArr[0];
                if (i < i3 && !z) {
                    int i4 = i + 1;
                    int i5 = iArr[i];
                    if (i4 == i3) {
                        z = true;
                    }
                    if (i5 < 900) {
                        iArr2[i2] = i5;
                        i2++;
                        i = i4;
                    } else {
                        if (i5 != 900 && i5 != 901 && i5 != 928) {
                            switch (i5) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    throw com.huawei.hms.scankit.p.a.a();
                            }
                        }
                        z = true;
                    }
                    if (i2 % 15 == 0 || i5 == 902 || z) {
                        if (i2 > 0) {
                            break;
                        }
                    }
                }
            }
            sb.append(a(iArr2, i2));
        }
        return i;
    }

    private static int a(StringBuilder sb, int i, int[] iArr, int i2, Charset charset, s5 s5Var) throws com.huawei.hms.scankit.p.a {
        if (i == 913) {
            int i3 = i2 + 1;
            sb.append((char) iArr[i2]);
            return i3;
        }
        if (i != 928) {
            switch (i) {
                case 900:
                    return b(iArr, i2, sb);
                case 901:
                    break;
                case 902:
                    return a(iArr, i2, sb);
                default:
                    switch (i) {
                        case 922:
                        case 923:
                            throw com.huawei.hms.scankit.p.a.a();
                        case 924:
                            break;
                        case 925:
                            return i2 + 1;
                        case 926:
                            return i2 + 2;
                        default:
                            return b(iArr, i2 - 1, sb);
                    }
                    break;
            }
            return a(i, iArr, charset, i2, sb);
        }
        return a(iArr, i2, s5Var);
    }

    private static void a(int i, int[] iArr, s5 s5Var) throws com.huawei.hms.scankit.p.a {
        while (i < iArr[0]) {
            int i2 = iArr[i];
            if (i2 == 923) {
                int i3 = iArr[i + 1];
                if (i3 == 0) {
                    StringBuilder sb = new StringBuilder();
                    i = b(iArr, i + 2, sb);
                    s5Var.c(sb.toString());
                } else if (i3 == 3) {
                    StringBuilder sb2 = new StringBuilder();
                    i = b(iArr, i + 2, sb2);
                    s5Var.d(sb2.toString());
                } else if (i3 == 4) {
                    StringBuilder sb3 = new StringBuilder();
                    i = b(iArr, i + 2, sb3);
                    s5Var.a(sb3.toString());
                } else if (i3 == 1) {
                    StringBuilder sb4 = new StringBuilder();
                    i = a(iArr, i + 2, sb4);
                    s5Var.b(Integer.parseInt(sb4.toString()));
                } else if (i3 == 2) {
                    StringBuilder sb5 = new StringBuilder();
                    i = a(iArr, i + 2, sb5);
                    s5Var.b(Long.parseLong(sb5.toString()));
                } else if (i3 == 6) {
                    StringBuilder sb6 = new StringBuilder();
                    i = a(iArr, i + 2, sb6);
                    s5Var.a(Integer.parseInt(sb6.toString()));
                } else if (i3 == 5) {
                    StringBuilder sb7 = new StringBuilder();
                    i = a(iArr, i + 2, sb7);
                    s5Var.a(Long.parseLong(sb7.toString()));
                } else {
                    throw com.huawei.hms.scankit.p.a.a();
                }
            } else if (i2 == 922) {
                i++;
                s5Var.a(true);
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
    }

    private static void a(int[] iArr, int[] iArr2, int i, StringBuilder sb) throws com.huawei.hms.scankit.p.a {
        a aVar = a.ALPHA;
        a aVar2 = aVar;
        int i2 = 0;
        while (i2 < i) {
            int[] iArr3 = {i2, iArr[i2], 0};
            a[] aVarArrA = {aVar, aVar2};
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                aVarArrA = a(sb, iArr2, aVar, aVar2, iArr3);
            } else if (iOrdinal == 1) {
                aVarArrA = c(sb, iArr2, aVar, aVar2, iArr3);
            } else if (iOrdinal == 2) {
                aVarArrA = d(sb, iArr2, aVar, aVar2, iArr3);
            } else if (iOrdinal == 3) {
                aVarArrA = e(sb, iArr2, aVar, aVar2, iArr3);
            } else if (iOrdinal == 4) {
                aVarArrA = b(sb, iArr2, aVar, aVar2, iArr3);
            } else if (iOrdinal == 5) {
                aVarArrA = f(sb, iArr2, aVar, aVar2, iArr3);
            }
            aVar = aVarArrA[0];
            aVar2 = aVarArrA[1];
            int i3 = iArr3[0];
            char c2 = (char) iArr3[2];
            if (c2 != 0) {
                sb.append(c2);
            }
            i2 = i3 + 1;
        }
    }

    private static String a(int[] iArr, int i) throws com.huawei.hms.scankit.p.a {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigIntegerAdd = bigIntegerAdd.add(c[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw com.huawei.hms.scankit.p.a.a();
    }
}
