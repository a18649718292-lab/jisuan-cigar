package com.huawei.hms.feature.dynamic;

import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private static final String a = "d";
    private static final d b = new d();
    public Set<String> c;

    private d() {
    }

    public static d a() {
        return b;
    }

    public void a(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("installed_module_name");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            Logger.w(a, "Get installed module name failed.");
            this.c = new HashSet();
            return;
        }
        Logger.i(a, "Installed module name:" + stringArrayList);
        this.c = new HashSet(stringArrayList);
    }
}
