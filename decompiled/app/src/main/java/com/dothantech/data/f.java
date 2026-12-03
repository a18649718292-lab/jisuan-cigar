package com.dothantech.data;

import com.dothantech.common.ab;
import com.dothantech.common.u;
import com.huawei.hms.network.okhttp.PublicSuffixDatabase;
import java.io.InvalidObjectException;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: compiled from: DataPackage.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static byte a = 31;
    public static byte b = 31;
    public static boolean c = false;
    private static byte[] f = new byte[0];
    public final byte d;
    public final byte[] e;

    public static void a() {
        a = (byte) 31;
        b = (byte) 31;
    }

    public static void b() {
        a = (byte) -86;
        b = (byte) -69;
    }

    public static boolean c() {
        return a == 31;
    }

    public static f a(byte[] bArr, int i, int i2) throws InvalidObjectException {
        if (bArr[0] != b) {
            throw new InvalidObjectException("Package should start with 0x" + u.a(b));
        }
        if (i2 < 4) {
            return null;
        }
        int i3 = bArr[2];
        if ((i3 & 255) < 192) {
            int i4 = i3 & 255;
            if (i2 < i4 + 4) {
                return null;
            }
            int i5 = i4 + 3;
            if (bArr[i5] != -120 && c(bArr, 1, i4 + 4) != 0) {
                throw new InvalidObjectException("Package CRC error!");
            }
            if (i4 <= 0) {
                return new f(bArr[1]);
            }
            return new f(bArr[1], Arrays.copyOfRange(bArr, 3, i5));
        }
        if (i2 < 5) {
            return null;
        }
        int iA = u.a(bArr[3], (byte) (i3 & (-193)));
        if (i2 < iA + 5) {
            return null;
        }
        int i6 = iA + 4;
        if (bArr[i6] != -120 && c(bArr, 1, iA + 5) != 0) {
            throw new InvalidObjectException("Package CRC error!");
        }
        if (iA <= 0) {
            return new f(bArr[1]);
        }
        return new f(bArr[1], Arrays.copyOfRange(bArr, 4, i6));
    }

    public static f a(byte... bArr) {
        return new f((byte) 0, bArr);
    }

    public f(byte b2) {
        this.d = b2;
        this.e = f;
    }

    public f(byte b2, byte[] bArr) {
        this.d = b2;
        this.e = bArr == null ? f : bArr;
    }

    public f(byte b2, byte[] bArr, int i, int i2) {
        this.d = b2;
        byte[] bArr2 = new byte[i2];
        this.e = bArr2;
        com.dothantech.common.f.a(bArr2, 0, bArr, 0, i2);
    }

    public f(byte b2, byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        this.d = PublicSuffixDatabase.i;
        byte[] bArr3 = new byte[(i4 - i3) + i2];
        this.e = bArr3;
        com.dothantech.common.f.a(bArr3, 0, bArr, 0, i2);
        com.dothantech.common.f.a(bArr3, i2, bArr2, i3, i4);
    }

    public f(byte b2, byte b3) {
        this.d = b2;
        this.e = new byte[]{b3};
    }

    public f(byte b2, byte b3, byte b4) {
        this.d = b2;
        this.e = new byte[]{b3, b4};
    }

    public f(byte b2, byte b3, byte b4, byte b5) {
        this.d = b2;
        this.e = new byte[]{b3, b4, b5};
    }

    public f(byte b2, short s, boolean z) {
        this.d = b2;
        if (!z) {
            this.e = new byte[]{(byte) (s >>> 8), (byte) s};
        } else if (s >= 192) {
            this.e = new byte[]{(byte) (192 | (s >>> 8)), (byte) s};
        } else {
            this.e = new byte[]{(byte) s};
        }
    }

    /* JADX INFO: compiled from: DataPackage.java */
    public class a {
        private int a = 0;

        public a() {
        }

        public final int a() {
            return f.this.e.length - this.a;
        }

        public final String f() {
            return a(null);
        }

        public final String a(String str) {
            if (a() <= 0) {
                return "";
            }
            u uVar = new u(this.a);
            String strA = ab.a(f.this.e, uVar, f.this.e.length, str);
            this.a = uVar.a;
            return strA == null ? "" : strA;
        }

        public final byte[] g() {
            int iA = a();
            if (iA > a()) {
                return null;
            }
            byte[] bArr = new byte[iA];
            for (int i = 0; i < iA; i++) {
                bArr[i] = f.this.e[this.a + i];
            }
            this.a += iA;
            return bArr;
        }

        public final int[] h() {
            int iA = a();
            if (iA > a()) {
                return null;
            }
            int[] iArr = new int[iA];
            for (int i = 0; i < iA; i++) {
                iArr[i] = f.this.e[this.a + i] & UByte.MAX_VALUE;
            }
            this.a += iA;
            return iArr;
        }

        public final byte b() {
            if (this.a >= f.this.e.length) {
                return (byte) 0;
            }
            byte[] bArr = f.this.e;
            int i = this.a;
            byte b = bArr[i];
            this.a = i + 1;
            return b;
        }

        public final short c() {
            if (this.a + 2 <= f.this.e.length) {
                short sA = (short) u.a(f.this.e[this.a + 1], f.this.e[this.a]);
                this.a += 2;
                return sA;
            }
            if (this.a >= f.this.e.length) {
                return (short) 0;
            }
            byte[] bArr = f.this.e;
            int i = this.a;
            short s = (short) (bArr[i] & UByte.MAX_VALUE);
            this.a = i + 1;
            return s;
        }

        public final short d() {
            if (this.a >= f.this.e.length) {
                return (short) 0;
            }
            byte[] bArr = f.this.e;
            int i = this.a;
            short s = (short) (bArr[i] & UByte.MAX_VALUE);
            if (s < 192 || i + 2 > f.this.e.length) {
                this.a++;
                return s;
            }
            short sA = (short) u.a(f.this.e[this.a + 1], (byte) (s & (-193)));
            this.a += 2;
            return sA;
        }

        public final int e() {
            if (this.a + 4 > f.this.e.length) {
                return 0;
            }
            int iA = u.a(f.this.e[this.a + 3], f.this.e[this.a + 2], f.this.e[this.a + 1], f.this.e[this.a]);
            this.a += 4;
            return iA;
        }
    }

    private static byte c(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            i3 += bArr[i] & UByte.MAX_VALUE;
            i++;
        }
        return (byte) (~i3);
    }

    public final byte[] e() {
        if (this.d == 0) {
            return this.e;
        }
        byte[] bArr = new byte[d()];
        bArr[0] = a;
        bArr[1] = this.d;
        byte[] bArr2 = this.e;
        int length = bArr2.length;
        if (length >= 192) {
            bArr[2] = (byte) (192 | (length >>> 8));
            bArr[3] = (byte) length;
            com.dothantech.common.f.a(bArr, 4, bArr2, 0, length);
            if (c) {
                bArr[length + 4] = -120;
            } else {
                int i = length + 4;
                bArr[i] = c(bArr, 1, i);
            }
        } else {
            bArr[2] = (byte) length;
            com.dothantech.common.f.a(bArr, 3, bArr2, 0, length);
            if (c) {
                bArr[length + 3] = -120;
            } else {
                int i2 = length + 3;
                bArr[i2] = c(bArr, 1, i2);
            }
        }
        return bArr;
    }

    public final String toString() {
        return com.dothantech.common.f.a(e(), com.dothantech.common.f.a.c);
    }

    public static int a(byte[] bArr, int i, short s) {
        if (s >= 192) {
            bArr[i] = (byte) (192 | (s >>> 8));
            bArr[i + 1] = (byte) s;
            return i + 2;
        }
        bArr[i] = (byte) s;
        return i + 1;
    }

    public static int b(byte[] bArr, int i, int i2) {
        return a(bArr, i, (short) i2);
    }

    public static f a(byte[] bArr, int i) {
        if (i == bArr.length) {
            return a(bArr);
        }
        byte[] bArr2 = new byte[i];
        com.dothantech.common.f.a(bArr2, 0, bArr, 0, i);
        return a(bArr2);
    }

    public final int d() {
        int length = this.e.length;
        if (this.d == 0) {
            return length;
        }
        return length >= 192 ? length + 5 : length + 4;
    }
}
