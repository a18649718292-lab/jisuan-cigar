package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class w2 {
    public static final String a = "FileRecordManager";
    public static final w2 b = new w2();

    public static w2 getInstance() {
        return b;
    }

    public String getDate() {
        String str = new SimpleDateFormat("yyyy-MM-dd&&HH:mm:ss:SSSS", Locale.ENGLISH).format(new Date());
        Logger.v(a, "the time is : %s", str);
        return str;
    }

    public void saveToLocalFile(String str) {
    }
}
