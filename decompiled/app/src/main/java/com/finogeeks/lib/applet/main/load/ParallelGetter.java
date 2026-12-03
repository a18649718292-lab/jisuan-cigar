package com.finogeeks.lib.applet.main.load;

import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.utils.f1;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ParallelGetter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\b,-./0123B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#R\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010*\u001a\n )*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/main/load/ParallelGetter;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/rest/model/ApiError;", "getDefaultAppletResultError", "()Lcom/finogeeks/lib/applet/rest/model/ApiError;", "getDefaultFrameworkResultError", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$DownloadAppletTask;", "task", "setDownloadAppletTask", "(Lcom/finogeeks/lib/applet/main/load/ParallelGetter$DownloadAppletTask;)Lcom/finogeeks/lib/applet/main/load/ParallelGetter;", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", Performance.EntryName.FRAMEWORK_INFO, "setFrameworkInfo", "(Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;)Lcom/finogeeks/lib/applet/main/load/ParallelGetter;", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$ASyncTask;", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "setGetAppletInfoAsyncTask", "(Lcom/finogeeks/lib/applet/main/load/ParallelGetter$ASyncTask;)Lcom/finogeeks/lib/applet/main/load/ParallelGetter;", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$FrameworkTask;", "setGetFrameworkTask", "(Lcom/finogeeks/lib/applet/main/load/ParallelGetter$FrameworkTask;)Lcom/finogeeks/lib/applet/main/load/ParallelGetter;", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$OnGetListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "start", "(Lcom/finogeeks/lib/applet/main/load/ParallelGetter$OnGetListener;)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "downloadAppletTask", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$DownloadAppletTask;", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", "getAppletInfoAsyncTask", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$ASyncTask;", "getFrameworkTask", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$FrameworkTask;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "threadPool", "Ljava/util/concurrent/ExecutorService;", "ASyncTask", "AppletDownloadResultCallback", "AppletStats", "Companion", "DownloadAppletTask", "FrameworkResultCallback", "FrameworkTask", "OnGetListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ParallelGetter {
    private final FragmentActivity a;
    private final ExecutorService b;
    private a<FinApplet, ApiError> c;
    private g<FinApplet> d;
    private e e;
    private FrameworkInfo f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$a */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public static abstract class a<R, E> {
        public abstract void a(Function1<? super R, Unit> function1, Function1<? super E, Unit> function2);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$b */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public interface b {
        void a(FinResult<c, ApiError> finResult);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$c */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public static final class c {
        private final boolean a;
        private final File b;

        public c(boolean z, File file) {
            this.a = z;
            this.b = file;
        }

        public final File a() {
            return this.b;
        }

        public final boolean b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a == cVar.a && Intrinsics.areEqual(this.b, cVar.b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            File file = this.b;
            return i + (file != null ? file.hashCode() : 0);
        }

        public String toString() {
            return "AppletStats(isSubPackaged=" + this.a + ", file=" + this.b + ")";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$d */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$e */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public static abstract class e {
        public final void a(FinApplet params, b appletDownloadResult, CountDownLatch cd) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            Intrinsics.checkParameterIsNotNull(appletDownloadResult, "appletDownloadResult");
            Intrinsics.checkParameterIsNotNull(cd, "cd");
            List<Package> packages = params.getPackages();
            if (packages == null || packages.isEmpty()) {
                b(params, appletDownloadResult, cd);
            } else {
                appletDownloadResult.a(new FinResult<>(new c(true, null), ApiError.INSTANCE.withError("", 0)));
                cd.countDown();
            }
        }

        public abstract void b(FinApplet finApplet, b bVar, CountDownLatch countDownLatch);

        public final void c(FinApplet params, b appletDownloadResult, CountDownLatch cd) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            Intrinsics.checkParameterIsNotNull(appletDownloadResult, "appletDownloadResult");
            Intrinsics.checkParameterIsNotNull(cd, "cd");
            a(params, appletDownloadResult, cd);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$f */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public interface f {
        void a(FinResult finResult);

        void b(FinResult finResult);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$g */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public static abstract class g<P> {
        public abstract void a(P p, f fVar, CountDownLatch countDownLatch);

        public final void b(P p, f frameworkCallback, CountDownLatch cd) {
            Intrinsics.checkParameterIsNotNull(frameworkCallback, "frameworkCallback");
            Intrinsics.checkParameterIsNotNull(cd, "cd");
            a(p, frameworkCallback, cd);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$h */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    public interface h {
        void a(FinApplet finApplet, FrameworkInfo frameworkInfo, c cVar);

        void a(ApiError apiError);

        void b(ApiError apiError);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i */
    /* JADX INFO: compiled from: ParallelGetter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class i implements Runnable {
        final /* synthetic */ h c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i$a */
        /* JADX INFO: compiled from: ParallelGetter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "applet", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<FinApplet, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ParallelGetter.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            static final class RunnableC0136a implements Runnable {
                final /* synthetic */ Ref.ObjectRef c;
                final /* synthetic */ CountDownLatch d;
                final /* synthetic */ FinApplet e;
                final /* synthetic */ CountDownLatch f;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ParallelGetter.kt */
                public static final class C0137a implements f {
                    C0137a() {
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.finogeeks.lib.applet.main.j.c] */
                    @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.f
                    public void a(FinResult result) {
                        Intrinsics.checkParameterIsNotNull(result, "result");
                        RunnableC0136a.this.c.element = new FinResult(null, result.b());
                        CountDownLatch countDownLatch = RunnableC0136a.this.d;
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.finogeeks.lib.applet.main.j.c] */
                    @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.f
                    public void b(FinResult result) {
                        Intrinsics.checkParameterIsNotNull(result, "result");
                        RunnableC0136a.this.c.element = new FinResult(result.a(), null);
                        CountDownLatch countDownLatch = RunnableC0136a.this.d;
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                        FLog.d$default("ParallelGetter", "getFrameworkTask execute result " + ((FinResult) RunnableC0136a.this.c.element), null, 4, null);
                    }
                }

                RunnableC0136a(Ref.ObjectRef objectRef, CountDownLatch countDownLatch, FinApplet finApplet, CountDownLatch countDownLatch2) {
                    this.c = objectRef;
                    this.d = countDownLatch;
                    this.e = finApplet;
                    this.f = countDownLatch2;
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [T, com.finogeeks.lib.applet.main.j.c] */
                @Override // java.lang.Runnable
                public final void run() {
                    C0137a c0137a = new C0137a();
                    try {
                        g gVar = ParallelGetter.this.d;
                        if (gVar != null) {
                            gVar.b(this.e, c0137a, this.f);
                        }
                    } catch (Throwable th) {
                        Ref.ObjectRef objectRef = this.c;
                        ApiError.Companion companion = ApiError.INSTANCE;
                        String string = ParallelGetter.this.a.getString(R.string.fin_applet_error_code_get_framework_info_task_error);
                        Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…ramework_info_task_error)");
                        objectRef.element = new FinResult(null, companion.withError(string, Error.ErrorCodeGetFrameworkInfoTaskError));
                        this.f.countDown();
                        CountDownLatch countDownLatch = this.d;
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                        FLog.d$default("ParallelGetter", "getFrameworkTask execute Throwable " + th + ' ' + ((FinResult) this.c.element), null, 4, null);
                    }
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i$a$b */
            /* JADX INFO: compiled from: ParallelGetter.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            static final class b implements Runnable {
                final /* synthetic */ Ref.ObjectRef c;
                final /* synthetic */ FinApplet d;
                final /* synthetic */ Ref.ObjectRef e;
                final /* synthetic */ CountDownLatch f;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ParallelGetter.kt */
                public static final class C0138a implements b {
                    C0138a() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.b
                    public void a(FinResult<c, ApiError> result) {
                        Intrinsics.checkParameterIsNotNull(result, "result");
                        b.this.c.element = result;
                    }
                }

                b(Ref.ObjectRef objectRef, FinApplet finApplet, Ref.ObjectRef objectRef2, CountDownLatch countDownLatch) {
                    this.c = objectRef;
                    this.d = finApplet;
                    this.e = objectRef2;
                    this.f = countDownLatch;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v0, types: [T, com.finogeeks.lib.applet.main.j.c] */
                @Override // java.lang.Runnable
                public final void run() {
                    FrameworkInfo frameworkInfo;
                    C0138a c0138a = new C0138a();
                    try {
                        if (this.d.isOfflineWeb()) {
                            frameworkInfo = new FrameworkInfo(null, null, FrameworkInfo.FRAMEWORK_EMPTY_VERSION, null, null, 0, null, null, 251, null);
                        } else {
                            FinResult finResult = (FinResult) this.e.element;
                            frameworkInfo = finResult != null ? (FrameworkInfo) finResult.a() : null;
                        }
                        this.d.setFrameworkInfo(frameworkInfo);
                        ParallelGetter.d(ParallelGetter.this).c(this.d, c0138a, this.f);
                        FLog.d$default("ParallelGetter", "downloadAppletTask execute result " + ((FinResult) this.c.element), null, 4, null);
                    } catch (Throwable th) {
                        this.c.element = new FinResult(null, ApiError.INSTANCE.withError(u.a(ParallelGetter.this.a.getString(R.string.fin_applet_error_code_download_applet_task_error), null, 1, null), Error.ErrorCodeDownloadAppletTaskError));
                        FLog.d$default("ParallelGetter", "downloadAppletTask execute Throwable " + th + ' ' + ((FinResult) this.c.element), null, 4, null);
                        this.f.countDown();
                    }
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i$a$c */
            /* JADX INFO: compiled from: ParallelGetter.kt */
            static final class c extends Lambda implements Function0<Unit> {
                final /* synthetic */ FinApplet c;
                final /* synthetic */ Ref.ObjectRef d;
                final /* synthetic */ Ref.ObjectRef e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(FinApplet finApplet, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
                    super(0);
                    this.c = finApplet;
                    this.d = objectRef;
                    this.e = objectRef2;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ApiError apiErrorB;
                    ApiError apiErrorA;
                    ApiError apiErrorB2;
                    boolean zAreEqual = true;
                    if (!this.c.isOfflineWeb()) {
                        FinResult finResult = (FinResult) this.d.element;
                        zAreEqual = Intrinsics.areEqual((Object) (finResult != null ? Boolean.valueOf(finResult.c()) : null), (Object) true);
                    }
                    FinResult finResult2 = (FinResult) this.e.element;
                    boolean zAreEqual2 = Intrinsics.areEqual((Object) (finResult2 != null ? Boolean.valueOf(finResult2.c()) : null), (Object) true);
                    if (zAreEqual && zAreEqual2) {
                        h hVar = i.this.c;
                        FinApplet finApplet = this.c;
                        FinResult finResult3 = (FinResult) this.d.element;
                        FrameworkInfo frameworkInfo = finResult3 != null ? (FrameworkInfo) finResult3.a() : null;
                        FinResult finResult4 = (FinResult) this.e.element;
                        if (finResult4 == null) {
                            Intrinsics.throwNpe();
                        }
                        Object objA = finResult4.a();
                        if (objA == null) {
                            Intrinsics.throwNpe();
                        }
                        hVar.a(finApplet, frameworkInfo, (c) objA);
                        return;
                    }
                    if (zAreEqual2) {
                        h hVar2 = i.this.c;
                        FinResult finResult5 = (FinResult) this.d.element;
                        if (finResult5 == null || (apiErrorB2 = (ApiError) finResult5.b()) == null) {
                            apiErrorB2 = ParallelGetter.this.b();
                        }
                        hVar2.a(apiErrorB2);
                        return;
                    }
                    if (zAreEqual) {
                        h hVar3 = i.this.c;
                        FinResult finResult6 = (FinResult) this.e.element;
                        if (finResult6 == null || (apiErrorA = (ApiError) finResult6.b()) == null) {
                            apiErrorA = ParallelGetter.this.a();
                        }
                        hVar3.b(apiErrorA);
                        return;
                    }
                    h hVar4 = i.this.c;
                    FinResult finResult7 = (FinResult) this.d.element;
                    if (finResult7 == null || (apiErrorB = (ApiError) finResult7.b()) == null) {
                        apiErrorB = ParallelGetter.this.b();
                    }
                    hVar4.a(apiErrorB);
                }
            }

            a() {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, com.finogeeks.lib.applet.main.j.c] */
            public final void a(FinApplet applet) throws InterruptedException {
                Intrinsics.checkParameterIsNotNull(applet, "applet");
                FLog.d$default("ParallelGetter", "getAppletInfoAsyncTask execute success", null, 4, null);
                boolean z = (ParallelGetter.this.d == null || applet.isOfflineWeb()) ? false : true;
                CountDownLatch countDownLatch = new CountDownLatch(z ? 2 : 1);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                if (z) {
                    FLog.d$default("ParallelGetter", "getFrameworkTask before execute", null, 4, null);
                    List<Package> packages = applet.getPackages();
                    CountDownLatch countDownLatch2 = ((packages == null || packages.isEmpty()) && u.b((CharSequence) applet.getFtpkgUrl())) ? new CountDownLatch(1) : null;
                    ParallelGetter.this.b.execute(new RunnableC0136a(objectRef, countDownLatch2, applet, countDownLatch));
                    if (countDownLatch2 != null) {
                        countDownLatch2.await();
                    }
                } else {
                    FrameworkInfo frameworkInfo = ParallelGetter.this.f;
                    if (frameworkInfo != null) {
                        objectRef.element = new FinResult(frameworkInfo, null);
                    }
                }
                FLog.d$default("ParallelGetter", "downloadAppletTask before execute", null, 4, null);
                ParallelGetter.this.b.execute(new b(objectRef2, applet, objectRef, countDownLatch));
                countDownLatch.await();
                FLog.d$default("ParallelGetter", "await " + ((FinResult) objectRef.element) + ", " + ((FinResult) objectRef2.element), null, 4, null);
                f1.a(new c(applet, objectRef, objectRef2));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FinApplet finApplet) throws InterruptedException {
                a(finApplet);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.f$i$b */
        /* JADX INFO: compiled from: ParallelGetter.kt */
        static final class b extends Lambda implements Function1<ApiError, Unit> {
            public static final b b = new b();

            b() {
                super(1);
            }

            public final void a(ApiError e) {
                Intrinsics.checkParameterIsNotNull(e, "e");
                FLog.d$default("ParallelGetter", "getAppletInfoAsyncTask fail: " + e.getErrorMsg(), null, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApiError apiError) {
                a(apiError);
                return Unit.INSTANCE;
            }
        }

        i(h hVar) {
            this.c = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FLog.d$default("ParallelGetter", "getAppletInfoAsyncTask execute", null, 4, null);
            ParallelGetter.f(ParallelGetter.this).a(new a(), b.b);
        }
    }

    static {
        new d(null);
    }

    public ParallelGetter(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host.getL();
        this.b = Executors.newCachedThreadPool();
    }

    public static final /* synthetic */ e d(ParallelGetter parallelGetter) {
        e eVar = parallelGetter.e;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppletTask");
        }
        return eVar;
    }

    public static final /* synthetic */ a f(ParallelGetter parallelGetter) {
        a<FinApplet, ApiError> aVar = parallelGetter.c;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("getAppletInfoAsyncTask");
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApiError b() {
        String string = this.a.getString(R.string.fin_applet_framework_info_failed);
        Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…et_framework_info_failed)");
        return ApiError.INSTANCE.withError(string, Error.ErrorCodeGetFrameworkInfoFail);
    }

    public final ParallelGetter a(a<FinApplet, ApiError> task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        this.c = task;
        return this;
    }

    public final ParallelGetter a(g<FinApplet> task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        this.d = task;
        return this;
    }

    public final ParallelGetter a(e task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        this.e = task;
        return this;
    }

    public final ParallelGetter a(FrameworkInfo frameworkInfo) {
        Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
        this.f = frameworkInfo;
        return this;
    }

    public final void a(h listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        if (this.c != null && this.e != null) {
            FLog.d$default("ParallelGetter", "getAppletInfoAsyncTask before execute", null, 4, null);
            this.b.execute(new i(listener));
            return;
        }
        throw new IllegalStateException("You must call setGetAppletInfoAsyncTask and setDownloadAppletTask before start");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApiError a() {
        String string = this.a.getString(R.string.fin_applet_error_code_download_applet_file_failed);
        Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…nload_applet_file_failed)");
        return ApiError.INSTANCE.withError(u.b(string, FinAppEnv.INSTANCE.getFinAppConfig().getAppletText()), Error.ErrorCodeDownloadAppletFileFailed);
    }
}
