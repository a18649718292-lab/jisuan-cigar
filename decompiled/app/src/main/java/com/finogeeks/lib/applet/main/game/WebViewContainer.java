package com.finogeeks.lib.applet.main.game;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.model.GameConfig;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.utils.z0;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebViewClient;
import com.finogeeks.lib.applet.widget.ToastView;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import com.huawei.hms.network.embedded.x0;
import com.umeng.analytics.pro.bt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebViewContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002+.\u0018\u00002\u00020\u0001:\u0001AB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00112\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u000e0\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010 J\u000f\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0016\u0010)\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00102\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/finogeeks/lib/applet/main/game/WebViewContainer;", "Lcom/finogeeks/lib/applet/main/game/AbsGameContainer;", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "Lcom/finogeeks/lib/applet/main/host/AppHost;", "appHost", "Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "<init>", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Lcom/finogeeks/lib/applet/main/host/AppHost;Lcom/finogeeks/lib/applet/api/ApisManager;)V", "", "script", "Landroid/webkit/ValueCallback;", "valueCallback", "", "executeJavaScript", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "", "snapshotWholePage", "Landroid/graphics/Bitmap;", "captureContentAsBitmap", "(Z)Landroid/graphics/Bitmap;", "full", "Lkotlin/Function1;", "onGet", "getBitmap", "(ZLkotlin/jvm/functions/Function1;)V", "event", "params", "handleToastEvent", "(Ljava/lang/String;Ljava/lang/String;)Z", "initWebView", "()V", "injectGameJsWithHtml", "injectGameJson", "()Z", "isStartedUp", "onGameServiceReady", "startup", "Lcom/finogeeks/lib/applet/api/ApisManager;", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "isGameLoaded", "Z", "com/finogeeks/lib/applet/main/game/WebViewContainer$jsBridge$1", "jsBridge", "Lcom/finogeeks/lib/applet/main/game/WebViewContainer$jsBridge$1;", "com/finogeeks/lib/applet/main/game/WebViewContainer$lifecycleObserver$1", "lifecycleObserver", "Lcom/finogeeks/lib/applet/main/game/WebViewContainer$lifecycleObserver$1;", "Landroid/view/ViewGroup;", "playground", "Landroid/view/ViewGroup;", "getPlayground", "()Landroid/view/ViewGroup;", "Lcom/finogeeks/lib/applet/widget/ToastView;", "toastView$delegate", "Lkotlin/Lazy;", "getToastView", "()Lcom/finogeeks/lib/applet/widget/ToastView;", "toastView", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "webView$delegate", "getWebView", "()Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "webView", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebViewContainer extends com.finogeeks.lib.applet.main.game.a {
    static final /* synthetic */ KProperty[] k = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebViewContainer.class), "webView", "getWebView()Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebViewContainer.class), "toastView", "getToastView()Lcom/finogeeks/lib/applet/widget/ToastView;"))};
    private final ViewGroup d;
    private final Lazy e;
    private final Lazy f;
    private final g g;
    private final h h;
    private final AppHost i;
    private final com.finogeeks.lib.applet.api.c j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$a */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$b */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    public static final class b implements BitmapCallback {
        final /* synthetic */ Function1 a;

        b(Function1 function1) {
            this.a = function1;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            this.a.invoke(r);
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            this.a.invoke(null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$c */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    static final class c implements Runnable {
        final /* synthetic */ String c;

        c(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebViewContainer.this.h().show(false, this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$d */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    static final class d implements Runnable {
        final /* synthetic */ String c;

        d(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebViewContainer.this.h().show(true, this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$e */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    static final class e implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        e(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebViewContainer.this.h().hide(this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$f */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    public static final class f extends WebViewClient {
        f() {
        }

        private final WebResourceResponse getResource(File file) {
            if (!file.exists() || !file.isFile()) {
                FLog.e$default("WebViewContainer", "file is not exists:" + file.getAbsolutePath(), null, 4, null);
                return null;
            }
            try {
                WebResourceResponse webResourceResponse = new WebResourceResponse(s.g(file.getAbsolutePath()), "UTF-8", new FileInputStream(file));
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Origin", "*");
                map.put("Access-Control-Allow-Headers", x0.KEY_CONTENT_TYPE);
                map.put("Cache-Control", "no-store, no-cache");
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public void onPageFinished(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            super.onPageFinished(webView, str);
            WebViewContainer.this.i.u().a((String) null, false);
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public WebResourceResponse shouldInterceptRequest(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            WebResourceResponse finFileResource = FinFileResourceUtil.getFinFileResource(WebViewContainer.this.i, str);
            if (finFileResource != null) {
                return finFileResource;
            }
            AppConfig appConfig = WebViewContainer.this.i.getAppConfig();
            if (Intrinsics.areEqual((Object) (str != null ? Boolean.valueOf(StringsKt.startsWith$default(str, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) : null), (Object) true)) {
                FinAppHomeActivity finAppHomeActivityA = WebViewContainer.this.a();
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                return getResource(new File(appConfig.getLocalFileAbsolutePath(finAppHomeActivityA, str)));
            }
            if (str != null) {
                File frameworkDir = appConfig.getFrameworkDir(WebViewContainer.this.a());
                Intrinsics.checkExpressionValueIsNotNull(frameworkDir, "appConfig.getFrameworkDir(activity)");
                String absolutePath = frameworkDir.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "appConfig.getFrameworkDir(activity).absolutePath");
                String miniAppSourcePath = appConfig.getMiniAppSourcePath(WebViewContainer.this.a());
                Intrinsics.checkExpressionValueIsNotNull(miniAppSourcePath, "appConfig.getMiniAppSourcePath(activity)");
                boolean zA = d1.a(WebViewContainer.this.i.getC(), WebViewContainer.this.a());
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) absolutePath, false, 2, (Object) null) && zA) {
                    File streamLoadFrameworkFile = appConfig.getStreamLoadFrameworkFile(WebViewContainer.this.a());
                    return (!streamLoadFrameworkFile.exists() || streamLoadFrameworkFile.length() <= 0) ? super.shouldInterceptRequest(webView, str) : d1.b(WebViewContainer.this.a(), str, appConfig);
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) miniAppSourcePath, false, 2, (Object) null) && com.finogeeks.lib.applet.m.a.a.a(WebViewContainer.this.i.getAppId())) {
                    return d1.a(WebViewContainer.this.i, str, appConfig);
                }
                super.shouldInterceptRequest(webView, str);
            }
            return super.shouldInterceptRequest(webView, str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$g */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    public static final class g extends com.finogeeks.lib.applet.jsbridge.a {
        private final String b = "WebViewContainer";

        g() {
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public String a(String str, String str2) {
            return WebViewContainer.this.j.a(new Event(str, str2));
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public void b(String str, String str2, String callbackId) {
            Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
            WebViewContainer.this.j.b(new Event(str, str2, callbackId), this);
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public void c(String str, String str2) {
            IJSExecutor.a.a(WebViewContainer.this.c(), "javascript:ServiceJSBridge.invokeCallbackHandler(" + str + ',' + str2 + g4.l, null, 2, null);
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public void d(String str, String str2, String str3) {
            if (str == null) {
                return;
            }
            int iHashCode = str.hashCode();
            if (iHashCode == -1784860848) {
                str.equals("custom_event_gameConfigUpdate");
            } else if (iHashCode == -1690071917 && str.equals("custom_event_gameServiceReady")) {
                WebViewContainer.this.b().g();
            }
        }

        @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
        /* JADX INFO: renamed from: getBridgeTag */
        public String getO() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$h */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    public static final class h extends LifecycleObserverAdapter {
        h() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            WebViewContainer.this.c().destroy();
            super.onDestroy();
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            WebViewContainer.this.c().onPause();
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            WebViewContainer.this.c().onResume();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$i */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JR\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0013"}, d2 = {"com/finogeeks/lib/applet/main/game/WebViewContainer$onGameServiceReady$onLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "guaranteeInjectTask", "Ljava/lang/Runnable;", "getGuaranteeInjectTask", "()Ljava/lang/Runnable;", "onLayoutChange", "", bt.aC, "Landroid/view/View;", "left", "", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class i implements View.OnLayoutChangeListener {
        private final Runnable a = new a();
        final /* synthetic */ z0 c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$i$a */
        /* JADX INFO: compiled from: WebViewContainer.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                WebViewContainer.this.j();
                WebViewContainer.this.getD().removeOnLayoutChangeListener(i.this);
            }
        }

        i(z0 z0Var) {
            this.c = z0Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Runnable getA() {
            return this.a;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Configuration configuration = WebViewContainer.this.a().getResources().getConfiguration();
            if (!(!Intrinsics.areEqual(new z0(configuration.screenWidthDp, configuration.screenHeightDp), this.c))) {
                f1.a().removeCallbacks(this.a);
                f1.a().postDelayed(this.a, 100L);
            } else {
                WebViewContainer.this.getD().removeOnLayoutChangeListener(this);
                f1.a().removeCallbacks(this.a);
                WebViewContainer.this.j();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$j */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    static final class j extends Lambda implements Function0<ToastView> {
        final /* synthetic */ FinAppHomeActivity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(FinAppHomeActivity finAppHomeActivity) {
            super(0);
            this.c = finAppHomeActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ToastView invoke() {
            return new ToastView(this.c, WebViewContainer.this.i.getAppConfig());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.c$k */
    /* JADX INFO: compiled from: WebViewContainer.kt */
    static final class k extends Lambda implements Function0<com.finogeeks.lib.applet.p009page.view.webview.h> {
        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.p009page.view.webview.h invoke() {
            return WebViewContainer.this.i.v().getWebViewManager().b(WebViewContainer.this.i.getC());
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewContainer(FinAppHomeActivity activity, AppHost appHost, com.finogeeks.lib.applet.api.c apisManager) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(appHost, "appHost");
        Intrinsics.checkParameterIsNotNull(apisManager, "apisManager");
        this.i = appHost;
        this.j = apisManager;
        this.d = new FrameLayout(activity);
        this.e = LazyKt.lazy(new k());
        this.f = LazyKt.lazy(new j(activity));
        this.g = new g();
        this.h = new h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ToastView h() {
        Lazy lazy = this.f;
        KProperty kProperty = k[1];
        return (ToastView) lazy.getValue();
    }

    private final void i() {
        c().setOverScrollMode(2);
        c().setScrollBarStyle(0);
        c().setScrollBarEnabled(false, false);
        c().getSettings().setAllowFileAccessFromFileURLs(true);
        c().getSettings().setAllowUniversalAccessFromFileURLs(true);
        c().getSettings().setJavaScriptEnabled(true);
        c().setJSBridge(this.i, this.g);
        c().setWebViewClient(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (com.finogeeks.lib.applet.m.a.a.a(this.i.getAppId())) {
            d1.c(this.i, "game.js");
        }
        File gameJsFile = this.i.getAppConfig().getGameJsFile(a());
        if (!gameJsFile.exists()) {
            FLog.d$default("WebViewContainer", "injectGameJsWithHtml onSuccess gameJsFile not found", null, 4, null);
            return;
        }
        StringBuilder sb = new StringBuilder("javascript:window.injectHtml(document.body,{content:'<script charset=\"utf-8\" src=\"");
        Intrinsics.checkExpressionValueIsNotNull(gameJsFile, "gameJsFile");
        sb.append(gameJsFile.getAbsolutePath());
        sb.append("\"></script>'})");
        IJSExecutor.a.a(c(), sb.toString(), null, 2, null);
        b().m();
    }

    private final boolean k() {
        if (com.finogeeks.lib.applet.m.a.a.a(this.i.getAppId())) {
            d1.c(this.i, "game.json");
        }
        File gameJsonFile = this.i.getAppConfig().getGameJsonFile(a());
        if (gameJsonFile.exists()) {
            Intrinsics.checkExpressionValueIsNotNull(gameJsonFile, "gameJsonFile");
            try {
                GameConfig gameConfig = (GameConfig) CommonKt.getGSon().fromJson(FilesKt.readText$default(gameJsonFile, null, 1, null), GameConfig.class);
                GameManager gameManagerB = b();
                Intrinsics.checkExpressionValueIsNotNull(gameConfig, "gameConfig");
                return GameManager.a(gameManagerB, gameConfig, (Function1) null, 2, (Object) null);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public final com.finogeeks.lib.applet.p009page.view.webview.h c() {
        Lazy lazy = this.e;
        KProperty kProperty = k[0];
        return (com.finogeeks.lib.applet.p009page.view.webview.h) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.main.game.IGameContainer
    /* JADX INFO: renamed from: e, reason: from getter */
    public ViewGroup getD() {
        return this.d;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSExecutor
    public void executeJavaScript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        c().executeJavaScript(script, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.main.game.IGameContainer
    public void f() throws JSONException {
        String text$default;
        if (d()) {
            return;
        }
        i();
        this.i.getLifecycleRegistry().addObserver(this.h);
        AppConfig appConfig = this.i.getAppConfig();
        String miniAppSourcePath = appConfig.getMiniAppSourcePath(a());
        byte[] bArrA = d1.a(a(), this.i.getC(), "script/game-frame.html");
        if (bArrA != null) {
            text$default = new String(bArrA, Charsets.UTF_8);
        } else {
            File frameworkGameFrameHtml = appConfig.getFrameworkGameFrameHtml(a());
            Intrinsics.checkExpressionValueIsNotNull(frameworkGameFrameHtml, "appConfig.getFrameworkGameFrameHtml(activity)");
            text$default = FilesKt.readText$default(frameworkGameFrameHtml, null, 1, null);
        }
        String str = s.l(miniAppSourcePath) + File.separator;
        JSONObject jSONObjectA = com.finogeeks.lib.applet.service.d.a(this.i);
        MeasureManager c0 = this.i.getC0();
        String newHTML = c().a(text$default, c0 != null ? c0.c() : null, jSONObjectA, (JSONObject) null);
        com.finogeeks.lib.applet.p009page.view.webview.h hVarC = c();
        Intrinsics.checkExpressionValueIsNotNull(newHTML, "newHTML");
        hVarC.loadDataWithBaseURL(str, newHTML, "text/html", "UTF-8", null);
        getD().addView(c());
        getD().addView(h(), -1, -1);
    }

    @Override // com.finogeeks.lib.applet.main.game.IGameContainer
    public void g() {
        if (!k()) {
            j();
            return;
        }
        Configuration configuration = a().getResources().getConfiguration();
        i iVar = new i(new z0(configuration.screenWidthDp, configuration.screenHeightDp));
        getD().addOnLayoutChangeListener(iVar);
        f1.a().postDelayed(iVar.getA(), 200L);
    }

    public final boolean a(String str, String str2) {
        if (str == null) {
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1913642710) {
            if (!str.equals("showToast")) {
                return false;
            }
            f1.a().post(new c(str2));
            return true;
        }
        if (iHashCode != 216239514) {
            if (iHashCode == 724809599) {
                if (!str.equals("showLoading")) {
                    return false;
                }
                f1.a().post(new d(str2));
                return true;
            }
            if (iHashCode != 843366917 || !str.equals("hideToast")) {
                return false;
            }
        } else if (!str.equals("hideLoading")) {
            return false;
        }
        f1.a().post(new e(str, str2));
        return true;
    }

    @Override // com.finogeeks.lib.applet.main.game.IGameContainer
    public boolean d() {
        return getD().indexOfChild(c()) >= 0;
    }

    @Override // com.finogeeks.lib.applet.main.game.IGameContainer
    public void a(boolean z, Function1<? super Bitmap, Unit> onGet) {
        Intrinsics.checkParameterIsNotNull(onGet, "onGet");
        String appAvatar = this.i.getC().getAppAvatar();
        if (appAvatar == null || appAvatar.length() == 0) {
            onGet.invoke(null);
        } else {
            ImageLoader.INSTANCE.get(a()).load(appAvatar, new b(onGet));
        }
    }
}
