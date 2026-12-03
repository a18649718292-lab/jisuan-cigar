package com.dothantech.h.c;

import com.dothantech.common.ab;

/* JADX INFO: compiled from: ITFWriter.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends k {
    private static final int[] d = {1, 1, 1, 1};
    private static final int[] e = {2, 1, 1};
    static final int[][] a = {new int[]{1, 1, 2, 2, 1, 1}, new int[]{2, 1, 1, 1, 2, 1}, new int[]{1, 2, 1, 1, 2, 1}, new int[]{2, 2, 1, 1, 1, 1}, new int[]{1, 1, 2, 1, 2, 1}, new int[]{2, 1, 2, 1, 1, 1}, new int[]{1, 2, 2, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 1}, new int[]{2, 1, 1, 2, 1, 1}, new int[]{1, 2, 1, 2, 1, 1}};
    static final int[][] b = {new int[]{1, 1, 1, 1, 2, 1, 2, 1, 1, 1}, new int[]{2, 1, 1, 1, 1, 1, 1, 1, 2, 1}, new int[]{1, 1, 2, 1, 1, 1, 1, 1, 2, 1}, new int[]{2, 1, 2, 1, 1, 1, 1, 1, 1, 1}, new int[]{1, 1, 1, 1, 2, 1, 1, 1, 2, 1}, new int[]{2, 1, 1, 1, 2, 1, 1, 1, 1, 1}, new int[]{1, 1, 2, 1, 2, 1, 1, 1, 1, 1}, new int[]{1, 1, 1, 1, 1, 1, 2, 1, 2, 1}, new int[]{2, 1, 1, 1, 1, 1, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 1, 1, 2, 1, 1, 1}};
    private static int[][] f = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}};

    @Override // com.dothantech.h.c.k
    public boolean[] a(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The lenght of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        boolean[] zArr = new boolean[(length * 7) + 8];
        int iA = a(zArr, 0, d, true);
        for (int i = 0; i < length; i += 2) {
            int iDigit = Character.digit(str.charAt(i), 10);
            int iDigit2 = Character.digit(str.charAt(i + 1), 10);
            int[] iArr = new int[10];
            for (int i2 = 0; i2 < 5; i2++) {
                int i3 = i2 << 1;
                int[][] iArr2 = f;
                iArr[i3] = iArr2[iDigit][i2];
                iArr[i3 + 1] = iArr2[iDigit2][i2];
            }
            iA += a(zArr, iA, iArr, true);
        }
        a(zArr, iA, e, true);
        return zArr;
    }

    @Override // com.dothantech.h.c.k
    public com.dothantech.a.a.c.a b(String str) {
        com.dothantech.a.a.c.a aVarA = a(com.dothantech.h.a.ITF, str, 80, '0');
        if (aVarA.a.length() % 2 == 0) {
            return aVarA;
        }
        return new com.dothantech.a.a.c.a(aVarA, "0" + aVarA.a, true, false);
    }

    /* JADX INFO: compiled from: ITFWriter.java */
    public static class b extends j {
        @Override // com.dothantech.h.c.j, com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            com.dothantech.a.a.c.a aVar;
            com.dothantech.a.a.c.a aVarA = a(com.dothantech.h.a.ITF_14, str, 13, '0');
            String str2 = aVarA.a;
            if (str2.length() < 13) {
                String str3 = ab.a('0', 13 - str2.length()) + str2;
                try {
                    str3 = str3 + d(str3);
                } catch (com.dothantech.h.d unused) {
                }
                aVar = new com.dothantech.a.a.c.a(aVarA, str3, true, false);
            } else if (str2.length() == 13) {
                try {
                    str2 = str2 + d(str2);
                } catch (com.dothantech.h.d unused2) {
                }
                aVar = new com.dothantech.a.a.c.a(aVarA, str2, false, false);
            } else {
                if (str2.length() != 14) {
                    return aVarA;
                }
                try {
                    return d(str2.substring(0, 13)) != str2.charAt(13) ? new com.dothantech.a.a.c.a(aVarA, true) : aVarA;
                } catch (com.dothantech.h.d unused3) {
                    return aVarA;
                }
            }
            return aVar;
        }

        private static char d(String str) {
            return l.d(str);
        }
    }

    /* JADX INFO: compiled from: ITFWriter.java */
    public static class d extends j {
        private static final int[] d = {4, 1, 1, 1, 1, 1};
        private static final int[] e = {4, 1, 1, 1, 1};

        @Override // com.dothantech.h.c.j, com.dothantech.h.c.k
        public final boolean[] a(String str) {
            int length = str.length();
            boolean[] zArr = new boolean[(length * 8) + 17];
            int iA = a(zArr, 0, d, true);
            for (int i = 0; i < length; i++) {
                iA += a(zArr, iA, a[str.charAt(i) - '0'], true);
            }
            a(zArr, iA, e, true);
            return zArr;
        }

        @Override // com.dothantech.h.c.j, com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            return a(com.dothantech.h.a.MATRIX_25, str, 80, '0');
        }
    }

    /* JADX INFO: compiled from: ITFWriter.java */
    public static class c extends j {
        private static final int[] d = {2, 1, 2, 1, 1, 1};
        private static final int[] e = {2, 1, 1, 1, 2};

        @Override // com.dothantech.h.c.j, com.dothantech.h.c.k
        public final boolean[] a(String str) {
            int length = str.length();
            boolean[] zArr = new boolean[(length * 12) + 15];
            int iA = a(zArr, 0, d, true);
            for (int i = 0; i < length; i++) {
                iA += a(zArr, iA, b[str.charAt(i) - '0'], true);
            }
            a(zArr, iA, e, true);
            return zArr;
        }

        @Override // com.dothantech.h.c.j, com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            return a(com.dothantech.h.a.INDUSTRIAL_25, str, 45, '0');
        }
    }

    /* JADX INFO: compiled from: ITFWriter.java */
    public static class a extends j {
        @Override // com.dothantech.h.c.j, com.dothantech.h.c.k
        public final boolean[] a(String str) {
            int length = str.length();
            boolean[] zArr = new boolean[(length * 8) + 8];
            int iA = a(zArr, 0, j.d, true);
            for (int i = 0; i < length; i++) {
                iA += a(zArr, iA, a[str.charAt(i) - '0'], true);
            }
            a(zArr, iA, j.e, true);
            return zArr;
        }

        @Override // com.dothantech.h.c.j, com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            return a(com.dothantech.h.a.CHINA_POST, str, 80, '0');
        }
    }
}
