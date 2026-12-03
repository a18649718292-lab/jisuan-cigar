package com.huawei.hms.network.embedded;

import android.os.Build;
import com.huawei.hms.framework.common.SecurityRandomHelper;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;

/* JADX INFO: loaded from: classes2.dex */
public class x1 {
    public static final String a = "KeyGen";
    public static final String b = "RestClient_8.0.1.316_apple";
    public static final int c = 16;

    public static String a(String str) {
        return Build.VERSION.SDK_INT >= 23 ? AesGcmKS.decrypt(b, str) : "";
    }

    public static byte[] a() {
        return SecurityRandomHelper.getInstance().generateSecureRandom(16);
    }

    public static String b(String str) {
        return Build.VERSION.SDK_INT >= 23 ? AesGcmKS.encrypt(b, str) : "";
    }
}
