package com.finogeeks.lib.applet.main.host;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.lifecycle.LifecycleFragment;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.component.ComponentCallback;
import com.google.android.gms.actions.SearchIntents;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ComponentHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001+Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ_\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010#\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\n2\b\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b#\u0010$Ji\u0010%\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/main/host/ComponentHost;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "", "isSingleTask", "isSingleProcess", "", "", "registeredApiNameList", "registeredWebApiNameList", "extensionApiWhiteList", "Lcom/finogeeks/lib/applet/model/Error;", f.U, "originalFinAppConfig", "originalFinAppInfo", "Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", "callback", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;ZZLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/finogeeks/lib/applet/model/Error;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;)V", "", "onDestroy", "()V", "addDebugBackButton", "Landroid/view/ViewGroup;", "parentView", "destroy", "(Landroid/view/ViewGroup;)V", "onNewStart", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;ZZLjava/util/List;Lcom/finogeeks/lib/applet/model/Error;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;)V", "newSessionId", "pagePath", SearchIntents.EXTRA_QUERY, "restartApplet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "startHost", "(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;ZZLjava/util/List;Lcom/finogeeks/lib/applet/model/Error;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;)V", "Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", "getCallback$finapplet_release", "()Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", "Ljava/lang/String;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ComponentHost extends Host {
    private final String X;
    private final String Y;
    private final ComponentCallback Z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.a$a */
    /* JADX INFO: compiled from: ComponentHost.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.a$b */
    /* JADX INFO: compiled from: ComponentHost.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ FragmentActivity c;
        final /* synthetic */ FinAppInfo d;
        final /* synthetic */ boolean e;
        final /* synthetic */ boolean f;
        final /* synthetic */ List g;
        final /* synthetic */ Error h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;
        final /* synthetic */ ComponentCallback k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FragmentActivity fragmentActivity, FinAppInfo finAppInfo, boolean z, boolean z2, List list, Error error, String str, String str2, ComponentCallback componentCallback) {
            super(0);
            this.c = fragmentActivity;
            this.d = finAppInfo;
            this.e = z;
            this.f = z2;
            this.g = list;
            this.h = error;
            this.i = str;
            this.j = str2;
            this.k = componentCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ViewParent parent = ComponentHost.this.p().getParent();
            if (parent == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            ComponentHost.this.a(viewGroup);
            ComponentHost.this.a(viewGroup, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.a$c */
    /* JADX INFO: compiled from: ComponentHost.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b bVar) {
            super(0);
            this.b = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.invoke2();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentHost(FragmentActivity activity, FinAppInfo finAppInfo, boolean z, boolean z2, List<String> registeredApiNameList, List<String> registeredWebApiNameList, List<String> list, Error error, String originalFinAppConfig, String originalFinAppInfo, ComponentCallback callback) {
        super(activity, finAppInfo, z, z2, registeredApiNameList, registeredWebApiNameList, list, error);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(registeredApiNameList, "registeredApiNameList");
        Intrinsics.checkParameterIsNotNull(registeredWebApiNameList, "registeredWebApiNameList");
        Intrinsics.checkParameterIsNotNull(originalFinAppConfig, "originalFinAppConfig");
        Intrinsics.checkParameterIsNotNull(originalFinAppInfo, "originalFinAppInfo");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.X = originalFinAppConfig;
        this.Y = originalFinAppInfo;
        this.Z = callback;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final ComponentCallback getZ() {
        return this.Z;
    }

    @Override // com.finogeeks.lib.applet.main.host.Host
    public void b(String str, String str2, String str3) {
        FLog.d$default("ComponentHost", "restartApplet pagePath:" + str2 + " query:" + str3, null, 4, null);
        FinAppInfo finAppInfoA = a(this.Y, str2, str3);
        if (finAppInfoA != null) {
            try {
                FinAppConfig finAppConfig = (FinAppConfig) CommonKt.getGSon().fromJson(this.X, FinAppConfig.class);
                ViewParent parent = p().getParent();
                if (parent == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                a(viewGroup);
                FinAppEnv finAppEnv = FinAppEnv.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(finAppConfig, "finAppConfig");
                finAppEnv.setup(finAppConfig, getM());
                a(viewGroup, getL(), finAppInfoA, getM(), getN(), c(), getQ(), this.X, this.Y, this.Z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.Host, com.finogeeks.lib.applet.main.host.HostBase, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onDestroy() {
        if (com.finogeeks.lib.applet.modules.ext.a.d(getL())) {
            R();
        }
        super.onDestroy();
        ComponentHostManager.d.d(getAppId());
        String appRunId = getC().getAppRunId();
        if (appRunId != null) {
            ComponentHostManager.d.e(appRunId);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0075  */
    /* JADX WARN: Code duplicated, block: B:15:0x0079  */
    public final void a(FragmentActivity activity, FinAppInfo finAppInfo, boolean z, boolean z2, List<String> list, Error error, String originalFinAppConfig, String originalFinAppInfo, ComponentCallback callback) {
        boolean z3;
        b bVar;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(originalFinAppConfig, "originalFinAppConfig");
        Intrinsics.checkParameterIsNotNull(originalFinAppInfo, "originalFinAppInfo");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("ComponentHost", "onNewStart", null, 4, null);
        if (!u().h().b()) {
            if (finAppInfo.getPendingRecordAppletLaunch()) {
                S();
            }
            f(u().a(finAppInfo));
            if (getZ()) {
                z3 = false;
            }
            bVar = new b(activity, finAppInfo, z, z2, list, error, originalFinAppConfig, originalFinAppInfo, callback);
            if (z3) {
                bVar.invoke2();
            } else {
                u().h().a(new c(bVar));
            }
        }
        z3 = true;
        bVar = new b(activity, finAppInfo, z, z2, list, error, originalFinAppConfig, originalFinAppInfo, callback);
        if (z3) {
            bVar.invoke2();
        } else {
            u().h().a(new c(bVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ViewGroup viewGroup, FragmentActivity fragmentActivity, FinAppInfo finAppInfo, boolean z, boolean z2, List<String> list, Error error, String str, String str2, ComponentCallback componentCallback) {
        ComponentHost componentHostA = ComponentHostManager.d.a(fragmentActivity, finAppInfo, z, z2, list, error, str, str2, componentCallback);
        viewGroup.addView(componentHostA.p());
        componentHostA.g();
    }

    public static /* synthetic */ void a(ComponentHost componentHost, ViewGroup viewGroup, int i, Object obj) {
        if ((i & 1) != 0) {
            viewGroup = null;
        }
        componentHost.a(viewGroup);
    }

    public final void a(ViewGroup viewGroup) {
        FragmentManager supportFragmentManager = getL().getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("lifecycle_host_fragment_tag");
        if (!(fragmentFindFragmentByTag instanceof LifecycleFragment)) {
            fragmentFindFragmentByTag = null;
        }
        LifecycleFragment lifecycleFragment = (LifecycleFragment) fragmentFindFragmentByTag;
        if (lifecycleFragment != null) {
            supportFragmentManager.beginTransaction().remove(lifecycleFragment).commitNowAllowingStateLoss();
        }
        if (viewGroup == null) {
            ViewParent parent = p().getParent();
            if (parent == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            viewGroup = (ViewGroup) parent;
        }
        viewGroup.removeView(p());
    }
}
