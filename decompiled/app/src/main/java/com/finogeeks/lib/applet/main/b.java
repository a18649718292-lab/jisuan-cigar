package com.finogeeks.lib.applet.main;

import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: ConfigInfo.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    static {
        new b();
    }

    private b() {
    }

    @JvmStatic
    public static final FinAppConfig a() {
        FinAppConfig finAppConfigOrNull = FinAppEnv.INSTANCE.getFinAppConfigOrNull();
        return finAppConfigOrNull != null ? finAppConfigOrNull : FinAppClient.INSTANCE.getFinAppConfig();
    }

    @JvmStatic
    public static final FinAppConfig.UIConfig b() {
        FinAppConfig finAppConfigA = a();
        if (finAppConfigA != null) {
            return finAppConfigA.getUiConfig();
        }
        return null;
    }

    @JvmStatic
    public static final FinAppInfo a(String str) {
        FinAppInfo finAppInfo;
        if (str == null || str.length() == 0) {
            return null;
        }
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext(str);
        return (finContext == null || (finAppInfo = finContext.getFinAppInfo()) == null) ? FinAppClient.INSTANCE.getAppletApiManager().getAppletInfoFromRunning(str) : finAppInfo;
    }
}
