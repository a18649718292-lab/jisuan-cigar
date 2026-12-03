package com.finogeeks.lib.applet.service;

import android.webkit.ValueCallback;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.main.state.IFinAppletStateManager;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.client.RemoteDebugManager;
import com.finogeeks.lib.applet.p009page.view.vconsole.VConsoleManager;
import com.finogeeks.lib.applet.p009page.view.webview.WebViewManager;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.utils.c1;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AbsJSEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0014\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u0014\u0010\u0016J%\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u0019\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u0015J5\u0010&\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b&\u0010'J-\u0010)\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010\u001bJ-\u0010*\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b*\u0010\u001bJ)\u0010+\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b+\u0010\u001bR\u0011\u0010/\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00107\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0011\u0010B\u001a\u00020?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0011\u0010F\u001a\u00020C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u001a\u0010P\u001a\u00020O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u001b\u0010a\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lcom/finogeeks/lib/applet/service/AbsJSEngine;", "Lcom/finogeeks/lib/applet/service/IJSEngine;", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "<init>", "(Lcom/finogeeks/lib/applet/service/AppService;)V", "", "callbackId", WiseOpenHianalyticsData.UNION_RESULT, "", "callback", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "packages", "getPackageJSs", "(Ljava/util/List;)Ljava/util/List;", "", "getPackageJssForStreamLoad", "(Ljava/util/List;)Ljava/util/Map;", "injectPackageJSs", "()V", "(Ljava/util/List;)V", "event", "params", "invoke", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onEventServiceReady", "(Ljava/lang/String;)V", "onEventServiceStart", "onGameConfigUpdate", "onGameServiceReady", "path", "pack", "", "code", com.umeng.analytics.pro.f.U, "onGetPackageFailed", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/Package;ILjava/lang/String;)V", "viewIds", "publish", "publishToWeb", "rejectOversizedEditorActions", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/api/ApisManager;", "getApisManager", "()Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "Lcom/finogeeks/lib/applet/config/AppConfig;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "Lcom/finogeeks/lib/applet/service/AppService;", "getAppService", "()Lcom/finogeeks/lib/applet/service/AppService;", "Lcom/finogeeks/lib/applet/modules/applet_debug/AppletDebugManager;", "getAppletDebugManager", "()Lcom/finogeeks/lib/applet/modules/applet_debug/AppletDebugManager;", "appletDebugManager", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "getFinAppletStateManager$finapplet_release", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "finAppletStateManager", "Lcom/finogeeks/lib/applet/main/FinContext;", "getFinContext$finapplet_release", "()Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost$finapplet_release", "()Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "getJsEventListener", "()Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "jsEventListener", "Lcom/finogeeks/lib/applet/modules/pack/PackageManager;", "getPackageManager$finapplet_release", "()Lcom/finogeeks/lib/applet/modules/pack/PackageManager;", "packageManager", "", "useStandaloneVConsole$delegate", "Lkotlin/Lazy;", "getUseStandaloneVConsole", "()Z", "useStandaloneVConsole", "Lcom/finogeeks/lib/applet/page/view/webview/WebViewManager;", "getWebViewManager$finapplet_release", "()Lcom/finogeeks/lib/applet/page/view/webview/WebViewManager;", "webViewManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbsJSEngine implements IJSEngine {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsJSEngine.class), "useStandaloneVConsole", "getUseStandaloneVConsole()Z"))};
    private final Host b;
    private final Lazy c;
    private final AppService d;

    /* JADX INFO: compiled from: AbsJSEngine.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AbsJSEngine.kt */
    static final class b extends Lambda implements Function1<String, String> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: AbsJSEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/service/AbsJSEngine;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<AbsJSEngine>, Unit> {
        final /* synthetic */ PackageManager c;
        final /* synthetic */ Ref.ObjectRef d;
        final /* synthetic */ Ref.ObjectRef e;

        /* JADX INFO: compiled from: AbsJSEngine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\f"}, d2 = {"com/finogeeks/lib/applet/service/AbsJSEngine$injectPackageJSs$3$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends FinSimpleCallback<List<? extends Package>> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.AbsJSEngine$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AbsJSEngine.kt */
            static final class RunnableC0208a implements Runnable {
                final /* synthetic */ int c;
                final /* synthetic */ String d;

                RunnableC0208a(int i, String str) {
                    this.c = i;
                    this.d = str;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    if (com.finogeeks.lib.applet.modules.ext.a.d(AbsJSEngine.this.d())) {
                        return;
                    }
                    c cVar = c.this;
                    AbsJSEngine.this.a((String) cVar.d.element, (Package) cVar.e.element, this.c, this.d);
                }
            }

            /* JADX INFO: compiled from: AbsJSEngine.kt */
            static final class b implements Runnable {
                b() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (com.finogeeks.lib.applet.modules.ext.a.d(AbsJSEngine.this.d())) {
                        return;
                    }
                    AbsJSEngine.this.n().a(AbsJSEngine.this.i());
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Package> result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                FLog.d$default("AbsJSEngine", "injectPackageJss getPackages result : " + result, null, 4, null);
                if (com.finogeeks.lib.applet.modules.ext.a.d(AbsJSEngine.this.d())) {
                    return;
                }
                AbsJSEngine.this.d().runOnUiThread(new b());
                AbsJSEngine.this.c(result);
                AbsJSEngine.this.j().i();
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int code, String error) {
                FLog.e$default("AbsJSEngine", "getPageFile onError " + code + ", " + error, null, 4, null);
                AbsJSEngine.this.d().runOnUiThread(new RunnableC0208a(code, error));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PackageManager packageManager, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
            super(1);
            this.c = packageManager;
            this.d = objectRef;
            this.e = objectRef2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(com.finogeeks.lib.applet.modules.ext.b<AbsJSEngine> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            PackageManager.a(this.c, (String) this.d.element, (FinCallback) new a(), false, false, 12, (Object) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<AbsJSEngine> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: AbsJSEngine.kt */
    static final class d extends Lambda implements Function0<Boolean> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return VConsoleManager.j.a(AbsJSEngine.this.d(), AbsJSEngine.this.getB());
        }
    }

    static {
        new a(null);
    }

    public AbsJSEngine(AppService appService) {
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        this.d = appService;
        this.b = appService.getE();
        this.c = LazyKt.lazy(new d());
    }

    private final IFinAppletLoader p() {
        return this.b.u();
    }

    private final boolean q() {
        Lazy lazy = this.c;
        KProperty kProperty = e[0];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    private final void r() {
        if (this.d.getD()) {
            return;
        }
        this.d.setServiceReady(true);
        GameManager.c cVar = GameManager.r;
        FragmentActivity fragmentActivityD = d();
        if (fragmentActivityD == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
        }
        cVar.a((FinAppHomeActivity) fragmentActivityD).g();
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2) {
        IJSEngine.a.a(this, str, str2);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void c(String str, String str2) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("javascript:ServiceJSBridge.invokeCallbackHandler(%s,%s)", Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str3, "java.lang.String.format(format, *args)");
        IJSExecutor.a.a(this, str3, null, 2, null);
    }

    public abstract void c(List<Package> list);

    public final FragmentActivity d() {
        return this.d.getE().getL();
    }

    public final com.finogeeks.lib.applet.api.c e() {
        return this.b.u().c();
    }

    public final AppConfig f() {
        return this.b.getAppConfig();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final AppService getD() {
        return this.d;
    }

    public final FinAppConfig h() {
        return this.b.getFinAppConfig();
    }

    public final FinAppInfo i() {
        return this.b.getC();
    }

    public final IFinAppletStateManager j() {
        return this.b.u().h();
    }

    public final FinContext k() {
        return this.b.v();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Host getB() {
        return this.b;
    }

    public final PackageManager m() {
        return k().getPackageManager();
    }

    public final WebViewManager n() {
        return k().getWebViewManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v13, types: [T, com.finogeeks.lib.applet.rest.model.Package] */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, com.finogeeks.lib.applet.rest.model.Package] */
    protected final void o() {
        String str;
        List<String> pages;
        String str2;
        if (i().isGame()) {
            FLog.d$default("AbsJSEngine", "injectPackageJss is game return", null, 4, null);
            return;
        }
        String rootPath = f().getRootPath();
        Intrinsics.checkExpressionValueIsNotNull(rootPath, "appConfig.rootPath");
        ?? RemovePrefix = StringsKt.removePrefix(rootPath, (CharSequence) "/");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = RemovePrefix;
        FinAppInfo.StartParams startParams = i().getStartParams();
        FLog.d$default("AbsJSEngine", "injectPackageJss startParams : " + startParams, null, 4, null);
        if (startParams != null && (str2 = startParams.pageURL) != null && !StringsKt.isBlank(str2)) {
            objectRef.element = StringsKt.removePrefix(str2, (CharSequence) "/");
        }
        PackageManager packageManagerM = m();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = packageManagerM.b((String) objectRef.element);
        if (((Package) objectRef2.element) == null) {
            objectRef2.element = packageManagerM.a();
            Package r7 = (Package) objectRef2.element;
            if (r7 == null || (pages = r7.getPages()) == null) {
                str = null;
            } else {
                Iterator<T> it = pages.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    str = (String) it.next();
                } while (!(!(str == null || StringsKt.isBlank(str))));
            }
            objectRef.element = u.a(str, new b(RemovePrefix));
        }
        FLog.d$default("AbsJSEngine", "injectPackageJss path : " + ((String) objectRef.element) + ", pack : " + ((Package) objectRef2.element), null, 4, null);
        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new c(packageManagerM, objectRef, objectRef2), 1, null);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToPageJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IJSEngine.a.a(this, str, str2, num, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToServiceJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IJSEngine.a.b(this, str, str2, num, valueCallback);
    }

    private final void e(String str, String str2, String str3) {
        if (str == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(35);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        FLog.e$default("AbsJSEngine", "reject editor actions: event=" + str + ", length=" + str2.length() + ", limit=16777216. 编辑器内容过长，不要整篇插入或回传", null, 4, null);
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = new StringBuilder("response_editor_actions");
        sb.append(strSubstring);
        sb.append(":fail");
        String string = jSONObject.put("errMsg", sb.toString()).put("message", "editor action payload too large, limit=16777216").toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        p().sendToServiceJSBridge("custom_event_response_editor_actions" + strSubstring, string, ArraysKt.firstOrNull(q.a(str3)), null);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void a(String str, String str2, String callbackId) {
        Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
        IJSEngine.a.a(this, str, str2, callbackId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final Map<String, List<String>> b(List<Package> packages) {
        List listEmptyList;
        List listA;
        Intrinsics.checkParameterIsNotNull(packages, "packages");
        PackageManager packageManagerM = m();
        File fileC = packageManagerM.c();
        boolean zIsLazyLoading = i().isLazyLoading();
        HashMap map = new HashMap();
        for (Package r0 : packages) {
            try {
                byte[] content = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(fileC.getAbsolutePath() + File.separator + r0.getName() + c1.a), PackageManager.l.a());
                Intrinsics.checkExpressionValueIsNotNull(content, "content");
                JSONObject jSONObject = new JSONObject(new String(content, Charsets.UTF_8));
                String str = zIsLazyLoading ? "lazyCodes" : "links";
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                if (jSONArrayOptJSONArray == null || (listA = q.a(jSONArrayOptJSONArray)) == null) {
                    listEmptyList = null;
                } else {
                    listEmptyList = new ArrayList();
                    for (Object obj : listA) {
                        String str2 = (String) obj;
                        if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "appservice.app.js", false, 2, (Object) null)) {
                            if (!packageManagerM.e(r0.getName() + '_' + str2)) {
                                listEmptyList.add(obj);
                            }
                        } else if (!packageManagerM.e(str2)) {
                            listEmptyList.add(obj);
                        }
                    }
                }
                FLog.d$default("AbsJSEngine", "getPackageJssForStreamLoad " + str + " : " + listEmptyList, null, 4, null);
                if (listEmptyList != null) {
                    if (listEmptyList.contains("appservice.app.js")) {
                        packageManagerM.f(r0.getName() + '_' + listEmptyList);
                    } else {
                        packageManagerM.b((List<String>) listEmptyList);
                    }
                }
                String name = r0.getName();
                if (name != null) {
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    map.put(name, listEmptyList);
                    packageManagerM.b().add(name);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                CollectionsKt.emptyList();
            }
        }
        return map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void d(String str, String str2, String str3) {
        if (q() && this.b.J().a(str, str2, str3)) {
            return;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1965496249:
                    if (str.equals("custom_event_H5_LOG_MSG")) {
                        FLog.d$default("AbsJSEngine", str2, null, 4, null);
                        return;
                    }
                    break;
                case -1784860848:
                    if (str.equals("custom_event_gameConfigUpdate")) {
                        d(str2);
                        return;
                    }
                    break;
                case -1690071917:
                    if (str.equals("custom_event_gameServiceReady")) {
                        r();
                        return;
                    }
                    break;
                case 1128204545:
                    if (str.equals("custom_event_serviceReady")) {
                        b(str2);
                        return;
                    }
                    break;
                case 1129575360:
                    if (str.equals("custom_event_serviceStart")) {
                        c(str2);
                        return;
                    }
                    break;
                case 1141585122:
                    if (str.equals("custom_event_onLaunchCalled")) {
                        p().e();
                        return;
                    }
                    break;
            }
        }
        if (str == null || str2 == null || !StringsKt.startsWith$default(str, "custom_event_request_editor_actions", false, 2, (Object) null) || str2.length() <= 16777216) {
            JSEventListener.a.a(p(), str, str2, q.a(str3), (ValueCallback) null, 8, (Object) null);
        } else {
            e(str, str2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, Package r5, int i, String str2) {
        FLog.d$default("AbsJSEngine", "onGetPackageFailed " + str + ", " + r5, null, 4, null);
        if (r5 == null) {
            String string = d().getString(R.string.fin_applet_page_not_found);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…in_applet_page_not_found)");
            j().a(new Error(i, "", u.a(str2, string)), false);
            return;
        }
        j().a(new Error(i, "", u.a(str2, u.a(d().getString(R.string.fin_applet_error_code_download_applet_subpackage_failed), null, 1, null))), false);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void c(String str, String str2, String str3) {
        JSEventListener.a.b(p(), str, str2, q.a(str3), null, 8, null);
    }

    private final void c(String str) {
        FLog.d$default("AbsJSEngine", "onEventServiceStart params=" + str, null, 4, null);
        j().a(p(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final List<String> a(List<Package> packages) {
        List listEmptyList;
        List<String> listA;
        Intrinsics.checkParameterIsNotNull(packages, "packages");
        PackageManager packageManagerM = m();
        File fileC = packageManagerM.c();
        boolean zIsLazyLoading = i().isLazyLoading();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
        for (Package r5 : packages) {
            try {
                JSONObject jSONObject = new JSONObject(FilesKt.readText$default(new File(fileC + g4.n + PackageManager.l.b(r5)), null, 1, null));
                String str = zIsLazyLoading ? "lazyCodes" : "links";
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                if (jSONArrayOptJSONArray == null || (listA = q.a(jSONArrayOptJSONArray)) == null) {
                    listEmptyList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
                    for (String strA : listA) {
                        if (Intrinsics.areEqual(strA, "appservice.app.js")) {
                            strA = PackageManager.l.a(r5);
                        }
                        arrayList2.add(strA);
                    }
                    listEmptyList = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (!packageManagerM.e((String) obj)) {
                            listEmptyList.add(obj);
                        }
                    }
                }
                FLog.d$default("AbsJSEngine", "getPackageJSs " + str + " : " + listEmptyList, null, 4, null);
                packageManagerM.b((List<String>) listEmptyList);
                String name = r5.getName();
                if (name != null) {
                    packageManagerM.b().add(name);
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        return CollectionsKt.flatten(arrayList);
    }

    private final void d(String str) {
        if (str != null) {
            GameManager.c cVar = GameManager.r;
            FragmentActivity fragmentActivityD = d();
            if (fragmentActivityD == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
            }
            GameManager.a(cVar.a((FinAppHomeActivity) fragmentActivityD), str, (Function1) null, 2, (Object) null);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2, String callbackId) {
        Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
        if (Intrinsics.areEqual("applyUpdate", str)) {
            p().k();
        } else {
            e().b(new Event(str, str2, callbackId), this);
        }
    }

    private final void b(String str) {
        FLog.d$default("AbsJSEngine", "onEventServiceReady params=" + str, null, 4, null);
        if (this.d.getD()) {
            return;
        }
        this.d.setServiceReady(true);
        this.b.P();
        j().b(p(), str);
        if ((this instanceof WebViewEngine) && Intrinsics.areEqual(i().getAppType(), "remoteDebug")) {
            RemoteDebugManager.B.b(((WebViewEngine) this).p());
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public String a(String str, String str2) {
        return e().a(new Event(str, str2));
    }
}
