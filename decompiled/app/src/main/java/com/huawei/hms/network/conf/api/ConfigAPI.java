package com.huawei.hms.network.conf.api;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.network.embedded.j;
import com.huawei.hms.network.embedded.k;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigAPI {
    public static Object getValue(String str) {
        Object objA = j.e().a(str);
        return objA == null ? k.b().a(str) : String.valueOf(objA);
    }

    public static void init(Context context) {
        j.e().a(context);
    }

    public static Bundle providerCall(Context context, String str, String str2, Bundle bundle) {
        return j.e().a(context, str, str2, bundle);
    }
}
