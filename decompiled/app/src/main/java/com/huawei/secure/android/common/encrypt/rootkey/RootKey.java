package com.huawei.secure.android.common.encrypt.rootkey;

import android.os.Build;
import com.huawei.secure.android.common.encrypt.exception.RootKeyGenException;
import com.huawei.secure.android.common.encrypt.exception.RootKeyParamException;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;

/* JADX INFO: loaded from: classes2.dex */
public class RootKey {
    private static final String a = "RootKey";
    private static final int b = 16;
    private static final int c = 16;
    private static final int d = 32;

    private static int a(int i, int i2, int i3) {
        if (i2 < i) {
            i = i2;
        }
        return i3 < i ? i3 : i;
    }

    private static void a(RootKeyConfig rootKeyConfig) throws RootKeyParamException {
        if (rootKeyConfig == null) {
            b.b(a, "rootKeyConfig is null.");
            throw new RootKeyParamException("rootKeyConfig is null.");
        }
        if (!a(rootKeyConfig.getExportLen())) {
            b.b(a, "exportLen length must be more than 128bit.");
            throw new RootKeyParamException("exportLen length must be more than 128bit.");
        }
        if (rootKeyConfig.getExportLen() < 32) {
            b.e(a, "It is recommended that the exported length be greater than or equal to 256 bits.");
        }
        if (!a(rootKeyConfig.getExportLen(), rootKeyConfig.getFirst())) {
            b.b(a, "material(first) length must be Greater than or equal to export length.");
            throw new RootKeyParamException("material(first) length must be Greater than or equal to export length.");
        }
        if (!a(rootKeyConfig.getExportLen(), rootKeyConfig.getSecond())) {
            b.b(a, "material(second) length must be Greater than or equal to export length.");
            throw new RootKeyParamException("material(second) length must be Greater than or equal to export length.");
        }
        if (a(rootKeyConfig.getExportLen(), rootKeyConfig.getThird())) {
            return;
        }
        b.b(a, "material(third) length must be Greater than or equal to export length.");
        throw new RootKeyParamException("material(third) length must be Greater than or equal to export length.");
    }

    private static boolean a(int i) {
        return i >= 16;
    }

    private static boolean b(int i) {
        return i >= 16;
    }

    public static byte[] exportRootKey(RootKeyConfig rootKeyConfig) throws RootKeyGenException, RootKeyParamException {
        byte[] bArrPbkdfBottom;
        a(rootKeyConfig);
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(rootKeyConfig.getFirst());
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(rootKeyConfig.getSecond());
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(rootKeyConfig.getThird());
        int iA = a(bArrHexStr2ByteArray.length, bArrHexStr2ByteArray2.length, bArrHexStr2ByteArray3.length);
        if (!a(iA, rootKeyConfig.getSalt())) {
            throw new RootKeyParamException("key length must be more than 128bit.");
        }
        char[] cArr = new char[iA];
        for (int i = 0; i < iA; i++) {
            cArr[i] = (char) ((bArrHexStr2ByteArray[i] ^ bArrHexStr2ByteArray2[i]) ^ bArrHexStr2ByteArray3[i]);
        }
        if (rootKeyConfig.isSha256()) {
            String str = a;
            b.c(str, "exportRootKey: sha256");
            if (Build.VERSION.SDK_INT < 26) {
                b.b(str, "system version not high than 26");
                bArrPbkdfBottom = null;
            } else {
                bArrPbkdfBottom = PBKDF2.pbkdfBottom(cArr, rootKeyConfig.getSalt(), rootKeyConfig.getIteration(), rootKeyConfig.getExportLen() * 8, true);
            }
        } else {
            b.c(a, "exportRootKey: sha1");
            bArrPbkdfBottom = PBKDF2.pbkdfBottom(cArr, rootKeyConfig.getSalt(), rootKeyConfig.getIteration(), rootKeyConfig.getExportLen() * 8, false);
        }
        if (bArrPbkdfBottom == null || bArrPbkdfBottom.length == 0) {
            throw new RootKeyGenException("Failed to generate the rootkey.");
        }
        return bArrPbkdfBottom;
    }

    private static boolean a(int i, byte[] bArr) {
        return b(i) & a(bArr);
    }

    private static boolean a(byte[] bArr) {
        return bArr.length >= 16;
    }

    private static boolean a(int i, String str) {
        return str != null && str.length() >= i;
    }
}
