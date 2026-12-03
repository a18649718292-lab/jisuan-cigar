package com.finogeeks.lib.applet.i.f;

import android.app.Application;
import android.os.Build;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.modules.common.c;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionConfig;
import com.finogeeks.lib.applet.sdk.api.AppletGrayVersionHandler;
import com.finogeeks.lib.applet.utils.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrayVersionManager.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a b = new a();
    private static final Map<String, Object> a = new LinkedHashMap();

    private a() {
    }

    private final void b() {
        Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
        if (application$finapplet_release == null) {
            Intrinsics.throwNpe();
        }
        String strA = c.a(application$finapplet_release);
        if (strA == null || !(!Intrinsics.areEqual(strA, "unknown"))) {
            return;
        }
        a.put("netType", strA);
    }

    public final void a() {
        Map<String, Object> map = a;
        String str = Build.MODEL;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.MODEL");
        map.put("phoneModels", str);
        String str2 = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str2, "Build.VERSION.RELEASE");
        map.put("aSysVer", str2);
        map.put("aRunTimeVer", "2.54.3");
        b();
    }

    public final List<GrayAppletVersionConfig> a(String appId) {
        List<GrayAppletVersionConfig> grayAppletVersionConfigs;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        b();
        Map<String, Object> map = a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            arrayList.add(new GrayAppletVersionConfig(entry.getKey(), entry.getValue()));
        }
        List<GrayAppletVersionConfig> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        AppletGrayVersionHandler grayVersionHandler = FinAppClient.INSTANCE.getGrayVersionHandler();
        boolean zA = o.a.a(grayVersionHandler, "getGrayAppletVersionConfigs");
        if (grayVersionHandler != null && zA) {
            grayAppletVersionConfigs = grayVersionHandler.getGrayAppletVersionConfigs(appId);
            if (grayAppletVersionConfigs == null) {
                grayAppletVersionConfigs = CollectionsKt.emptyList();
            }
        } else {
            grayAppletVersionConfigs = FinAppClient.INSTANCE.getAppletHandler().getGrayAppletVersionConfigs(appId);
            if (grayAppletVersionConfigs == null) {
                grayAppletVersionConfigs = CollectionsKt.emptyList();
            }
        }
        mutableList.addAll(grayAppletVersionConfigs);
        FLog.d$default("GrayVersionManager", "grayAppletVersionConfigs : " + mutableList, null, 4, null);
        return mutableList;
    }
}
