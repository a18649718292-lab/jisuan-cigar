package com.huawei.hms.feature.dynamic.f;

import android.util.Base64;
import com.huawei.hms.common.util.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    private static final String a = "Base64";

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            String strEncodeToString = Base64.encodeToString(bArr, 2);
            return strEncodeToString != null ? strEncodeToString : "";
        } catch (AssertionError e) {
            Logger.e(a, "An exception occurred while encoding with Base64,AssertionError:", e);
        }
    }

    public static byte[] a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode != null) {
                return bArrDecode;
            }
        } catch (IllegalArgumentException e) {
            Logger.e(a, "Decoding with Base64 IllegalArgumentException:", e);
        }
        return new byte[0];
    }
}
