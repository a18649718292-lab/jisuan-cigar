package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class e3 {
    public static final String c = "ConnectionInfo";
    public String a;
    public WeakReference<y8> b;

    public e3(String str, y8 y8Var) {
        this.a = str;
        this.b = new WeakReference<>(y8Var);
    }

    public String getHost() {
        return this.a;
    }

    public boolean isHealthy(boolean z) {
        y8 y8Var;
        WeakReference<y8> weakReference = this.b;
        if (weakReference == null || (y8Var = weakReference.get()) == null) {
            return false;
        }
        if (y8Var.a(z)) {
            Logger.v(c, "the host is : %s,and the connection is healthy!", this.a);
            return true;
        }
        Logger.v(c, "the host is : %s,but the connection is unhealthy!", this.a);
        return false;
    }
}
