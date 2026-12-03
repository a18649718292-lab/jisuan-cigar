package com.finogeeks.lib.applet.adaptive;

import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.huawei.hms.network.embedded.q2;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.a.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AdaptiveManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/adaptive/AdaptiveManager;", "", "()V", "adaptiveMap", "Ljava/util/WeakHashMap;", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity;", "Lcom/finogeeks/lib/applet/adaptive/Adaptive;", "obtainAdaptive", q2.b, "generator", "Lkotlin/Function0;", "register", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AdaptiveManager {
    public static final AdaptiveManager b = new AdaptiveManager();
    private static final WeakHashMap<BaseActivity, Adaptive> a = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.c$a */
    /* JADX INFO: compiled from: AdaptiveManager.kt */
    public static final class a extends LifecycleObserverAdapter {
        final /* synthetic */ BaseActivity b;

        a(BaseActivity baseActivity) {
            this.b = baseActivity;
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            AdaptiveManager.a(AdaptiveManager.b).remove(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.c$b */
    /* JADX INFO: compiled from: AdaptiveManager.kt */
    static final class b extends Lambda implements Function0<Adaptive> {
        final /* synthetic */ BaseActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(BaseActivity baseActivity) {
            super(0);
            this.b = baseActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Adaptive invoke() {
            return new Adaptive(this.b);
        }
    }

    private AdaptiveManager() {
    }

    public static final /* synthetic */ WeakHashMap a(AdaptiveManager adaptiveManager) {
        return a;
    }

    public final void b(BaseActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (activity instanceof FinAppHomeActivity) {
            a(activity).a();
        }
    }

    public final Adaptive a(BaseActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        return a(activity, new b(activity));
    }

    private final Adaptive a(BaseActivity baseActivity, Function0<Adaptive> function0) {
        WeakHashMap<BaseActivity, Adaptive> weakHashMap = a;
        Adaptive adaptive = weakHashMap.get(baseActivity);
        if (adaptive != null) {
            return adaptive;
        }
        Adaptive adaptiveInvoke = function0.invoke();
        weakHashMap.put(baseActivity, adaptiveInvoke);
        baseActivity.getLifecycleRegistry().addObserver(new a(baseActivity));
        return adaptiveInvoke;
    }
}
