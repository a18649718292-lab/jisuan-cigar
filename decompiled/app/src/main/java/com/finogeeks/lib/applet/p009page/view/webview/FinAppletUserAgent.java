package com.finogeeks.lib.applet.p009page.view.webview;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.ext.u;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.f;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletUserAgent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/FinAppletUserAgent;", "", "()V", "MINIPROGRAM_FLAG", "", "buildUserAgent", f.X, "Landroid/content/Context;", bd.d, "isMiniProgram", "", "getCustomWebViewUserAgent", "getH5UserAgent", "getUserAgent", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppletUserAgent {
    public static final FinAppletUserAgent a = new FinAppletUserAgent();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.d$a */
    /* JADX INFO: compiled from: FinAppletUserAgent.kt */
    static final class a extends Lambda implements Function1<String, String> {
        public static final a b = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "FinChat";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.d$b */
    /* JADX INFO: compiled from: FinAppletUserAgent.kt */
    static final class b extends Lambda implements Function1<String, String> {
        public static final b b = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "finogeeks";
        }
    }

    private FinAppletUserAgent() {
    }

    public final String a(Context context, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return a(context, str, false);
    }

    public final String b(Context context, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return a(context, str, true);
    }

    private final String a(Context context, String str, boolean z) {
        String strA = a(context);
        String strA2 = FinAppEnv.INSTANCE.isInit() ? u.a(FinAppEnv.INSTANCE.getFinAppConfig().getProductIdentification(), b.b) : "finogeeks";
        String strA3 = FinAppEnv.INSTANCE.isInit() ? u.a(FinAppEnv.INSTANCE.getFinAppConfig().getProductIdentification(), a.b) : "FinChat";
        String str2 = z ? "miniprogram; " : "";
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("%s Provider/" + strA2 + " (" + str2 + strA3 + "; runtimeSdkVersion/%s) %s", Arrays.copyOf(new Object[]{str, "2.54.3", strA}, 3));
        Intrinsics.checkExpressionValueIsNotNull(str3, "java.lang.String.format(format, *args)");
        return str3;
    }

    private final String a(Context context) {
        if (FinAppProcess.INSTANCE.a(context)) {
            String customWebViewUserAgent = FinAppEnv.INSTANCE.getFinAppConfig().getCustomWebViewUserAgent();
            return customWebViewUserAgent != null ? customWebViewUserAgent : "";
        }
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        String customWebViewUserAgent2 = finAppConfig != null ? finAppConfig.getCustomWebViewUserAgent() : null;
        return customWebViewUserAgent2 != null ? customWebViewUserAgent2 : "";
    }
}
