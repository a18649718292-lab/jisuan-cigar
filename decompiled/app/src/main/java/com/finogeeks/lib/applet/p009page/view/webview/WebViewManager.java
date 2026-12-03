package com.finogeeks.lib.applet.p009page.view.webview;

import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import android.webkit.WebView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.c1;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.l, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u000fJ\u001b\u0010\u001a\u001a\u00020\n*\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R!\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/WebViewManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "", "isPreCreate", "", "createWebView", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Z)V", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "generateFinPageWebView", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "Ljava/io/File;", "getSourceDir", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)Ljava/io/File;", "", TypedValues.TransitionType.S_FROM, "preCreateWebView", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Ljava/lang/String;)V", "preLoadViewHtmlWhenSubPackagesLoad", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "removeFinPageWebView", "preLoadViewHtml", "(Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "canPreLoadViewHtmlWhenSubPackagesLoad", "Z", "", "finPageWebViews$delegate", "Lkotlin/Lazy;", "getFinPageWebViews", "()Ljava/util/List;", "finPageWebViews", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebViewManager {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebViewManager.class), "finPageWebViews", "getFinPageWebViews()Ljava/util/List;"))};
    private final FragmentActivity a;
    private final Lazy b;
    private boolean c;
    private final Host d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.l$a */
    /* JADX INFO: compiled from: WebViewManager.kt */
    public static final class a extends LifecycleObserverAdapter {
        a() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            Iterator it = WebViewManager.this.a().iterator();
            while (it.hasNext()) {
                ((h) it.next()).destroy();
            }
            WebViewManager.this.a().clear();
            WebViewManager.this.d.getLifecycleRegistry().removeObserver(this);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.l$b */
    /* JADX INFO: compiled from: WebViewManager.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.l$c */
    /* JADX INFO: compiled from: WebViewManager.kt */
    static final class c extends Lambda implements Function0<List<h>> {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<h> invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.l$d */
    /* JADX INFO: compiled from: WebViewManager.kt */
    static final class d extends Lambda implements Function1<Context, h> {
        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h invoke(Context it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return new h(WebViewManager.this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.l$e */
    /* JADX INFO: compiled from: WebViewManager.kt */
    static final class e implements MessageQueue.IdleHandler {
        final /* synthetic */ FinAppInfo b;

        e(FinAppInfo finAppInfo) {
            this.b = finAppInfo;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            if (WebViewManager.this.a.isFinishing() || WebViewManager.this.a.isDestroyed() || this.b.isOfflineWeb()) {
                return false;
            }
            WebViewManager.this.a(this.b, true);
            return false;
        }
    }

    static {
        new b(null);
    }

    public WebViewManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.d = host;
        FragmentActivity l = host.getL();
        this.a = l;
        this.b = LazyKt.lazy(c.b);
        if (!ContextKt.isTablet(l) && host.getFinAppConfig().isAllowEnableWebViewSlowWholeDocumentDraw()) {
            try {
                WebView.enableSlowWholeDocumentDraw();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.d.getLifecycleRegistry().addObserver(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<h> a() {
        Lazy lazy = this.b;
        KProperty kProperty = e[0];
        return (List) lazy.getValue();
    }

    private final File d(FinAppInfo finAppInfo) {
        File fileB = c1.b(this.a, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion(), finAppInfo.getAppId());
        Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getMiniAppSo…inAppInfo.appId\n        )");
        return fileB;
    }

    public static /* synthetic */ void a(WebViewManager webViewManager, FinAppInfo finAppInfo, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        webViewManager.a(finAppInfo, str);
    }

    private final h c(FinAppInfo finAppInfo) {
        h hVar = (h) ContextKt.createWithConfigurationRestore(this.a, new d());
        a(hVar, finAppInfo);
        return hVar;
    }

    public final h b(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        if (a().isEmpty()) {
            a(this, finAppInfo, false, 2, (Object) null);
        }
        h hVarRemove = a().remove(0);
        FLog.d$default("WebViewManager", "removeFinPageWebView isViewHtmlPreLoadedWhenSubPackagesLoad : " + hVarRemove.c(), null, 4, null);
        return hVarRemove;
    }

    public final void a(FinAppInfo finAppInfo, String str) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        FLog.d$default("WebViewManager", "preCreateWebView from: " + str, null, 4, null);
        Looper.myQueue().addIdleHandler(new e(finAppInfo));
    }

    public static /* synthetic */ void a(WebViewManager webViewManager, FinAppInfo finAppInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        webViewManager.a(finAppInfo, z);
    }

    public final void a(FinAppInfo finAppInfo, boolean z) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        int size = a().size();
        FLog.d$default("WebViewManager", "createWebView isPreCreate: " + z + ", size: " + size, null, 4, null);
        if (size < 3) {
            a().add(c(finAppInfo));
            FLog.d$default("WebViewManager", "generateFinPageWebView size: " + a().size(), null, 4, null);
        }
    }

    public final void a(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        FLog.d$default("WebViewManager", "preLoadViewHtmlWhenSubPackagesLoad", null, 4, null);
        this.c = true;
        Iterator<T> it = a().iterator();
        while (it.hasNext()) {
            a((h) it.next(), finAppInfo);
        }
    }

    private final void a(h hVar, FinAppInfo finAppInfo) {
        if (!this.c) {
            FLog.d$default("WebViewManager", "preLoadViewHtml canPreLoadViewHtmlWhenSubPackagesLoad : " + this.c, null, 4, null);
            return;
        }
        PackageManager packageManager = hVar.b.v().getPackageManager();
        if (!packageManager.getF()) {
            FLog.d$default("WebViewManager", "preLoadViewHtml isSubpackagesLoad:" + packageManager.getF(), null, 4, null);
            return;
        }
        hVar.a(d(finAppInfo));
    }
}
