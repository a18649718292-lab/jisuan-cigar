package com.finogeeks.lib.applet.webview;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.i, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebViewFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/webview/WebViewFactory;", "", "<init>", "()V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebViewFactory {
    public static final a a = new a(null);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.i$a */
    /* JADX INFO: compiled from: WebViewFactory.kt */
    public static final class a {
        private a() {
        }

        public final IWebView a(Context context, boolean z, FinAppConfig finAppConfig, boolean z2, FinAppInfo finAppInfo) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
            if (z) {
                TbsWebView tbsWebView = new TbsWebView(a(context), z2);
                FLog.d$default("WebViewFactory", "create TbsWebView:" + tbsWebView.getViewId(), null, 4, null);
                return tbsWebView;
            }
            WebKitWebView webKitWebView = new WebKitWebView(a(context), finAppConfig, z2, finAppInfo);
            FLog.d$default("WebViewFactory", "create WebKitWebView:" + webKitWebView.getViewId(), null, 4, null);
            return webKitWebView;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Context a(Context context) {
            if (Build.VERSION.SDK_INT >= 23) {
                return context;
            }
            Context contextCreateConfigurationContext = context.createConfigurationContext(new Configuration());
            Intrinsics.checkExpressionValueIsNotNull(contextCreateConfigurationContext, "context.createConfigurat…nContext(Configuration())");
            return contextCreateConfigurationContext;
        }
    }
}
