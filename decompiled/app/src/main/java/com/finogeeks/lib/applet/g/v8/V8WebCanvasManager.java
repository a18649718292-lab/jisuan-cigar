package com.finogeeks.lib.applet.g.v8;

import android.app.Activity;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.utils.FinAppHomeActivityScope;
import com.huawei.hms.network.embedded.q2;
import java.util.LinkedList;
import java.util.WeakHashMap;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: V8WebCanvasManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u000eR'\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/game/v8/V8WebCanvasManager;", "", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "<init>", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;)V", "", "canvasId", "Lcom/finogeeks/lib/applet/game/v8/IV8WebCanvas;", "getCanvas", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/game/v8/IV8WebCanvas;", "v8Canvas", "", "register$finapplet_release", "(Lcom/finogeeks/lib/applet/game/v8/IV8WebCanvas;)V", "register", "release", "()V", "unregister$finapplet_release", "unregister", "update$finapplet_release", "update", "Ljava/util/WeakHashMap;", "canvasMap$delegate", "Lkotlin/Lazy;", "getCanvasMap", "()Ljava/util/WeakHashMap;", "canvasMap", "Ljava/util/LinkedList;", "unnamedCanvas$delegate", "getUnnamedCanvas", "()Ljava/util/LinkedList;", "unnamedCanvas", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class V8WebCanvasManager {
    private final Lazy a;
    private final Lazy b;
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(V8WebCanvasManager.class), "unnamedCanvas", "getUnnamedCanvas()Ljava/util/LinkedList;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(V8WebCanvasManager.class), "canvasMap", "getCanvasMap()Ljava/util/WeakHashMap;"))};
    public static final c e = new c(null);
    private static final Lazy d = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.f$a */
    /* JADX INFO: compiled from: V8WebCanvasManager.kt */
    public static final class a extends LifecycleObserverAdapter {
        a() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            V8WebCanvasManager.this.d();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.f$b */
    /* JADX INFO: compiled from: V8WebCanvasManager.kt */
    static final class b extends Lambda implements Function0<FinAppHomeActivityScope<V8WebCanvasManager>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppHomeActivityScope<V8WebCanvasManager> invoke() {
            return new FinAppHomeActivityScope<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.f$c */
    /* JADX INFO: compiled from: V8WebCanvasManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/game/v8/V8WebCanvasManager$Companion;", "", "()V", "activityScope", "Lcom/finogeeks/lib/applet/utils/FinAppHomeActivityScope;", "Lcom/finogeeks/lib/applet/game/v8/V8WebCanvasManager;", "getActivityScope", "()Lcom/finogeeks/lib/applet/utils/FinAppHomeActivityScope;", "activityScope$delegate", "Lkotlin/Lazy;", "obtain", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(c.class), "activityScope", "getActivityScope()Lcom/finogeeks/lib/applet/utils/FinAppHomeActivityScope;"))};

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.f$c$a */
        /* JADX INFO: compiled from: V8WebCanvasManager.kt */
        static final class a extends Lambda implements Function1<Activity, V8WebCanvasManager> {
            final /* synthetic */ FinAppHomeActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(FinAppHomeActivity finAppHomeActivity) {
                super(1);
                this.b = finAppHomeActivity;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final V8WebCanvasManager invoke(Activity it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return new V8WebCanvasManager(this.b, null);
            }
        }

        private c() {
        }

        private final FinAppHomeActivityScope<V8WebCanvasManager> a() {
            Lazy lazy = V8WebCanvasManager.d;
            c cVar = V8WebCanvasManager.e;
            KProperty kProperty = a[0];
            return (FinAppHomeActivityScope) lazy.getValue();
        }

        public final V8WebCanvasManager a(FinAppHomeActivity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            return a().a(activity, (Function1<? super Activity, ? extends V8WebCanvasManager>) new a(activity));
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.f$d */
    /* JADX INFO: compiled from: V8WebCanvasManager.kt */
    static final class d extends Lambda implements Function0<WeakHashMap<String, com.finogeeks.lib.applet.g.v8.c>> {
        public static final d b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final WeakHashMap<String, com.finogeeks.lib.applet.g.v8.c> invoke() {
            return new WeakHashMap<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.f$e */
    /* JADX INFO: compiled from: V8WebCanvasManager.kt */
    static final class e extends Lambda implements Function0<LinkedList<com.finogeeks.lib.applet.g.v8.c>> {
        public static final e b = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinkedList<com.finogeeks.lib.applet.g.v8.c> invoke() {
            return new LinkedList<>();
        }
    }

    private V8WebCanvasManager(FinAppHomeActivity finAppHomeActivity) {
        this.a = LazyKt.lazy(e.b);
        this.b = LazyKt.lazy(d.b);
        finAppHomeActivity.getLifecycleRegistry().addObserver(new a());
    }

    private final WeakHashMap<String, com.finogeeks.lib.applet.g.v8.c> b() {
        Lazy lazy = this.b;
        KProperty kProperty = c[1];
        return (WeakHashMap) lazy.getValue();
    }

    private final LinkedList<com.finogeeks.lib.applet.g.v8.c> c() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (LinkedList) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void d() {
        b().clear();
        c().clear();
    }

    public final synchronized void b(com.finogeeks.lib.applet.g.v8.c v8Canvas) {
        Intrinsics.checkParameterIsNotNull(v8Canvas, "v8Canvas");
        b().remove(v8Canvas.getH());
        c().remove(v8Canvas);
    }

    public final synchronized void c(com.finogeeks.lib.applet.g.v8.c v8Canvas) {
        Intrinsics.checkParameterIsNotNull(v8Canvas, "v8Canvas");
        if (v8Canvas.getH().length() == 0) {
            return;
        }
        if (b().containsKey(v8Canvas.getH())) {
            return;
        }
        b().put(v8Canvas.getH(), v8Canvas);
        c().remove(v8Canvas);
    }

    public final synchronized void a(com.finogeeks.lib.applet.g.v8.c v8Canvas) {
        Intrinsics.checkParameterIsNotNull(v8Canvas, "v8Canvas");
        if (v8Canvas.getH().length() == 0) {
            if (!c().contains(v8Canvas)) {
                c().add(v8Canvas);
            }
        } else {
            b().put(v8Canvas.getH(), v8Canvas);
        }
    }

    public /* synthetic */ V8WebCanvasManager(FinAppHomeActivity finAppHomeActivity, DefaultConstructorMarker defaultConstructorMarker) {
        this(finAppHomeActivity);
    }
}
