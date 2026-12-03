package com.finogeeks.lib.applet.utils;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.p, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ExecutorUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0084\u0001\u0010\u0003\u001a\u00020\u000426\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u000b\u001a\u00020\u0004Jl\u0010\u0003\u001a\u00020\u000426\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u000b\u001a\u00020\u0004¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/utils/ExecutorUtils;", "", "()V", "scheduleAtFixedRate", "Ljava/util/concurrent/ScheduledExecutorService;", "command", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "times", "executor", "", "complete", "Lkotlin/Function0;", "count", "initialDelay", "period", "unit", "Ljava/util/concurrent/TimeUnit;", "commandInMainThread", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ExecutorUtils {
    public static final ExecutorUtils a = new ExecutorUtils();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.p$a */
    /* JADX INFO: compiled from: ExecutorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class a implements Runnable {
        final /* synthetic */ AtomicLong b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Function2 d;
        final /* synthetic */ ScheduledExecutorService e;
        final /* synthetic */ long f;
        final /* synthetic */ Function0 g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorUtils.kt */
        static final class RunnableC0211a implements Runnable {
            RunnableC0211a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                aVar.d.invoke(Long.valueOf(aVar.b.get()), a.this.e);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.p$a$b */
        /* JADX INFO: compiled from: ExecutorUtils.kt */
        static final class b implements Runnable {
            final /* synthetic */ Function0 b;

            b(Function0 function0) {
                this.b = function0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.b.invoke();
            }
        }

        a(AtomicLong atomicLong, boolean z, Function2 function2, ScheduledExecutorService scheduledExecutorService, long j, Function0 function0) {
            this.b = atomicLong;
            this.c = z;
            this.d = function2;
            this.e = scheduledExecutorService;
            this.f = j;
            this.g = function0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.incrementAndGet();
            if (this.c) {
                f1.a().post(new RunnableC0211a());
            } else {
                this.d.invoke(Long.valueOf(this.b.get()), this.e);
            }
            if (this.b.get() >= this.f) {
                this.e.shutdown();
                Function0 function0 = this.g;
                if (function0 != null) {
                    if (this.c) {
                        f1.a().post(new b(function0));
                    } else {
                        function0.invoke();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.p$b */
    /* JADX INFO: compiled from: ExecutorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class b implements Runnable {
        final /* synthetic */ AtomicLong b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Function2 d;
        final /* synthetic */ ScheduledExecutorService e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.p$b$a */
        /* JADX INFO: compiled from: ExecutorUtils.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                bVar.d.invoke(Long.valueOf(bVar.b.get()), b.this.e);
            }
        }

        b(AtomicLong atomicLong, boolean z, Function2 function2, ScheduledExecutorService scheduledExecutorService) {
            this.b = atomicLong;
            this.c = z;
            this.d = function2;
            this.e = scheduledExecutorService;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.incrementAndGet();
            if (this.c) {
                f1.a().post(new a());
            } else {
                this.d.invoke(Long.valueOf(this.b.get()), this.e);
            }
        }
    }

    private ExecutorUtils() {
    }

    public static /* synthetic */ ScheduledExecutorService a(ExecutorUtils executorUtils, Function2 function2, Function0 function0, long j, long j2, long j3, TimeUnit timeUnit, boolean z, ScheduledExecutorService scheduledExecutorService, int i, Object obj) {
        ScheduledExecutorService scheduledExecutorService2;
        TimeUnit timeUnit2 = (i & 32) != 0 ? TimeUnit.MILLISECONDS : timeUnit;
        boolean z2 = (i & 64) != 0 ? false : z;
        if ((i & 128) != 0) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "Executors.newSingleThreadScheduledExecutor()");
            scheduledExecutorService2 = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        } else {
            scheduledExecutorService2 = scheduledExecutorService;
        }
        return executorUtils.a(function2, function0, j, j2, j3, timeUnit2, z2, scheduledExecutorService2);
    }

    public final ScheduledExecutorService a(Function2<? super Long, ? super ScheduledExecutorService, Unit> command, Function0<Unit> function0, long j, long j2, long j3, TimeUnit unit, boolean z, ScheduledExecutorService executor) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        executor.scheduleAtFixedRate(new a(new AtomicLong(0L), z, command, executor, j, function0), j2, j3, unit);
        return executor;
    }

    public static /* synthetic */ ScheduledExecutorService a(ExecutorUtils executorUtils, Function2 function2, long j, long j2, TimeUnit timeUnit, boolean z, ScheduledExecutorService scheduledExecutorService, int i, Object obj) {
        ScheduledExecutorService scheduledExecutorService2;
        TimeUnit timeUnit2 = (i & 8) != 0 ? TimeUnit.MILLISECONDS : timeUnit;
        boolean z2 = (i & 16) != 0 ? false : z;
        if ((i & 32) != 0) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "Executors.newSingleThreadScheduledExecutor()");
            scheduledExecutorService2 = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        } else {
            scheduledExecutorService2 = scheduledExecutorService;
        }
        return executorUtils.a(function2, j, j2, timeUnit2, z2, scheduledExecutorService2);
    }

    public final ScheduledExecutorService a(Function2<? super Long, ? super ScheduledExecutorService, Unit> command, long j, long j2, TimeUnit unit, boolean z, ScheduledExecutorService executor) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        executor.scheduleAtFixedRate(new b(new AtomicLong(0L), z, command, executor), j, j2, unit);
        return executor;
    }
}
