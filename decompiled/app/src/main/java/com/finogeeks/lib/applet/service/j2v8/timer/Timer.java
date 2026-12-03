package com.finogeeks.lib.applet.service.j2v8.timer;

import android.util.SparseArray;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Timer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000bR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/timer/Timer;", "", "()V", "timer", "Ljava/util/Timer;", "getTimer", "()Ljava/util/Timer;", "timer$delegate", "Lkotlin/Lazy;", "timerTasks", "Landroid/util/SparseArray;", "Lcom/finogeeks/lib/applet/service/j2v8/timer/TimerTask;", "getTimerTasks", "()Landroid/util/SparseArray;", "timerTasks$delegate", "clearTimeout", "", "id", "", "destroy", "setInterval", "timerTask", "setTimeout", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class Timer {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Timer.class), "timer", "getTimer()Ljava/util/Timer;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Timer.class), "timerTasks", "getTimerTasks()Landroid/util/SparseArray;"))};
    private final Lazy a = LazyKt.lazy(a.b);
    private final Lazy b = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.g.a$a */
    /* JADX INFO: compiled from: Timer.kt */
    static final class a extends Lambda implements Function0<java.util.Timer> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final java.util.Timer invoke() {
            return new java.util.Timer();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.g.a$b */
    /* JADX INFO: compiled from: Timer.kt */
    static final class b extends Lambda implements Function0<SparseArray<com.finogeeks.lib.applet.service.j2v8.timer.b>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SparseArray<com.finogeeks.lib.applet.service.j2v8.timer.b> invoke() {
            return new SparseArray<>();
        }
    }

    private final java.util.Timer b() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (java.util.Timer) lazy.getValue();
    }

    private final SparseArray<com.finogeeks.lib.applet.service.j2v8.timer.b> c() {
        Lazy lazy = this.b;
        KProperty kProperty = c[1];
        return (SparseArray) lazy.getValue();
    }

    public final void a(com.finogeeks.lib.applet.service.j2v8.timer.b timerTask) {
        Intrinsics.checkParameterIsNotNull(timerTask, "timerTask");
        c().put(timerTask.c(), timerTask);
        try {
            b().scheduleAtFixedRate(timerTask, timerTask.b(), timerTask.d());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b(com.finogeeks.lib.applet.service.j2v8.timer.b timerTask) {
        Intrinsics.checkParameterIsNotNull(timerTask, "timerTask");
        c().put(timerTask.c(), timerTask);
        try {
            b().schedule(timerTask, timerTask.b());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(int i) {
        com.finogeeks.lib.applet.service.j2v8.timer.b bVar = c().get(i);
        if (bVar != null) {
            bVar.cancel();
        }
        c().remove(i);
    }

    public final void a() {
        b().cancel();
        c().clear();
    }
}
