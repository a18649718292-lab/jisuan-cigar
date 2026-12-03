package com.finogeeks.lib.applet.p009page.view.webview;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import android.widget.Toast;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.jsbridge.IJSBridge;
import com.finogeeks.lib.applet.jsbridge.JSInterface;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.m1;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebView;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinWebView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000 ,2\u00020\u0001:\u0002,-B)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0002\u0010\fJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0012\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\u0018\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010'J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0018H\u0016J\b\u0010*\u001a\u00020+H&R$\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00078B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;", "Lcom/finogeeks/lib/applet/webview/WebView;", f.X, "Landroid/content/Context;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "forShowComponent", "", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/client/FinAppConfig;ZLcom/finogeeks/lib/applet/client/FinAppInfo;)V", "isH5Page", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/client/FinAppConfig;ZLcom/finogeeks/lib/applet/client/FinAppInfo;Z)V", "enabled", "isAccessibilityEnabled", "()Z", "setAccessibilityEnabled", "(Z)V", "isAccessibilityEnabledOriginal", "Ljava/lang/Boolean;", "destroy", "", "fixedAccessibilityInjectorException", "getWebViewMixedContentMode", "", "initSetting", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "releaseConfigCallback", "removeJavaInterface", "resetAccessibilityEnabled", "setJSBridge", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "jsBridge", "Lcom/finogeeks/lib/applet/jsbridge/IJSBridge;", "setOnScrollListener", "onScrollListener", "Lcom/finogeeks/lib/applet/page/view/webview/FinWebView$OnScrollListener;", "setOverScrollMode", "mode", "tag", "", "Companion", "OnScrollListener", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class FinWebView extends WebView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "FinWebView";
    private HashMap _$_findViewCache;
    private Boolean isAccessibilityEnabledOriginal;
    private final boolean isH5Page;

    /* JADX INFO: compiled from: FinWebView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/FinWebView$OnScrollListener;", "", "onScrollChanged", "", "l", "", bt.aG, "oldl", "oldt", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface OnScrollListener {
        void onScrollChanged(int l, int t, int oldl, int oldt);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.FinWebView$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FinWebView.kt */
    public static final class Companion {
        private Companion() {
        }

        public final Pair<Boolean, String> a(Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            String string = e.getCause() == null ? e.toString() : String.valueOf(e.getCause());
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(e)");
            if (!StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) "android.content.pm.PackageManager$NameNotFoundException", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) "java.lang.RuntimeException: Cannot load WebView", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) "com.tencent.smtt.sdk.WebViewFactory$MissingWebViewPackageException: Failed to load WebView provider: No WebView installed", false, 2, (Object) null)) {
                return new Pair<>(false, string);
            }
            FLog.e$default(FinWebView.TAG, "isWebViewPackageException" + e.getMessage(), null, 4, null);
            return new Pair<>(true, "WebView load failed, " + string);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FinWebView.kt */
    public static final class b implements IWebView.b {
        final /* synthetic */ OnScrollListener a;

        b(OnScrollListener onScrollListener) {
            this.a = onScrollListener;
        }

        @Override // com.finogeeks.lib.applet.webview.IWebView.b
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            OnScrollListener onScrollListener = this.a;
            if (onScrollListener != null) {
                onScrollListener.onScrollChanged(i, i2, i3, i4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinWebView(Context context, FinAppConfig finAppConfig, boolean z, FinAppInfo finAppInfo, boolean z2) {
        super(context, finAppConfig, z, finAppInfo, null, 16, null);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        this.isH5Page = z2;
        initSetting();
    }

    private final void fixedAccessibilityInjectorException() {
    }

    private final int getWebViewMixedContentMode(Context context) {
        if (FinAppProcess.INSTANCE.a(context)) {
            return FinAppEnv.INSTANCE.getFinAppConfig().getWebViewMixedContentMode();
        }
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig != null) {
            return finAppConfig.getWebViewMixedContentMode();
        }
        return -1;
    }

    private final void initSetting() {
        String strB;
        fixedAccessibilityInjectorException();
        removeJavaInterface();
        WebSettings settings = getSettings();
        settings.setMinimumFontSize(1);
        settings.setTextZoom(100);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);
        settings.setSupportMultipleWindows(false);
        settings.setCacheMode(-1);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        File appWebView = getContext().getDir("app_webview", 0);
        if (!appWebView.exists()) {
            appWebView.mkdirs();
        }
        Intrinsics.checkExpressionValueIsNotNull(appWebView, "appWebView");
        String path = appWebView.getPath();
        settings.setGeolocationDatabasePath(path);
        settings.setDatabasePath(path);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        int webViewMixedContentMode = getWebViewMixedContentMode(context);
        if (webViewMixedContentMode == 0 || webViewMixedContentMode == 1 || webViewMixedContentMode == 2) {
            settings.setMixedContentMode(webViewMixedContentMode);
        }
        String userAgentString = settings.getUserAgentString();
        if (TextUtils.isEmpty(FinAppEnv.INSTANCE.getUserAgent())) {
            FinAppEnv finAppEnv = FinAppEnv.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(userAgentString, "userAgentString");
            finAppEnv.setUserAgent(userAgentString);
        }
        if (this.isH5Page) {
            FinAppletUserAgent finAppletUserAgent = FinAppletUserAgent.a;
            Context context2 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            strB = finAppletUserAgent.a(context2, userAgentString);
        } else {
            FinAppletUserAgent finAppletUserAgent2 = FinAppletUserAgent.a;
            Context context3 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            strB = finAppletUserAgent2.b(context3, userAgentString);
        }
        settings.setUserAgentString(strB);
        setScrollBarEnabled(false, false);
        onResume();
        resumeTimers();
    }

    private final boolean isAccessibilityEnabled() {
        Object systemService = getContext().getSystemService("accessibility");
        if (systemService != null) {
            return ((AccessibilityManager) systemService).isEnabled();
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
    }

    private final void releaseConfigCallback() {
    }

    private final void removeJavaInterface() {
        try {
            Method method = getClass().getMethod("removeJavascriptInterface", String.class);
            if (method != null) {
                method.invoke(this, "searchBoxJavaBridge_");
                method.invoke(this, "accessibility");
                method.invoke(this, "accessibilityTraversal");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void resetAccessibilityEnabled() {
        Boolean bool = this.isAccessibilityEnabledOriginal;
        if (bool != null) {
            if (bool == null) {
                Intrinsics.throwNpe();
            }
            setAccessibilityEnabled(bool.booleanValue());
        }
    }

    private final void setAccessibilityEnabled(boolean z) {
        Object systemService = getContext().getSystemService("accessibility");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        try {
            Method setAccessibilityState = accessibilityManager.getClass().getDeclaredMethod("setAccessibilityState", Boolean.TYPE);
            Intrinsics.checkExpressionValueIsNotNull(setAccessibilityState, "setAccessibilityState");
            setAccessibilityState.setAccessible(true);
            setAccessibilityState.invoke(accessibilityManager, Boolean.valueOf(z));
            setAccessibilityState.setAccessible(false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebView
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebView
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.webview.WebView, com.finogeeks.lib.applet.webview.IWebView
    public void destroy() {
        setDestroyed(true);
        try {
            setWebChromeClient(null);
            removeJavascriptInterface("FinChatJSCore");
            releaseConfigCallback();
            resetAccessibilityEnabled();
            super.destroy();
        } catch (Throwable unused) {
            FLog.e$default(tag(), "destroy exception", null, 4, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        ViewParent viewParentA;
        if (getForShowComponent() && ev != null && ev.getAction() == 0 && (viewParentA = m1.a(this)) != null) {
            viewParentA.requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(ev);
    }

    public final void setJSBridge(Host host, IJSBridge jsBridge) {
        Intrinsics.checkParameterIsNotNull(jsBridge, "jsBridge");
        addJavascriptInterface(new JSInterface(host, jsBridge), "FinChatJSCore");
    }

    public final void setOnScrollListener(OnScrollListener onScrollListener) {
        setOnScrollListener(new b(onScrollListener));
    }

    @Override // android.view.View
    public void setOverScrollMode(int mode) {
        try {
            super.setOverScrollMode(mode);
        } catch (Throwable th) {
            Pair<Boolean, String> pairA = INSTANCE.a(th);
            Object obj = pairA.first;
            Intrinsics.checkExpressionValueIsNotNull(obj, "pair.first");
            if (!((Boolean) obj).booleanValue()) {
                throw th;
            }
            Toast.makeText(getContext(), (CharSequence) pairA.second, 0).show();
            destroy();
        }
    }

    public abstract String tag();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinWebView(Context context, FinAppConfig finAppConfig, boolean z, FinAppInfo finAppInfo) {
        this(context, finAppConfig, z, finAppInfo, false);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
    }
}
