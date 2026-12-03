package com.finogeeks.lib.applet.api.worker;

import android.app.Activity;
import android.util.LongSparseArray;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.utils.ActivityScope;
import com.huawei.hms.network.embedded.c0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WorkerManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/api/worker/WorkerManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "workerId", "", c0.j, "Lcom/finogeeks/lib/applet/api/worker/Worker$Callback;", "callback", "Lcom/finogeeks/lib/applet/api/worker/Worker;", "createWorker", "(JLjava/lang/String;Lcom/finogeeks/lib/applet/api/worker/Worker$Callback;)Lcom/finogeeks/lib/applet/api/worker/Worker;", "getWorker", "(J)Lcom/finogeeks/lib/applet/api/worker/Worker;", "", "onDestroy", "()V", "terminateWorker", "(J)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Landroid/util/LongSparseArray;", "workerMap", "Landroid/util/LongSparseArray;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WorkerManager {
    private final LongSparseArray<Worker> a;
    private final Host b;
    public static final b d = new b(null);
    private static final Lazy c = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.b$a */
    /* JADX INFO: compiled from: WorkerManager.kt */
    static final class a extends Lambda implements Function0<ActivityScope<WorkerManager>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ActivityScope<WorkerManager> invoke() {
            return new ActivityScope<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.b$b */
    /* JADX INFO: compiled from: WorkerManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/api/worker/WorkerManager$Companion;", "", "()V", "activityScope", "Lcom/finogeeks/lib/applet/utils/ActivityScope;", "Lcom/finogeeks/lib/applet/api/worker/WorkerManager;", "getActivityScope", "()Lcom/finogeeks/lib/applet/utils/ActivityScope;", "activityScope$delegate", "Lkotlin/Lazy;", "obtain", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "activityScope", "getActivityScope()Lcom/finogeeks/lib/applet/utils/ActivityScope;"))};

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.b$b$a */
        /* JADX INFO: compiled from: WorkerManager.kt */
        static final class a extends Lambda implements Function1<Activity, WorkerManager> {
            final /* synthetic */ Host b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Host host) {
                super(1);
                this.b = host;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WorkerManager invoke(Activity it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return new WorkerManager(this.b, null);
            }
        }

        private b() {
        }

        private final ActivityScope<WorkerManager> a() {
            Lazy lazy = WorkerManager.c;
            b bVar = WorkerManager.d;
            KProperty kProperty = a[0];
            return (ActivityScope) lazy.getValue();
        }

        public final WorkerManager a(Host host) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            return a().a(host.getL(), new a(host));
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private WorkerManager(Host host) {
        this.b = host;
        this.a = new LongSparseArray<>();
    }

    public final Worker a(long j, String source, Worker.a callback) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Worker worker = this.a.get(j);
        if (worker != null) {
            return worker;
        }
        Worker worker2 = new Worker(this.b, j, source, callback);
        this.a.put(j, worker2);
        return worker2;
    }

    public final void b(long j) {
        this.a.remove(j);
    }

    public final Worker a(long j) {
        return this.a.get(j);
    }

    public final void a() {
        this.a.clear();
    }

    public /* synthetic */ WorkerManager(Host host, DefaultConstructorMarker defaultConstructorMarker) {
        this(host);
    }
}
