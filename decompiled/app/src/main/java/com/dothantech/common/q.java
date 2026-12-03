package com.dothantech.common;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: compiled from: DzEnum.java */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: compiled from: DzEnum.java */
    public interface a {
        int value();
    }

    public static <T extends Enum<T>> T a(T[] tArr, Object obj, T t) {
        if (obj != null && tArr != null && tArr.length > 0) {
            String strTrim = obj.toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                return t;
            }
            int i = 0;
            if (TextUtils.isDigitsOnly(strTrim)) {
                try {
                    int i2 = Integer.parseInt(strTrim);
                    if (tArr[0] instanceof a) {
                        int length = tArr.length;
                        while (i < length) {
                            T t2 = tArr[i];
                            if (i2 == ((a) t2).value()) {
                                return t2;
                            }
                            i++;
                        }
                    } else if (i2 >= 0 && i2 < tArr.length) {
                        return tArr[i2];
                    }
                } catch (Exception unused) {
                }
            } else {
                int length2 = tArr.length;
                while (i < length2) {
                    T t3 = tArr[i];
                    if (t3.name().compareToIgnoreCase(strTrim) == 0) {
                        return t3;
                    }
                    i++;
                }
            }
        }
        return t;
    }

    public static com.dothantech.h.a.b a(String str, com.dothantech.h.a aVar, int i, int i2, Map<com.dothantech.h.c, ?> map) {
        com.dothantech.h.b bVar;
        com.dothantech.h.b bVar2;
        String strA;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.dothantech.h.a.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + aVar);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
        }
        com.dothantech.h.b.a.l lVar = com.dothantech.h.b.a.l.FORCE_NONE;
        if (map != null) {
            com.dothantech.h.b.a.l lVar2 = (com.dothantech.h.b.a.l) map.get(com.dothantech.h.c.DATA_MATRIX_SHAPE);
            if (lVar2 != null) {
                lVar = lVar2;
            }
            bVar = (com.dothantech.h.b) map.get(com.dothantech.h.c.MIN_SIZE);
            if (bVar == null) {
                bVar = null;
            }
            bVar2 = (com.dothantech.h.b) map.get(com.dothantech.h.c.MAX_SIZE);
            if (bVar2 == null) {
                bVar2 = null;
            }
        } else {
            bVar = null;
            bVar2 = null;
        }
        if (map != null && map.containsKey(com.dothantech.h.c.DATA_MATRIX_COMPACT) && Boolean.parseBoolean(map.get(com.dothantech.h.c.DATA_MATRIX_COMPACT).toString())) {
            strA = com.dothantech.h.b.a.i.a(str, map.containsKey(com.dothantech.h.c.CHARACTER_SET) ? Charset.forName(map.get(com.dothantech.h.c.CHARACTER_SET).toString()) : null, map.containsKey(com.dothantech.h.c.GS1_FORMAT) && Boolean.parseBoolean(map.get(com.dothantech.h.c.GS1_FORMAT).toString()) ? 29 : -1, lVar);
        } else {
            strA = com.dothantech.h.b.a.a.a(str, lVar, bVar, bVar2, map != null && map.containsKey(com.dothantech.h.c.FORCE_C40) && Boolean.parseBoolean(map.get(com.dothantech.h.c.FORCE_C40).toString()));
        }
        com.dothantech.h.b.a.k kVarA = com.dothantech.h.b.a.k.a(strA.length(), lVar, bVar, bVar2);
        au auVar = new au(com.dothantech.h.b.a.h.a(strA, kVarA), kVarA.b(), kVarA.c());
        auVar.a();
        return a(auVar, kVarA, i, i2);
    }

    private static com.dothantech.h.a.b a(au auVar, com.dothantech.h.b.a.k kVar, int i, int i2) {
        com.dothantech.h.a.b bVar;
        int iB = kVar.b();
        int iC = kVar.c();
        com.dothantech.c.a aVar = new com.dothantech.c.a(kVar.d(), kVar.e());
        int i3 = 0;
        for (int i4 = 0; i4 < iC; i4++) {
            if (i4 % kVar.b == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < kVar.d(); i6++) {
                    aVar.a(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < iB; i8++) {
                if (i8 % kVar.a == 0) {
                    aVar.a(i7, i3, true);
                    i7++;
                }
                aVar.a(i7, i3, auVar.a(i8, i4));
                int i9 = i7 + 1;
                if (i8 % kVar.a == kVar.a - 1) {
                    aVar.a(i9, i3, i4 % 2 == 0);
                    i7 += 2;
                } else {
                    i7 = i9;
                }
            }
            int i10 = i3 + 1;
            if (i4 % kVar.b == kVar.b - 1) {
                int i11 = 0;
                for (int i12 = 0; i12 < kVar.d(); i12++) {
                    aVar.a(i11, i10, true);
                    i11++;
                }
                i3 += 2;
            } else {
                i3 = i10;
            }
        }
        int iE = aVar.e();
        int iD = aVar.d();
        int iMax = Math.max(i, iE);
        int iMax2 = Math.max(i2, iD);
        int iMin = Math.min(iMax / iE, iMax2 / iD);
        int i13 = (iMax - (iE * iMin)) / 2;
        int i14 = (iMax2 - (iD * iMin)) / 2;
        if (i2 < iD || i < iE) {
            bVar = new com.dothantech.h.a.b(iE, iD);
            i13 = 0;
            i14 = 0;
        } else {
            bVar = new com.dothantech.h.a.b(i, i2);
        }
        bVar.a();
        int i15 = 0;
        while (i15 < iD) {
            int i16 = i13;
            int i17 = 0;
            while (i17 < iE) {
                if (aVar.a(i17, i15) == 1) {
                    bVar.a(i16, i14, iMin, iMin);
                }
                i17++;
                i16 += iMin;
            }
            i15++;
            i14 += iMin;
        }
        return bVar;
    }
}
