package com.finogeeks.lib.applet.main.state.start;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Process;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.IFinAppletState;
import com.finogeeks.lib.applet.main.state.result.FinAppletFailureState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.appletloadinglayout.FinAppletDefaultLoadingPage;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log_delegate.LogDelegateManager;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.utils.NetworkConnectivityReceiver;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.j0;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletColdStartState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u001aB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/start/FinAppletColdStartState;", "Lcom/finogeeks/lib/applet/main/state/start/FinAppletStartState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/model/Error;", com.umeng.analytics.pro.f.U, "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/model/Error;)V", "Landroid/content/Intent;", "intent", "", "checkSession", "(Landroid/content/Intent;)V", "initBroadcastReceivers", "()V", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView", "initCapsuleView", "(Lcom/finogeeks/lib/applet/page/view/CapsuleView;)V", "initLoadingLayout", "initLoadingPage", "initUI", "loadOnColdStart", "onAppCreate", "onCreate", "Lcom/finogeeks/lib/applet/model/Error;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletColdStartState extends com.finogeeks.lib.applet.main.state.start.c {
    private final Error g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$a */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$b */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$b$a */
        /* JADX INFO: compiled from: FinAppletColdStartState.kt */
        static final class a implements DialogInterface.OnClickListener {
            final /* synthetic */ com.finogeeks.lib.applet.ipc.h c;
            final /* synthetic */ String d;

            a(com.finogeeks.lib.applet.ipc.h hVar, String str) {
                this.c = hVar;
                this.d = str;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.c.b(this.d);
                FinAppletColdStartState.this.getE().O();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.c = str;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String strG = receiver.g();
            FLog.d$default("ColdStartState", "sessionId:" + strG + ",extraSessionId:" + this.c + ", " + Intrinsics.areEqual(this.c, strG), null, 4, null);
            if (!Intrinsics.areEqual(strG, this.c)) {
                if (!FinAppletColdStartState.this.e().isBindAppletWithMainProcess()) {
                    Host.a(FinAppletColdStartState.this.getE(), strG, null, null, 6, null);
                    return;
                }
                FinAppletColdStartState.this.getE().g(true);
                FLog.d$default("ColdStartState", "onAppCreate,different sessionId ,kill process", null, 4, null);
                String appId = FinAppletColdStartState.this.g().getAppId();
                receiver.f(appId);
                AlertDialog.Builder builder = new AlertDialog.Builder(FinAppletColdStartState.this.getB());
                String killAppletProcessNotice = FinAppletColdStartState.this.e().getKillAppletProcessNotice();
                if (killAppletProcessNotice == null) {
                    killAppletProcessNotice = u.a(FinAppletColdStartState.this.getB().getString(R.string.fin_applet_app_closed_need_reopen_applet), null, 1, null);
                }
                builder.setMessage(killAppletProcessNotice).setPositiveButton(FinAppletColdStartState.this.getB().getString(R.string.fin_picker_confirm), new a(receiver, appId)).setCancelable(false).show();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$c */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    public static final class c implements j0 {
        c() {
        }

        @Override // com.finogeeks.lib.applet.utils.j0
        public void a(boolean z, String networkType) {
            Intrinsics.checkParameterIsNotNull(networkType, "networkType");
            FinAppletColdStartState.this.i().a(z, networkType);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$d */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Page pageR = FinAppletColdStartState.this.getE().r();
            if (!(pageR instanceof com.finogeeks.lib.applet.page.b)) {
                pageR = null;
            }
            com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) pageR;
            if (bVar != null) {
                bVar.B();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$e */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((AppHost) FinAppletColdStartState.this.getE()).j0();
            IFinAppletState iFinAppletStateH = FinAppletColdStartState.this.getE().u().h().h();
            if (!(iFinAppletStateH instanceof FinAppletFailureState)) {
                iFinAppletStateH = null;
            }
            FinAppletFailureState finAppletFailureState = (FinAppletFailureState) iFinAppletStateH;
            if (finAppletFailureState != null) {
                finAppletFailureState.s();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$f */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class f extends Lambda implements Function0<Unit> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws IllegalAccessException, InstantiationException, InvocationTargetException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws IllegalAccessException, InstantiationException, InvocationTargetException {
            String name;
            FinAppConfig.UIConfig uiConfig = FinAppletColdStartState.this.e().getUiConfig();
            if (uiConfig == null || (name = uiConfig.getLoadingLayoutCls()) == null) {
                name = FinAppletDefaultLoadingPage.class.getName();
            }
            Host e = FinAppletColdStartState.this.getE();
            Object objNewInstance = Class.forName(name).getConstructor(Context.class).newInstance(FinAppletColdStartState.this.getB());
            if (objNewInstance == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage");
            }
            e.a((IFinAppletLoadingPage) objNewInstance);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$g */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class g implements OnApplyWindowInsetsListener {
        g() {
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0053  */
        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            int i;
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetTop = insets.getSystemWindowInsetTop();
            if (ContextKt.isHideLandscapeStatusBar(FinAppletColdStartState.this.getB(), FinAppletColdStartState.this.e().getUiConfig())) {
                systemWindowInsetTop = 0;
            }
            if (ContextKt.isTablet(FinAppletColdStartState.this.getB()) && FinAppletColdStartState.this.getE().getF() == 1) {
                com.finogeeks.lib.applet.main.f b = FinAppletColdStartState.this.getE().getB();
                i = Intrinsics.areEqual(b != null ? b.f : null, AppConfig.PAGE_ORIENTATION_LANDSCAPE) ? 0 : systemWindowInsetTop;
            }
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(v.getPaddingLeft(), i, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$h */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class h extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState>, Unit> {
        final /* synthetic */ Ref.ObjectRef c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Ref.ObjectRef objectRef) {
            super(1);
            this.c = objectRef;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, com.finogeeks.lib.applet.db.entity.FinApplet] */
        public final void a(com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.c.element = FinAppletColdStartState.this.f().b(FinAppletColdStartState.this.g().getAppId(), FinAppletColdStartState.this.g().getAppType());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$i */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class i extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState>, Unit> {
        i() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            FinAppletColdStartState.this.s();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$j */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class j extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState>, Unit> {
        j() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            FinAppletColdStartState.this.i().onCreate();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppletColdStartState> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.a$k */
    /* JADX INFO: compiled from: FinAppletColdStartState.kt */
    static final class k extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, String str2) {
            super(1);
            this.c = str;
            this.d = str2;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            int iMyPid = Process.myPid();
            int taskId = FinAppletColdStartState.this.getB().getTaskId();
            String str = this.c;
            String codeId = FinAppletColdStartState.this.g().getCodeId();
            String appId = this.d;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            receiver.f(new FinAppProcess(iMyPid, taskId, str, codeId, appId, u.g(FinAppletColdStartState.this.g().getAppType()), u.g(FinAppletColdStartState.this.g().getAppVersion()), u.g(FinAppletColdStartState.this.g().getMd5()), u.g(FinAppletColdStartState.this.g().getFinStoreConfig().getStoreName()), u.g(FinAppletColdStartState.this.g().getFrameworkVersion()), FinAppletColdStartState.this.getE().getM(), FinAppletColdStartState.this.getE().getN(), FinAppletColdStartState.this.g().getFromAppId(), FinAppletColdStartState.this.getE().v().getIsRunningBackgroundTasks(), FinAppletColdStartState.this.getE().v().getAppOpenTime()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletColdStartState(Host host, Error error) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.g = error;
    }

    private final void t() {
        NetworkConnectivityReceiver networkConnectivityReceiverC = getE().C();
        ContextKt.registerReceiverCompat(getB(), networkConnectivityReceiverC, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), CommonKt.broadcastPermission(getB()), null);
        networkConnectivityReceiverC.a(new c());
        String appId = g().getAppId();
        IntentFilter intentFilter = new IntentFilter("ACTION_SEND_TO_SERVICE_JS_BRIDGE");
        intentFilter.addAction("ACTION_WEB_VIEW_REMOVE_COOKIE." + appId);
        intentFilter.addAction("ACTION_WEB_VIEW_SET_COOKIE." + appId);
        ContextKt.registerReceiverCompat(getB(), getE().o(), intentFilter, CommonKt.broadcastPermission(getB()), null);
    }

    private final void u() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        f fVar = new f();
        if (getB() instanceof FinAppHomeActivity) {
            IFinAppletLoadingPage d2 = ((FinAppHomeActivity) getB()).getD();
            if (d2 != null) {
                getE().a(d2);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (true) {
                    if (((FinAppHomeActivity) getB()).getE()) {
                        fVar.invoke2();
                        break;
                    }
                    try {
                        Thread.sleep(1L);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    IFinAppletLoadingPage d3 = ((FinAppHomeActivity) getB()).getD();
                    if (d3 != null) {
                        FLog.d$default("ColdStartState", "set loading page waiting end, waiting time:" + (System.currentTimeMillis() - jCurrentTimeMillis), null, 4, null);
                        getE().a(d3);
                        break;
                    }
                }
            }
            ((FinAppHomeActivity) getB()).a((IFinAppletLoadingPage) null);
        } else {
            fVar.invoke2();
        }
        getE().p().addView(n(), 1, new RelativeLayout.LayoutParams(-1, -1));
    }

    private final void v() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if (getE().isComponent()) {
            return;
        }
        u();
        getE().V();
    }

    private final void w() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if (!getE().isComponent()) {
            ViewCompat.setOnApplyWindowInsetsListener((FrameLayout) getB().findViewById(R.id.capsuleLayout), new g());
            com.finogeeks.lib.applet.modules.ext.a.a(getB());
        }
        if (!getE().isComponent() && !e().isFloatMode()) {
            com.finogeeks.lib.applet.modules.ext.a.a(getB(), e().getUiConfig(), null, Integer.valueOf(Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(getB()), "dark") ? -16777216 : -1), false, 8, null);
        }
        Activity b2 = getB();
        if (!(b2 instanceof FinAppHomeActivity)) {
            b2 = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) b2;
        if (finAppHomeActivity != null) {
            finAppHomeActivity.configFloatWindow(getE().p());
        }
        CapsuleView capsuleViewD = d();
        if (capsuleViewD != null) {
            a(capsuleViewD);
        }
        v();
        if (getE() instanceof AppHost) {
            ((AppHost) getE()).k0();
        }
        if (getE().isComponent()) {
            return;
        }
        Host e2 = getE();
        Resources resources = getB().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
        Configuration configuration = resources.getConfiguration();
        e2.a(configuration != null ? configuration.uiMode : 16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        c1.a(getB(), g().getFinStoreConfig().getStoreName(), g().getAppId());
        com.finogeeks.lib.applet.m.a.a.a();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        String appAvatar = g().getAppAvatar();
        if (appAvatar == null || appAvatar.length() == 0) {
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new h(objectRef), 1, null);
        }
        getE().v().init();
        if (getB() instanceof FinAppHomeActivity) {
            if (((FinAppHomeActivity) getB()).getC() == null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                do {
                    try {
                        Thread.sleep(1L);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } while (((FinAppHomeActivity) getB()).getC() == null);
                FLog.d$default("ColdStartState", "set content view waiting end, waiting time:" + (System.currentTimeMillis() - jCurrentTimeMillis), null, 4, null);
            }
            ((FinAppHomeActivity) getB()).setContentView$finapplet_release(null);
        } else {
            View viewInflate = getB().getLayoutInflater().inflate(R.layout.fin_applet_layout_container, getE().p());
            Intrinsics.checkExpressionValueIsNotNull(viewInflate, "this");
            FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.capsuleLayout);
            Intrinsics.checkExpressionValueIsNotNull(frameLayout, "this.capsuleLayout");
            frameLayout.setVisibility(8);
        }
        if (getE() instanceof AppHost) {
            ((AppHost) getE()).f0();
        }
        String appId = g().getAppId();
        FLog.INSTANCE.init$finapplet_release(getB(), appId, e());
        LogDelegateManager.d.a(e());
        com.finogeeks.lib.applet.modules.log_delegate.a.b.a(e());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        boolean z = false;
        String str = String.format("Applet [%s] open", Arrays.copyOf(new Object[]{appId}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        FLog.d$default("ColdStartState", str, null, 4, null);
        getE().v().setup(getE().getN());
        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new i(), 1, null);
        w();
        super.p();
        if (this.g == null) {
            if (!getE().isComponent() && !getE().getN()) {
                Intent intent = getB().getIntent();
                Intrinsics.checkExpressionValueIsNotNull(intent, "activity.intent");
                a(intent);
            }
            t();
            FinApplet finApplet = (FinApplet) objectRef.element;
            if (finApplet != null) {
                String name = finApplet.getName();
                if (name != null) {
                    g().setAppTitle(name);
                    z = true;
                }
                String icon = finApplet.getIcon();
                if (icon != null) {
                    g().setAppAvatar(icon);
                    z = true;
                }
                if (z) {
                    getE().V();
                }
            }
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new j(), 1, null);
        } else {
            i().h().a(this.g, false);
        }
        y();
    }

    private final void y() {
        String appId = g().getAppId();
        String strM = getE().m();
        FLog.d$default("ColdStartState", "onAppCreate : " + appId + ", " + strM, null, 4, null);
        getE().a("onAppCreate", new k(strM, appId));
    }

    @Override // com.finogeeks.lib.applet.main.state.start.c, com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        x();
    }

    private final void a(CapsuleView capsuleView) {
        FinAppConfig.UIConfig uiConfig;
        Host e2 = getE();
        if (e2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.AppHost");
        }
        capsuleView.a((Boolean) false, Boolean.valueOf(!((AppHost) getE()).h0()));
        capsuleView.setOnMoreButtonClickListener(new d());
        capsuleView.setOnCloseButtonClickListener(new e());
        if (Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(getB()), "dark") && (uiConfig = e().getUiConfig()) != null && ThemeModeUtil.isThemeStyleAuto(uiConfig) && uiConfig.getLoadingLayoutCls() == null) {
            capsuleView.setButtonStyle("light");
        }
    }

    private final void a(Intent intent) {
        getE().a("getSessionId", new b(u.g(intent.getStringExtra("sessionId"))));
    }
}
