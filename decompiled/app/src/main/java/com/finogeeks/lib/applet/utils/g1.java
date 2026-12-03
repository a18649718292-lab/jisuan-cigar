package com.finogeeks.lib.applet.utils;

import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ThrottledUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "isThrottled", "", "throttleInvoke", "", "delayMillis", "", "exec", "Lkotlin/Function0;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class g1 {
    private static volatile boolean b;
    static final /* synthetic */ KProperty[] a = {Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(g1.class, "finapplet_release"), "handler", "getHandler()Landroid/os/Handler;"))};
    private static final Lazy c = LazyKt.lazy(a.b);

    /* JADX INFO: compiled from: ThrottledUtils.kt */
    static final class a extends Lambda implements Function0<Handler> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler();
        }
    }

    /* JADX INFO: compiled from: ThrottledUtils.kt */
    static final class b implements Runnable {
        public static final b b = new b();

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g1.b = false;
        }
    }

    private static final Handler a() {
        Lazy lazy = c;
        KProperty kProperty = a[0];
        return (Handler) lazy.getValue();
    }

    public static final void a(long j, Function0<Unit> exec) {
        Intrinsics.checkParameterIsNotNull(exec, "exec");
        if (b) {
            return;
        }
        b = true;
        exec.invoke();
        a().postDelayed(b.b, j);
    }
}
