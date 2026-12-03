package com.finogeeks.lib.applet.main;

import android.app.Activity;
import android.content.Intent;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.huawei.hms.network.embedded.q2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppEnv.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\"\u001a\u00020\bJ\u0006\u0010#\u001a\u00020\u0019J\u001d\u0010$\u001a\u00020%2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0005H\u0000¢\u0006\u0002\b'J\u001d\u0010(\u001a\u00020%2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0005H\u0000¢\u0006\u0002\b)J\u001d\u0010*\u001a\u00020%2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0005H\u0000¢\u0006\u0002\b+J\u000e\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020.J\u0016\u0010,\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u0019J\u000e\u00100\u001a\u00020%2\u0006\u0010-\u001a\u00020.R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/finogeeks/lib/applet/main/FinAppEnv;", "", "()V", "appHomeActivity", "Ljava/lang/ref/WeakReference;", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "appHomeActivityMap", "", "", "appletActivity", "Landroid/app/Activity;", "getAppletActivity", "()Landroid/app/Activity;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfigInternal", "finAppConfigOrNull", "getFinAppConfigOrNull", "finContext", "Lcom/finogeeks/lib/applet/main/FinContext;", "getFinContext", "()Lcom/finogeeks/lib/applet/main/FinContext;", "isAppletProcess", "", "()Z", "setAppletProcess", "(Z)V", "userAgent", "getUserAgent", "()Ljava/lang/String;", "setUserAgent", "(Ljava/lang/String;)V", "appId", "isInit", "onActivityCreate", "", q2.b, "onActivityCreate$finapplet_release", "onActivityDestroy", "onActivityDestroy$finapplet_release", "onActivityResume", "onActivityResume$finapplet_release", "setup", "intent", "Landroid/content/Intent;", "isSingleProcess", "update", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppEnv {
    private static WeakReference<FinAppHomeActivity> appHomeActivity;
    private static FinAppConfig finAppConfigInternal;
    private static boolean isAppletProcess;
    public static final FinAppEnv INSTANCE = new FinAppEnv();
    private static String userAgent = "";
    private static final Map<String, WeakReference<FinAppHomeActivity>> appHomeActivityMap = new LinkedHashMap();

    private FinAppEnv() {
    }

    public final Activity getAppletActivity() {
        WeakReference<FinAppHomeActivity> weakReference = appHomeActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final FinAppConfig getFinAppConfig() {
        FinAppConfig finAppConfig = finAppConfigInternal;
        if (finAppConfig == null) {
            throw new IllegalStateException("FinAppEnv not setup");
        }
        if (finAppConfig == null) {
            Intrinsics.throwNpe();
        }
        return finAppConfig;
    }

    public final FinAppConfig getFinAppConfigOrNull() {
        return finAppConfigInternal;
    }

    public final FinContext getFinContext() {
        FinAppHomeActivity finAppHomeActivity;
        AppHost appHostA;
        WeakReference<FinAppHomeActivity> weakReference = appHomeActivity;
        if (weakReference == null || (finAppHomeActivity = weakReference.get()) == null || (appHostA = finAppHomeActivity.a()) == null) {
            return null;
        }
        return appHostA.v();
    }

    public final String getUserAgent() {
        return userAgent;
    }

    public final boolean isAppletProcess() {
        return isAppletProcess;
    }

    public final boolean isInit() {
        return finAppConfigInternal != null;
    }

    public final void onActivityCreate$finapplet_release(String appId, FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        appHomeActivity = new WeakReference<>(activity);
        appHomeActivityMap.put(appId, new WeakReference<>(activity));
    }

    public final void onActivityDestroy$finapplet_release(String appId, FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        WeakReference<FinAppHomeActivity> weakReference = appHomeActivity;
        if (Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null)) {
            appHomeActivity = null;
        }
        Map<String, WeakReference<FinAppHomeActivity>> map = appHomeActivityMap;
        WeakReference<FinAppHomeActivity> weakReference2 = map.get(appId);
        if (Intrinsics.areEqual(activity, weakReference2 != null ? weakReference2.get() : null)) {
            map.put(appId, null);
        }
    }

    public final void onActivityResume$finapplet_release(String appId, FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        appHomeActivity = new WeakReference<>(activity);
        appHomeActivityMap.put(appId, new WeakReference<>(activity));
    }

    public final void setAppletProcess(boolean z) {
        isAppletProcess = z;
    }

    public final void setUserAgent(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        userAgent = str;
    }

    public final void setup(Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        update(intent);
    }

    public final void update(Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        String stringExtra = intent.getStringExtra("finAppConfig");
        finAppConfigInternal = stringExtra != null ? (FinAppConfig) CommonKt.getGSon().fromJson(stringExtra, FinAppConfig.class) : null;
        isAppletProcess = !intent.getBooleanExtra("isSingleProcess", false);
    }

    public final Activity getAppletActivity(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        WeakReference<FinAppHomeActivity> weakReference = appHomeActivityMap.get(appId);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final FinContext getFinContext(String appId) {
        FinAppHomeActivity finAppHomeActivity;
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        WeakReference<FinAppHomeActivity> weakReference = appHomeActivityMap.get(appId);
        if (weakReference == null || (finAppHomeActivity = weakReference.get()) == null || (appHostA = finAppHomeActivity.a()) == null) {
            return null;
        }
        return appHostA.v();
    }

    public final void setup(FinAppConfig finAppConfig, boolean isSingleProcess) {
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        finAppConfigInternal = finAppConfig;
        isAppletProcess = !isSingleProcess;
    }
}
