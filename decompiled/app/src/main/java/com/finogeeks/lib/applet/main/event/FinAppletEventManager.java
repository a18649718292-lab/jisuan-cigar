package com.finogeeks.lib.applet.main.event;

import com.finogeeks.lib.applet.i.profiler.FinAppletPerformanceProfiler;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.h.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletEventManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/main/event/FinAppletEventManager;", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventManager;", "()V", "finAppletPerformanceProfiler", "Lcom/finogeeks/lib/applet/modules/profiler/FinAppletPerformanceProfiler;", "getFinAppletPerformanceProfiler", "()Lcom/finogeeks/lib/applet/modules/profiler/FinAppletPerformanceProfiler;", "finAppletPerformanceProfiler$delegate", "Lkotlin/Lazy;", "onEvent", "", "appId", "", "eventName", "timestamp", "", "packName", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppletEventManager implements d {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletEventManager.class), "finAppletPerformanceProfiler", "getFinAppletPerformanceProfiler()Lcom/finogeeks/lib/applet/modules/profiler/FinAppletPerformanceProfiler;"))};
    private final Lazy a = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.h.b$a */
    /* JADX INFO: compiled from: FinAppletEventManager.kt */
    static final class a extends Lambda implements Function0<FinAppletPerformanceProfiler> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppletPerformanceProfiler invoke() {
            return new FinAppletPerformanceProfiler();
        }
    }

    public FinAppletPerformanceProfiler a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (FinAppletPerformanceProfiler) lazy.getValue();
    }

    public void a(String appId, String eventName, long j) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        a().a(new AppletEvent(appId, eventName, j));
    }

    public void a(String appId, String packName, String eventName, long j) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(packName, "packName");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        a().a(new AppletEvent(appId, eventName, j), packName);
    }
}
