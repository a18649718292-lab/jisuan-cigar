package com.finogeeks.lib.applet.rest;

import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinAppletInterceptor.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b implements u {
    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a chain) {
        FinStoreConfig finStoreConfig;
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        a0 a0VarA = chain.a();
        a0.a oldRequestBuilder = a0VarA.f();
        try {
            finStoreConfig = (FinStoreConfig) CommonKt.getGSon().fromJson(a0VarA.a("fin-applet-store-config-json"), FinStoreConfig.class);
        } catch (Exception e) {
            e.printStackTrace();
            finStoreConfig = null;
        }
        oldRequestBuilder.a("fin-applet-store-config-json");
        if (finStoreConfig == null) {
            Intrinsics.checkExpressionValueIsNotNull(oldRequestBuilder, "oldRequestBuilder");
            oldRequestBuilder = t.a(oldRequestBuilder, null, null, null, 7, null);
        } else {
            String strC = a0VarA.g().c();
            Intrinsics.checkExpressionValueIsNotNull(strC, "oldRequest.url().encodedPath()");
            String apmServer = StringsKt.contains$default((CharSequence) strC, (CharSequence) "runtime/data-report/apm/private", false, 2, (Object) null) ? finStoreConfig.getApmServer() : finStoreConfig.getApiServer();
            if (apmServer == null || apmServer.length() == 0) {
                Intrinsics.checkExpressionValueIsNotNull(oldRequestBuilder, "oldRequestBuilder");
                oldRequestBuilder = t.a(oldRequestBuilder, finStoreConfig.getSdkKey(), finStoreConfig.getFingerprint(), finStoreConfig.getCryptType());
            } else {
                String string = a0VarA.g().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "oldRequest.url().toString()");
                com.finogeeks.lib.applet.f.c.t tVarE = com.finogeeks.lib.applet.f.c.t.e(StringsKt.replace$default(string, StringsKt.substringBefore(string, FinStoreConfig.API_PREFIX, StringsKt.substringBefore$default(string, FinStoreConfig.API_PREFIX_V2, (String) null, 2, (Object) null)), apmServer, false, 4, (Object) null));
                Intrinsics.checkExpressionValueIsNotNull(oldRequestBuilder, "oldRequestBuilder");
                t.a(oldRequestBuilder, finStoreConfig.getSdkKey(), finStoreConfig.getFingerprint(), finStoreConfig.getCryptType());
                if (tVarE != null) {
                    oldRequestBuilder.a(tVarE);
                }
            }
        }
        a0 a0VarA2 = oldRequestBuilder.a("lang", com.finogeeks.lib.applet.utils.a0.a.a()).a();
        Intrinsics.checkExpressionValueIsNotNull(a0VarA2, "if (finAppStoreConfig ==…leUtil.getLang()).build()");
        c0 c0VarA = chain.a(a0VarA2);
        Intrinsics.checkExpressionValueIsNotNull(c0VarA, "chain.proceed(newRequest)");
        return c0VarA;
    }
}
