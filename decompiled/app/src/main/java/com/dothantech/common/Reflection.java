package com.dothantech.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class Reflection {
    private static final int ERROR_SET_APPLICATION_FAILED = -20;
    private static int UNKNOWN;
    private static int unsealed;

    private static native int unsealNative(int i);

    static {
        System.loadLibrary("free-reflection");
        UNKNOWN = 55537;
        unsealed = 55537;
    }

    public static int unseal(Context context) {
        if (Build.VERSION.SDK_INT < 28) {
            return 0;
        }
        if (context == null) {
            context = a.b();
        }
        if (context == null) {
            return -10;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i = applicationInfo.targetSdkVersion;
        synchronized (Reflection.class) {
            if (unsealed == UNKNOWN) {
                int iUnsealNative = unsealNative(i);
                unsealed = iUnsealNative;
                if (iUnsealNative >= 0) {
                    try {
                        ApplicationInfo.class.getDeclaredMethod("setHiddenApiEnforcementPolicy", Integer.TYPE).invoke(applicationInfo, 0);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        unsealed = -20;
                    }
                }
            }
        }
        return unsealed;
    }
}
