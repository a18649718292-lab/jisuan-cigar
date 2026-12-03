package com.finogeeks.lib.applet.modules.ext;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Async.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static ExecutorService a;
    public static final f b = new f();

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors() * 2);
        Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceNewScheduledThreadPool, "Executors.newScheduledTh…().availableProcessors())");
        a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    private f() {
    }

    public final <T> Future<T> a(Function0<? extends T> task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        Future<T> futureSubmit = a.submit(new e(task));
        Intrinsics.checkExpressionValueIsNotNull(futureSubmit, "executor.submit(task)");
        return futureSubmit;
    }
}
