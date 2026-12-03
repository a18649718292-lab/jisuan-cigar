package com.dothantech.h.c;

import com.dothantech.common.ab;

/* JADX INFO: compiled from: UPCEANWriter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends k {
    static final int[] a = {1, 1, 1};
    static final int[] b = {1, 1, 1, 1, 1};
    static final String[] d = {"BBBAAA", "BBABAA", "BBAABA", "BBAAAB", "BABBAA", "BAABBA", "BAAABB", "BABABA", "BABAAB", "BAABAB"};
    static final String[] e = {"AAABBB", "AABABB", "AABBAB", "AABBBA", "ABAABB", "ABBAAB", "ABBBAA", "ABABAB", "ABABBA", "ABBABA"};
    static final int[][] f;
    static final int[][] g;
    static final int[][] h;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f = iArr;
        int[][] iArr2 = {new int[]{1, 1, 2, 3}, new int[]{1, 2, 2, 2}, new int[]{2, 2, 1, 2}, new int[]{1, 1, 4, 1}, new int[]{2, 3, 1, 1}, new int[]{1, 3, 2, 1}, new int[]{4, 1, 1, 1}, new int[]{2, 1, 3, 1}, new int[]{3, 1, 2, 1}, new int[]{2, 1, 1, 3}};
        g = iArr2;
        int[][] iArr3 = new int[20][];
        h = iArr3;
        System.arraycopy(iArr, 0, iArr3, 0, 10);
        System.arraycopy(iArr2, 0, iArr3, 10, 10);
    }

    /* JADX INFO: compiled from: UPCEANWriter.java */
    public static class a extends m {
        private static int[] i = {1, 1, 1};
        private static int[] j = {1, 1, 1, 1, 1, 1};

        @Override // com.dothantech.h.c.k
        public final boolean[] a(String str) {
            if (str.length() != 8) {
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + str.length());
            }
            String str2 = (str.charAt(0) == '1' ? e : d)[str.charAt(7) - '0'];
            boolean[] zArr = new boolean[51];
            int iA = a(zArr, 0, i, true);
            for (int i2 = 1; i2 <= 6; i2++) {
                iA += a(zArr, iA, (str2.charAt(i2 + (-1)) == 'B' ? g : f)[str.charAt(i2) - '0'], false);
            }
            a(zArr, iA, j, false);
            return zArr;
        }

        @Override // com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            com.dothantech.a.a.c.a aVarA = a(com.dothantech.h.a.UPC_E, str, 8, '0');
            String str2 = aVarA.a;
            if (str2.length() < 7) {
                String str3 = ab.a('0', 7 - str2.length()) + str2;
                try {
                    str3 = str3 + d(str3);
                } catch (com.dothantech.h.d unused) {
                }
                return new com.dothantech.a.a.c.a(aVarA, str3, true, false);
            }
            if (str2.charAt(0) != '0' && str2.charAt(0) != '1') {
                str2 = "0" + str2.substring(1);
                aVarA = new com.dothantech.a.a.c.a(com.dothantech.h.a.UPC_E, str2, false, aVarA.b, true);
            }
            if (str2.length() == 7) {
                try {
                    str2 = str2 + d(str2);
                } catch (com.dothantech.h.d unused2) {
                }
                return new com.dothantech.a.a.c.a(aVarA, str2, false, false);
            }
            if (str2.length() == 8) {
                try {
                    char cD = d(str2.substring(0, 7));
                    if (cD != str2.charAt(7)) {
                        return new com.dothantech.a.a.c.a(aVarA, str2.substring(0, 7) + cD, true);
                    }
                } catch (com.dothantech.h.d unused3) {
                }
            }
            return aVarA;
        }

        private static char d(String str) {
            StringBuilder sb = new StringBuilder("00000000000");
            if (str.charAt(0) == '1') {
                sb.setCharAt(0, '1');
            }
            String strSubstring = str.substring(1);
            char cCharAt = strSubstring.charAt(5);
            sb.setCharAt(1, strSubstring.charAt(0));
            sb.setCharAt(2, strSubstring.charAt(1));
            switch (cCharAt) {
                case '0':
                case '1':
                case '2':
                    sb.setCharAt(3, cCharAt);
                    sb.setCharAt(8, strSubstring.charAt(2));
                    sb.setCharAt(9, strSubstring.charAt(3));
                    sb.setCharAt(10, strSubstring.charAt(4));
                    break;
                case '3':
                    sb.setCharAt(3, strSubstring.charAt(2));
                    sb.setCharAt(9, strSubstring.charAt(3));
                    sb.setCharAt(10, strSubstring.charAt(4));
                    break;
                case '4':
                    sb.setCharAt(3, strSubstring.charAt(2));
                    sb.setCharAt(4, strSubstring.charAt(3));
                    sb.setCharAt(10, strSubstring.charAt(4));
                    break;
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    sb.setCharAt(3, strSubstring.charAt(2));
                    sb.setCharAt(4, strSubstring.charAt(3));
                    sb.setCharAt(5, strSubstring.charAt(4));
                    sb.setCharAt(10, cCharAt);
                    break;
            }
            return l.d(sb.toString());
        }
    }
}
