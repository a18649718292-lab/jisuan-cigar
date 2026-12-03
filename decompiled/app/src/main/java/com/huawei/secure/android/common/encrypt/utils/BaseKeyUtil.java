package com.huawei.secure.android.common.encrypt.utils;

import android.os.Build;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;

/* JADX INFO: loaded from: classes2.dex */
public class BaseKeyUtil {
    private static final String a = "BaseKeyUtil";
    private static final int b = 16;
    private static final int c = 16;
    private static final int d = 10000;
    private static final int e = 32;
    private static final int f = 1;

    private static int a(int i, int i2, int i3) {
        if (i2 < i) {
            i = i2;
        }
        return i3 < i ? i3 : i;
    }

    private static boolean a(int i) {
        return i >= 16;
    }

    private static boolean a(int i, byte[] bArr) {
        return b(i) & a(bArr);
    }

    private static boolean b(int i) {
        return i >= 16;
    }

    public static String exportHexRootKey(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        return HexUtil.byteArray2HexStr(exportRootKey(str, str2, str3, bArr, i, z));
    }

    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, boolean z) {
        return exportRootKey(str, str2, str3, bArr, 16, z);
    }

    public static byte[] exportRootKey32(String str, String str2, String str3, byte[] bArr, boolean z) {
        return exportRootKey(str, str2, str3, bArr, 32, z);
    }

    public static byte[] exportRootKey32Iteration1(String str, String str2, String str3, byte[] bArr, boolean z) {
        return exportRootKey(str, str2, str3, bArr, 1, 32, z);
    }

    public static byte[] exportRootKeyIteration1(String str, String str2, String str3, byte[] bArr, boolean z) {
        return exportRootKey(str, str2, str3, bArr, 1, 16, z);
    }

    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        return exportRootKey(str, str2, str3, bArr, 10000, i, z);
    }

    private static boolean a(byte[] bArr) {
        return bArr.length >= 16;
    }

    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2)) {
            b.b(a, "exportLen length must be more than 128bit.");
            return new byte[0];
        }
        if (!a(i2, str)) {
            b.b(a, "material(first) length must be Greater than or equal to export length.");
            return new byte[0];
        }
        if (!a(i2, str2)) {
            b.b(a, "material(second) length must be Greater than or equal to export length.");
            return new byte[0];
        }
        if (!a(i2, str3)) {
            b.b(a, "material(third) length must be Greater than or equal to export length.");
            return new byte[0];
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        int iA = a(bArrHexStr2ByteArray.length, bArrHexStr2ByteArray2.length, bArrHexStr2ByteArray3.length);
        if (a(iA, bArr)) {
            char[] cArr = new char[iA];
            for (int i3 = 0; i3 < iA; i3++) {
                cArr[i3] = (char) ((bArrHexStr2ByteArray[i3] ^ bArrHexStr2ByteArray2[i3]) ^ bArrHexStr2ByteArray3[i3]);
            }
            if (!z) {
                b.c(a, "exportRootKey: sha1");
                return PBKDF2.pbkdfBottom(cArr, bArr, i, i2 * 8, false);
            }
            String str4 = a;
            b.c(str4, "exportRootKey: sha256");
            if (Build.VERSION.SDK_INT < 26) {
                b.b(str4, "system version not high than 26");
                return new byte[0];
            }
            return PBKDF2.pbkdfBottom(cArr, bArr, i, i2 * 8, true);
        }
        throw new IllegalArgumentException("key length must be more than 128bit.");
    }

    private static boolean a(int i, String str) {
        return str != null && str.length() >= i;
    }

    public static byte[] exportRootKey(String str, String str2, String str3, String str4, int i, boolean z) {
        return exportRootKey(str, str2, str3, HexUtil.hexStr2ByteArray(str4), i, z);
    }
}
