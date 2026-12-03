package com.finogeeks.lib.applet.page;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.g;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.refreshlayout.DefaultRefreshHeader;
import com.finogeeks.lib.applet.p009page.view.refreshlayout.FinRefreshLayout;
import com.finogeeks.lib.applet.p009page.view.refreshlayout.d;
import com.finogeeks.lib.applet.p009page.view.vconsole.VConsoleManager;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.m1;
import com.finogeeks.lib.applet.webview.WebView;
import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Page.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002 \u0001B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020 ¢\u0006\u0004\b%\u0010#J\u0019\u0010'\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\bH\u0004¢\u0006\u0004\b'\u0010\u0019J\r\u0010(\u001a\u00020 ¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020 ¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010\u0012J\u0019\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b.\u0010\u0019J\u0019\u00100\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b0\u0010\u0019J\u0017\u00102\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b2\u00103J\u0019\u0010\u001b\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b\u001b\u00106J\u001f\u00108\u001a\u00020 2\u0006\u00107\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020 ¢\u0006\u0004\b:\u0010)J5\u0010>\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;2\b\u00107\u001a\u0004\u0018\u00010\b2\b\u0010/\u001a\u0004\u0018\u00010\b2\b\u0010=\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b>\u0010?J\r\u0010$\u001a\u00020 ¢\u0006\u0004\b$\u0010)J\r\u0010@\u001a\u00020 ¢\u0006\u0004\b@\u0010)J\u001f\u0010C\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\bH\u0014¢\u0006\u0004\bC\u0010DJ\u001d\u0010E\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b¢\u0006\u0004\bE\u0010DJ'\u0010J\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00132\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020 H\u0016¢\u0006\u0004\bL\u0010)J\r\u0010M\u001a\u00020\u0010¢\u0006\u0004\bM\u0010\u0012J\u000f\u0010N\u001a\u00020\u0010H\u0016¢\u0006\u0004\bN\u0010\u0012J\u0017\u0010O\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bO\u0010\u0019J\u0017\u0010Q\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010\u0016J\u000f\u0010R\u001a\u00020\u0010H\u0016¢\u0006\u0004\bR\u0010\u0012J\u000f\u0010S\u001a\u00020\u0010H\u0016¢\u0006\u0004\bS\u0010\u0012J\u0017\u0010T\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bT\u0010\u0019J\r\u0010U\u001a\u00020\u0010¢\u0006\u0004\bU\u0010\u0012J\r\u0010V\u001a\u00020 ¢\u0006\u0004\bV\u0010)J%\u0010Z\u001a\u00020\u00102\u0006\u0010W\u001a\u00020\u00132\u0006\u0010X\u001a\u00020\u00132\u0006\u0010Y\u001a\u00020\b¢\u0006\u0004\bZ\u0010[J5\u0010]\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;2\b\u00107\u001a\u0004\u0018\u00010\b2\b\u0010/\u001a\u0004\u0018\u00010\b2\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b]\u0010?J\r\u0010^\u001a\u00020 ¢\u0006\u0004\b^\u0010)J)\u0010`\u001a\u00020\u00102\u0006\u00107\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\b\u0010\\\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\b`\u0010aJ'\u0010b\u001a\u00020\u00102\u0006\u00107\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\b\u0010\\\u001a\u0004\u0018\u00010_¢\u0006\u0004\bb\u0010aJ'\u0010e\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\b2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00100cH\u0002¢\u0006\u0004\be\u0010fJ\u001f\u0010h\u001a\u00020 2\u0006\u0010g\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020 ¢\u0006\u0004\bj\u0010)J\r\u0010k\u001a\u00020 ¢\u0006\u0004\bk\u0010)J\u0017\u0010n\u001a\u00020\u00102\u0006\u0010m\u001a\u00020lH\u0004¢\u0006\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010w\u001a\u00020p8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bw\u0010r\u001a\u0004\bx\u0010t\"\u0004\by\u0010vR\"\u0010z\u001a\u00020p8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bz\u0010r\u001a\u0004\b{\u0010t\"\u0004\b|\u0010vR'\u0010}\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0083\u0001\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0083\u0001\u0010~\u001a\u0006\b\u0084\u0001\u0010\u0080\u0001\"\u0006\b\u0085\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0015\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0089\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008d\u0001R\u0017\u0010$\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010\u008e\u0001R'\u0010<\u001a\u00020;8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\b<\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u00020 8\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008e\u0001R\u0017\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\t\u0010\u0095\u0001R,\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001b\u0010\u009d\u0001\u001a\u0004\u0018\u00010\b8\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0095\u0001R\u0017\u0010\u009e\u0001\u001a\u00020 8\u0004X\u0085\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u008e\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u009f\u0001¨\u0006¡\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/page/Page;", "Lcom/finogeeks/lib/applet/modules/swipebacklayout/FinSwipeBackLayout;", "Lcom/finogeeks/lib/applet/page/PageCore$Callback;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Landroid/content/Context;", f.X, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "pagePath", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "webApisManager", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Lcom/finogeeks/lib/applet/api/WebApisManager;Lcom/finogeeks/lib/applet/service/AppService;)V", "", "onAttachedToWindow", "()V", "", "backgroundColor", "setBackground", "(I)V", TypedValues.Custom.S_COLOR, "setBackgroundTextStyle", "(Ljava/lang/String;)V", "onDetachedFromWindowByDestroy", "getWebViewId", "()I", "getHtmlWebViewUrl", "()Ljava/lang/String;", "getPageViewUserAgent", "", "isVisible", "setCoverVisibility", "(Z)V", "isKeepPage", "setKeepPage", "navigationStyle", "addVConsoleContainer", "canHtmlWebViewGoBack", "()Z", "snapshotWholePage", "Landroid/graphics/Bitmap;", "captureContentAsBitmap", "(Z)Landroid/graphics/Bitmap;", "disablePullDownRefresh", "params", "enablePullDownRefresh", "path", "getNavigationBarTitleByPath", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;", "finWebView", "(Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;)I", "event", "hideToast", "(Ljava/lang/String;Ljava/lang/String;)Z", "htmlWebViewGoBack", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "callbackId", "invoke", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isPageScrolling", ImagesContract.URL, "openType", "loadContent", "(Ljava/lang/String;Ljava/lang/String;)V", "loadUrl", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "onDismissPip", "onNavigateBack", "onNavigateTo", "orientation", "onOrientationChanged", "onPagePause", "onPageResume", "onRedirectTo", "onServiceReady", "onTryInterceptNavigationBack", "scrollTop", "duration", "scrollId", "pageScrollTo", "(IILjava/lang/String;)V", "viewIds", "publish", "reloadHtmlWebView", "", "sendToPageJSBridge", "(Ljava/lang/String;Ljava/lang/String;[I)V", "sendToWebJSBridge", "Lkotlin/Function0;", "refreshAction", "setPullDownRefreshEnable", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "isLoading", "showToast", "(ZLjava/lang/String;)Z", "startPullDownRefresh", "stopPullDownRefresh", "Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleManager;", "vConsoleManager", "updateVConsoleContainerVisibility", "(Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleManager;)V", "Landroid/view/ViewGroup;", "pageLayout", "Landroid/view/ViewGroup;", "getPageLayout", "()Landroid/view/ViewGroup;", "setPageLayout", "(Landroid/view/ViewGroup;)V", "webLayout", "getWebLayout", "setWebLayout", "coverLayout", "getCoverLayout", "setCoverLayout", "hideMoreMenuBtnTemp", "Ljava/lang/Boolean;", "getHideMoreMenuBtnTemp", "()Ljava/lang/Boolean;", "setHideMoreMenuBtnTemp", "(Ljava/lang/Boolean;)V", "hideCloseBtnTemp", "getHideCloseBtnTemp", "setHideCloseBtnTemp", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "Lcom/finogeeks/lib/applet/service/AppService;", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Z", "Lcom/finogeeks/lib/applet/page/PageCore;", "getPageCore", "()Lcom/finogeeks/lib/applet/page/PageCore;", "setPageCore", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "pageOnPause", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/page/PageReferrerInfo;", "referrer", "Lcom/finogeeks/lib/applet/page/PageReferrerInfo;", "getReferrer$finapplet_release", "()Lcom/finogeeks/lib/applet/page/PageReferrerInfo;", "setReferrer$finapplet_release", "(Lcom/finogeeks/lib/applet/page/PageReferrerInfo;)V", ProtocolActivity.EXTRA_TITLE, "useStandaloneVConsole", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class Page extends com.finogeeks.lib.applet.i.n.a implements PageCore.g, ViewAttachLifecycleListener {
    protected ViewGroup A;
    protected ViewGroup B;
    public PageCore C;
    protected boolean D;
    protected String E;
    private l F;
    private Boolean G;
    private Boolean H;
    private boolean I;
    public final Host J;
    public String K;
    protected final com.finogeeks.lib.applet.api.f L;
    public final AppService M;
    public final FinAppConfig w;
    public final AppConfig x;
    protected final boolean y;
    protected ViewGroup z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.g$a */
    /* JADX INFO: compiled from: Page.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.g$b */
    /* JADX INFO: compiled from: Page.kt */
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Page.this.s();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.g$c */
    /* JADX INFO: compiled from: Page.kt */
    static final class c extends Lambda implements Function0<Unit> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Page.this.getPageCore().c();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Page(Context context, Host host, String pagePath, com.finogeeks.lib.applet.api.f webApisManager, AppService appService) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(webApisManager, "webApisManager");
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        this.J = host;
        this.K = pagePath;
        this.L = webApisManager;
        this.M = appService;
        this.w = host.getFinAppConfig();
        this.x = host.getAppConfig();
        this.y = VConsoleManager.j.a(context, host);
        ViewAttachLifecycleListener.a.a(ViewAttachLifecycleListener.a, this, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.b();
    }

    public void b(PageCore pageCore, String str, String str2, String str3) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
    }

    public void b(boolean z) {
        ViewAttachLifecycleListener.b.a(this, z);
    }

    public void c(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        FLog.d$default("Page", "Page route onNavigateTo view@" + getWebViewId() + ", url:" + url, null, 4, null);
        c(url, "navigateTo");
    }

    public void d(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        FLog.d$default("Page", "Page route onRedirectTo view@" + getWebViewId() + ", url:" + url, null, 4, null);
        c(url, "redirectTo");
    }

    public final boolean e() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getJ().d();
    }

    public final boolean f() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getJ().h();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getI() {
        return this.I;
    }

    protected final ViewGroup getCoverLayout() {
        ViewGroup viewGroup = this.B;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverLayout");
        }
        return viewGroup;
    }

    /* JADX INFO: renamed from: getHideCloseBtnTemp, reason: from getter */
    public final Boolean getH() {
        return this.H;
    }

    /* JADX INFO: renamed from: getHideMoreMenuBtnTemp, reason: from getter */
    public final Boolean getG() {
        return this.G;
    }

    public final String getHtmlWebViewUrl() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getHtmlWebViewUrl();
    }

    public final PageCore getPageCore() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore;
    }

    protected final ViewGroup getPageLayout() {
        ViewGroup viewGroup = this.z;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
        }
        return viewGroup;
    }

    public final String getPageViewUserAgent() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getCurrentPageUserAgent();
    }

    /* JADX INFO: renamed from: getReferrer$finapplet_release, reason: from getter */
    public final l getF() {
        return this.F;
    }

    protected final ViewGroup getWebLayout() {
        ViewGroup viewGroup = this.A;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webLayout");
        }
        return viewGroup;
    }

    public final int getWebViewId() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return a(pageCore.getPageWebView());
    }

    public final boolean h() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.g();
    }

    public boolean i() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.j();
    }

    public final void j() {
        FLog.d$default("Page", "Page route onDismissPip view@" + getWebViewId(), null, 4, null);
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        if (pageCore.getH() != null) {
            PageCore pageCore2 = this.C;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore2.setOpenType("dismissPip");
            PageCore pageCore3 = this.C;
            if (pageCore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore3.k();
        }
    }

    public void k() {
        FLog.d$default("Page", "Page route onNavigateBack view@" + getWebViewId(), null, 4, null);
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        if (pageCore.getH() != null) {
            PageCore pageCore2 = this.C;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore2.setOpenType("navigateBack");
            PageCore pageCore3 = this.C;
            if (pageCore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore3.k();
        }
    }

    public void l() {
        this.D = true;
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.n();
    }

    public void m() {
        this.D = false;
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.o();
    }

    public final void n() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.p();
    }

    public final boolean o() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        FLog.d$default("Page", "view@" + getWebViewId() + " onAttachedToWindow", null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    public void onDetachedFromWindowByDestroy() {
        FLog.d$default("Page", "view@" + getWebViewId() + " onDetachedFromWindowByDestroy", null, 4, null);
        Object systemService = getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = (InputMethodManager) (systemService instanceof InputMethodManager ? systemService : null);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 2);
        }
    }

    public final boolean p() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.x();
    }

    public final boolean q() {
        if (!this.x.isEnablePullDownRefresh(this.K)) {
            return false;
        }
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        FinRefreshLayout d = pageCore.getD();
        PageCore pageCore2 = this.C;
        if (pageCore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        if (pageCore2.isEnabled() && !d.getMRefreshing()) {
            d.startRefresh(true);
        }
        return true;
    }

    public final boolean r() {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        FinRefreshLayout d = pageCore.getD();
        if (!d.getMRefreshing()) {
            return true;
        }
        d.stopRefresh();
        return true;
    }

    public final void setBackground(int backgroundColor) {
        try {
            PageCore pageCore = this.C;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore.setBackgroundColor(backgroundColor);
            PageCore pageCore2 = this.C;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            Object mHeader = pageCore2.getD().getMHeader();
            if (mHeader instanceof View) {
                ((View) mHeader).setBackgroundColor(backgroundColor);
            }
        } catch (Exception e) {
            FLog.e("Page", null, e);
        }
    }

    public final void setBackgroundTextStyle(String color) {
        Intrinsics.checkParameterIsNotNull(color, "color");
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        d mHeader = pageCore.getD().getMHeader();
        if (mHeader instanceof DefaultRefreshHeader) {
            DefaultRefreshHeader defaultRefreshHeader = (DefaultRefreshHeader) mHeader;
            defaultRefreshHeader.getC().setTextColor(ColorUtil.parseColor(color));
            com.finogeeks.lib.applet.p009page.view.refreshlayout.c chrysanthemumView = defaultRefreshHeader.getB();
            if (TextUtils.equals(color, "#99ffffff")) {
                chrysanthemumView.a(Color.parseColor(AppConfig.COLOR_CHRYSANTHEMUM_START_LIGHT_GREY), Color.parseColor("#99ffffff"));
            } else {
                chrysanthemumView.a(Color.parseColor(AppConfig.COLOR_CHRYSANTHEMUM_START_DARK_GREY), Color.parseColor(AppConfig.COLOR_CHRYSANTHEMUM_END_DARK_GREY));
            }
        }
    }

    protected final void setCoverLayout(ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(viewGroup, "<set-?>");
        this.B = viewGroup;
    }

    public final void setCoverVisibility(boolean isVisible) {
        if (isVisible) {
            ViewGroup viewGroup = this.B;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverLayout");
            }
            viewGroup.setVisibility(0);
            return;
        }
        ViewGroup viewGroup2 = this.B;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverLayout");
        }
        viewGroup2.setVisibility(8);
    }

    public final void setHideCloseBtnTemp(Boolean bool) {
        this.H = bool;
    }

    public final void setHideMoreMenuBtnTemp(Boolean bool) {
        this.G = bool;
    }

    public final void setKeepPage(boolean isKeepPage) {
        this.I = isKeepPage;
    }

    public final void setPageCore(PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(pageCore, "<set-?>");
        this.C = pageCore;
    }

    protected final void setPageLayout(ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(viewGroup, "<set-?>");
        this.z = viewGroup;
    }

    public final void setReferrer$finapplet_release(l lVar) {
        this.F = lVar;
    }

    protected final void setWebLayout(ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(viewGroup, "<set-?>");
        this.A = viewGroup;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    private final void e(String str) {
        a(str, new b());
    }

    private final void f(String str) {
        a(str, new c());
    }

    protected final void a(String str) {
        if (this.y) {
            VConsoleManager vConsoleManagerJ = this.J.J();
            View viewB = vConsoleManagerJ.b();
            ViewParent parent = viewB.getParent();
            ViewGroup viewGroup = this.z;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
            }
            if (parent != viewGroup) {
                a(vConsoleManagerJ);
                if (parent != null) {
                    ((ViewGroup) parent).removeView(viewB);
                }
                if (str != null) {
                    vConsoleManagerJ.a(str);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                if (!this.J.isComponent()) {
                    layoutParams.addRule(3, R.id.navigationBar);
                }
                ViewGroup viewGroup2 = this.z;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
                }
                viewGroup2.addView(viewB, layoutParams);
                m1.c(viewB);
            }
        }
    }

    public final void b(String event, String params, int[] iArr) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        if (iArr == null || iArr.length == 0) {
            return;
        }
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        int viewId = pageCore.getPageWebView().getViewId();
        for (int i : iArr) {
            if (i == viewId) {
                PageCore pageCore2 = this.C;
                if (pageCore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                PageCore.b(pageCore2, event, params, null, null, 12, null);
                return;
            }
        }
    }

    public final void c(String url, String openType) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(openType, "openType");
        FLog.d$default("Page", "loadUrl(" + url + ", " + openType + ") view@" + getWebViewId(), null, 4, null);
        if (TextUtils.isEmpty(url)) {
            return;
        }
        this.K = url;
        b(url, openType);
    }

    protected void b(String url, String openType) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(openType, "openType");
        setBackground(this.x.getBackgroundColor(getContext(), url));
        String backgroundTextStyle = this.x.getBackgroundTextStyle(getContext(), url);
        Intrinsics.checkExpressionValueIsNotNull(backgroundTextStyle, "appConfig.getBackgroundTextStyle(context, url)");
        setBackgroundTextStyle(backgroundTextStyle);
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.a(openType);
    }

    public final String b(String str) {
        String str2 = this.E;
        if (str2 != null) {
            return str2;
        }
        String navigationBarTitleText = this.x.getNavigationBarTitleText(str);
        Intrinsics.checkExpressionValueIsNotNull(navigationBarTitleText, "appConfig.getNavigationBarTitleText(path)");
        return navigationBarTitleText;
    }

    protected final void a(VConsoleManager vConsoleManager) {
        Intrinsics.checkParameterIsNotNull(vConsoleManager, "vConsoleManager");
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        if (pageCore.d()) {
            vConsoleManager.c();
        } else {
            vConsoleManager.a();
        }
    }

    public void a(PageCore pageCore, String str, String str2, String str3) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        if (Intrinsics.areEqual("insertHTMLWebView", str)) {
            if (this.y) {
                VConsoleManager vConsoleManagerJ = this.J.J();
                ViewParent parent = vConsoleManagerJ.b().getParent();
                ViewGroup viewGroup = this.z;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
                }
                if (parent == viewGroup) {
                    vConsoleManagerJ.c();
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("removeHTMLWebView", str)) {
            if (this.y) {
                VConsoleManager vConsoleManagerJ2 = this.J.J();
                ViewParent parent2 = vConsoleManagerJ2.b().getParent();
                ViewGroup viewGroup2 = this.z;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
                }
                if (parent2 == viewGroup2) {
                    vConsoleManagerJ2.a();
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("enablePullDownRefresh", str)) {
            f(str2);
        } else if (Intrinsics.areEqual("disablePullDownRefresh", str)) {
            e(str2);
        }
    }

    public void a(String event, String params, int[] iArr) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        if (iArr == null || iArr.length == 0) {
            return;
        }
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        int viewId = pageCore.getPageWebView().getViewId();
        for (int i : iArr) {
            if (i == viewId) {
                PageCore pageCore2 = this.C;
                if (pageCore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                PageCore.a(pageCore2, event, params, null, null, 12, null);
                return;
            }
        }
    }

    public final boolean a(boolean z, String str) {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.a(z, str);
        return true;
    }

    public final boolean a(String event, String str) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.a(event, str);
        return true;
    }

    private final void a(String str, Function0<Unit> function0) {
        if (TextUtils.isEmpty(str)) {
            function0.invoke();
            return;
        }
        try {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("webviewIds");
            if (jSONArrayOptJSONArray == null) {
                function0.invoke();
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            if (length < 1) {
                function0.invoke();
                return;
            }
            for (int i = 0; i < length; i++) {
                if (jSONArrayOptJSONArray.optInt(i, -1) == getWebViewId()) {
                    function0.invoke();
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            function0.invoke();
        }
    }

    private final int a(FinWebView finWebView) {
        if (finWebView != null) {
            return finWebView.getViewId();
        }
        return 0;
    }

    public final Bitmap a(boolean z) {
        WebView pageWebView;
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        if (pageCore.d()) {
            PageCore pageCore2 = this.C;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageWebView = pageCore2.getJ().getWebView();
        } else {
            PageCore pageCore3 = this.C;
            if (pageCore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageWebView = pageCore3.getPageWebView();
        }
        return g.a(pageWebView, z);
    }

    public final void a(int i, int i2, Intent intent) {
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.getJ().a(i, i2, intent);
    }

    public void a(int i) {
        if (this.y) {
            VConsoleManager vConsoleManagerJ = this.J.J();
            ViewParent parent = vConsoleManagerJ.b().getParent();
            ViewGroup viewGroup = this.z;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
            }
            if (parent == viewGroup) {
                vConsoleManagerJ.a(i);
            }
        }
    }

    public final void a(int i, int i2, String scrollId) {
        Intrinsics.checkParameterIsNotNull(scrollId, "scrollId");
        PageCore pageCore = this.C;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        ObjectAnimator.ofInt(pageCore.getPageWebView().getInnerView(), "scrollY", i).setDuration(i2).start();
        PageCore pageCore2 = this.C;
        if (pageCore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore2.b(scrollId);
    }
}
