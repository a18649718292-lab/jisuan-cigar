package com.finogeeks.lib.applet.p009page.view.webview;

import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.sdk.api.AppletDelegateHandlerFactory;
import com.finogeeks.lib.applet.sdk.api.AppletWebViewURLRouterHandler;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppletWebViewURLRouterHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private static AppletWebViewURLRouterHandler a;
    public static final b b = new b();

    private b() {
    }

    private final AppletWebViewURLRouterHandler a(Host host) {
        String appletWebViewURLRouterHandlerClass;
        if (a == null && host != null && (appletWebViewURLRouterHandlerClass = host.getFinAppConfig().getAppletWebViewURLRouterHandlerClass()) != null) {
            AppletDelegateHandlerFactory appletDelegateHandlerFactory = AppletDelegateHandlerFactory.INSTANCE;
            AppletWebViewURLRouterHandler appletWebViewURLRouterHandler = null;
            try {
                if (!StringsKt.isBlank(appletWebViewURLRouterHandlerClass)) {
                    Class<?> cls = Class.forName(appletWebViewURLRouterHandlerClass);
                    if (AppletWebViewURLRouterHandler.class.isAssignableFrom(cls)) {
                        Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                        if (objNewInstance == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.AppletWebViewURLRouterHandler");
                        }
                        appletWebViewURLRouterHandler = (AppletWebViewURLRouterHandler) objNewInstance;
                    } else {
                        FLog.d$default("createInstance", "Class " + appletWebViewURLRouterHandlerClass + " is not assignable to " + Reflection.getOrCreateKotlinClass(AppletWebViewURLRouterHandler.class).getQualifiedName(), null, 4, null);
                    }
                }
            } catch (Throwable th) {
                FLog.d("newInstance", "Failed to create instance for class: " + appletWebViewURLRouterHandlerClass, th);
            }
            a = appletWebViewURLRouterHandler;
        }
        return a;
    }

    public final void a(Host host, String url, boolean z) {
        String str;
        Intrinsics.checkParameterIsNotNull(url, "url");
        AppletWebViewURLRouterHandler appletWebViewURLRouterHandlerA = a(host);
        if (appletWebViewURLRouterHandlerA == null || host == null) {
            return;
        }
        FragmentActivity l = host.getL();
        FinAppInfo c = host.getC();
        Page pageR = host.r();
        String strH = (pageR == null || (str = pageR.K) == null) ? null : u.h(str);
        if (strH == null) {
            strH = "";
        }
        appletWebViewURLRouterHandlerA.onWebViewURLRouterChangeEvent(l, c, url, z, strH);
    }
}
