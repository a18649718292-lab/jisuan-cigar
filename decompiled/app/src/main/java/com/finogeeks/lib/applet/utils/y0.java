package com.finogeeks.lib.applet.utils;

import android.os.Build;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RomUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 {
    public static final y0 a = new y0();

    private y0() {
    }

    private final boolean a(String... strArr) {
        String str;
        for (String str2 : strArr) {
            String str3 = Build.BRAND;
            if ((str3 != null && StringsKt.contains((CharSequence) str3, (CharSequence) str2, true)) || ((str = Build.MANUFACTURER) != null && StringsKt.contains((CharSequence) str, (CharSequence) str2, true))) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean a() {
        return a.a("huawei");
    }
}
