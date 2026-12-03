package com.finogeeks.lib.applet.service;

import android.content.Context;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.model.DebugInfo;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.client.RemoteDebugManager;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sdk.api.AppletCustomJSInjectionHandler;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebChromeClient;
import com.finogeeks.lib.applet.webview.WebViewClient;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebViewEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002RSB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u000fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0014H\u0016¢\u0006\u0004\b$\u0010%J5\u0010'\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010&\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0002¢\u0006\u0004\b'\u0010(J+\u0010,\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u000b2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014H\u0016¢\u0006\u0004\b/\u0010%J\u000f\u00100\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u000fJ\u0019\u00102\u001a\u0004\u0018\u00010\u00072\u0006\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010!J-\u00104\u001a\u00020\u000b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\"0\u00142\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0016¢\u0006\u0004\b4\u0010\u0019J\u000f\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\u000fJ\u000f\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u000fJ\u0019\u00107\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b7\u0010\u0012J\r\u00108\u001a\u00020\u000b¢\u0006\u0004\b8\u0010\u000fR\u001a\u00109\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001dR7\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020=0<j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020=`>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR7\u0010I\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020=0<j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020=`>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010BR\u001b\u0010L\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010\u001dR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010@\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/finogeeks/lib/applet/service/WebViewEngine;", "Lcom/finogeeks/lib/applet/service/AbsJSEngine;", "Lcom/finogeeks/lib/applet/service/IWebViewEngine;", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "<init>", "(Lcom/finogeeks/lib/applet/service/AppService;)V", "", "script", "Landroid/webkit/ValueCallback;", "valueCallback", "", "executeJavaScript", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "destroy", "()V", "paramsString", "checkInjectHtmlRecords", "(Ljava/lang/String;)V", "checkPendingInjectPackageJsRecords", "", "packageJss", "createInjectHtmlRecord", "(Ljava/util/List;Landroid/webkit/ValueCallback;)Ljava/lang/String;", "createPendingInjectPackageJsRecord", "(Ljava/util/List;Landroid/webkit/ValueCallback;)V", "serviceHtmlFilePath", "generateServiceHtmlByServiceJs", "getEngineId", "()Ljava/lang/String;", "init", "html", "injectJSToHTML", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/rest/model/Package;", WiseOpenHianalyticsData.UNION_RESULT, "injectPackageJSs", "(Ljava/util/List;)V", "js", "injectPackagesJs", "(Ljava/util/List;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "event", "params", "callbackId", "invoke", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "jsContentList", "loadExtJSList", "loadGameService", "path", "loadJSFile", "packages", "loadPackageJS", "loadSubpackagesService", "loadWholePackageService", "onInjectHtmlCallback", "setWebViewBackgroundTransparent", "bridgeTag", "Ljava/lang/String;", "getBridgeTag", "Ljava/util/HashMap;", "Lcom/finogeeks/lib/applet/service/ServiceInjectPackageJSRecord;", "Lkotlin/collections/HashMap;", "injectHtmlRecords$delegate", "Lkotlin/Lazy;", "getInjectHtmlRecords", "()Ljava/util/HashMap;", "injectHtmlRecords", "", "isSubpackagesLoad", "()Z", "pendingInjectPackageJsRecords$delegate", "getPendingInjectPackageJsRecords", "pendingInjectPackageJsRecords", "serviceHtmlContent$delegate", "getServiceHtmlContent", "serviceHtmlContent", "Lcom/finogeeks/lib/applet/service/WebViewEngine$ServiceWebView;", "serviceWebView$delegate", "getServiceWebView", "()Lcom/finogeeks/lib/applet/service/WebViewEngine$ServiceWebView;", "serviceWebView", "Companion", "ServiceWebView", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebViewEngine extends AbsJSEngine implements com.finogeeks.lib.applet.service.c {
    static final /* synthetic */ KProperty[] k = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebViewEngine.class), "serviceWebView", "getServiceWebView()Lcom/finogeeks/lib/applet/service/WebViewEngine$ServiceWebView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebViewEngine.class), "serviceHtmlContent", "getServiceHtmlContent()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebViewEngine.class), "injectHtmlRecords", "getInjectHtmlRecords()Ljava/util/HashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebViewEngine.class), "pendingInjectPackageJsRecords", "getPendingInjectPackageJsRecords()Ljava/util/HashMap;"))};
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final String j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$a */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$b */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    private static final class b extends FinWebView {
        private HashMap b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, FinAppConfig finAppConfig, FinAppInfo finAppInfo) {
            super(context, finAppConfig, false, finAppInfo);
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView, com.finogeeks.lib.applet.webview.WebView
        public void _$_clearFindViewByIdCache() {
            HashMap map = this.b;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView, com.finogeeks.lib.applet.webview.WebView
        public View _$_findCachedViewById(int i) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            View view = (View) this.b.get(Integer.valueOf(i));
            if (view != null) {
                return view;
            }
            View viewFindViewById = findViewById(i);
            this.b.put(Integer.valueOf(i), viewFindViewById);
            return viewFindViewById;
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView
        public String tag() {
            return "ServiceWebView";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$c */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    public static final class c extends WebChromeClient {
        final /* synthetic */ boolean b;

        c(boolean z) {
            this.b = z;
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Intrinsics.checkParameterIsNotNull(consoleMessage, "consoleMessage");
            ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
            if (messageLevel == ConsoleMessage.MessageLevel.ERROR) {
                FLog.d$default("WebViewEngine", "onConsoleMessage " + WebViewEngine.this.i().getAppId() + ", " + consoleMessage.lineNumber() + ", " + messageLevel + ", " + consoleMessage.message() + ", " + consoleMessage.sourceId(), null, 4, null);
            }
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public void onProgressChanged(IWebView webView, int i) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            FLog.d$default("WebViewEngine", "onProgressChanged " + i, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public void onReceivedTitle(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            if (this.b) {
                String strP = WebViewEngine.this.p();
                if (!Intrinsics.areEqual(str, strP)) {
                    webView.executeJavaScript("document.title = '" + strP + '\'', null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$d */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    public static final class d extends WebViewClient {
        d() {
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public void onPageFinished(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            if (!WebViewEngine.this.w() || WebViewEngine.this.i().isGame()) {
                return;
            }
            WebViewEngine.this.o();
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public WebResourceResponse shouldInterceptRequest(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            FLog.d$default("WebViewEngine", "shouldInterceptRequest " + str, null, 4, null);
            WebResourceResponse finFileResource = FinFileResourceUtil.getFinFileResource(WebViewEngine.this.getB(), str);
            if (finFileResource != null) {
                return finFileResource;
            }
            if (str != null) {
                File frameworkDir = WebViewEngine.this.f().getFrameworkDir(WebViewEngine.this.d());
                Intrinsics.checkExpressionValueIsNotNull(frameworkDir, "appConfig.getFrameworkDir(activity)");
                String absolutePath = frameworkDir.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "appConfig.getFrameworkDir(activity).absolutePath");
                String miniAppSourcePath = WebViewEngine.this.f().getMiniAppSourcePath(WebViewEngine.this.d());
                Intrinsics.checkExpressionValueIsNotNull(miniAppSourcePath, "appConfig.getMiniAppSourcePath(activity)");
                boolean zA = d1.a(WebViewEngine.this.i(), WebViewEngine.this.d());
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) absolutePath, false, 2, (Object) null) && !StringsKt.endsWith$default(str, "service.html", false, 2, (Object) null) && zA) {
                    File streamLoadFrameworkFile = WebViewEngine.this.f().getStreamLoadFrameworkFile(WebViewEngine.this.d());
                    Intrinsics.checkExpressionValueIsNotNull(streamLoadFrameworkFile, "appConfig.getStreamLoadFrameworkFile(activity)");
                    return (!streamLoadFrameworkFile.exists() || streamLoadFrameworkFile.length() <= 0) ? super.shouldInterceptRequest(webView, str) : d1.b(WebViewEngine.this.d(), str, WebViewEngine.this.f());
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) miniAppSourcePath, false, 2, (Object) null) && com.finogeeks.lib.applet.m.a.a.a(WebViewEngine.this.f().getAppId())) {
                    return d1.a(WebViewEngine.this.getB(), str, WebViewEngine.this.f());
                }
                super.shouldInterceptRequest(webView, str);
            }
            return super.shouldInterceptRequest(webView, str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$e */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    static final class e extends Lambda implements Function0<HashMap<String, com.finogeeks.lib.applet.service.e>> {
        public static final e b = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, com.finogeeks.lib.applet.service.e> invoke() {
            return new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$f */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    static final class f<T> implements ValueCallback<String> {
        public static final f a = new f();

        f() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            FLog.d$default("WebViewEngine", "injectPackageJss value: " + str, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$g */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "value", "", "onReceiveValue"}, k = 3, mv = {1, 1, 16})
    static final class g<T> implements ValueCallback<String> {
        final /* synthetic */ String b;
        final /* synthetic */ List c;
        final /* synthetic */ ValueCallback d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$g$a */
        /* JADX INFO: compiled from: WebViewEngine.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                WebViewEngine.this.m().c(g.this.c);
                WebViewEngine.this.r();
                g.this.d.onReceiveValue(null);
            }
        }

        g(String str, List list, ValueCallback valueCallback) {
            this.b = str;
            this.c = list;
            this.d = valueCallback;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            String strRemovePrefix;
            String strRemoveSuffix = null;
            FLog.d$default("WebViewEngine", "injectPackagesJs " + this.b + ", " + str, null, 4, null);
            if (str != null && (strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "\"")) != null) {
                strRemoveSuffix = StringsKt.removeSuffix(strRemovePrefix, (CharSequence) "\"");
            }
            if (strRemoveSuffix == null || StringsKt.isBlank(strRemoveSuffix)) {
                WebViewEngine.this.v().postDelayed(new a(), 200L);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$h */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    static final class h extends Lambda implements Function1<String, String> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str) {
            super(1);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String packageJs) {
            Intrinsics.checkParameterIsNotNull(packageJs, "packageJs");
            return "<script charset=\"utf-8\" src=\"" + this.b + g4.n + packageJs + "\" type=\"text/javascript\"></script>\n";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$i */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    static final class i extends Lambda implements Function0<HashMap<String, com.finogeeks.lib.applet.service.e>> {
        public static final i b = new i();

        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, com.finogeeks.lib.applet.service.e> invoke() {
            return new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$j */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    static final class j extends Lambda implements Function0<String> {
        public static final j b = new j();

        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<!DOCTYPE html>\n<html>\n<head>\n  <meta name=\"content-type\" content=\"text/html; charset=utf-8\">\n  <meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />\n  <script charset=\"utf-8\" src=\"../script/service.js\" type=\"text/javascript\"></script>\n</head>\n<body>\n</body>\n</html>";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.f$k */
    /* JADX INFO: compiled from: WebViewEngine.kt */
    static final class k extends Lambda implements Function0<b> {
        final /* synthetic */ AppService c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(AppService appService) {
            super(0);
            this.c = appService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            Context context = this.c.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "appService.context");
            b bVar = new b(context, WebViewEngine.this.h(), WebViewEngine.this.i());
            bVar.setVisibility(8);
            return bVar;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewEngine(AppService appService) {
        super(appService);
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        this.f = LazyKt.lazy(new k(appService));
        this.g = LazyKt.lazy(j.b);
        this.h = LazyKt.lazy(e.b);
        this.i = LazyKt.lazy(i.b);
        this.j = "WebViewEngine";
    }

    private final String d(String str) {
        MeasureManager c0;
        try {
            boolean zA = com.finogeeks.lib.applet.i.a.c.a(d(), getB().getFinAppConfig(), i());
            JSONObject jSONObjectC = (!(getB() instanceof AppHost) || (c0 = ((AppHost) getB()).getC0()) == null) ? null : c0.c();
            FragmentActivity fragmentActivityD = d();
            FinAppConfig.UIConfig uiConfig = h().getUiConfig();
            Intrinsics.checkExpressionValueIsNotNull(uiConfig, "finAppConfig.uiConfig");
            return com.finogeeks.lib.applet.service.d.a(fragmentActivityD, str, uiConfig.isUseNativeLiveComponent(), null, h().getPageCountLimit(), zA, k().getStartParams(), f(), jSONObjectC, com.finogeeks.lib.applet.service.d.a(getB()), com.finogeeks.lib.applet.service.d.a(i()), null);
        } catch (Exception e2) {
            FLog.e("WebViewEngine", "injectJSToHTML error", e2);
            return str;
        }
    }

    private final void e(String str) {
        FLog.d$default("WebViewEngine", "onInjectHtmlCallback " + str, null, 4, null);
        b(str);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        FLog.d$default("WebViewEngine", "checkPendingInjectPackageJsRecords start: " + t(), null, 4, null);
        if (!t().isEmpty()) {
            Iterator<Map.Entry<String, com.finogeeks.lib.applet.service.e>> it = t().entrySet().iterator();
            while (it.hasNext()) {
                com.finogeeks.lib.applet.service.e value = it.next().getValue();
                if (m().a(value.a())) {
                    value.b().onReceiveValue(null);
                    it.remove();
                }
            }
        }
        FLog.d$default("WebViewEngine", "checkPendingInjectPackageJsRecords end: " + t(), null, 4, null);
    }

    private final HashMap<String, com.finogeeks.lib.applet.service.e> s() {
        Lazy lazy = this.h;
        KProperty kProperty = k[2];
        return (HashMap) lazy.getValue();
    }

    private final HashMap<String, com.finogeeks.lib.applet.service.e> t() {
        Lazy lazy = this.i;
        KProperty kProperty = k[3];
        return (HashMap) lazy.getValue();
    }

    private final String u() {
        Lazy lazy = this.g;
        KProperty kProperty = k[1];
        return (String) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b v() {
        Lazy lazy = this.f;
        KProperty kProperty = k[0];
        return (b) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean w() {
        return m().getF();
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void destroy() {
        v().destroy();
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSExecutor
    public void executeJavaScript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        v().executeJavaScript(script, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    /* JADX INFO: renamed from: getBridgeTag, reason: from getter */
    public String getO() {
        return this.j;
    }

    public String p() {
        return "webview:" + String.valueOf(v().getViewId());
    }

    public final void q() {
        v().setBackgroundColor(0);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0125  */
    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void a() {
        String str;
        boolean zAreEqual;
        File serviceHtmlFile = c1.h(d(), i().getFinStoreConfig().getStoreName(), i().getFrameworkVersion());
        if (!serviceHtmlFile.exists()) {
            Intrinsics.checkExpressionValueIsNotNull(serviceHtmlFile, "serviceHtmlFile");
            File parentFile = serviceHtmlFile.getParentFile();
            Boolean boolValueOf = parentFile != null ? Boolean.valueOf(parentFile.exists()) : null;
            if (boolValueOf == null) {
                Intrinsics.throwNpe();
            }
            if (boolValueOf.booleanValue()) {
                zAreEqual = false;
            } else {
                File parentFile2 = serviceHtmlFile.getParentFile();
                zAreEqual = Intrinsics.areEqual((Object) (parentFile2 != null ? Boolean.valueOf(parentFile2.mkdirs()) : null), (Object) true);
            }
            try {
                serviceHtmlFile.createNewFile();
            } catch (IOException e2) {
                e2.printStackTrace();
                FLog.e("WebViewEngine", "service.html file create fail! makeDirs:" + zAreEqual + ", path:" + serviceHtmlFile.getAbsolutePath(), e2);
                j().a(new Error(Error.ErrorCodeServiceFileNotFound, "", u.a(d().getString(R.string.fin_applet_framework_load_failed), null, 1, null)), false);
                return;
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(serviceHtmlFile, "serviceHtmlFile");
        String absolutePath = serviceHtmlFile.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "serviceHtmlFile.absolutePath");
        c(absolutePath);
        String strD = d(FilesKt.readText$default(serviceHtmlFile, null, 1, null));
        if (FinAppProcessClient.INSTANCE.getAppletCustomJSInjectionHandler() == null) {
            str = strD;
        } else {
            AppletCustomJSInjectionHandler appletCustomJSInjectionHandler = FinAppProcessClient.INSTANCE.getAppletCustomJSInjectionHandler();
            if (appletCustomJSInjectionHandler == null) {
                Intrinsics.throwNpe();
            }
            List<String> jSContentList = appletCustomJSInjectionHandler.getJSContentList(d(), i());
            if (jSContentList == null || jSContentList.isEmpty()) {
                str = strD;
            } else {
                Iterator<String> it = jSContentList.iterator();
                String strReplaceFirst$default = strD;
                while (it.hasNext()) {
                    strReplaceFirst$default = StringsKt.replaceFirst$default(strReplaceFirst$default, "</head>", ("<script>" + it.next() + "</script>") + "\n </head>", false, 4, (Object) null);
                }
                str = strReplaceFirst$default;
            }
        }
        v().loadDataWithBaseURL(s.f(serviceHtmlFile.getParentFile()) + File.separator, str, "text/html", "UTF-8", null);
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void b() {
        if (Intrinsics.areEqual(i().getAppType(), "remoteDebug")) {
            DebugInfo debugInfo = i().getDebugInfo();
            RemoteDebugManager.B.a(d(), getB(), debugInfo.getChannelId(), debugInfo.getUrl());
        }
        boolean zAreEqual = Intrinsics.areEqual(getB().getC().getAppType(), "remoteDebug");
        if (zAreEqual) {
            v().executeJavaScript("document.title = '" + p() + '\'', null);
        }
        v().setJSBridge(getB(), this);
        v().setWebChromeClient(new c(zAreEqual));
        v().setWebViewClient(new d());
        getD().addView(v(), -1, -1);
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void c() {
        File file = new File(f().getMiniAppSourcePath(d()), "service.html");
        v().loadDataWithBaseURL(s.f(file.getParentFile()) + File.separator, d(FilesKt.readText$default(file, null, 1, null)), "text/html", "UTF-8", null);
    }

    private final void c(String str) {
        try {
            FilesKt.writeText$default(new File(str), u(), null, 2, null);
        } catch (Exception e2) {
            FLog.e("WebViewEngine", "generateServiceHtmlByServiceJs error", e2);
        }
    }

    private final void c(List<String> list, ValueCallback<String> valueCallback) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        com.finogeeks.lib.applet.service.e eVar = new com.finogeeks.lib.applet.service.e(string, list, valueCallback);
        t().put(string, eVar);
        FLog.d$default("WebViewEngine", "createPendingInjectPackageJsRecord: " + eVar, null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0076  */
    @Override // com.finogeeks.lib.applet.service.AbsJSEngine
    public void c(List<Package> result) {
        String str;
        List listEmptyList;
        JSONObject jSONObject;
        List<String> listA;
        Intrinsics.checkParameterIsNotNull(result, "result");
        File fileC = m().c();
        String strF = s.f(fileC);
        ArrayList arrayList = new ArrayList();
        boolean zIsLazyLoading = i().isLazyLoading();
        if (zIsLazyLoading) {
            if (!m().e("common.app.js")) {
                m().f("common.app.js");
                arrayList.add("common.app.js");
                str = "<script charset=\"utf-8\" src=\"" + strF + "/common.app.js\" type=\"text/javascript\"></script>\n";
            } else {
                str = "";
            }
        } else if (!m().e("pageframe.js")) {
            m().f("pageframe.js");
            arrayList.add("pageframe.js");
            str = "<script charset=\"utf-8\" src=\"" + strF + "/pageframe.js\" type=\"text/javascript\"></script>\n";
        } else {
            str = "";
        }
        String str2 = str;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(result, 10));
        for (Package r0 : result) {
            try {
                if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
                    byte[] bytes = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(fileC.getAbsolutePath() + File.separator + r0.getName() + c1.a), PackageManager.l.a());
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "bytes");
                    jSONObject = new JSONObject(new String(bytes, Charsets.UTF_8));
                } else {
                    jSONObject = new JSONObject(FilesKt.readText$default(new File(fileC + g4.n + PackageManager.l.b(r0)), null, 1, null));
                }
                String str3 = zIsLazyLoading ? "lazyCodes" : "links";
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str3);
                if (jSONArrayOptJSONArray == null || (listA = q.a(jSONArrayOptJSONArray)) == null) {
                    listEmptyList = null;
                } else {
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
                    for (String strA : listA) {
                        if (Intrinsics.areEqual(strA, "appservice.app.js")) {
                            strA = PackageManager.l.a(r0);
                        }
                        listEmptyList.add(strA);
                    }
                }
                FLog.d$default("WebViewEngine", "loadPackageJs " + str3 + " : " + listEmptyList, null, 4, null);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList2.add(listEmptyList);
        }
        for (String str4 : CollectionsKt.flatten(arrayList2)) {
            if (!m().e(str4)) {
                m().f(str4);
                arrayList.add(str4);
                str2 = str2 + "<script charset=\"utf-8\" src=\"" + strF + g4.n + str4 + "\" type=\"text/javascript\"></script>\n";
            }
        }
        FLog.d$default("WebViewEngine", "injectPackageJss content: " + str2, null, 4, null);
        if (!StringsKt.isBlank(str2)) {
            String string = new JSONObject().put("content", str2).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(\"content\", content).toString()");
            ValueCallback<String> valueCallback = f.a;
            a(arrayList, "javascript:window.injectHtml(document.head, " + string + ", \"" + b(arrayList, valueCallback) + "\")", valueCallback);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(result, 10));
        for (Package r3 : result) {
            if (u.b((CharSequence) r3.getName())) {
                m().b().add(r3.getName());
            }
            arrayList3.add(Unit.INSTANCE);
        }
    }

    private final String b(List<String> list, ValueCallback<String> valueCallback) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        com.finogeeks.lib.applet.service.e eVar = new com.finogeeks.lib.applet.service.e(string, list, valueCallback);
        s().put(string, eVar);
        FLog.d$default("WebViewEngine", "createInjectHtmlRecord: " + eVar, null, 4, null);
        return string;
    }

    private final void b(String str) {
        JSONObject jSONObject;
        String strOptString;
        FLog.d$default("WebViewEngine", "checkInjectHtmlRecords paramsString: " + str, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null || (strOptString = jSONObject.optString("callbackId")) == null || StringsKt.isBlank(strOptString)) {
            return;
        }
        FLog.d$default("WebViewEngine", "checkInjectHtmlRecords injectHtmlCallbacks: " + s(), null, 4, null);
        com.finogeeks.lib.applet.service.e eVar = s().get(strOptString);
        FLog.d$default("WebViewEngine", "checkInjectHtmlRecords serviceInjectPackageJsRecord: " + eVar, null, 4, null);
        if (eVar == null) {
            return;
        }
        m().c(eVar.a());
        eVar.b().onReceiveValue(strOptString);
        s().remove(strOptString);
    }

    @Override // com.finogeeks.lib.applet.service.AbsJSEngine, com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2, String callbackId) {
        Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
        if (str != null && str.hashCode() == -1170219711 && str.equals("injectHtmlCallback")) {
            e(str2);
        } else {
            super.b(str, str2, callbackId);
        }
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void a(List<Package> packages, ValueCallback<String> valueCallback) {
        List listEmptyList;
        String strB;
        String text$default;
        List<String> listA;
        Intrinsics.checkParameterIsNotNull(packages, "packages");
        Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
        PackageManager packageManagerM = m();
        File fileC = packageManagerM.c();
        String strF = s.f(fileC);
        boolean zIsLazyLoading = i().isLazyLoading();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
        for (Package r0 : packages) {
            try {
                if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
                    strB = PackageManager.l.a();
                } else {
                    strB = PackageManager.l.b(r0);
                }
                if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
                    byte[] byteContent = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(fileC.getAbsolutePath() + File.separator + r0.getName() + c1.a), strB);
                    Intrinsics.checkExpressionValueIsNotNull(byteContent, "byteContent");
                    text$default = new String(byteContent, Charsets.UTF_8);
                } else {
                    text$default = FilesKt.readText$default(new File(fileC + g4.n + strB), null, 1, null);
                }
                JSONObject jSONObject = new JSONObject(text$default);
                String str = zIsLazyLoading ? "lazyCodes" : "links";
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                if (jSONArrayOptJSONArray == null || (listA = q.a(jSONArrayOptJSONArray)) == null) {
                    listEmptyList = null;
                } else {
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
                    for (String strA : listA) {
                        if (Intrinsics.areEqual(strA, "appservice.app.js")) {
                            strA = PackageManager.l.a(r0);
                        }
                        listEmptyList.add(strA);
                    }
                }
                FLog.d$default("WebViewEngine", "loadPackageJs " + str + " : " + listEmptyList, null, 4, null);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        List<String> listFlatten = CollectionsKt.flatten(arrayList);
        FLog.d$default("WebViewEngine", "loadPackageJs allPackageJss: " + listFlatten, null, 4, null);
        if (listFlatten.isEmpty()) {
            FLog.d$default("WebViewEngine", "loadPackageJs allPackageJss is empty", null, 4, null);
            valueCallback.onReceiveValue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listFlatten) {
            if (!packageManagerM.e((String) obj)) {
                arrayList2.add(obj);
            }
        }
        FLog.d$default("WebViewEngine", "loadPackageJs packageJss: " + arrayList2, null, 4, null);
        if (arrayList2.isEmpty()) {
            FLog.d$default("WebViewEngine", "loadPackageJs packageJss is empty", null, 4, null);
            if (packageManagerM.a(listFlatten)) {
                FLog.d$default("WebViewEngine", "loadPackageJs all packages js is load completed", null, 4, null);
                valueCallback.onReceiveValue(null);
            } else {
                c(listFlatten, valueCallback);
            }
        } else {
            packageManagerM.b(arrayList2);
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "\n", null, null, 0, null, new h(strF), 30, null);
            FLog.d$default("WebViewEngine", "loadPackageJs content: " + strJoinToString$default, null, 4, null);
            String string = new JSONObject().put("content", strJoinToString$default).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(\"content\", content).toString()");
            a(arrayList2, "javascript:window.injectHtml(document.head, " + string + ", \"" + b(arrayList2, valueCallback) + "\")", valueCallback);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
        for (Package r3 : packages) {
            if (u.b((CharSequence) r3.getName())) {
                packageManagerM.b().add(r3.getName());
            }
            arrayList3.add(Unit.INSTANCE);
        }
    }

    private final void a(List<String> list, String str, ValueCallback<String> valueCallback) {
        FLog.d$default("WebViewEngine", "injectPackagesJs " + str, null, 4, null);
        v().executeJavaScript(str, new g(str, list, valueCallback));
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public String a(String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        String miniAppSourcePath = f().getMiniAppSourcePath(d());
        if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
            byte[] bArrA = d1.a(getB(), path, miniAppSourcePath);
            if (bArrA != null) {
                return new String(bArrA, Charsets.UTF_8);
            }
            return null;
        }
        File file = new File(miniAppSourcePath, path);
        if (file.exists()) {
            return s.e(file);
        }
        return null;
    }
}
