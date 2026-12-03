package com.finogeeks.lib.applet.p009page.view.webview;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.JsResult;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.base.util.HttpUtils;
import com.huawei.hms.network.embedded.q2;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 G2\u00020\u0001:\u0002FGB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ<\u0010 \u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u001aH\u0016J\u001a\u0010+\u001a\u00020\u001a2\b\u0010,\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0005\u001a\u00020-H\u0016J,\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u00101\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u000206H\u0016J\u0018\u00107\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u001cH\u0016J\u001a\u00109\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u00142\b\u0010:\u001a\u0004\u0018\u00010\"H\u0016J.\u0010;\u001a\u00020/2\u0006\u00100\u001a\u00020\u00142\u0014\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010?0>0=2\u0006\u0010@\u001a\u00020AH\u0016J&\u0010B\u001a\u00020\u001a2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020?0=2\u0006\u0010D\u001a\u00020\"2\u0006\u0010E\u001a\u00020\"H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006H"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebChromeClient;", "Lcom/finogeeks/lib/applet/page/view/webview/BaseWebChromeClient;", q2.b, "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "callback", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebChromeClient$Callback;", "getCallback$finapplet_release", "()Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebChromeClient$Callback;", "setCallback$finapplet_release", "(Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebChromeClient$Callback;)V", "filePicker", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebViewFilePicker;", "getFilePicker", "()Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebViewFilePicker;", "filePicker$delegate", "Lkotlin/Lazy;", "geoDialog", "Landroidx/appcompat/app/AlertDialog;", "webview", "Lcom/finogeeks/lib/applet/webview/IWebView;", "getWebview$finapplet_release", "()Lcom/finogeeks/lib/applet/webview/IWebView;", "setWebview$finapplet_release", "(Lcom/finogeeks/lib/applet/webview/IWebView;)V", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onExceededDatabaseQuota", ImagesContract.URL, "", "databaseIdentifier", "quota", "", "estimatedDatabaseSize", "totalQuota", "quotaUpdater", "Landroid/webkit/WebStorage$QuotaUpdater;", "onGeolocationPermissionsHidePrompt", "onGeolocationPermissionsShowPrompt", ClientData.KEY_ORIGIN, "Landroid/webkit/GeolocationPermissions$Callback;", "onJsAlert", "", "webView", "message", WiseOpenHianalyticsData.UNION_RESULT, "Lcom/finogeeks/lib/applet/webview/JsResult;", "onPermissionRequest", FLogCommonTag.REQUEST, "Landroid/webkit/PermissionRequest;", "onProgressChanged", "newProgress", "onReceivedTitle", ProtocolActivity.EXTRA_TITLE, "onShowFileChooser", "filePathCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "openFileChooser", "valueCallback", "acceptType", "capture", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class FinHTMLWebChromeClient extends BaseWebChromeClient {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinHTMLWebChromeClient.class), "filePicker", "getFilePicker()Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebViewFilePicker;"))};
    public static final String TAG = "FinHTMLWebChromeClient";
    private a callback;

    /* JADX INFO: renamed from: filePicker$delegate, reason: from kotlin metadata */
    private final Lazy filePicker;
    private AlertDialog geoDialog;
    private IWebView webview;

    /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
    public interface a {
        void a(IWebView iWebView, int i);

        void a(IWebView iWebView, String str);
    }

    /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
    static final class c extends Lambda implements Function0<FinHTMLWebViewFilePicker> {
        final /* synthetic */ Activity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Activity activity) {
            super(0);
            this.c = activity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinHTMLWebViewFilePicker invoke() {
            Activity activity = this.c;
            Host host$finapplet_release = FinHTMLWebChromeClient.this.getHost();
            String appId = host$finapplet_release != null ? host$finapplet_release.getAppId() : null;
            if (appId == null) {
                appId = "";
            }
            return new FinHTMLWebViewFilePicker(activity, appId);
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "isAllowed", "", "kotlin.jvm.PlatformType", "onReceiveValue", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    static final class d<T> implements ValueCallback<Boolean> {
        final /* synthetic */ String b;
        final /* synthetic */ GeolocationPermissions.Callback c;
        final /* synthetic */ GeolocationPermissions d;
        final /* synthetic */ String e;

        /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Boolean c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.webview.FinHTMLWebChromeClient$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
            static final class DialogInterfaceOnClickListenerC0200a implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC0200a() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    d dVar = d.this;
                    dVar.c.invoke(dVar.b, true, false);
                    d dVar2 = d.this;
                    dVar2.d.allow(dVar2.e);
                }
            }

            /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
            static final class b implements DialogInterface.OnClickListener {
                b() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    d dVar = d.this;
                    dVar.c.invoke(dVar.b, false, false);
                    d dVar2 = d.this;
                    dVar2.d.clear(dVar2.e);
                }
            }

            /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
            static final class c implements DialogInterface.OnDismissListener {
                c() {
                }

                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    FinHTMLWebChromeClient.this.geoDialog = null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Boolean bool) {
                super(0);
                this.c = bool;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Boolean isAllowed = this.c;
                Intrinsics.checkExpressionValueIsNotNull(isAllowed, "isAllowed");
                if (isAllowed.booleanValue()) {
                    d dVar = d.this;
                    dVar.c.invoke(dVar.b, true, false);
                    return;
                }
                FinHTMLWebChromeClient finHTMLWebChromeClient = FinHTMLWebChromeClient.this;
                AlertDialog alertDialogCreate = new AlertDialog.Builder(finHTMLWebChromeClient.getActivity()).setMessage(d.this.b + FinHTMLWebChromeClient.this.getActivity().getString(R.string.fin_applet_request_location_information)).setPositiveButton(FinHTMLWebChromeClient.this.getActivity().getString(R.string.fin_applet_allow), new DialogInterfaceOnClickListenerC0200a()).setNegativeButton(FinHTMLWebChromeClient.this.getActivity().getString(R.string.fin_applet_scope_location_disallow), new b()).setOnDismissListener(new c()).create();
                alertDialogCreate.show();
                finHTMLWebChromeClient.geoDialog = alertDialogCreate;
            }
        }

        /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                d dVar = d.this;
                dVar.c.invoke(dVar.b, false, false);
                d dVar2 = d.this;
                dVar2.d.clear(dVar2.e);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        d(String str, GeolocationPermissions.Callback callback, GeolocationPermissions geolocationPermissions, String str2) {
            this.b = str;
            this.c = callback;
            this.d = geolocationPermissions;
            this.e = str2;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(Boolean isAllowed) {
            String detailDesc = null;
            FLog.d$default(FinHTMLWebChromeClient.TAG, this.b + ' ' + isAllowed, null, 4, null);
            boolean z = ContextCompat.checkSelfPermission(FinHTMLWebChromeClient.this.getActivity(), "android.permission.ACCESS_FINE_LOCATION") == 0;
            boolean z2 = ContextCompat.checkSelfPermission(FinHTMLWebChromeClient.this.getActivity(), "android.permission.ACCESS_COARSE_LOCATION") == 0;
            if (z || z2) {
                Intrinsics.checkExpressionValueIsNotNull(isAllowed, "isAllowed");
                if (isAllowed.booleanValue()) {
                    this.c.invoke(this.b, true, false);
                    return;
                }
            }
            if (FinHTMLWebChromeClient.this.getActivity() instanceof FinAppHomeActivity) {
                AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_USER_LOCATION);
                if (bean == null) {
                    Intrinsics.throwNpe();
                }
                detailDesc = bean.getDetailDesc(((FinAppHomeActivity) FinHTMLWebChromeClient.this.getActivity()).a());
            }
            PermissionKt.askForPermissions(FinHTMLWebChromeClient.this.getActivity(), detailDesc, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION").onGranted(new a(isAllowed)).onDenied(new b()).go();
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"requestPermission", "", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "permission", "", "onGranted", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function3<AppletScopeBean, String, Function0<? extends Unit>, Unit> {
        final /* synthetic */ PermissionRequest c;

        /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
        static final class a extends Lambda implements Function1<String[], Unit> {
            a() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                e.this.c.deny();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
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
                e.this.c.deny();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(PermissionRequest permissionRequest) {
            super(3);
            this.c = permissionRequest;
        }

        public final void a(AppletScopeBean scopeBean, String permission, Function0<Unit> onGranted) {
            Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
            Intrinsics.checkParameterIsNotNull(permission, "permission");
            Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
            Host host$finapplet_release = FinHTMLWebChromeClient.this.getHost();
            PermissionKt.askForPermissions(FinHTMLWebChromeClient.this.getActivity(), host$finapplet_release != null ? scopeBean.getDetailDesc(host$finapplet_release) : null, permission).onGranted(onGranted).onDenied(new a()).onDisallowByApplet((Function0<Unit>) new b()).go();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AppletScopeBean appletScopeBean, String str, Function0<? extends Unit> function0) {
            a(appletScopeBean, str, function0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"requestNextPermission", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ List b;
        final /* synthetic */ PermissionRequest c;
        final /* synthetic */ String[] d;
        final /* synthetic */ e e;

        /* JADX INFO: compiled from: FinHTMLWebChromeClient.kt */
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
                f.this.invoke2();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(List list, PermissionRequest permissionRequest, String[] strArr, e eVar) {
            super(0);
            this.b = list;
            this.c = permissionRequest;
            this.d = strArr;
            this.e = eVar;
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
    public FinHTMLWebChromeClient(Activity activity) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.filePicker = LazyKt.lazy(new c(activity));
    }

    private final FinHTMLWebViewFilePicker getFilePicker() {
        Lazy lazy = this.filePicker;
        KProperty kProperty = $$delegatedProperties[0];
        return (FinHTMLWebViewFilePicker) lazy.getValue();
    }

    /* JADX INFO: renamed from: getCallback$finapplet_release, reason: from getter */
    public final a getCallback() {
        return this.callback;
    }

    /* JADX INFO: renamed from: getWebview$finapplet_release, reason: from getter */
    public final IWebView getWebview() {
        return this.webview;
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        getFilePicker().onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void onExceededDatabaseQuota(String url, String databaseIdentifier, long quota, long estimatedDatabaseSize, long totalQuota, WebStorage.QuotaUpdater quotaUpdater) {
        Intrinsics.checkParameterIsNotNull(quotaUpdater, "quotaUpdater");
        quotaUpdater.updateQuota(totalQuota * ((long) 2));
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        AlertDialog alertDialog = this.geoDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.geoDialog = null;
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        StringBuilder sb = new StringBuilder(HttpUtils.HTTP_PREFIX);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(origin);
        sb2.append('_');
        Host host$finapplet_release = getHost();
        sb2.append(host$finapplet_release != null ? host$finapplet_release.getAppId() : null);
        sb.append(b0.a(sb2.toString()));
        String string = sb.toString();
        GeolocationPermissions geolocationPermissions = GeolocationPermissions.getInstance();
        geolocationPermissions.getAllowed(string, new d(origin, callback, geolocationPermissions, string));
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public boolean onJsAlert(IWebView webView, String url, String message, JsResult result) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(result, "result");
        result.confirm();
        return super.onJsAlert(webView, url, message, result);
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void onProgressChanged(IWebView webView, int newProgress) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        super.onProgressChanged(webView, newProgress);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(webView, newProgress);
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void onReceivedTitle(IWebView webView, String title) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        super.onReceivedTitle(webView, title);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(webView, title);
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public boolean onShowFileChooser(IWebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(filePathCallback, "filePathCallback");
        Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
        return getFilePicker().onShowFileChooser(filePathCallback, fileChooserParams);
    }

    @Override // com.finogeeks.lib.applet.webview.WebChromeClient
    public void openFileChooser(ValueCallback<Uri> valueCallback, String acceptType, String capture) {
        Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
        Intrinsics.checkParameterIsNotNull(acceptType, "acceptType");
        Intrinsics.checkParameterIsNotNull(capture, "capture");
        getFilePicker().openFileChooser(valueCallback, acceptType);
    }

    public final void setCallback$finapplet_release(a aVar) {
        this.callback = aVar;
    }

    public final void setWebview$finapplet_release(IWebView iWebView) {
        this.webview = iWebView;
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
            new f(ArraysKt.toMutableList(strArr), request, resources, new e(request)).invoke2();
        }
    }
}
