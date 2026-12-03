package com.finogeeks.lib.applet.p009page.view.webview;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.jsbridge.IJSBridge;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.FileCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.api.AppletConfigHandler;
import com.finogeeks.lib.applet.sdk.api.AppletWebViewLoadHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletWebViewClientHandler;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.d0;
import com.finogeeks.lib.applet.utils.e1;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebViewClient;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinHTMLWebLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0083\u0001\u0084\u0001B9\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB'\b\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\r\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u0018J#\u0010\f\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\f\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010$J/\u0010(\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J+\u00102\u001a\u00020\u00162\u0006\u00100\u001a\u00020/2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u00101\u001a\u00020\u001e¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u001c¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b6\u00105J\u0019\u00109\u001a\u00020\u001c2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J%\u0010=\u001a\u0004\u0018\u00010\u00162\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b=\u0010>J+\u0010=\u001a\u00020\u001c2\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010?J-\u0010C\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u00162\u0016\b\u0002\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020A\u0018\u00010@¢\u0006\u0004\bC\u0010DJ'\u0010I\u001a\u00020\u001c2\u0006\u0010E\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u00132\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bI\u0010JJ-\u0010L\u001a\u00020\u001c2\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u00162\b\u0010K\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bL\u0010?J\r\u0010M\u001a\u00020\u001c¢\u0006\u0004\bM\u00105J\u000f\u0010N\u001a\u00020\u001cH\u0002¢\u0006\u0004\bN\u00105J/\u0010O\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\bO\u0010)J\u0019\u0010Q\u001a\u00020\u001c2\b\u0010P\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u001eH\u0002¢\u0006\u0004\bS\u0010 J!\u0010T\u001a\u00020\u001c2\u0006\u00100\u001a\u00020/2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u001cH\u0002¢\u0006\u0004\bV\u00105J#\u0010W\u001a\u00020\u001c2\u0006\u00100\u001a\u00020/2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\bW\u0010UJ#\u0010X\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bX\u0010\u001dJ+\u0010Y\u001a\u00020\u001c2\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\bY\u0010?J\r\u0010Z\u001a\u00020\u001e¢\u0006\u0004\bZ\u0010 R\u001b\u0010`\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\"\u0010a\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010 \"\u0004\bd\u0010eR\u001b\u0010h\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bf\u0010]\u001a\u0004\bg\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010iR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010jR\u0018\u0010k\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0004\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010lR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010bR\u0016\u0010w\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010bR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/jsbridge/IJSBridge;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "webApisManager", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "pageWebView", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$Callback;", "callback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/api/ApisManager;Lcom/finogeeks/lib/applet/api/WebApisManager;Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$Callback;)V", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getUrl", "()Ljava/lang/String;", "getUserAgent", "callbackId", WiseOpenHianalyticsData.UNION_RESULT, "", "(Ljava/lang/String;Ljava/lang/String;)V", "", "canWebViewGoBack", "()Z", ImagesContract.URL, "progress", "checkNotifyOnWebViewLoaded", "(Ljava/lang/String;I)V", "contentDisposition", "mimeType", "fileName", "downloadFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "dataUrl", "extractDataUrl", "(Ljava/lang/String;)Ljava/lang/String;", "gePageWebViewId", "()I", "Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;", "checkResult", "includeErrorCode", "getErrorMessage", "(Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;Ljava/lang/String;Z)Ljava/lang/String;", "hideErrorLayout", "()V", "init", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "uiConfig", "initErrorView", "(Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;)V", "event", "params", "invoke", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "headers", "loadNetworkUrl", "(Ljava/lang/String;Ljava/util/Map;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "viewIds", "publish", "reload", "resetTimeoutStatus", "saveDataToFile", "extra", "saveImage", "(Ljava/lang/String;)V", "saveImageByLonePress", "sendBindErrorEvent", "(Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;Ljava/lang/String;)V", "showCloseBtn", "showErrorLayout", "webCallback", "webInvoke", "webViewGoBack", "Landroidx/fragment/app/FragmentActivity;", "activity$delegate", "Lkotlin/Lazy;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", q2.b, "needClearWebViewHistory", "Z", "getNeedClearWebViewHistory", "setNeedClearWebViewHistory", "(Z)V", "bridgeTag$delegate", "getBridgeTag", "bridgeTag", "Lcom/finogeeks/lib/applet/api/ApisManager;", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$Callback;", "errorNetworkUrl", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebChromeClient;", "finHTMLWebChromeClient", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebChromeClient;", "Lcom/finogeeks/lib/applet/main/host/Host;", "pageStartedNetworkUrl", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "sendLoaded", "timeout", "Ljava/lang/Runnable;", "timeoutRunnable", "Ljava/lang/Runnable;", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebView;", "webView", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebView;", "getWebView", "()Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebView;", "setWebView", "(Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebView;)V", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinHTMLWebLayout extends FrameLayout implements IJSBridge {
    static final /* synthetic */ KProperty[] r = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinHTMLWebLayout.class), q2.b, "getActivity()Landroidx/fragment/app/FragmentActivity;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinHTMLWebLayout.class), "bridgeTag", "getBridgeTag()Ljava/lang/String;"))};
    public static final b s = new b(null);
    private Host b;
    private final Lazy c;
    public com.finogeeks.lib.applet.p009page.view.webview.g d;
    private ProgressBar e;
    private com.finogeeks.lib.applet.api.c f;
    private com.finogeeks.lib.applet.api.f g;
    private com.finogeeks.lib.applet.p009page.view.webview.h h;
    private a i;
    private FinHTMLWebChromeClient j;
    private boolean k;
    private Runnable l;
    private String m;
    private String n;
    private boolean o;
    private final Lazy p;
    private HashMap q;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$a */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    public interface a {
        void a();

        void a(String str);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$b */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    public static final class b {
        private b() {
        }

        public final IAppletWebViewClientHandler a(String str) {
            IAppletWebViewClientHandler iAppletWebViewClientHandlerA = com.finogeeks.lib.applet.p009page.view.webview.a.b.a(str);
            return iAppletWebViewClientHandlerA != null ? iAppletWebViewClientHandlerA : new com.finogeeks.lib.applet.p009page.view.webview.c();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$c */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class c extends Lambda implements Function0<FragmentActivity> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FragmentActivity invoke() {
            return FinHTMLWebLayout.d(FinHTMLWebLayout.this).getL();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$d */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class d extends Lambda implements Function0<String> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "FinHTMLWebLayout@" + FinHTMLWebLayout.this.getWebView().getViewId();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$e */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    public static final class e implements com.finogeeks.lib.applet.i.domain.a {
        e() {
        }

        @Override // com.finogeeks.lib.applet.i.domain.a
        public void a(String url, com.finogeeks.lib.applet.i.domain.b checkResult) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(checkResult, "checkResult");
            FinHTMLWebLayout.this.b(checkResult, url);
            FinHTMLWebLayout.this.a(checkResult, url);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$f */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class f implements View.OnLongClickListener {
        public static final f b = new f();

        f() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$g */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class g implements View.OnLongClickListener {
        g() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return FinHTMLWebLayout.this.j();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$h */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0006\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\b\u001a\u00020\tH\n¢\u0006\u0002\b\n"}, d2 = {"<anonymous>", "", ImagesContract.URL, "", "kotlin.jvm.PlatformType", "userAgent", "contentDisposition", "mimeType", "contentLength", "", "onDownloadStart"}, k = 3, mv = {1, 1, 16})
    static final class h implements DownloadListener {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$h$a */
        /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
        static final class a implements DialogInterface.OnClickListener {
            public static final a b = new a();

            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$h$b */
        /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
        static final class b implements DialogInterface.OnClickListener {
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ Ref.ObjectRef f;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$h$b$a */
            /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
            static final class a extends Lambda implements Function0<Unit> {
                a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    b bVar = b.this;
                    FinHTMLWebLayout finHTMLWebLayout = FinHTMLWebLayout.this;
                    String url = bVar.c;
                    Intrinsics.checkExpressionValueIsNotNull(url, "url");
                    String contentDisposition = b.this.d;
                    Intrinsics.checkExpressionValueIsNotNull(contentDisposition, "contentDisposition");
                    String mimeType = b.this.e;
                    Intrinsics.checkExpressionValueIsNotNull(mimeType, "mimeType");
                    String fileName = (String) b.this.f.element;
                    Intrinsics.checkExpressionValueIsNotNull(fileName, "fileName");
                    finHTMLWebLayout.a(url, contentDisposition, mimeType, fileName);
                }
            }

            b(String str, String str2, String str3, Ref.ObjectRef objectRef) {
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = objectRef;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PermissionKt.askForPermissions(FinHTMLWebLayout.this.getActivity(), null, PermissionConfig.WRITE_EXTERNAL_STORAGE).onGranted(new a()).go();
            }
        }

        h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v2, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.String] */
        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            FLog.d$default("FinHTMLWebLayout", "onDownloadStart " + str + ", " + str2 + ", " + str3 + ", " + str4 + ", " + j, null, 4, null);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = s.a(str, str3, str4);
            String str5 = (String) objectRef.element;
            if (str5 == null || str5.length() == 0) {
                objectRef.element = b0.a(str);
            }
            new AlertDialog.Builder(FinHTMLWebLayout.this.getContext()).setTitle(FinHTMLWebLayout.this.getContext().getString(R.string.fin_applet_download_tips)).setMessage(FinHTMLWebLayout.this.getContext().getString(R.string.fin_applet_download_or_not) + ((String) objectRef.element) + (char) 65311).setNegativeButton(FinHTMLWebLayout.this.getContext().getString(R.string.fin_applet_cancel), a.b).setPositiveButton(FinHTMLWebLayout.this.getContext().getString(R.string.fin_applet_confirm), new b(str, str3, str4, objectRef)).setCancelable(true).show();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$k */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"askRequestUrl", "", "cookie", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class k extends Lambda implements Function1<Map<String, ? extends String>, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ Map d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$k$a */
        /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
        public static final class a implements AppletWebViewLoadHandler.UrlCanLoadCallback {
            final /* synthetic */ Map b;

            a(Map map) {
                this.b = map;
            }

            @Override // com.finogeeks.lib.applet.sdk.api.AppletWebViewLoadHandler.UrlCanLoadCallback
            public void onResult(boolean z) {
                if (z) {
                    com.finogeeks.lib.applet.p009page.view.webview.g webView = FinHTMLWebLayout.this.getWebView();
                    k kVar = k.this;
                    webView.a(kVar.c, kVar.d, this.b);
                } else {
                    WebViewClient webViewClient = FinHTMLWebLayout.this.getWebView().getH();
                    if (webViewClient != null) {
                        webViewClient.onReceivedError(FinHTMLWebLayout.this.getWebView(), Error.ErrorCodeCanceled, FinHTMLWebLayout.this.getContext().getString(R.string.fin_applet_deny), k.this.c);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, Map map) {
            super(1);
            this.c = str;
            this.d = map;
        }

        public final void a(Map<String, String> map) {
            AppletWebViewLoadHandler companion = AppletWebViewLoadHandler.INSTANCE.getInstance(FinHTMLWebLayout.d(FinHTMLWebLayout.this).getFinAppConfig().getAppletWebViewLoadHandlerClass());
            if (companion == null || Intrinsics.areEqual(this.c, "about:blank")) {
                FinHTMLWebLayout.this.getWebView().a(this.c, this.d, map);
                return;
            }
            Context context = FinHTMLWebLayout.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            companion.webviewCanLoadUrl(context, FinHTMLWebLayout.d(FinHTMLWebLayout.this).getC(), this.c, new a(map));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends String> map) {
            a(map);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$l */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class l extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ k c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(k kVar) {
            super(1);
            this.c = kVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Map<String, String> webViewCookie;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                webViewCookie = receiver.getWebViewCookie(FinHTMLWebLayout.d(FinHTMLWebLayout.this).getAppId());
            } catch (RemoteException e) {
                e.printStackTrace();
                webViewCookie = null;
            }
            this.c.a(webViewCookie);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$m */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$m$a */
        /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$saveImage$1$1", "Lcom/finogeeks/lib/applet/modules/imageloader/FileCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Ljava/io/File;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a implements FileCallback {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
            static final class RunnableC0201a implements Runnable {
                RunnableC0201a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Toast.makeText(FinHTMLWebLayout.this.getActivity(), FinHTMLWebLayout.this.getActivity().getString(R.string.fin_applet_save_image_to_phone_failed), 0).show();
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$m$a$b */
            /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
            static final class b implements Runnable {
                final /* synthetic */ boolean c;
                final /* synthetic */ File d;

                b(boolean z, File file) {
                    this.c = z;
                    this.d = file;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.c) {
                        Toast.makeText(FinHTMLWebLayout.this.getActivity(), FinHTMLWebLayout.this.getActivity().getString(R.string.fin_applet_save_image_to_phone_succeed, new Object[]{this.d.getAbsolutePath()}), 0).show();
                    } else {
                        Toast.makeText(FinHTMLWebLayout.this.getActivity(), FinHTMLWebLayout.this.getActivity().getString(R.string.fin_applet_save_image_to_phone_failed), 0).show();
                    }
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onLoadSuccess(File r) {
                File file;
                String strValueOf;
                Intrinsics.checkParameterIsNotNull(r, "r");
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(m.this.c);
                if (fileExtensionFromUrl == null || fileExtensionFromUrl.length() == 0) {
                    file = r;
                } else {
                    file = new File(r.getParent(), FilesKt.getNameWithoutExtension(r) + '.' + fileExtensionFromUrl);
                }
                if (!Intrinsics.areEqual(file, r)) {
                    r.renameTo(file);
                }
                File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "/Pictures");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (fileExtensionFromUrl == null || fileExtensionFromUrl.length() == 0) {
                    strValueOf = String.valueOf(System.currentTimeMillis());
                } else {
                    strValueOf = System.currentTimeMillis() + '.' + fileExtensionFromUrl;
                }
                FinHTMLWebLayout.this.getActivity().runOnUiThread(new b(d0.a(file, FinHTMLWebLayout.this.getActivity(), e1.IMAGE, strValueOf, Environment.DIRECTORY_DCIM, "Pictures") != null, file2));
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadFailure() {
                FinHTMLWebLayout.this.getActivity().runOnUiThread(new RunnableC0201a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(String str) {
            super(0);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImageLoader.INSTANCE.get(FinHTMLWebLayout.this.getActivity()).load(this.c, new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$n */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class n extends Lambda implements Function1<String[], Unit> {
        public static final n b = new n();

        n() {
            super(1);
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$o */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class o extends Lambda implements Function0<Unit> {
        public static final o b = new o();

        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$p */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J$\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000e"}, d2 = {"com/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$saveImageByLonePress$1", "Lcom/finogeeks/lib/applet/externallib/bottomsheet/BottomSheetListener;", "onSheetDismissed", "", "bottomSheet", "Lcom/finogeeks/lib/applet/externallib/bottomsheet/BottomSheet;", "object", "", "dismissEvent", "", "onSheetItemSelected", "item", "Landroid/view/MenuItem;", "onSheetShown", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class p implements BottomSheetListener {
        final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$p$a */
        /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
        static final class a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ AppletScopeManager c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(AppletScopeManager appletScopeManager) {
                super(1);
                this.c = appletScopeManager;
            }

            public final void a(boolean z) {
                if (!z) {
                    this.c.authResultCallback(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM, false);
                } else {
                    p pVar = p.this;
                    FinHTMLWebLayout.this.c(pVar.b);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        p(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object object, int dismissEvent) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem item, Object object) {
            String str;
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            if ((!Intrinsics.areEqual(item != null ? item.getTitle() : null, FinHTMLWebLayout.this.getActivity().getString(R.string.fin_applet_save_image_to_phone))) || (str = this.b) == null || str.length() == 0) {
                return;
            }
            Context context = FinHTMLWebLayout.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AppletScopeManager appletScopeManager = new AppletScopeManager(context, FinHTMLWebLayout.d(FinHTMLWebLayout.this).getAppId());
            ScopeRequest scopeRequest = new ScopeRequest();
            scopeRequest.addScope(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM);
            appletScopeManager.requestScope(FinHTMLWebLayout.d(FinHTMLWebLayout.this), scopeRequest, new a(appletScopeManager));
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object object) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$q */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class q implements Runnable {
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        q(int i, String str, String str2) {
            this.c = i;
            this.d = str;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebViewClient webViewClient = FinHTMLWebLayout.this.getWebView().getH();
            if (webViewClient != null) {
                webViewClient.onReceivedError(FinHTMLWebLayout.this.getWebView(), this.c, this.d, this.e);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$r */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    static final class r implements View.OnClickListener {
        r() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FinHTMLWebLayout.this.f();
        }
    }

    /* synthetic */ FinHTMLWebLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static final /* synthetic */ Host d(FinHTMLWebLayout finHTMLWebLayout) {
        Host host = finHTMLWebLayout.b;
        if (host == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        }
        return host;
    }

    public static final /* synthetic */ ProgressBar f(FinHTMLWebLayout finHTMLWebLayout) {
        ProgressBar progressBar = finHTMLWebLayout.e;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        return progressBar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentActivity getActivity() {
        Lazy lazy = this.c;
        KProperty kProperty = r[0];
        return (FragmentActivity) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        Runnable runnable = this.l;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j() {
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        com.finogeeks.lib.applet.webview.a aVarHitTestResult = gVar.hitTestResult();
        int iB = aVarHitTestResult.b();
        String strA = aVarHitTestResult.a();
        if (iB != 5 && iB != 8) {
            return false;
        }
        Host host = this.b;
        if (host == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        }
        new BottomSheet.Builder(getActivity(), ThemeModeUtil.getBottomSheetStyle(host.getFinAppConfig().getUiConfig(), getActivity())).addMenuItem(new BottomSheetMenuItem(getActivity(), getActivity().getString(R.string.fin_applet_save_image_to_phone), (Drawable) null)).addMenuItem(new BottomSheetMenuItem(getActivity(), getActivity().getString(R.string.fin_applet_cancel), (Drawable) null)).setListener(new p(strA)).show();
        return true;
    }

    private final void k() {
        TextView textView = (TextView) ((LinearLayout) a(R.id.llError)).findViewById(R.id.btnFailReload);
        if (textView != null) {
            textView.setVisibility(0);
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            textView.setText(contextC != null ? contextC.getString(R.string.fin_applet_close) : null);
            textView.setOnClickListener(new r());
        }
    }

    public View a(int i2) {
        if (this.q == null) {
            this.q = new HashMap();
        }
        View view = (View) this.q.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        this.q.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    /* JADX INFO: renamed from: getBridgeTag */
    public String getO() {
        Lazy lazy = this.p;
        KProperty kProperty = r[1];
        return (String) lazy.getValue();
    }

    /* JADX INFO: renamed from: getNeedClearWebViewHistory, reason: from getter */
    public final boolean getK() {
        return this.k;
    }

    public final String getUrl() {
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        return gVar.getUrl();
    }

    public final String getUserAgent() {
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        return gVar.getSettings().getUserAgentString();
    }

    public final com.finogeeks.lib.applet.p009page.view.webview.g getWebView() {
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        return gVar;
    }

    public final void setNeedClearWebViewHistory(boolean z) {
        this.k = z;
    }

    public final void setWebView(com.finogeeks.lib.applet.p009page.view.webview.g gVar) {
        Intrinsics.checkParameterIsNotNull(gVar, "<set-?>");
        this.d = gVar;
    }

    private FinHTMLWebLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = LazyKt.lazy(new c());
        this.p = LazyKt.lazy(new d());
    }

    public final boolean d() {
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        WebBackForwardList webBackForwardListCopyBackForwardList = gVar.copyBackForwardList();
        int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
        if (currentIndex < 1) {
            return false;
        }
        for (int i2 = currentIndex; i2 >= 0; i2--) {
            WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex);
            if (itemAtIndex != null) {
                Host host = this.b;
                if (host == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("host");
                }
                if (host.getC().isOfflineWeb() || URLUtil.isNetworkUrl(itemAtIndex.getUrl())) {
                    com.finogeeks.lib.applet.p009page.view.webview.g gVar2 = this.d;
                    if (gVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("webView");
                    }
                    if (gVar2.canGoBack()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int e() {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.h;
        if (hVar != null) {
            return hVar.getViewId();
        }
        return 0;
    }

    public final void f() {
        LinearLayout llError = (LinearLayout) a(R.id.llError);
        Intrinsics.checkExpressionValueIsNotNull(llError, "llError");
        llError.setVisibility(8);
    }

    public final void g() {
        i();
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        gVar.reload();
    }

    public final boolean h() {
        LinearLayout llError = (LinearLayout) a(R.id.llError);
        Intrinsics.checkExpressionValueIsNotNull(llError, "llError");
        if (llError.getVisibility() == 0) {
            LinearLayout llError2 = (LinearLayout) a(R.id.llError);
            Intrinsics.checkExpressionValueIsNotNull(llError2, "llError");
            if (((com.finogeeks.lib.applet.i.domain.b) llError2.getTag()) != com.finogeeks.lib.applet.i.domain.b.LEGAL && d()) {
                f();
            }
        }
        if (!d()) {
            return false;
        }
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        gVar.goBack();
        return true;
    }

    private final void b() {
        Host host = this.b;
        if (host == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        }
        FinAppConfig finAppConfig = host.getFinAppConfig();
        IAppletWebViewClientHandler iAppletWebViewClientHandlerA = s.a(finAppConfig.getAppletWebViewClientHandler());
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_html_web_layout, this);
        if (viewInflate != null) {
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            a(finAppConfig.getUiConfig());
            Host host2 = this.b;
            if (host2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            this.d = new com.finogeeks.lib.applet.p009page.view.webview.g(host2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
            if (gVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            viewGroup.addView(gVar, 0, layoutParams);
            View viewFindViewById = viewGroup.findViewById(R.id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "layout.findViewById(R.id.progressBar)");
            this.e = (ProgressBar) viewFindViewById;
            FinAppConfig.UIConfig uiConfig = finAppConfig.getUiConfig();
            Integer numValueOf = uiConfig != null ? Integer.valueOf(uiConfig.getWebViewProgressBarColor()) : null;
            if (numValueOf != null && numValueOf.intValue() != -1) {
                ProgressBar progressBar = this.e;
                if (progressBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                }
                progressBar.setProgressTintList(ColorStateList.valueOf(numValueOf.intValue()));
            }
            com.finogeeks.lib.applet.p009page.view.webview.g gVar2 = this.d;
            if (gVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            gVar2.e = new e();
            com.finogeeks.lib.applet.p009page.view.webview.g gVar3 = this.d;
            if (gVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            gVar3.setOnLongClickListener(f.b);
            com.finogeeks.lib.applet.p009page.view.webview.g gVar4 = this.d;
            if (gVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            gVar4.mo229getWebView().setOnLongClickListener(new g());
            j jVar = new j();
            Host host3 = this.b;
            if (host3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            AppletWebViewClient webViewClient = iAppletWebViewClientHandlerA.getWebViewClient(host3.getL());
            webViewClient.callback = jVar;
            Host host4 = this.b;
            if (host4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            webViewClient.host = host4;
            com.finogeeks.lib.applet.p009page.view.webview.g gVar5 = this.d;
            if (gVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            gVar5.setWebViewClient(webViewClient);
            i iVar = new i(finAppConfig);
            Host host5 = this.b;
            if (host5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            AppletWebChromeClient webChromeClient = iAppletWebViewClientHandlerA.getWebChromeClient(host5.getL());
            webChromeClient.setCallback$finapplet_release(iVar);
            Host host6 = this.b;
            if (host6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            webChromeClient.setHost$finapplet_release(host6);
            this.j = webChromeClient;
            com.finogeeks.lib.applet.p009page.view.webview.g gVar6 = this.d;
            if (gVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            gVar6.setWebChromeClient(this.j);
            FinHTMLWebChromeClient finHTMLWebChromeClient = this.j;
            if (finHTMLWebChromeClient != null) {
                com.finogeeks.lib.applet.p009page.view.webview.g gVar7 = this.d;
                if (gVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                }
                finHTMLWebChromeClient.setWebview$finapplet_release(gVar7);
            }
            com.finogeeks.lib.applet.p009page.view.webview.g gVar8 = this.d;
            if (gVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            Host host7 = this.b;
            if (host7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            gVar8.setJSBridge(host7, this);
            if (finAppConfig.isEnableWebViewDownloadFile()) {
                com.finogeeks.lib.applet.p009page.view.webview.g gVar9 = this.d;
                if (gVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                }
                gVar9.setDownloadListener(new h());
                return;
            }
            com.finogeeks.lib.applet.p009page.view.webview.g gVar10 = this.d;
            if (gVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            gVar10.setDownloadListener(null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void c(String str, String str2, String str3) {
        IJSBridge.a.a(this, str, str2, str3);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void c(String str, String str2) {
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        IJSExecutor.a.a(gVar, "javascript:FinChatJSBridge.invokeCallbackHandler(" + str + ',' + str2 + g4.l, null, 2, null);
    }

    private final void a(FinAppConfig.UIConfig uIConfig) {
        IFinAppletLoadingPage.Companion bVar = IFinAppletLoadingPage.INSTANCE;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        View viewInflate = View.inflate(getContext(), bVar.a(uIConfig, context).getFailureLayoutRes(), null);
        ((LinearLayout) a(R.id.llError)).addView(viewInflate, -1, -1);
        View viewFindViewById = viewInflate.findViewById(R.id.btnFailReload);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        com.finogeeks.lib.applet.modules.ext.a.a(getActivity(), new m(str), n.b, o.b);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$j */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J4\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J \u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¨\u0006\u0019"}, d2 = {"com/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$init$webViewClientCallback$1", "Lcom/finogeeks/lib/applet/page/view/webview/FinUIWebViewClient$Callback;", "doUpdateVisitedHistory", "", "webView", "Lcom/finogeeks/lib/applet/webview/IWebView;", ImagesContract.URL, "", "isReload", "", "onDomainCheckError", "checkResult", "Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;", "onPageFinished", "onPageStarted", "onReceivedError", "isForMainFrame", "code", "", com.umeng.analytics.pro.f.U, "onReceivedHttpError", FLogCommonTag.REQUEST, "Landroid/webkit/WebResourceRequest;", "response", "Landroid/webkit/WebResourceResponse;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class j implements com.finogeeks.lib.applet.page.view.webview.j.a {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$j$a */
        /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ com.finogeeks.lib.applet.i.domain.b c;
            final /* synthetic */ String d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(com.finogeeks.lib.applet.i.domain.b bVar, String str) {
                super(0);
                this.c = bVar;
                this.d = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FinHTMLWebLayout.this.b(this.c, this.d);
                FinHTMLWebLayout.this.a(this.c, this.d);
            }
        }

        j() {
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, String url) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(url, "url");
            FLog.d$default("FinHTMLWebLayout", "WebViewClient onPageFinished url : " + url + " & errorNetworkUrl : " + FinHTMLWebLayout.this.m, null, 4, null);
            FinHTMLWebLayout.this.i();
            FinHTMLWebLayout.this.a(url, webView.getProgress());
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void b(IWebView webView, String url) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(url, "url");
            FLog.d$default("FinHTMLWebLayout", "WebViewClient onPageStarted webView url : " + url, null, 4, null);
            if (URLUtil.isNetworkUrl(url)) {
                FinHTMLWebLayout.this.m = null;
                if (TextUtils.equals(FinHTMLWebLayout.this.n, url)) {
                    return;
                }
                FinHTMLWebLayout.this.n = url;
                FinHTMLWebLayout.this.o = false;
            }
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, String url, boolean z) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(url, "url");
            FLog.d$default("FinHTMLWebLayout", "doUpdateVisitedHistory url : " + url, null, 4, null);
            if (URLUtil.isNetworkUrl(url) && !TextUtils.equals(FinHTMLWebLayout.this.n, url)) {
                FinHTMLWebLayout.this.n = url;
                FinHTMLWebLayout.this.o = false;
            }
            a aVar = FinHTMLWebLayout.this.i;
            if (aVar != null) {
                aVar.a();
            }
            if (FinHTMLWebLayout.this.getK()) {
                webView.clearHistory();
                FinHTMLWebLayout.this.setNeedClearWebViewHistory(false);
            }
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, String str, boolean z, int i, String str2) {
            String string;
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            FLog.d$default("FinHTMLWebLayout", "WebViewClient onReceivedError url: " + str + ", isForMainFrame: " + z + ", code: " + i + ", error: " + str2, null, 4, null);
            if (URLUtil.isNetworkUrl(str) && z && i != -1) {
                FinHTMLWebLayout.this.m = str;
                if (str2 == null || StringsKt.isBlank(str2)) {
                    string = "{}";
                } else {
                    string = new JSONObject().put("code", i).put("errMsg", str2).put("src", str).toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …              .toString()");
                }
                HostBase.sendToServiceJSBridge$default(FinHTMLWebLayout.d(FinHTMLWebLayout.this), "onWebviewError", string, Integer.valueOf(FinHTMLWebLayout.this.e()), null, 8, null);
            }
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, WebResourceRequest request, WebResourceResponse response) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(request, "request");
            Intrinsics.checkParameterIsNotNull(response, "response");
            FLog.d$default("FinHTMLWebLayout", "WebViewClient onReceivedHttpError", null, 4, null);
            Uri url = request.getUrl();
            String string = url != null ? url.toString() : null;
            if (string == null) {
                string = "";
            }
            a(webView, string, request.isForMainFrame(), response.getStatusCode(), response.getReasonPhrase());
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(com.finogeeks.lib.applet.i.domain.b checkResult, String url) {
            Intrinsics.checkParameterIsNotNull(checkResult, "checkResult");
            Intrinsics.checkParameterIsNotNull(url, "url");
            f1.a(new a(checkResult, url));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.e$i */
    /* JADX INFO: compiled from: FinHTMLWebLayout.kt */
    public static final class i implements FinHTMLWebChromeClient.a {
        final /* synthetic */ FinAppConfig b;

        i(FinAppConfig finAppConfig) {
            this.b = finAppConfig;
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.FinHTMLWebChromeClient.a
        public void a(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            FLog.d$default("FinHTMLWebLayout", "onReceivedTitle title : " + str, null, 4, null);
            a aVar = FinHTMLWebLayout.this.i;
            if (aVar == null || str == null || StringsKt.isBlank(str) || URLUtil.isValidUrl(str) || URLUtil.isDataUrl(str)) {
                return;
            }
            aVar.a(str);
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.FinHTMLWebChromeClient.a
        public void a(IWebView webView, int i) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            String url = webView.getUrl();
            FLog.d$default("FinHTMLWebLayout", "onProgressChanged url:" + url + ", progress:" + i, null, 4, null);
            FinAppConfig.UIConfig uiConfig = this.b.getUiConfig();
            if (uiConfig == null || !uiConfig.isHideWebViewProgressBar()) {
                FinHTMLWebLayout.f(FinHTMLWebLayout.this).setProgress(i);
                if (1 <= i && 99 >= i) {
                    FinHTMLWebLayout.f(FinHTMLWebLayout.this).setVisibility(0);
                } else {
                    FinHTMLWebLayout.f(FinHTMLWebLayout.this).setVisibility(8);
                }
            }
            FinHTMLWebLayout.this.a(url, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i2) {
        if (str == null || Intrinsics.areEqual(str, this.m)) {
            return;
        }
        FLog.d$default("FinHTMLWebLayout", "checkNotifyOnWebViewLoaded pageStartedNetworkUrl: " + this.n + ", url: " + str + ",progress: " + i2, null, 4, null);
        if (Intrinsics.areEqual(this.n, str) && i2 == 100 && !this.o) {
            this.o = true;
            Host host = this.b;
            if (host == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            HostBase.sendToServiceJSBridge$default(host, "onWebviewLoad", "{}", Integer.valueOf(e()), null, 8, null);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void d(String str, String str2, String str3) {
        if (str != null && str.hashCode() == -335649376 && str.equals("onWebviewEvent")) {
            Host host = this.b;
            if (host == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            HostBase.sendToServiceJSBridge$default(host, str, str2, Integer.valueOf(e()), null, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(FinHTMLWebLayout finHTMLWebLayout, String str, Map map, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            map = null;
        }
        finHTMLWebLayout.a(str, (Map<String, ? extends Object>) map);
    }

    public final void a(String url, Map<String, ? extends Object> map) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        setVisibility(0);
        k kVar = new k(url, map);
        boolean zA = com.finogeeks.lib.applet.utils.o.a.a(FinAppProcessClient.INSTANCE.getAppletConfigHandler(), "getWebViewCookie");
        if (FinAppProcessClient.INSTANCE.getAppletConfigHandler() != null && zA) {
            AppletConfigHandler appletConfigHandler = FinAppProcessClient.INSTANCE.getAppletConfigHandler();
            if (appletConfigHandler == null) {
                Intrinsics.throwNpe();
            }
            Host host = this.b;
            if (host == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            kVar.a(appletConfigHandler.getWebViewCookie(host.getAppId()));
            return;
        }
        Host host2 = this.b;
        if (host2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        }
        host2.a("getWebViewCookie", new l(kVar));
    }

    public final void a(int i2, int i3, Intent intent) {
        FinHTMLWebChromeClient finHTMLWebChromeClient = this.j;
        if (finHTMLWebChromeClient != null) {
            finHTMLWebChromeClient.onActivityResult(i2, i3, intent);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public String a(String str, String str2) {
        com.finogeeks.lib.applet.api.c cVar = this.f;
        if (cVar != null) {
            return cVar.a(new Event(str, str2));
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void a(String str, String str2, String callbackId) {
        Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
        if (Intrinsics.areEqual("initPage", str)) {
            b(callbackId, String.valueOf(e()));
            return;
        }
        com.finogeeks.lib.applet.api.f fVar = this.g;
        if (fVar != null) {
            fVar.b(new Event(str, str2, callbackId), this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && StringsKt.startsWith$default(str, "data", false, 2, (Object) null)) {
            b(b(str), str4, str2, str3);
            return;
        }
        if (!URLUtil.isNetworkUrl(str)) {
            FLog.e$default("FinHTMLWebLayout", "downloadFile error , Can only download HTTP/HTTPS URIs ", null, 4, null);
            return;
        }
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setAllowedOverMetered(true);
        request.setVisibleInDownloadsUi(false);
        request.setAllowedOverRoaming(true);
        if (StringsKt.endsWith(str4, ".apk", false)) {
            request.setMimeType("application/vnd.android.package-archive");
        }
        request.setAllowedNetworkTypes(3);
        request.setTitle(str4);
        request.setDescription("正在下载...");
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str4);
        Object systemService = getContext().getSystemService(FLogCommonTag.DOWNLOAD);
        if (!(systemService instanceof DownloadManager)) {
            systemService = null;
        }
        DownloadManager downloadManager = (DownloadManager) systemService;
        FLog.d$default("FinHTMLWebLayout", "downloadFile " + (downloadManager != null ? Long.valueOf(downloadManager.enqueue(request)) : null), null, 4, null);
    }

    public final void a(com.finogeeks.lib.applet.i.domain.b checkResult, String str) {
        String string;
        int i2;
        Intrinsics.checkParameterIsNotNull(checkResult, "checkResult");
        int i3 = com.finogeeks.lib.applet.p009page.view.webview.f.a[checkResult.ordinal()];
        if (i3 == 1) {
            string = getContext().getString(R.string.fin_applet_error_code_black_list_domain_url_title);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…ck_list_domain_url_title)");
            i2 = Error.ErrorCodeBlacklistDomain;
        } else if (i3 == 2) {
            string = getContext().getString(R.string.fin_applet_error_code_not_registered_domain_url_title);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…istered_domain_url_title)");
            i2 = Error.ErrorCodeIllegalDomain;
        } else if (i3 != 3) {
            string = getContext().getString(R.string.fin_applet_page_not_found);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…in_applet_page_not_found)");
            i2 = Error.ErrorCodePageNotFound;
        } else {
            string = getContext().getString(R.string.fin_applet_error_code_port_exceeds_limit_title);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…port_exceeds_limit_title)");
            i2 = Error.ErrorCodePortExceedsLimitDomain;
        }
        f1.a().postDelayed(new q(i2, string, str), 500L);
    }

    public static /* synthetic */ void a(FinHTMLWebLayout finHTMLWebLayout, com.finogeeks.lib.applet.i.domain.b bVar, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        finHTMLWebLayout.b(bVar, str);
    }

    public static /* synthetic */ String a(FinHTMLWebLayout finHTMLWebLayout, com.finogeeks.lib.applet.i.domain.b bVar, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        return finHTMLWebLayout.a(bVar, str, z);
    }

    public final String a(com.finogeeks.lib.applet.i.domain.b checkResult, String str, boolean z) {
        String strSubstring;
        Intrinsics.checkParameterIsNotNull(checkResult, "checkResult");
        if (str != null) {
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, "/", 8, false, 4, (Object) null));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : str.length();
            if (str == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(0, iIntValue);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        } else {
            strSubstring = null;
        }
        int i2 = com.finogeeks.lib.applet.p009page.view.webview.f.c[checkResult.ordinal()];
        if (i2 == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(getContext().getString(R.string.fin_applet_illegal_domain_notice, strSubstring));
            sb.append(z ? "(13002)" : "");
            return sb.toString();
        }
        if (i2 != 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(u.a(getContext().getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
            sb2.append(z ? "(13001)" : "");
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(getContext().getString(R.string.fin_applet_blacklist_domain_notice, strSubstring));
        sb3.append(z ? "(13003)" : "");
        return sb3.toString();
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2, String callbackId) {
        Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
        com.finogeeks.lib.applet.api.c cVar = this.f;
        if (cVar != null) {
            cVar.b(new Event(str, str2, callbackId), this);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2) {
        com.finogeeks.lib.applet.p009page.view.webview.g gVar = this.d;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        }
        IJSExecutor.a.a(gVar, "javascript:FinChatJSBridge.webInvokeCallbackHandler(" + str + ',' + str2 + g4.l, null, 2, null);
    }

    private final void b(String str, String str2, String str3, String str4) {
        if (str.length() == 0) {
            return;
        }
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(data, Base64.DEFAULT)");
        s.a(getActivity(), bArrDecode, externalStoragePublicDirectory, str2, str4);
    }

    private final String b(String str) {
        int i2;
        if (TextUtils.isEmpty(str) || !StringsKt.startsWith$default(str, "data", false, 2, (Object) null)) {
            return "";
        }
        Ref.IntRef intRef = new Ref.IntRef();
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ",", 5, false, 4, (Object) null);
        intRef.element = iIndexOf$default;
        if (iIndexOf$default <= 5) {
            return "";
        }
        int i3 = intRef.element;
        while (true) {
            if (i3 < 5) {
                i2 = -1;
                break;
            }
            String strValueOf = String.valueOf(str.charAt(i3));
            if (Intrinsics.areEqual(strValueOf, ";") || Intrinsics.areEqual(strValueOf, ":")) {
                i2 = i3 + 1;
                break;
            }
            i3--;
        }
        int i4 = intRef.element;
        if (str != null) {
            String strSubstring = str.substring(i2, i4);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if (!StringsKt.equals(strSubstring, "base64", true)) {
                FLog.e$default("FinHTMLWebLayout", "unsupported chartset:" + strSubstring, null, 4, null);
                return "";
            }
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, ",", 5, false, 4, (Object) null) + 1;
            if (str == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = str.substring(iIndexOf$default2);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
            return strSubstring2;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public final void b(com.finogeeks.lib.applet.i.domain.b checkResult, String str) {
        PageCore pageCore;
        Intrinsics.checkParameterIsNotNull(checkResult, "checkResult");
        if (checkResult.d()) {
            return;
        }
        Host host = this.b;
        if (host == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        }
        Page pageR = host.r();
        if (pageR != null && (pageCore = pageR.getPageCore()) != null) {
            pageCore.setNavigationBarTitle("");
        }
        LinearLayout llError = (LinearLayout) a(R.id.llError);
        Intrinsics.checkExpressionValueIsNotNull(llError, "llError");
        llError.setVisibility(0);
        LinearLayout llError2 = (LinearLayout) a(R.id.llError);
        Intrinsics.checkExpressionValueIsNotNull(llError2, "llError");
        llError2.setTag(checkResult);
        TextView textView = (TextView) ((LinearLayout) a(R.id.llError)).findViewById(R.id.tvLoadingFailedTitle);
        TextView textView2 = (TextView) ((LinearLayout) a(R.id.llError)).findViewById(R.id.tvLoadingFailed);
        int i2 = com.finogeeks.lib.applet.p009page.view.webview.f.b[checkResult.ordinal()];
        if (i2 == 1) {
            Host host2 = this.b;
            if (host2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            if (host2.getC().isOfflineWeb()) {
                k();
            }
            if (textView != null) {
                textView.setText(getContext().getString(R.string.fin_applet_error_code_not_registered_domain_url_title));
            }
        } else if (i2 == 2) {
            Host host3 = this.b;
            if (host3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            }
            if (host3.getC().isOfflineWeb()) {
                k();
            }
            if (textView != null) {
                textView.setText(getContext().getString(R.string.fin_applet_error_code_black_list_domain_url_title));
            }
        } else if (textView != null) {
            textView.setText(getContext().getString(R.string.fin_applet_page_not_found));
        }
        if (textView2 != null) {
            textView2.setText(a(this, checkResult, str, false, 4, null));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinHTMLWebLayout(Host host, com.finogeeks.lib.applet.api.c cVar, com.finogeeks.lib.applet.api.f fVar, com.finogeeks.lib.applet.p009page.view.webview.h hVar, a aVar) {
        this(host.getL(), (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.f = cVar;
        this.g = fVar;
        this.i = aVar;
        this.h = hVar;
        b();
    }
}
