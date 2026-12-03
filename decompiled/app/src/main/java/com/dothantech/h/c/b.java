package com.dothantech.h.c;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Code128Writer.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends k {
    private static int[][] a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    @Override // com.dothantech.h.c.k
    public final boolean[] a(String str) {
        char cCharAt;
        int i;
        int i2;
        int iCharAt;
        int length = str.length();
        if (length < 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 0 and 80 characters, but got " + length);
        }
        int iA = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < ' ' || cCharAt2 > '~') {
                throw new IllegalArgumentException("Bad character in input: " + cCharAt2);
            }
        }
        int i4 = length + 1;
        int[] iArr = new int[i4];
        char[] cArr = new char[i4];
        if (this.c == null || !this.c.containsKey(com.dothantech.h.c.FORCE_CODE_SET)) {
            cCharAt = 0;
        } else {
            String str2 = (String) this.c.get(com.dothantech.h.c.FORCE_CODE_SET);
            if (TextUtils.isEmpty(str2)) {
                cCharAt = 0;
            } else {
                cCharAt = str2.charAt(0);
            }
        }
        char c = 'B';
        int i5 = 1;
        if (cCharAt == 'A' || cCharAt == 'B') {
            iArr[0] = 0;
            cArr[0] = cCharAt;
            i = 1;
        } else {
            i = 1;
            for (int i6 = 0; i6 < length; i6++) {
                char cCharAt3 = str.charAt(i6);
                char c2 = (cCharAt3 < '0' || cCharAt3 > '9') ? 'B' : 'C';
                if (i6 == 0) {
                    iArr[0] = 0;
                    cArr[0] = c2;
                } else {
                    if (cCharAt != c2) {
                        iArr[i] = i6;
                        cArr[i] = c2;
                        i++;
                    }
                }
                cCharAt = c2;
            }
        }
        iArr[i] = length;
        int i7 = i - 1;
        int i8 = length;
        while (i7 >= 0) {
            if (cArr[i7] == 'C') {
                int i9 = iArr[i7 + 1];
                int i10 = iArr[i7];
                int i11 = i9 - i10;
                if (i == i5) {
                    if ((i11 & 1) != 0) {
                        for (int i12 = i8 - i5; i12 > 0; i12--) {
                            cArr[i12] = 'C';
                        }
                        cArr[0] = 'B';
                        break;
                    }
                } else if (i11 < 4) {
                    cArr[i7] = 'B';
                } else if ((i11 & 1) != 0) {
                    if (i7 == 0) {
                        i8--;
                        cArr[i8] = 'B';
                    } else {
                        iArr[i7] = i10 + 1;
                        cArr[i10] = 'B';
                    }
                }
            }
            char c3 = cArr[i7];
            for (int i13 = iArr[i7]; i13 < i8; i13++) {
                cArr[i13] = c3;
            }
            i8 = iArr[i7];
            i7--;
            i5 = 1;
        }
        ArrayList<int[]> arrayList = new ArrayList();
        Boolean bool = Boolean.FALSE;
        if (this.c != null && this.c.containsKey(com.dothantech.h.c.READER_INIT) && (bool = (Boolean) this.c.get(com.dothantech.h.c.READER_INIT)) == null) {
            bool = Boolean.FALSE;
        }
        int size = 104;
        if (bool.booleanValue()) {
            char c4 = cArr[0];
            if (c4 == 'A') {
                arrayList.add(a[103]);
                arrayList.add(a[96]);
                size = 199;
                c = 'A';
            } else if (c4 != 'C') {
                arrayList.add(a[104]);
                arrayList.add(a[96]);
                size = 200;
            } else {
                arrayList.add(a[104]);
                arrayList.add(a[96]);
                arrayList.add(a[99]);
                size = 398;
                c = 'C';
            }
        } else {
            char c5 = cArr[0];
            if (c5 == 'A') {
                arrayList.add(a[103]);
                c = 'A';
                size = 103;
            } else if (c5 != 'C') {
                arrayList.add(a[104]);
            } else {
                size = 105;
                arrayList.add(a[105]);
                c = 'C';
            }
        }
        int i14 = 0;
        while (i14 < length) {
            char c6 = cArr[i14];
            if (c6 != c) {
                if (c6 == 'A') {
                    size += arrayList.size() * 101;
                    arrayList.add(a[101]);
                } else if (c6 != 'C') {
                    size += arrayList.size() * 100;
                    arrayList.add(a[100]);
                } else {
                    size += arrayList.size() * 99;
                    arrayList.add(a[99]);
                }
                c = c6;
            }
            if (c == 'C') {
                i2 = i14 + 2;
                iCharAt = Integer.parseInt(str.substring(i14, i2));
            } else {
                i2 = i14 + 1;
                iCharAt = str.charAt(i14) - ' ';
            }
            size += arrayList.size() * iCharAt;
            arrayList.add(a[iCharAt]);
            i14 = i2;
        }
        arrayList.add(a[size % 103]);
        arrayList.add(a[106]);
        int i15 = 0;
        for (int[] iArr2 : arrayList) {
            for (int i16 : iArr2) {
                i15 += i16;
            }
        }
        boolean[] zArr = new boolean[i15];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iA += a(zArr, iA, (int[]) it.next(), true);
        }
        return zArr;
    }

    @Override // com.dothantech.h.c.k
    public final com.dothantech.a.a.c.a b(String str) {
        return a(com.dothantech.h.a.CODE_128, str, 80, (g) new c(this), '?');
    }
}
