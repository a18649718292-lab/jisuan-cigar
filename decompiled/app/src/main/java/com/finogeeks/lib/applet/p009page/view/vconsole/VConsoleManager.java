package com.finogeeks.lib.applet.p009page.view.vconsole;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.m1;
import com.umeng.analytics.pro.f;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VConsoleManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u000e*\u0001,\u0018\u00002\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0017\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\bJ\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\bJ\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\bR\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00103\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u0010\u001c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00104R\u0016\u00105\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106¨\u00069"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "checkShowContainer", "()V", "Landroid/view/View;", "getContainer", "()Landroid/view/View;", AppConfig.NAVIGATION_STYLE_HIDE, "hideContainer", "hideVConsoleContent", "loadConsoleJS", "", "orientation", "onOrientationChanged", "(I)V", "", "event", "params", "sendToVConsoleJSBridge", "(Ljava/lang/String;Ljava/lang/String;)V", "viewIds", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "navigationStyle", "setNavigationStyle", "(Ljava/lang/String;)V", "ensureBtnInsideLayout", "setVConsoleBtnLimitArea", "(IZ)V", "show", "showContainer", "showVConsoleContent", "Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleLayout;", "container", "Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleLayout;", "Landroidx/fragment/app/FragmentActivity;", f.X, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "com/finogeeks/lib/applet/page/view/vconsole/VConsoleManager$jsBridge$1", "jsBridge", "Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleManager$jsBridge$1;", "navigationBarHeight$delegate", "Lkotlin/Lazy;", "getNavigationBarHeight", "()I", "navigationBarHeight", "Ljava/lang/String;", "showContainerIsReady", "Z", "vConsoleInitialized", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VConsoleManager {
    static final /* synthetic */ KProperty[] i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VConsoleManager.class), "navigationBarHeight", "getNavigationBarHeight()I"))};
    public static final b j = new b(null);
    private final FragmentActivity a;
    private boolean b;
    private final Lazy c;
    private String d;
    private boolean e;
    private final VConsoleLayout f;
    private final c g;
    private final Host h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.b$a */
    /* JADX INFO: compiled from: VConsoleManager.kt */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            VConsoleManager.this.h();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.b$b */
    /* JADX INFO: compiled from: VConsoleManager.kt */
    public static final class b {
        private b() {
        }

        private final boolean b(Context context, FinAppInfo finAppInfo) {
            StringBuilder sb = new StringBuilder();
            sb.append(a(context, finAppInfo));
            sb.append("console.js");
            return new File(sb.toString()).exists() || d1.a(finAppInfo, context, "/script/console.js");
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Context context, Host host) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(host, "host");
            FinAppConfig finAppConfig = host.getFinAppConfig();
            FinAppInfo c = host.getC();
            return com.finogeeks.lib.applet.i.a.c.a(context, finAppConfig, c) && b(context, c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String a(Context context, FinAppInfo finAppInfo) {
            StringBuilder sb = new StringBuilder();
            File fileG = c1.g(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion());
            Intrinsics.checkExpressionValueIsNotNull(fileG, "StorageUtil.getFramework…workVersion\n            )");
            sb.append(fileG.getAbsolutePath());
            sb.append(File.separator);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.b$c */
    /* JADX INFO: compiled from: VConsoleManager.kt */
    public static final class c extends com.finogeeks.lib.applet.jsbridge.a {
        private final String b = "VConsoleManager";

        c() {
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public void b(String str, String str2, String callbackId) {
            Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
            if (Intrinsics.areEqual(str, "hideVConsole")) {
                VConsoleManager.this.f();
            }
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public void d(String str, String str2, String str3) {
            if (str2 == null || Intrinsics.areEqual(str2, "undefined")) {
                str2 = "{}";
            }
            String str4 = str2;
            FinWebView vConsoleWebView = VConsoleManager.this.f.getC();
            if (vConsoleWebView != null) {
                HostBase.sendToServiceJSBridge$default(VConsoleManager.this.h, str, str4, Integer.valueOf(vConsoleWebView.getViewId()), null, 8, null);
            }
        }

        @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
        /* JADX INFO: renamed from: getBridgeTag */
        public String getS() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.b$d */
    /* JADX INFO: compiled from: VConsoleManager.kt */
    static final class d extends Lambda implements Function0<Integer> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            MeasureManager c0;
            if (!(VConsoleManager.this.h instanceof AppHost) || (c0 = ((AppHost) VConsoleManager.this.h).getC0()) == null) {
                return 0;
            }
            return c0.e();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.b$e */
    /* JADX INFO: compiled from: VConsoleManager.kt */
    static final class e implements Runnable {
        final /* synthetic */ boolean c;
        final /* synthetic */ Page d;
        final /* synthetic */ int e;

        e(boolean z, Page page, int i) {
            this.c = z;
            this.d = page;
            this.e = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int statusBarHeightInPixel = 0;
            if (VConsoleManager.this.h.isComponent()) {
                VConsoleManager.this.f.a(0, 0, this.c);
                return;
            }
            Page page = this.d;
            boolean z = (page instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) page).z();
            Page page2 = this.d;
            int realTabBarHeight = page2 instanceof com.finogeeks.lib.applet.page.b ? ((com.finogeeks.lib.applet.page.b) page2).getRealTabBarHeight() : 0;
            if (z) {
                statusBarHeightInPixel = realTabBarHeight;
                realTabBarHeight = 0;
            }
            String str = VConsoleManager.this.d;
            int iHashCode = str.hashCode();
            if (iHashCode != -1349088399) {
                if (iHashCode == 1544803905 && str.equals("default")) {
                    VConsoleManager.this.f.a(statusBarHeightInPixel, realTabBarHeight, this.c);
                    return;
                }
            } else if (str.equals(AppConfig.NAVIGATION_STYLE_CUSTOM)) {
                if (!z) {
                    statusBarHeightInPixel = VConsoleManager.this.e();
                }
                if (this.e == 1 && !z) {
                    statusBarHeightInPixel += ContextKt.getStatusBarHeightInPixel(VConsoleManager.this.a);
                }
                VConsoleManager.this.f.a(statusBarHeightInPixel, realTabBarHeight, this.c);
                return;
            }
            if (this.e == 1) {
                int statusBarHeightInPixel2 = ContextKt.getStatusBarHeightInPixel(VConsoleManager.this.a);
                if (!z) {
                    statusBarHeightInPixel += statusBarHeightInPixel2;
                }
                statusBarHeightInPixel = RangesKt.coerceAtLeast(statusBarHeightInPixel, statusBarHeightInPixel2);
            }
            VConsoleManager.this.f.a(statusBarHeightInPixel, realTabBarHeight, this.c);
        }
    }

    public VConsoleManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.h = host;
        this.a = host.getL();
        this.c = LazyKt.lazy(new d());
        this.d = "default";
        VConsoleLayout vConsoleLayout = new VConsoleLayout(host);
        vConsoleLayout.setVisibility(8);
        if (host.isComponent()) {
            vConsoleLayout.setVConsoleBtnMarginBottom$finapplet_release(0);
        }
        vConsoleLayout.getB().setOnClickListener(new a());
        this.f = vConsoleLayout;
        this.g = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int e() {
        Lazy lazy = this.c;
        KProperty kProperty = i[0];
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() throws JSONException {
        FLog.i$default("VConsoleManager", "show", null, 4, null);
        this.f.getB().setVisibility(8);
        if (this.f.getC() != null) {
            i();
        } else {
            this.f.a().setJSBridge(this.h, this.g);
            g();
        }
    }

    private final void i() throws JSONException {
        FinWebView vConsoleWebView = this.f.getC();
        if (vConsoleWebView != null) {
            vConsoleWebView.setVisibility(0);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", "show");
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "jsonObject.toString()");
        a("onVConsoleEvent", string);
    }

    private final void a(int i2, boolean z) {
        if (this.h.getC().isGame()) {
            this.f.a(0, 0, true);
            return;
        }
        Page pageR = this.h.r();
        if (pageR != null) {
            pageR.post(new e(z, pageR, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        FLog.i$default("VConsoleManager", AppConfig.NAVIGATION_STYLE_HIDE, null, 4, null);
        this.f.getB().setVisibility(0);
        FinWebView vConsoleWebView = this.f.getC();
        if (vConsoleWebView != null) {
            vConsoleWebView.setVisibility(8);
        }
    }

    private final void g() {
        FLog.d$default("VConsoleManager", "loadConsoleJs", null, 4, null);
        String str = "file://" + j.a(this.a, this.h.getC());
        FinWebView vConsoleWebView = this.f.getC();
        if (vConsoleWebView != null) {
            vConsoleWebView.loadDataWithBaseURL(str, "<!DOCTYPE html><html><head><meta name=\"content-type\" content=\"text/html; charset=utf-8\"><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no, viewport-fit=cover\"><script charset=\"utf-8\" src=\"console.js\" type=\"text/javascript\"></script></head><body></body></html>", "text/html", "utf-8", null);
        }
    }

    public final View b() {
        return this.f;
    }

    public final void c() {
        this.f.setVisibility(4);
    }

    public final void d() {
        this.e = true;
        this.f.setVisibility(0);
        m1.c(this.f);
        a(ContextKt.screenOrientation(this.a), true);
    }

    public final void a(String navigationStyle) {
        Intrinsics.checkParameterIsNotNull(navigationStyle, "navigationStyle");
        this.d = navigationStyle;
        a(ContextKt.screenOrientation(this.a), this.e);
    }

    public final void a(int i2) {
        a(i2, false);
        this.f.b();
    }

    public final boolean a(String str, String str2, String str3) throws JSONException {
        FinWebView vConsoleWebView = this.f.getC();
        if (vConsoleWebView == null) {
            return false;
        }
        int[] iArrA = q.a(str3);
        if (!ArraysKt.contains(iArrA, vConsoleWebView.getViewId())) {
            return false;
        }
        a(str, str2);
        if (Intrinsics.areEqual(str, "custom_event_initLogs") && !this.b) {
            this.b = true;
            i();
        }
        return iArrA.length == 1;
    }

    private final void a(String str, String str2) {
        FinWebView vConsoleWebView = this.f.getC();
        if (vConsoleWebView != null) {
            IJSBridgeEventSender.a.a(vConsoleWebView, str, str2, null, null, 12, null);
        }
    }

    public final void a() {
        if (this.e) {
            this.f.setVisibility(0);
            m1.c(this.f);
        }
    }
}
