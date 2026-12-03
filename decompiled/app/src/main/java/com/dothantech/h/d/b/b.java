package com.dothantech.h.d.b;

import android.util.Base64;
import androidx.core.view.PointerIconCompat;
import com.dothantech.h.g;
import com.dothantech.printer.ab;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.UByte;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    private static Charset b = StandardCharsets.ISO_8859_1;
    private static int[] c = {197, 257, 571, 991};

    /* JADX WARN: Code duplicated, block: B:164:0x030f  */
    public static ab a(String str, com.dothantech.h.d.a.a aVar, Map<com.dothantech.h.c, ?> map) throws g {
        com.dothantech.h.d.a.b bVar;
        com.dothantech.h.d.a.c cVarA;
        com.dothantech.h.d.a.c cVarB;
        com.dothantech.h.d.a.b bVar2;
        com.dothantech.h.a.a aVar2;
        com.dothantech.h.a.c cVarA2;
        com.dothantech.h.a.c cVarA3;
        com.dothantech.h.d.a.b bVarA;
        int iA;
        boolean z = map != null && map.containsKey(com.dothantech.h.c.GS1_FORMAT) && Boolean.parseBoolean(map.get(com.dothantech.h.c.GS1_FORMAT).toString());
        boolean z2 = map != null && map.containsKey(com.dothantech.h.c.QR_COMPACT) && Boolean.parseBoolean(map.get(com.dothantech.h.c.QR_COMPACT).toString());
        Charset charsetForName = b;
        boolean z3 = map != null && map.containsKey(com.dothantech.h.c.CHARACTER_SET);
        if (z3) {
            charsetForName = Charset.forName(map.get(com.dothantech.h.c.CHARACTER_SET).toString());
        }
        if (z2) {
            bVar2 = com.dothantech.h.d.a.b.BYTE;
            if (charsetForName.equals(b)) {
                charsetForName = null;
            }
            e.b bVarA2 = new e(str, charsetForName, z, aVar).a((com.dothantech.h.d.a.c) null);
            aVar2 = new com.dothantech.h.a.a();
            bVarA2.a(aVar2);
            cVarB = bVarA2.b();
        } else {
            if (com.dothantech.h.a.f.a.equals(charsetForName) && a(str)) {
                bVar = com.dothantech.h.d.a.b.KANJI;
            } else {
                int i = 0;
                boolean z4 = false;
                boolean z5 = false;
                while (true) {
                    if (i >= str.length()) {
                        if (!z4) {
                            if (z5) {
                                bVar = com.dothantech.h.d.a.b.NUMERIC;
                                break;
                            }
                            bVar = com.dothantech.h.d.a.b.BYTE;
                            break;
                        }
                        bVar = com.dothantech.h.d.a.b.ALPHANUMERIC;
                        break;
                    }
                    char cCharAt = str.charAt(i);
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        z5 = true;
                    } else {
                        if (a(cCharAt) == -1) {
                            bVar = com.dothantech.h.d.a.b.BYTE;
                            break;
                        }
                        z4 = true;
                    }
                    i++;
                }
            }
            if (map != null && map.containsKey(com.dothantech.h.c.QRCODE_MODE) && (bVarA = com.dothantech.h.d.a.b.a(Integer.parseInt(map.get(com.dothantech.h.c.QRCODE_MODE).toString()))) != null && bVarA.a() > bVar.a()) {
                bVar = bVarA;
            }
            com.dothantech.h.a.a aVar3 = new com.dothantech.h.a.a();
            if (z) {
                a(com.dothantech.h.d.a.b.FNC1_FIRST_POSITION, aVar3);
            }
            if (map != null && (map.containsKey(com.dothantech.h.c.DT_WATERMARK_MODE) || map.containsKey(com.dothantech.h.c.DT_WATERMARK_SEED))) {
                int iCurrentTimeMillis = !map.containsKey(com.dothantech.h.c.DT_WATERMARK_MODE) ? -1 : Integer.parseInt(map.get(com.dothantech.h.c.DT_WATERMARK_MODE).toString());
                if (iCurrentTimeMillis < 0 || iCurrentTimeMillis > 3) {
                    iCurrentTimeMillis = (int) (System.currentTimeMillis() & 3);
                }
                int i2 = 1048575 & (c[iCurrentTimeMillis & 3] + (!map.containsKey(com.dothantech.h.c.DT_WATERMARK_SEED) ? 0 : Integer.parseInt(map.get(com.dothantech.h.c.DT_WATERMARK_SEED).toString())));
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                for (int i3 = 0; i3 < bytes.length; i3++) {
                    i2 = i2 + (i2 >>> 5) + ((bytes[i3] & UByte.MAX_VALUE) * ((i3 & 2) == 0 ? 3 : 5)) + ((i3 & 1) == 0 ? 11 : 13);
                }
                int i4 = ((iCurrentTimeMillis & 3) << 10) | 53248 | (((i2 % PointerIconCompat.TYPE_ZOOM_OUT) + 3) & 1023);
                a(com.dothantech.h.d.a.b.STRUCTURED_APPEND, aVar3);
                aVar3.a(i4 >>> 8, 8);
                aVar3.a(i4 & 255, 8);
            }
            if (bVar == com.dothantech.h.d.a.b.BYTE) {
                if (!z3) {
                    int length = str.length();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            if (map != null && !b.equals(charsetForName) && map.containsKey(com.dothantech.h.c.ENCODING_SEGMENT) && ((Boolean) map.get(com.dothantech.h.c.ENCODING_SEGMENT)).booleanValue() && (cVarA2 = com.dothantech.h.a.c.a(charsetForName)) != null) {
                                a(cVarA2, aVar3);
                            }
                        } else {
                            char cCharAt2 = str.charAt(i5);
                            if ((' ' <= cCharAt2 && cCharAt2 <= '~') || cCharAt2 == '\r' || cCharAt2 == '\n') {
                                i5++;
                            } else {
                                charsetForName = StandardCharsets.UTF_8;
                                if ((map == null || !map.containsKey(com.dothantech.h.c.ENCODING_SEGMENT) || ((Boolean) map.get(com.dothantech.h.c.ENCODING_SEGMENT)).booleanValue()) && (cVarA3 = com.dothantech.h.a.c.a(charsetForName)) != null) {
                                    a(cVarA3, aVar3);
                                }
                            }
                        }
                    }
                } else if (map != null) {
                    a(cVarA2, aVar3);
                }
            }
            a(bVar, aVar3);
            com.dothantech.h.a.a aVar4 = new com.dothantech.h.a.a();
            a(str, bVar, aVar4, charsetForName);
            if (map != null && map.containsKey(com.dothantech.h.c.QRCODE_VERSION)) {
                cVarA = com.dothantech.h.d.a.c.a(Integer.parseInt(map.get(com.dothantech.h.c.QRCODE_VERSION).toString()));
                if (!a(a(bVar, aVar3, aVar4, cVarA), cVarA, aVar)) {
                    cVarA = a(aVar, bVar, aVar3, aVar4);
                }
            } else {
                cVarA = a(aVar, bVar, aVar3, aVar4);
            }
            com.dothantech.h.a.a aVar5 = new com.dothantech.h.a.a();
            aVar5.a(aVar3);
            int iB = bVar == com.dothantech.h.d.a.b.BYTE ? aVar4.b() : str.length();
            int iA2 = bVar.a(cVarA);
            int i6 = 1 << iA2;
            if (iB >= i6) {
                throw new g(iB + " is bigger than " + (i6 - 1));
            }
            aVar5.a(iB, iA2);
            aVar5.a(aVar4);
            cVarB = cVarA;
            bVar2 = bVar;
            aVar2 = aVar5;
        }
        com.dothantech.h.d.a.c.b bVarA3 = cVarB.a(aVar);
        int iB2 = cVarB.b() - bVarA3.c();
        a(iB2, aVar2);
        if (map != null && map.containsKey(com.dothantech.h.c.RAWBYTES)) {
            Object objDecode = map.get(com.dothantech.h.c.RAWBYTES);
            if (objDecode instanceof String) {
                objDecode = Base64.decode((String) objDecode, 1);
            }
            if (objDecode instanceof byte[]) {
                byte[] bArr = (byte[]) objDecode;
                if (bArr.length > 0) {
                    com.dothantech.h.a.a aVar6 = new com.dothantech.h.a.a();
                    aVar6.a(bArr);
                    com.dothantech.h.d.a.c cVarA4 = a(aVar6.a(), aVar);
                    com.dothantech.h.d.a.c.b bVarA4 = cVarA4.a(aVar);
                    int iB3 = cVarA4.b() - bVarA4.c();
                    if ((iB3 << 3) == aVar6.a()) {
                        aVar2 = aVar6;
                        cVarB = cVarA4;
                        bVarA3 = bVarA4;
                        iB2 = iB3;
                    }
                }
            }
        }
        com.dothantech.h.a.a aVarA = a(aVar2, cVarB.b(), iB2, bVarA3.b());
        ab abVar = new ab();
        abVar.a(aVar);
        abVar.a(bVar2);
        abVar.a(cVarB);
        int iC = cVarB.c();
        com.dothantech.c.a aVar7 = new com.dothantech.c.a(iC, iC);
        if (map == null || !map.containsKey(com.dothantech.h.c.QR_MASK_PATTERN)) {
            iA = -1;
        } else {
            iA = Integer.parseInt(map.get(com.dothantech.h.c.QR_MASK_PATTERN).toString());
            if (!ab.b(iA)) {
                iA = -1;
            }
        }
        if (iA == -1) {
            iA = a(aVarA, aVar, cVarB, aVar7);
        }
        abVar.a(iA);
        d.a(aVarA, aVar, cVarB, iA, aVar7);
        abVar.a(aVar7);
        return abVar;
    }

    private static com.dothantech.h.d.a.c a(com.dothantech.h.d.a.a aVar, com.dothantech.h.d.a.b bVar, com.dothantech.h.a.a aVar2, com.dothantech.h.a.a aVar3) {
        return a(a(bVar, aVar2, aVar3, a(a(bVar, aVar2, aVar3, com.dothantech.h.d.a.c.a(1)), aVar)), aVar);
    }

    private static int a(com.dothantech.h.d.a.b bVar, com.dothantech.h.a.a aVar, com.dothantech.h.a.a aVar2, com.dothantech.h.d.a.c cVar) {
        return aVar.a() + bVar.a(cVar) + aVar2.a();
    }

    static int a(int i) {
        if (i < 96) {
            return a[i];
        }
        return -1;
    }

    static boolean a(String str) {
        byte[] bytes = str.getBytes(com.dothantech.h.a.f.a);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & UByte.MAX_VALUE;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    private static int a(com.dothantech.h.a.a aVar, com.dothantech.h.d.a.a aVar2, com.dothantech.h.d.a.c cVar, com.dothantech.c.a aVar3) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            d.a(aVar, aVar2, cVar, i3, aVar3);
            int iA = a.a(aVar3);
            byte[][] bArrF = aVar3.f();
            int iE = aVar3.e();
            int iD = aVar3.d();
            int i4 = 0;
            for (int i5 = 0; i5 < iD - 1; i5++) {
                byte[] bArr = bArrF[i5];
                int i6 = 0;
                while (i6 < iE - 1) {
                    byte b2 = bArr[i6];
                    int i7 = i6 + 1;
                    if (b2 == bArr[i7]) {
                        byte[] bArr2 = bArrF[i5 + 1];
                        if (b2 == bArr2[i6] && b2 == bArr2[i7]) {
                            i4++;
                        }
                    }
                    i6 = i7;
                }
            }
            int iB = iA + (i4 * 3) + a.b(aVar3);
            byte[][] bArrF2 = aVar3.f();
            int iE2 = aVar3.e();
            int iD2 = aVar3.d();
            int i8 = 0;
            for (int i9 = 0; i9 < iD2; i9++) {
                byte[] bArr3 = bArrF2[i9];
                for (int i10 = 0; i10 < iE2; i10++) {
                    if (bArr3[i10] == 1) {
                        i8++;
                    }
                }
            }
            int iD3 = aVar3.d() * aVar3.e();
            int iAbs = iB + (((Math.abs((i8 << 1) - iD3) * 10) / iD3) * 10);
            if (iAbs < i) {
                i2 = i3;
                i = iAbs;
            }
        }
        return i2;
    }

    private static com.dothantech.h.d.a.c a(int i, com.dothantech.h.d.a.a aVar) throws g {
        for (int i2 = 1; i2 <= 40; i2++) {
            com.dothantech.h.d.a.c cVarA = com.dothantech.h.d.a.c.a(i2);
            if (a(i, cVarA, aVar)) {
                return cVarA;
            }
        }
        throw new g("Data too big");
    }

    static boolean a(int i, com.dothantech.h.d.a.c cVar, com.dothantech.h.d.a.a aVar) {
        return cVar.b() - cVar.a(aVar).c() >= (i + 7) / 8;
    }

    private static void a(int i, com.dothantech.h.a.a aVar) throws g {
        int i2 = i << 3;
        if (aVar.a() > i2) {
            throw new g("data bits cannot fit in the QR Code" + aVar.a() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && aVar.a() < i2; i3++) {
            aVar.a(false);
        }
        int iA = aVar.a() & 7;
        if (iA > 0) {
            while (iA < 8) {
                aVar.a(false);
                iA++;
            }
        }
        int iB = i - aVar.b();
        for (int i4 = 0; i4 < iB; i4++) {
            aVar.a((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.a() != i2) {
            throw new g("Bits size does not equal capacity");
        }
    }

    private static com.dothantech.h.a.a a(com.dothantech.h.a.a aVar, int i, int i2, int i3) throws g {
        int i4;
        if (aVar.b() != i2) {
            throw new g("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i3);
        int i5 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            if (i6 >= i3) {
                throw new g("Block ID too large");
            }
            int i7 = i % i3;
            int i8 = i3 - i7;
            int i9 = i / i3;
            int i10 = i9 + 1;
            int i11 = i2 / i3;
            int i12 = i11 + 1;
            int i13 = i9 - i11;
            int i14 = i10 - i12;
            if (i13 != i14) {
                throw new g("EC bytes mismatch");
            }
            if (i3 != i8 + i7) {
                throw new g("RS blocks mismatch");
            }
            if (i == ((i11 + i13) * i8) + ((i12 + i14) * i7)) {
                if (i6 < i8) {
                    i4 = 0;
                    iArr[0] = i11;
                    iArr2[0] = i13;
                } else {
                    i4 = 0;
                    iArr[0] = i12;
                    iArr2[0] = i14;
                }
                int i15 = iArr[i4];
                byte[] bArr = new byte[i15];
                aVar.a(i5 * 8, bArr, i4, i15);
                byte[] bArrA = a(bArr, iArr2[i4]);
                arrayList.add(new a(bArr, bArrA));
                iMax = Math.max(iMax, i15);
                iMax2 = Math.max(iMax2, bArrA.length);
                i5 += iArr[i4];
            } else {
                throw new g("Total bytes mismatch");
            }
        }
        if (i2 != i5) {
            throw new g("Data bytes does not match offset");
        }
        com.dothantech.h.a.a aVar2 = new com.dothantech.h.a.a();
        for (int i16 = 0; i16 < iMax; i16++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA2 = ((a) it.next()).a();
                if (i16 < bArrA2.length) {
                    aVar2.a(bArrA2[i16], 8);
                }
            }
        }
        for (int i17 = 0; i17 < iMax2; i17++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((a) it2.next()).b();
                if (i17 < bArrB.length) {
                    aVar2.a(bArrB[i17], 8);
                }
            }
        }
        if (i == aVar2.b()) {
            return aVar2;
        }
        throw new g("Interleaving error: " + i + " and " + aVar2.b() + " differ.");
    }

    private static byte[] a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & UByte.MAX_VALUE;
        }
        new com.dothantech.h.a.a.c(com.dothantech.h.a.a.a.a).a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    private static void a(com.dothantech.h.d.a.b bVar, com.dothantech.h.a.a aVar) {
        aVar.a(bVar.a(), 4);
    }

    static void a(String str, com.dothantech.h.d.a.b bVar, com.dothantech.h.a.a aVar, Charset charset) throws g {
        int i = c.a[bVar.ordinal()];
        if (i == 1) {
            a((CharSequence) str, aVar);
            return;
        }
        if (i == 2) {
            b(str, aVar);
            return;
        }
        if (i == 3) {
            a(str, aVar, charset);
        } else if (i == 4) {
            a(str, aVar);
        } else {
            throw new g("Invalid mode: " + bVar);
        }
    }

    private static void a(CharSequence charSequence, com.dothantech.h.a.a aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.a((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.a((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.a(iCharAt, 4);
                }
            }
        }
    }

    private static void b(CharSequence charSequence, com.dothantech.h.a.a aVar) throws g {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iA = a(charSequence.charAt(i));
            if (iA == -1) {
                throw new g();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iA2 = a(charSequence.charAt(i2));
                if (iA2 == -1) {
                    throw new g();
                }
                aVar.a((iA * 45) + iA2, 11);
                i += 2;
            } else {
                aVar.a(iA, 6);
                i = i2;
            }
        }
    }

    private static void a(String str, com.dothantech.h.a.a aVar, Charset charset) {
        for (byte b2 : str.getBytes(charset)) {
            aVar.a(b2, 8);
        }
    }

    private static void a(String str, com.dothantech.h.a.a aVar) throws g {
        int i;
        byte[] bytes = str.getBytes(com.dothantech.h.a.f.a);
        if (bytes.length % 2 != 0) {
            throw new g("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i2 = 0; i2 < length; i2 += 2) {
            int i3 = ((bytes[i2] & UByte.MAX_VALUE) << 8) | (bytes[i2 + 1] & UByte.MAX_VALUE);
            int i4 = 33088;
            if (i3 >= 33088 && i3 <= 40956) {
                i = i3 - i4;
            } else if (i3 < 57408 || i3 > 60351) {
                i = -1;
            } else {
                i4 = 49472;
                i = i3 - i4;
            }
            if (i == -1) {
                throw new g("Invalid byte sequence");
            }
            aVar.a(((i >> 8) * 192) + (i & 255), 13);
        }
    }

    private static void a(com.dothantech.h.a.c cVar, com.dothantech.h.a.a aVar) {
        aVar.a(com.dothantech.h.d.a.b.ECI.a(), 4);
        aVar.a(cVar.a(), 8);
    }
}
