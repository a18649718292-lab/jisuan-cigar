package com.finogeeks.lib.applet.main.state;

import android.app.Activity;
import android.app.Application;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.sync.FinAppDownloader;
import com.finogeeks.lib.applet.sync.FinAppInfoManager;
import com.finogeeks.lib.applet.utils.f1;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.huawei.hms.network.embedded.q2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsFinAppletState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001]B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0004¢\u0006\u0004\b\u000f\u0010\rJ%\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001d\u0010-\u001a\u0004\u0018\u00010(8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u0010\u0011\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001b\u0010<\u001a\u0002088@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bN\u0010*\u001a\u0004\bO\u0010PR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010R\u001a\u0004\bS\u0010TR\u0016\u0010X\u001a\u0004\u0018\u00010U8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0016\u0010\\\u001a\u0004\u0018\u00010Y8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/AbsFinAppletState;", "Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "newApplet", "", "deleteOldApplet$finapplet_release", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;)V", "deleteOldApplet", "onCreate", "()V", "onDestroy", "removeLoadingPage", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lkotlin/Function0;", com.umeng.ccg.a.z, "updateAppInfo$finapplet_release", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Lkotlin/jvm/functions/Function0;)V", "updateAppInfo", "", "getName", "()Ljava/lang/String;", "name", "Landroid/app/Activity;", q2.b, "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "getAppConfig$finapplet_release", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "Lcom/finogeeks/lib/applet/service/AppService;", "getAppService$finapplet_release", "()Lcom/finogeeks/lib/applet/service/AppService;", "appService", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView$delegate", "Lkotlin/Lazy;", "getCapsuleView$finapplet_release", "()Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppConfig$finapplet_release", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "getFinAppDownloader$finapplet_release", "()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppDownloader", "getFinAppInfo$finapplet_release", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "Lcom/finogeeks/lib/applet/sync/FinAppInfoManager;", "finAppInfoManager$delegate", "getFinAppInfoManager$finapplet_release", "()Lcom/finogeeks/lib/applet/sync/FinAppInfoManager;", "finAppInfoManager", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "getFinAppletLoader$finapplet_release", "()Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "finAppletLoader", "Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "getFinAppletStateManager$finapplet_release", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "finAppletStateManager", "Lcom/finogeeks/lib/applet/main/FinContext;", "getFinContext$finapplet_release", "()Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "getFinStoreConfig$finapplet_release", "()Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "Lcom/google/gson/Gson;", "gson$delegate", "getGson$finapplet_release", "()Lcom/google/gson/Gson;", "gson", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost", "()Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", "getLoadingPage$finapplet_release", "()Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", "loadingPage", "Lcom/finogeeks/lib/applet/main/PageManager;", "getPageManager$finapplet_release", "()Lcom/finogeeks/lib/applet/main/PageManager;", "pageManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbsFinAppletState implements IFinAppletState {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsFinAppletState.class), "gson", "getGson$finapplet_release()Lcom/google/gson/Gson;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsFinAppletState.class), "finAppInfoManager", "getFinAppInfoManager$finapplet_release()Lcom/finogeeks/lib/applet/sync/FinAppInfoManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsFinAppletState.class), "capsuleView", "getCapsuleView$finapplet_release()Lcom/finogeeks/lib/applet/page/view/CapsuleView;"))};
    private final Activity b;
    private final Lazy c;
    private final Lazy d;
    private final Host e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.a$a */
    /* JADX INFO: compiled from: AbsFinAppletState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.a$b */
    /* JADX INFO: compiled from: AbsFinAppletState.kt */
    static final class b extends Lambda implements Function0<CapsuleView> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CapsuleView invoke() {
            if (AbsFinAppletState.this.getE() instanceof AppHost) {
                return ((AppHost) AbsFinAppletState.this.getE()).Z();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.a$c */
    /* JADX INFO: compiled from: AbsFinAppletState.kt */
    static final class c extends Lambda implements Function0<FinAppInfoManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppInfoManager invoke() {
            Application application = AbsFinAppletState.this.getB().getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
            return new FinAppInfoManager(application, AbsFinAppletState.this.e(), AbsFinAppletState.this.l());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.a$d */
    /* JADX INFO: compiled from: AbsFinAppletState.kt */
    static final class d extends Lambda implements Function0<Gson> {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new GsonBuilder().create();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.a$e */
    /* JADX INFO: compiled from: AbsFinAppletState.kt */
    static final class e implements Runnable {
        final /* synthetic */ IFinAppletLoadingPage b;
        final /* synthetic */ AbsFinAppletState c;

        e(IFinAppletLoadingPage iFinAppletLoadingPage, AbsFinAppletState absFinAppletState) {
            this.b = iFinAppletLoadingPage;
            this.c = absFinAppletState;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.getE().p().removeView(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.a$f */
    /* JADX INFO: compiled from: AbsFinAppletState.kt */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbsFinAppletState.this.getE().V();
            if (AbsFinAppletState.this.getE() instanceof AppHost) {
                ((AppHost) AbsFinAppletState.this.getE()).k0();
            }
        }
    }

    static {
        new a(null);
    }

    public AbsFinAppletState(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.e = host;
        this.b = host.getF0();
        LazyKt.lazy(d.b);
        this.c = LazyKt.lazy(new c());
        this.d = LazyKt.lazy(new b());
        FLog.d$default("AbsFinAppletState", getName() + " init", null, 4, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    protected final Activity getB() {
        return this.b;
    }

    public final AppConfig b() {
        return this.e.getAppConfig();
    }

    public final AppService c() {
        return i().m();
    }

    public final CapsuleView d() {
        Lazy lazy = this.d;
        KProperty kProperty = f[2];
        return (CapsuleView) lazy.getValue();
    }

    public final FinAppConfig e() {
        return this.e.getFinAppConfig();
    }

    public final FinAppDownloader f() {
        return i().g();
    }

    public final FinAppInfo g() {
        return this.e.getC();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletState
    public final String getName() {
        return IFinAppletState.a.a(this);
    }

    public final FinAppInfoManager h() {
        Lazy lazy = this.c;
        KProperty kProperty = f[1];
        return (FinAppInfoManager) lazy.getValue();
    }

    public final IFinAppletLoader i() {
        return this.e.u();
    }

    public final IFinAppletStateManager j() {
        return i().h();
    }

    public final FinContext k() {
        return this.e.v();
    }

    public final FinStoreConfig l() {
        return this.e.x();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Host getE() {
        return this.e;
    }

    public final IFinAppletLoadingPage n() {
        return this.e.getL();
    }

    public final com.finogeeks.lib.applet.main.f o() {
        return this.e.getB();
    }

    public void p() {
        FLog.d$default("AbsFinAppletState", getName() + " onCreate", null, 4, null);
    }

    public void q() {
        FLog.d$default("AbsFinAppletState", getName() + " onDestroy", null, 4, null);
    }

    protected final void r() {
        IFinAppletLoadingPage iFinAppletLoadingPageN = n();
        if (iFinAppletLoadingPageN != null) {
            iFinAppletLoadingPageN.setVisibility(8);
            f1.a().post(new e(iFinAppletLoadingPageN, this));
        }
    }

    public final void a(FinApplet finApplet) {
        f().a(finApplet);
    }

    public final void a(FinAppInfo finAppInfo, Function0<Unit> action) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(action, "action");
        Host.a(this.e, finAppInfo, false, 2, (Object) null);
        this.b.runOnUiThread(new f());
        action.invoke();
    }
}
