package com.finogeeks.lib.applet.modules.webview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceRequest;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p009page.view.webview.BaseWebChromeClient;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebViewFilePicker;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebViewClient;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletWebView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005TUVWXB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u0015\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010 J'\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u001aJ\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010\u001aJ\u0017\u0010+\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010%¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0013¢\u0006\u0004\b-\u0010\u001aJ\r\u0010.\u001a\u00020\u0013¢\u0006\u0004\b.\u0010\u001aJ\r\u0010/\u001a\u00020\u0013¢\u0006\u0004\b/\u0010\u001aJ\u0015\u00102\u001a\u00020\u00132\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0016¢\u0006\u0004\b8\u0010\u0018R\u0014\u0010;\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010J\u001a\u00060IR\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010L\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010R\u001a\u00060QR\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006Y"}, d2 = {"Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView;", "Landroid/widget/RelativeLayout;", "Landroid/app/Activity;", q2.b, "", "appId", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "", "getWebViewId", "()I", "event", "params", "Landroid/webkit/ValueCallback;", "valueCallback", "", "callJS", "(Ljava/lang/String;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "", "canWebViewGoBack", "()Z", "initApisManager", "()V", "initFilePicker", "initWebView", "injectJsIntoWindow", "data", "loadData", "(Ljava/lang/String;)V", ImagesContract.URL, "loadUrl", "requestCode", "resultCode", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "onCreate", "onDestroy", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onPause", "onResume", "reload", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$OnWebViewScrollListener;", "onWebViewScrollListener", "setOnWebViewScrollListener", "(Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$OnWebViewScrollListener;)V", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$WebChromeClientCallback;", "callback", "setWebChromeClientCallback", "(Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$WebChromeClientCallback;)V", "webViewGoBack", "getRouterUrlScheme", "()Ljava/lang/String;", "routerUrlScheme", "Landroid/app/Activity;", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletApisManager;", "apisManager", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletApisManager;", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebViewFilePicker;", "filePicker", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebViewFilePicker;", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$OnWebViewScrollListener;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$FinAppletWebChromeClient;", "webChromeClient", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$FinAppletWebChromeClient;", "webChromeClientCallback", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$WebChromeClientCallback;", "Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;", "webView", "Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$FinAppletWebViewClient;", "webViewClient", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$FinAppletWebViewClient;", "Companion", "FinAppletWebChromeClient", "FinAppletWebViewClient", "OnWebViewScrollListener", "WebChromeClientCallback", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletWebView extends RelativeLayout {
    private FinWebView b;
    private ProgressBar c;
    private com.finogeeks.lib.applet.modules.webview.a d;
    private d e;
    private c f;
    private f g;
    private e h;
    private FinHTMLWebViewFilePicker i;
    private final Activity j;
    private final String k;
    private final FinAppConfig l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$a */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    public static final class a extends FinWebView {
        a(FinAppletWebView finAppletWebView, FinAppInfo finAppInfo, Context context, FinAppConfig finAppConfig, boolean z, FinAppInfo finAppInfo2, boolean z2) {
            super(context, finAppConfig, z, finAppInfo2, z2);
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView
        public String tag() {
            return "FinAppletWebView";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$b */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$c */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J.\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0014\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J&\u0010\u0019\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView$FinAppletWebChromeClient;", "Lcom/finogeeks/lib/applet/page/view/webview/BaseWebChromeClient;", q2.b, "Landroid/app/Activity;", "(Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView;Landroid/app/Activity;)V", "onPermissionRequest", "", FLogCommonTag.REQUEST, "Landroid/webkit/PermissionRequest;", "onProgressChanged", "webView", "Lcom/finogeeks/lib/applet/webview/IWebView;", "newProgress", "", "onReceivedTitle", ProtocolActivity.EXTRA_TITLE, "", "onShowFileChooser", "", "filePathCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "openFileChooser", "valueCallback", "acceptType", "capture", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    private final class c extends BaseWebChromeClient {
        final /* synthetic */ FinAppletWebView a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$c$a */
        /* JADX INFO: compiled from: FinAppletWebView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"requestPermission", "", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "permission", "", "onGranted", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function3<AppletScopeBean, String, Function0<? extends Unit>, Unit> {
            final /* synthetic */ PermissionRequest c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinAppletWebView.kt */
            static final class C0186a extends Lambda implements Function1<String[], Unit> {
                C0186a() {
                    super(1);
                }

                public final void a(String[] it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    a.this.c.deny();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                    a(strArr);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$c$a$b */
            /* JADX INFO: compiled from: FinAppletWebView.kt */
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
                    a.this.c.deny();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(PermissionRequest permissionRequest) {
                super(3);
                this.c = permissionRequest;
            }

            public final void a(AppletScopeBean scopeBean, String permission, Function0<Unit> onGranted) {
                Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
                Intrinsics.checkParameterIsNotNull(permission, "permission");
                Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
                Host host = c.this.getHost();
                PermissionKt.askForPermissions(c.this.getActivity(), host != null ? scopeBean.getDetailDesc(host) : null, permission).onGranted(onGranted).onDenied(new C0186a()).onDisallowByApplet((Function0<Unit>) new b()).go();
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(AppletScopeBean appletScopeBean, String str, Function0<? extends Unit> function0) {
                a(appletScopeBean, str, function0);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$c$b */
        /* JADX INFO: compiled from: FinAppletWebView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"requestNextPermission", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ List b;
            final /* synthetic */ PermissionRequest c;
            final /* synthetic */ String[] d;
            final /* synthetic */ a e;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$c$b$a */
            /* JADX INFO: compiled from: FinAppletWebView.kt */
            static final class a extends Lambda implements Function0<Unit> {
                a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    b.this.invoke2();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(List list, PermissionRequest permissionRequest, String[] strArr, a aVar) {
                super(0);
                this.b = list;
                this.c = permissionRequest;
                this.d = strArr;
                this.e = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppletScopeBean bean;
                if (this.b.isEmpty()) {
                    this.c.grant(this.d);
                    return;
                }
                String str = (String) this.b.remove(0);
                if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
                    bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
                    if (bean == null) {
                        Intrinsics.throwNpe();
                    }
                } else {
                    bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_RECORD);
                    if (bean == null) {
                        Intrinsics.throwNpe();
                    }
                }
                this.e.a(bean, str, new a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FinAppletWebView finAppletWebView, Activity activity) {
            super(activity);
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            this.a = finAppletWebView;
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public void onProgressChanged(IWebView webView, int newProgress) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            super.onProgressChanged(webView, newProgress);
            String url = webView.getUrl();
            Log.d("FinAppletWebView", "onProgressChanged webView url : " + url);
            if (URLUtil.isNetworkUrl(url)) {
                this.a.c.setProgress(newProgress);
                if (1 <= newProgress && 99 >= newProgress) {
                    this.a.c.setVisibility(0);
                } else {
                    this.a.c.setVisibility(8);
                }
            }
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public void onReceivedTitle(IWebView webView, String title) {
            f fVar;
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            super.onReceivedTitle(webView, title);
            Log.d("FinAppletWebView", "onReceivedTitle title : " + title);
            if (URLUtil.isValidUrl(title) || URLUtil.isAboutUrl(title) || (fVar = this.a.g) == null) {
                return;
            }
            fVar.a(title);
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public boolean onShowFileChooser(IWebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(filePathCallback, "filePathCallback");
            Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
            FinHTMLWebViewFilePicker finHTMLWebViewFilePicker = this.a.i;
            return Intrinsics.areEqual((Object) (finHTMLWebViewFilePicker != null ? Boolean.valueOf(finHTMLWebViewFilePicker.onShowFileChooser(filePathCallback, fileChooserParams)) : null), (Object) true);
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public void openFileChooser(ValueCallback<Uri> valueCallback, String acceptType, String capture) {
            Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
            Intrinsics.checkParameterIsNotNull(acceptType, "acceptType");
            Intrinsics.checkParameterIsNotNull(capture, "capture");
            FinHTMLWebViewFilePicker finHTMLWebViewFilePicker = this.a.i;
            if (finHTMLWebViewFilePicker != null) {
                finHTMLWebViewFilePicker.openFileChooser(valueCallback, acceptType);
            }
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public void onPermissionRequest(PermissionRequest request) {
            Intrinsics.checkParameterIsNotNull(request, "request");
            String[] resources = request.getResources();
            HashSet hashSet = new HashSet();
            Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
            if (ArraysKt.contains(resources, "android.webkit.resource.VIDEO_CAPTURE")) {
                hashSet.add("android.permission.CAMERA");
            }
            if (ArraysKt.contains(resources, "android.webkit.resource.AUDIO_CAPTURE")) {
                hashSet.add("android.permission.RECORD_AUDIO");
            }
            Object[] array = hashSet.toArray(new String[0]);
            if (array == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            if (PermissionKt.isPermissionGranted(getActivity(), (String[]) Arrays.copyOf(strArr, strArr.length))) {
                request.grant(resources);
            } else {
                new b(ArraysKt.toMutableList(strArr), request, resources, new a(request)).invoke2();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$e */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    public interface e {
        void onScrollChanged(int i, int i2, int i3, int i4);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$f */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    public interface f {
        void a(String str);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$g */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    public static final class g extends com.finogeeks.lib.applet.jsbridge.a {
        private final String b = "FinAppletWebView";

        g() {
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public void a(String str, String str2, String callbackId) {
            Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
            if (Intrinsics.areEqual("initPage", str)) {
                b(callbackId, String.valueOf(FinAppletWebView.this.getWebViewId()));
            } else {
                FinAppletWebView.a(FinAppletWebView.this).a(new Event(FinAppletWebView.this.k, str, str2, callbackId), this);
            }
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public void b(String str, String str2) {
            IJSExecutor.a.a(FinAppletWebView.this.b, "javascript:FinChatJSBridge.webInvokeCallbackHandler(" + str + ',' + str2 + g4.l, null, 2, null);
        }

        @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
        /* JADX INFO: renamed from: getBridgeTag */
        public String getS() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$h */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    public static final class h implements FinWebView.OnScrollListener {
        h() {
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.FinWebView.OnScrollListener
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            e eVar = FinAppletWebView.this.h;
            if (eVar != null) {
                eVar.onScrollChanged(i, i2, i3, i4);
            }
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletWebView(Activity activity, String appId, FinAppConfig finAppConfig, FinAppInfo finAppInfo) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        this.j = activity;
        this.k = appId;
        this.l = finAppConfig;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_web_view, this);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.b = new a(this, finAppInfo, context, finAppConfig, false, finAppInfo, true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(3, R.id.progressBar);
        if (viewInflate == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ((ViewGroup) viewInflate).addView(this.b, layoutParams);
        View viewFindViewById = findViewById(R.id.progressBar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.progressBar)");
        this.c = (ProgressBar) viewFindViewById;
        d();
        e();
    }

    public static final /* synthetic */ com.finogeeks.lib.applet.modules.webview.a a(FinAppletWebView finAppletWebView) {
        com.finogeeks.lib.applet.modules.webview.a aVar = finAppletWebView.d;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apisManager");
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRouterUrlScheme() {
        String string = getContext().getString(R.string.fin_applet_router_url_scheme);
        Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…applet_router_url_scheme)");
        return string;
    }

    public final int getWebViewId() {
        return this.b.hashCode();
    }

    public final void setOnWebViewScrollListener(e onWebViewScrollListener) {
        Intrinsics.checkParameterIsNotNull(onWebViewScrollListener, "onWebViewScrollListener");
        this.h = onWebViewScrollListener;
    }

    public final void setWebChromeClientCallback(f fVar) {
        this.g = fVar;
    }

    private final boolean c() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.b.copyBackForwardList();
        int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
        if (currentIndex == 0) {
            return false;
        }
        if (currentIndex != 1) {
            return this.b.canGoBack();
        }
        WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1);
        return itemAtIndex != null && this.b.canGoBack() && URLUtil.isNetworkUrl(itemAtIndex.getUrl());
    }

    private final void d() {
        this.d = new com.finogeeks.lib.applet.modules.webview.a(this.j);
    }

    private final void e() {
        this.e = new d();
        this.f = new c(this, this.j);
        FinWebView finWebView = this.b;
        d dVar = this.e;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewClient");
        }
        finWebView.setWebViewClient(dVar);
        FinWebView finWebView2 = this.b;
        c cVar = this.f;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webChromeClient");
        }
        finWebView2.setWebChromeClient(cVar);
        this.b.setJSBridge(null, new g());
        this.b.setOnScrollListener(new h());
        if (Build.VERSION.SDK_INT >= 29) {
            FinAppConfig.UIConfig uiConfig = this.l.getUiConfig();
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            if (ThemeModeUtil.isNeedSetDarkMode(uiConfig, context)) {
                this.b.setForceDarkAllowed(true);
                this.b.getSettings().setForceDark(2);
            } else {
                this.b.setForceDarkAllowed(false);
                this.b.getSettings().setForceDark(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        IJSExecutor.a.a(this.b, com.finogeeks.lib.applet.service.d.a(true, Integer.valueOf(FinAppEnv.INSTANCE.getFinAppConfig().getPageCountLimit())), null, 2, null);
    }

    public final void a() {
        this.i = new FinHTMLWebViewFilePicker(this.j, this.k);
    }

    public final void b(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        this.b.loadUrl(url);
    }

    public final void a(int i, int i2, Intent intent) {
        com.finogeeks.lib.applet.modules.webview.a aVar = this.d;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apisManager");
        }
        aVar.a(i, i2, intent);
        FinHTMLWebViewFilePicker finHTMLWebViewFilePicker = this.i;
        if (finHTMLWebViewFilePicker != null) {
            finHTMLWebViewFilePicker.onActivityResult(i, i2, intent);
        }
    }

    public final boolean b() {
        if (!c()) {
            return false;
        }
        this.b.goBack();
        return true;
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.b$d */
    /* JADX INFO: compiled from: FinAppletWebView.kt */
    private final class d extends WebViewClient {
        public d() {
        }

        private final boolean a(String str) {
            if (str == null || !StringsKt.startsWith$default(str, FinAppletWebView.this.getRouterUrlScheme(), false, 2, (Object) null)) {
                return false;
            }
            FinAppletWebView.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public void onPageStarted(IWebView webView, String str, Bitmap bitmap) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            super.onPageStarted(webView, str, bitmap);
            FinAppletWebView.this.f();
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public boolean shouldOverrideUrlLoading(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            if (a(str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public boolean shouldOverrideUrlLoading(IWebView webView, WebResourceRequest request) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(request, "request");
            Uri url = request.getUrl();
            if (a(url != null ? url.toString() : null)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, request);
        }
    }

    public final void a(String data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.b.loadDataWithBaseURL(null, data, "text/html", "utf-8", null);
    }
}
