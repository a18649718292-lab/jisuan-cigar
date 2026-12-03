package com.finogeeks.lib.applet.p009page.view.webview;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.a;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebChromeClient;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseWebChromeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b'\u0018\u0000 !2\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\nH\u0016J\u0018\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\nH\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/BaseWebChromeClient;", "Lcom/finogeeks/lib/applet/webview/WebChromeClient;", q2.b, "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "getActivity", "()Landroid/app/Activity;", "customView", "Landroid/view/View;", "customViewCallback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "fullscreenContainer", "Landroid/widget/FrameLayout;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost$finapplet_release", "()Lcom/finogeeks/lib/applet/main/host/Host;", "setHost$finapplet_release", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "originalSystemUiVisibility", "", "screenOrientation", "applyFullscreenOrientation", "", "applyOrientation", "orientation", "getVideoLoadingProgressView", "hideCustomView", "onHideCustomView", "onShowCustomView", "view", "callback", "showCustomView", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class BaseWebChromeClient extends WebChromeClient {
    private static final String TAG = "BaseWebChromeClient";
    private final Activity activity;
    private View customView;
    private android.webkit.WebChromeClient.CustomViewCallback customViewCallback;
    private FrameLayout fullscreenContainer;
    private Host host;
    private int originalSystemUiVisibility;
    private int screenOrientation;
    private static final String jsFullscreenVideoOrientation = "\n            (function() {\n                try {\n                    var d = document, el = d.fullscreenElement || d.webkitFullscreenElement;\n                    if (!el) return \"\";\n                    var v = el.tagName === \"VIDEO\" ? el\n                        : (el.getElementsByTagName ? el.getElementsByTagName(\"video\")[0] : null);\n                    if (!v) return \"\";\n                    var w = v.videoWidth, h = v.videoHeight;\n                    if (!w || !h) {\n                        var r = v.getBoundingClientRect();\n                        w = r.width, h = r.height;\n                    }\n                    return w && h ? (h > w ? \"portrait\" : \"landscape\") : \"\";\n                } catch (e) {\n                    return \"\";\n                }\n            })();\n        ";

    /* JADX INFO: compiled from: BaseWebChromeClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/finogeeks/lib/applet/page/view/webview/BaseWebChromeClient$applyFullscreenOrientation$1", "Landroid/webkit/ValueCallback;", "", "onReceiveValue", "", "value", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b implements ValueCallback<String> {

        /* JADX INFO: compiled from: BaseWebChromeClient.kt */
        static final class a implements Runnable {
            final /* synthetic */ int c;

            a(int i) {
                this.c = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseWebChromeClient.this.applyOrientation(this.c);
            }
        }

        b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        
            if (r3.equals(com.finogeeks.lib.applet.config.AppConfig.PAGE_ORIENTATION_LANDSCAPE) == false) goto L21;
         */
        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceiveValue(java.lang.String r7) {
            /*
                r6 = this;
                r0 = 0
                r1 = 1
                r2 = 0
                if (r7 == 0) goto L10
                char[] r3 = new char[r1]
                r4 = 34
                r3[r0] = r4
                java.lang.String r3 = kotlin.text.StringsKt.trim(r7, r3)
                goto L11
            L10:
                r3 = r2
            L11:
                if (r3 != 0) goto L14
                goto L44
            L14:
                int r4 = r3.hashCode()
                r5 = 729267099(0x2b77bb9b, float:8.8012383E-13)
                if (r4 == r5) goto L2c
                r1 = 1430647483(0x5545f2bb, float:1.36028944E13)
                if (r4 == r1) goto L23
                goto L44
            L23:
                java.lang.String r1 = "landscape"
                boolean r1 = r3.equals(r1)
                if (r1 == 0) goto L44
                goto L35
            L2c:
                java.lang.String r0 = "portrait"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L44
                r0 = 1
            L35:
                com.finogeeks.lib.applet.page.view.webview.BaseWebChromeClient r7 = com.finogeeks.lib.applet.p009page.view.webview.BaseWebChromeClient.this
                android.app.Activity r7 = r7.getActivity()
                com.finogeeks.lib.applet.page.view.webview.BaseWebChromeClient$b$a r1 = new com.finogeeks.lib.applet.page.view.webview.BaseWebChromeClient$b$a
                r1.<init>(r0)
                r7.runOnUiThread(r1)
                return
            L44:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "applyFullscreenOrientation keep, result="
                r0.<init>(r1)
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                java.lang.String r0 = "BaseWebChromeClient"
                r1 = 4
                com.finogeeks.lib.applet.modules.log.FLog.d$default(r0, r7, r2, r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.page.view.webview.BaseWebChromeClient.b.onReceiveValue(java.lang.String):void");
        }
    }

    public BaseWebChromeClient(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.activity = activity;
        this.screenOrientation = -1;
        this.originalSystemUiVisibility = -1;
    }

    private final void applyFullscreenOrientation() {
        IWebView webview;
        FinHTMLWebChromeClient finHTMLWebChromeClient = (FinHTMLWebChromeClient) (!(this instanceof FinHTMLWebChromeClient) ? null : this);
        if (finHTMLWebChromeClient == null || (webview = finHTMLWebChromeClient.getWebview()) == null) {
            return;
        }
        webview.executeJavaScript(jsFullscreenVideoOrientation, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyOrientation(int orientation) {
        if (this.customView == null || this.activity.getRequestedOrientation() == orientation) {
            return;
        }
        FLog.d$default(TAG, "applyFullscreenOrientation orientation=" + orientation, null, 4, null);
        this.activity.setRequestedOrientation(orientation);
    }

    private final void hideCustomView() {
        IWebView webview;
        View viewMo229getWebView;
        if (this.customView == null) {
            return;
        }
        Window window = this.activity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
        View decorView = window.getDecorView();
        if (decorView == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        FrameLayout frameLayout = (FrameLayout) decorView;
        int i = this.originalSystemUiVisibility;
        if (i != -1) {
            frameLayout.setSystemUiVisibility(i);
            this.originalSystemUiVisibility = -1;
        }
        FrameLayout frameLayout2 = this.fullscreenContainer;
        if (frameLayout2 != null) {
            frameLayout2.setBackgroundColor(-1);
        }
        frameLayout.removeView(this.fullscreenContainer);
        this.fullscreenContainer = null;
        this.customView = null;
        android.webkit.WebChromeClient.CustomViewCallback customViewCallback = this.customViewCallback;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        int requestedOrientation = this.activity.getRequestedOrientation();
        int i2 = this.screenOrientation;
        if (requestedOrientation != i2) {
            this.activity.setRequestedOrientation(i2);
        }
        this.activity.getWindow().clearFlags(1024);
        if ((this instanceof FinHTMLWebChromeClient) && (webview = ((FinHTMLWebChromeClient) this).getWebview()) != null && (viewMo229getWebView = webview.mo229getWebView()) != null) {
            viewMo229getWebView.clearFocus();
        }
        Host host = this.host;
        if (host != null) {
            a.e(this.activity, host);
        }
    }

    private final void showCustomView(View view, android.webkit.WebChromeClient.CustomViewCallback callback) {
        if (this.customView != null) {
            callback.onCustomViewHidden();
            return;
        }
        this.screenOrientation = this.activity.getRequestedOrientation();
        Window window = this.activity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
        View decorView = window.getDecorView();
        if (decorView == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        FrameLayout frameLayout = (FrameLayout) decorView;
        this.originalSystemUiVisibility = frameLayout.getSystemUiVisibility();
        k kVar = new k(this.activity);
        this.fullscreenContainer = kVar;
        kVar.addView(view, -1, -1);
        FrameLayout frameLayout2 = this.fullscreenContainer;
        if (frameLayout2 != null) {
            frameLayout2.setBackgroundColor(-16777216);
        }
        frameLayout.addView(this.fullscreenContainer, -1, -1);
        this.customView = view;
        this.customViewCallback = callback;
        Host host = this.host;
        if (host != null) {
            a.c(this.activity, host);
        }
        applyFullscreenOrientation();
    }

    protected final Activity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: getHost$finapplet_release, reason: from getter */
    public final Host getHost() {
        return this.host;
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public View getVideoLoadingProgressView() {
        FrameLayout frameLayout = new FrameLayout(this.activity);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void onHideCustomView() {
        hideCustomView();
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void onShowCustomView(View view, android.webkit.WebChromeClient.CustomViewCallback callback) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        showCustomView(view, callback);
    }

    public final void setHost$finapplet_release(Host host) {
        this.host = host;
    }
}
