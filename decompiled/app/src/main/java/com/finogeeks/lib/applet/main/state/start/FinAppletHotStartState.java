package com.finogeeks.lib.applet.main.state.start;

import android.app.Application;
import android.widget.RelativeLayout;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.framework.FrameworkManager;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.download.FinAppletCheckUpdateState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletHotStartState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J+\u0010\b\u001a\u00020\u00062!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/start/FinAppletHotStartState;", "Lcom/finogeeks/lib/applet/main/state/start/FinAppletStartState;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "hasNewVersion", "Lkotlin/Function0;", "", "(Lcom/finogeeks/lib/applet/main/host/Host;Lkotlin/jvm/functions/Function0;)V", "checkForceUpdate", "complete", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "forceUpdate", "hotStart", "loadOnHotStart", "onCreate", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppletHotStartState extends c {
    private final Function0<Unit> g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$a */
    /* JADX INFO: compiled from: FinAppletHotStartState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/main/state/start/FinAppletHotStartState;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppletHotStartState>, Unit> {
        final /* synthetic */ FinApplet c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Ref.BooleanRef e;
        final /* synthetic */ Ref.BooleanRef f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinAppletHotStartState.kt */
        static final class C0146a extends Lambda implements Function1<FinApplet, Unit> {
            final /* synthetic */ CountDownLatch c;
            final /* synthetic */ Ref.BooleanRef d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0146a(CountDownLatch countDownLatch, Ref.BooleanRef booleanRef) {
                super(1);
                this.c = countDownLatch;
                this.d = booleanRef;
            }

            public final void a(FinApplet result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                synchronized (this.c) {
                    if (this.c.getCount() != 0) {
                        if (FinAppletCheckUpdateState.l.a(a.this.c, result)) {
                            this.d.element = true;
                            long count = this.c.getCount();
                            for (long j = 0; j < count; j++) {
                                this.c.countDown();
                            }
                        } else {
                            this.c.countDown();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FinApplet finApplet) {
                a(finApplet);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$a$b */
        /* JADX INFO: compiled from: FinAppletHotStartState.kt */
        static final class b extends Lambda implements Function1<ApiError, Unit> {
            final /* synthetic */ CountDownLatch b;
            final /* synthetic */ Ref.ObjectRef c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(CountDownLatch countDownLatch, Ref.ObjectRef objectRef) {
                super(1);
                this.b = countDownLatch;
                this.c = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void a(ApiError it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                synchronized (this.b) {
                    if (this.b.getCount() != 0) {
                        this.c.element = it;
                        long count = this.b.getCount();
                        for (long j = 0; j < count; j++) {
                            this.b.countDown();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApiError apiError) {
                a(apiError);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$a$c */
        /* JADX INFO: compiled from: FinAppletHotStartState.kt */
        static final class c extends Lambda implements Function1<FrameworkInfo, Unit> {
            final /* synthetic */ CountDownLatch c;
            final /* synthetic */ Ref.BooleanRef d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(CountDownLatch countDownLatch, Ref.BooleanRef booleanRef) {
                super(1);
                this.c = countDownLatch;
                this.d = booleanRef;
            }

            public final void a(FrameworkInfo frameworkInfo) {
                Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
                synchronized (this.c) {
                    if (this.c.getCount() != 0) {
                        FrameworkInfo frameworkInfo2 = a.this.c.getFrameworkInfo();
                        if (frameworkInfo2 == null || (!Intrinsics.areEqual(frameworkInfo2.getDownMd5(), frameworkInfo.getDownMd5())) || (!Intrinsics.areEqual(frameworkInfo2.getFtpkgSha256(), frameworkInfo.getFtpkgSha256()))) {
                            this.d.element = true;
                            long count = this.c.getCount();
                            for (long j = 0; j < count; j++) {
                                this.c.countDown();
                            }
                        } else {
                            this.c.countDown();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FrameworkInfo frameworkInfo) {
                a(frameworkInfo);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$a$d */
        /* JADX INFO: compiled from: FinAppletHotStartState.kt */
        static final class d extends Lambda implements Function2<String, Integer, Unit> {
            final /* synthetic */ CountDownLatch b;
            final /* synthetic */ Ref.ObjectRef c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(CountDownLatch countDownLatch, Ref.ObjectRef objectRef) {
                super(2);
                this.b = countDownLatch;
                this.c = objectRef;
            }

            /* JADX WARN: Type inference failed for: r7v2, types: [T, com.finogeeks.lib.applet.rest.model.ApiError] */
            public final void a(String failureInfo, int i) {
                Intrinsics.checkParameterIsNotNull(failureInfo, "failureInfo");
                synchronized (this.b) {
                    if (this.b.getCount() != 0) {
                        this.c.element = ApiError.INSTANCE.withError(failureInfo, i);
                        long count = this.b.getCount();
                        for (long j = 0; j < count; j++) {
                            this.b.countDown();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                a(str, num.intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$a$e */
        /* JADX INFO: compiled from: FinAppletHotStartState.kt */
        static final class e implements Runnable {
            final /* synthetic */ com.finogeeks.lib.applet.modules.ext.b c;
            final /* synthetic */ Ref.ObjectRef d;

            e(com.finogeeks.lib.applet.modules.ext.b bVar, Ref.ObjectRef objectRef) {
                this.c = bVar;
                this.d = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                ApiError apiError = (ApiError) this.d.element;
                if (apiError != null) {
                    FinAppletHotStartState.this.j().a(new Error(apiError.getErrorLocalCode(FinAppletHotStartState.this.getB()), apiError.getErrorTitle(FinAppletHotStartState.this.getB()), apiError.getErrorMsg(FinAppletHotStartState.this.getB())), false);
                    return;
                }
                a aVar = a.this;
                if (aVar.e.element) {
                    FinAppletHotStartState.this.r();
                    CapsuleView capsuleViewD = FinAppletHotStartState.this.d();
                    if (capsuleViewD != null) {
                        capsuleViewD.a(Boolean.valueOf(a.this.f.element), (Boolean) null);
                    }
                }
                a.this.d.invoke(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(FinApplet finApplet, Function1 function1, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) {
            super(1);
            this.c = finApplet;
            this.d = function1;
            this.e = booleanRef;
            this.f = booleanRef2;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<FinAppletHotStartState> receiver) throws InterruptedException {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            boolean zIsOfflineWeb = FinAppletHotStartState.this.g().isOfflineWeb();
            CountDownLatch countDownLatch = new CountDownLatch(zIsOfflineWeb ? 1 : 2);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            FinAppletCheckUpdateState.l.a(FinAppletHotStartState.this.getE(), FinAppletHotStartState.this.h(), this.c, new C0146a(countDownLatch, booleanRef), new b(countDownLatch, objectRef));
            if (!zIsOfflineWeb) {
                Application application = FinAppletHotStartState.this.getB().getApplication();
                Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
                new FrameworkManager(application, FinAppletHotStartState.this.e(), null).a(FinAppletHotStartState.this.g().getFrom(), this.c, FinAppletHotStartState.this.l(), false, (Map<String, ? extends Object>) FinAppletHotStartState.this.g().getExtraData(), (Function1<? super FrameworkInfo, Unit>) new c(countDownLatch, booleanRef), (Function2<? super String, ? super Integer, Unit>) new d(countDownLatch, objectRef));
            }
            countDownLatch.await();
            if (booleanRef.element) {
                this.d.invoke(true);
            } else {
                FinAppletHotStartState.this.getB().runOnUiThread(new e(receiver, objectRef));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppletHotStartState> bVar) throws InterruptedException {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$b */
    /* JADX INFO: compiled from: FinAppletHotStartState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "forceUpdate", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.i.b$b$a */
        /* JADX INFO: compiled from: FinAppletHotStartState.kt */
        static final class a implements Runnable {
            final /* synthetic */ boolean c;

            a(boolean z) {
                this.c = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c) {
                    FinAppletHotStartState.this.g.invoke();
                } else {
                    FinAppletHotStartState.this.t();
                }
            }
        }

        b() {
            super(1);
        }

        public final void a(boolean z) {
            FinAppletHotStartState.this.getB().runOnUiThread(new a(z));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletHotStartState(Host host, Function0<Unit> hasNewVersion) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(hasNewVersion, "hasNewVersion");
        this.g = hasNewVersion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (g().isOfflineWeb()) {
            if (j().e()) {
                s();
                k().onAppHotLaunchStart();
                j().a(EventKt.APPLET_START_TYPE_HOT, "", null);
                return;
            }
            return;
        }
        if (j().g() || j().c()) {
            s();
            k().onAppHotLaunchStart();
            if (g().isGame()) {
                j().a(EventKt.APPLET_START_TYPE_HOT, "", null);
                return;
            }
            f fVarO = o();
            if (fVarO != null) {
                fVarO.a(true);
            }
            j().b(true);
        }
    }

    private final void u() {
        if (j().e() && g().isForceUpdate() && !g().isLocalInterfaceApplet()) {
            a(new b());
        } else {
            t();
        }
    }

    @Override // com.finogeeks.lib.applet.main.state.start.c, com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        u();
    }

    private final void a(Function1<? super Boolean, Unit> function1) {
        FinApplet finAppletB = i().g().b(g().getAppId(), g().getAppType());
        if (finAppletB == null) {
            function1.invoke(false);
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = false;
        IFinAppletLoadingPage iFinAppletLoadingPageN = n();
        if (iFinAppletLoadingPageN != null && iFinAppletLoadingPageN.getParent() == null) {
            iFinAppletLoadingPageN.setVisibility(0);
            getE().p().addView(iFinAppletLoadingPageN, 1, new RelativeLayout.LayoutParams(-1, -1));
            CapsuleView capsuleViewD = d();
            if (capsuleViewD != null) {
                booleanRef2.element = capsuleViewD.a();
                capsuleViewD.a((Boolean) false, (Boolean) null);
            }
            booleanRef.element = true;
        }
        d.a(this, null, new a(finAppletB, function1, booleanRef, booleanRef2), 1, null);
    }
}
