package com.huawei.hms.scankit.p;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class a1 {
    private static final String c = "a1";
    private String a = "UNKNOWN";
    private String b;

    public a1(Context context, boolean z) {
        this.b = "UNKNOWN";
        a(context, z);
        this.b = this.b.toUpperCase(Locale.ENGLISH);
    }

    public String a() {
        return this.b;
    }

    private void a(Context context, boolean z) {
        if (context != null) {
            try {
                this.b = GrsApp.getInstance().getIssueCountryCode(context);
                if (b()) {
                    Logger.i(c, "getCountryCode unknown");
                }
            } catch (NullPointerException unused) {
                Logger.w(c, "get CountryCode error");
            } catch (Exception unused2) {
                Logger.w(c, "get CountryCode error");
            }
        }
    }

    private boolean b() {
        return !"UNKNOWN".equals(this.b);
    }
}
