package com.finogeeks.lib.applet.rest;

import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.f.e.m;
import com.finogeeks.lib.applet.f.e.p.a.a;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.ext.u;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetrofitUtil.kt */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static volatile m b;
    private static volatile m c;
    public static final g d = new g();
    private static final Object a = new Object();

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m c() {
        m mVar;
        m mVar2 = b;
        if (mVar2 != null) {
            return mVar2;
        }
        synchronized (a) {
            if (b == null) {
                b = d.a(false);
            }
            mVar = b;
            if (mVar == null) {
                Intrinsics.throwNpe();
            }
        }
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m d() {
        m mVar;
        m mVar2 = c;
        if (mVar2 != null) {
            return mVar2;
        }
        synchronized (a) {
            if (c == null) {
                c = d.a(true);
            }
            mVar = c;
            if (mVar == null) {
                Intrinsics.throwNpe();
            }
        }
        return mVar;
    }

    private final FinAppConfig b() {
        return FinAppEnv.INSTANCE.isAppletProcess() ? FinAppEnv.INSTANCE.getFinAppConfig() : FinAppClient.INSTANCE.getFinAppConfig();
    }

    public final void a() {
        synchronized (a) {
            b = null;
            c = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final m a(boolean z) {
        List<FinStoreConfig> finStoreConfigs;
        x.b bVarA = new x.b().a(30L, TimeUnit.SECONDS).c(30L, TimeUnit.SECONDS).d(30L, TimeUnit.SECONDS).a(new b()).a(new GzipRequestInterceptor());
        Intrinsics.checkExpressionValueIsNotNull(bVarA, "OkHttpClient.Builder()\n …GzipRequestInterceptor())");
        FinAppConfig finAppConfigB = b();
        x xVarA = t.b(t.a(bVarA, Intrinsics.areEqual((Object) (finAppConfigB != null ? Boolean.valueOf(finAppConfigB.isDebugMode()) : null), (Object) true), null, 2, null)).a();
        FinAppConfig finAppConfigB2 = b();
        FinStoreConfig finStoreConfig = (finAppConfigB2 == null || (finStoreConfigs = finAppConfigB2.getFinStoreConfigs()) == null) ? null : (FinStoreConfig) CollectionsKt.firstOrNull((List) finStoreConfigs);
        m.b bVarA2 = new m.b().a(xVarA);
        StringBuilder sb = new StringBuilder();
        sb.append(u.a(finStoreConfig != null ? finStoreConfig.getApiServer() : null, "https://"));
        sb.append(z ? FinStoreConfig.API_PREFIX_V2 : FinStoreConfig.API_PREFIX);
        m mVarA = bVarA2.a(sb.toString()).a(a.a()).a();
        Intrinsics.checkExpressionValueIsNotNull(mVarA, "Retrofit.Builder().clien…e())\n            .build()");
        return mVarA;
    }
}
