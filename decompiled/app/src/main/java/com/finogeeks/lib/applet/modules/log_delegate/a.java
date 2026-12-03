package com.finogeeks.lib.applet.modules.log_delegate;

import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.sdk.model.Performance;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletPerformanceRecordDelegateManager.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static IAppletPerformanceRecordDelegate a;
    public static final a b = new a();

    private a() {
    }

    public final void a(FinAppConfig finAppConfig) {
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        try {
            String performanceRecordDelegate = finAppConfig.getPerformanceRecordDelegate();
            if (performanceRecordDelegate != null && performanceRecordDelegate.length() != 0) {
                Object objNewInstance = Class.forName(performanceRecordDelegate).newInstance();
                if (!(objNewInstance instanceof IAppletPerformanceRecordDelegate)) {
                    objNewInstance = null;
                }
                a = (IAppletPerformanceRecordDelegate) objNewInstance;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean a(FinAppInfo appInfo, Performance performance) {
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(performance, "performance");
        IAppletPerformanceRecordDelegate iAppletPerformanceRecordDelegate = a;
        if (iAppletPerformanceRecordDelegate == null) {
            return false;
        }
        iAppletPerformanceRecordDelegate.appletReceivePerformanceRecords(appInfo, performance);
        return true;
    }
}
