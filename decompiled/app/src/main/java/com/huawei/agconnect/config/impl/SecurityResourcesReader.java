package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.config.ConfigReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
class SecurityResourcesReader implements ConfigReader {
    private final Map<String, String> a = new ConcurrentHashMap();
    private final ReaderStrategy b;

    SecurityResourcesReader(Context context, String str) {
        this.b = new ReaderStrategy(context, str);
    }

    @Override // com.huawei.agconnect.config.ConfigReader
    public String getString(String str, String str2) {
        String str3 = this.a.get(str);
        if (str3 != null) {
            return str3;
        }
        String strA = this.b.a(str, str2);
        if (strA == null) {
            Log.e("SecurityResourcesReader", "value is null");
            return str2;
        }
        this.a.put(str, strA);
        return strA;
    }

    public String toString() {
        return "SecurityResourcesReader{mKey=, encrypt=true}";
    }
}
