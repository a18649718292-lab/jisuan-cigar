package com.dothantech.h.c;

import android.text.TextUtils;
import com.huawei.hms.network.ai.a0;

/* JADX INFO: compiled from: Code39Writer.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends k {
    private static int[] a = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 148, 168, 162, 138, 42};

    @Override // com.dothantech.h.c.k
    public boolean[] a(String str) {
        int length = str.length();
        int[] iArr = new int[9];
        int i = length + 25;
        for (int i2 = 0; i2 < length; i2++) {
            int iIndexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".indexOf(str.charAt(i2));
            if (iIndexOf < 0) {
                throw new IllegalArgumentException("Bad contents: " + str);
            }
            a(a[iIndexOf], iArr);
            for (int i3 = 0; i3 < 9; i3++) {
                i += iArr[i3];
            }
        }
        boolean[] zArr = new boolean[i];
        a(a[39], iArr);
        int iA = a(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iA2 = iA + a(zArr, iA, iArr2, false);
        for (int i4 = 0; i4 < length; i4++) {
            a(a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".indexOf(str.charAt(i4))], iArr);
            int iA3 = iA2 + a(zArr, iA2, iArr, true);
            iA2 = iA3 + a(zArr, iA3, iArr2, false);
        }
        a(a[39], iArr);
        a(zArr, iA2, iArr, true);
        return zArr;
    }

    @Override // com.dothantech.h.c.k
    public com.dothantech.a.a.c.a b(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 2 && str.startsWith("*") && str.endsWith("*")) {
            str = str.substring(1, str.length() - 1);
        }
        return a(com.dothantech.h.a.CODE_39, str, 80, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%", '0');
    }

    /* JADX INFO: compiled from: Code39Writer.java */
    public static class a extends d {
        private static String[] a = {"bU", "aA", "aB", "aC", "aD", "aE", "aF", "aG", "aH", "aI", "aJ", "aK", "aL", "aM", "aN", "aO", "aP", "aQ", "aR", "aS", "aT", "aU", "aV", "aW", "aX", "aY", "aZ", "bA", "bB", "bC", "bD", "bE", " ", "cA", "cB", "cC", "cD", "cE", "cF", "cG", "cH", "cI", "cJ", "cK", "cL", "cM", "cN", "cO", "0", "1", "2", com.huawei.hms.network.ai.b.q, "4", "5", "6", "7", "8", "9", "cZ", "bF", "bG", "bH", "bI", "bJ", "bV", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "bK", "bL", "bM", "bN", "bO", "bW", "dA", "dB", "dC", "dD", "dE", "dF", "dG", "dH", "dI", "dJ", "dK", "dL", "dM", "dN", "dO", "dP", "dQ", "dR", "dS", "dT", "dU", "dV", "dW", "dX", "dY", "dZ", "bP", "bQ", "bR", "bS", "bT"};
        private static String[] b = {"131112", "111213", "111312", "111411", "121113", "121212", "121311", "111114", "131211", "141111", "211113", "211212", "211311", "221112", "221211", "231111", "112113", "112212", "112311", "122112", "132111", "111123", "111222", "111321", "121122", "131121", "212112", "212211", "211122", "211221", "221121", "222111", "112122", "112221", "122121", "123111", "121131", "311112", "311211", "321111", "112131", "113121", "211131", "121221", "312111", "311121", "122211"};

        @Override // com.dothantech.h.c.d, com.dothantech.h.c.k
        public final boolean[] a(String str) {
            StringBuilder sb = new StringBuilder((str.length() * 12) + 13);
            for (int i = 0; i < str.length(); i++) {
                sb.append(a[str.charAt(i)]);
            }
            int i2 = 2;
            int i3 = 0;
            int i4 = 0;
            int i5 = 1;
            for (int length = sb.length() - 1; length >= 0; length--) {
                int iIndexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd".indexOf(sb.charAt(length));
                i3 += iIndexOf * i5;
                i5++;
                if (i5 > 20) {
                    i5 = 1;
                }
                i4 += iIndexOf * i2;
                i2++;
                if (i2 > 15) {
                    i2 = 1;
                }
            }
            int i6 = i3 % 47;
            sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd".charAt(i6));
            sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd".charAt((i4 + i6) % 47));
            String string = sb.toString();
            sb.setLength(0);
            sb.append("111141");
            for (int i7 = 0; i7 < string.length(); i7++) {
                sb.append(b["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd".indexOf(string.charAt(i7))]);
            }
            sb.append("1111411");
            return c(sb.toString());
        }

        @Override // com.dothantech.h.c.d, com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            return a(com.dothantech.h.a.CODE_93, str, 107, (g) new e(this), '?');
        }
    }

    /* JADX INFO: compiled from: Code39Writer.java */
    public static class b extends d {
        private static String[] a = {"%U", "$A", "$B", "$C", "$D", "$E", "$F", "$G", "$H", "$I", "$J", "$K", "$L", "$M", "$N", "$O", "$P", "$Q", "$R", "$S", "$T", "$U", "$V", "$W", "$X", "$Y", "$Z", "%A", "%B", "%C", "%D", "%E", " ", "/A", "/B", "/C", "/D", "/E", "/F", "/G", "/H", "/I", "/J", "/K", "/L", a0.n, ".", "/O", "0", "1", "2", com.huawei.hms.network.ai.b.q, "4", "5", "6", "7", "8", "9", "/Z", "%F", "%G", "%H", "%I", "%J", "%V", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "%K", "%L", "%M", "%N", "%O", "%W", "+A", "+B", "+C", "+D", "+E", "+F", "+G", "+H", "+I", "+J", "+K", "+L", "+M", "+N", "+O", "+P", "+Q", "+R", "+S", "+T", "+U", "+V", "+W", "+X", "+Y", "+Z", "%P", "%Q", "%R", "%S", "%T"};

        @Override // com.dothantech.h.c.d, com.dothantech.h.c.k
        public final boolean[] a(String str) {
            StringBuilder sb = new StringBuilder(str.length() * 2);
            for (int i = 0; i < str.length(); i++) {
                sb.append(a[str.charAt(i)]);
            }
            return super.a(sb.toString());
        }

        @Override // com.dothantech.h.c.d, com.dothantech.h.c.k
        public final com.dothantech.a.a.c.a b(String str) {
            return a(com.dothantech.h.a.ECODE_39, str, 107, (g) new f(this), '?');
        }
    }

    private static void a(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }
}
