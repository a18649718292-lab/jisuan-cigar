package com.sunmi.printerx.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class Logger {
    private static String TAG = "[PrinterX]";
    private static boolean isShow = false;

    public static void d(String str) {
        if (isShow) {
            Log.d(TAG, str);
        }
    }

    public static void e(String str) {
        if (isShow) {
            Log.e(TAG, str);
        }
    }

    public static void i(String str) {
        if (isShow) {
            Log.i(TAG, str);
        }
    }

    public static void setFlag(boolean z) {
        isShow = z;
    }

    public static void setTag(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TAG = str;
    }

    public static void w(String str) {
        if (isShow) {
            Log.w(TAG, str);
        }
    }
}
