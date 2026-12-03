package com.finogeeks.lib.applet.canvas;

import android.app.Activity;
import com.finogeeks.lib.applet.canvas._2d.ICanvas2D;
import com.finogeeks.lib.applet.canvas.offscreen.OffscreenCanvas2D;
import com.finogeeks.lib.applet.utils.ActivityScope;
import com.finogeeks.lib.applet.utils.z0;
import com.huawei.hms.network.embedded.q2;
import java.util.HashMap;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinCanvasManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R7\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0019j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011`\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\u00020 8\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "", "Landroid/app/Activity;", q2.b, "<init>", "(Landroid/app/Activity;)V", "", "canvasId", "", "width", "height", "Lcom/finogeeks/lib/applet/canvas/offscreen/OffscreenCanvas2D;", "createOffscreenCanvas", "(Ljava/lang/String;II)Lcom/finogeeks/lib/applet/canvas/offscreen/OffscreenCanvas2D;", "", "destroyOffscreenCanvas", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "findCanvas2D", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "canvas", "registerCanvas2D", "(Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;)V", "unregisterCanvas2D", "Landroid/app/Activity;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "canvas2dMap$delegate", "Lkotlin/Lazy;", "getCanvas2dMap", "()Ljava/util/HashMap;", "canvas2dMap", "", "useNewCanvas", "Z", "getUseNewCanvas", "()Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinCanvasManager {
    private final Lazy a;
    private final boolean b;
    private final Activity c;
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinCanvasManager.class), "canvas2dMap", "getCanvas2dMap()Ljava/util/HashMap;"))};
    public static final a f = new a(null);
    private static final Lazy e = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.a$a */
    /* JADX INFO: compiled from: FinCanvasManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/FinCanvasManager$Companion;", "", "()V", "TAG", "", "scope", "Lcom/finogeeks/lib/applet/utils/ActivityScope;", "Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "getScope", "()Lcom/finogeeks/lib/applet/utils/ActivityScope;", "scope$delegate", "Lkotlin/Lazy;", "obtain", q2.b, "Landroid/app/Activity;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(a.class), "scope", "getScope()Lcom/finogeeks/lib/applet/utils/ActivityScope;"))};

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinCanvasManager.kt */
        static final class C0052a extends Lambda implements Function1<Activity, FinCanvasManager> {
            public static final C0052a b = new C0052a();

            C0052a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FinCanvasManager invoke(Activity it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return new FinCanvasManager(it, null);
            }
        }

        private a() {
        }

        private final ActivityScope<FinCanvasManager> a() {
            Lazy lazy = FinCanvasManager.e;
            a aVar = FinCanvasManager.f;
            KProperty kProperty = a[0];
            return (ActivityScope) lazy.getValue();
        }

        public final FinCanvasManager a(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            return a().a(activity, C0052a.b);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.a$b */
    /* JADX INFO: compiled from: FinCanvasManager.kt */
    static final class b extends Lambda implements Function0<ActivityScope<FinCanvasManager>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ActivityScope<FinCanvasManager> invoke() {
            return new ActivityScope<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.a$c */
    /* JADX INFO: compiled from: FinCanvasManager.kt */
    static final class c extends Lambda implements Function0<HashMap<String, ICanvas2D>> {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, ICanvas2D> invoke() {
            return new HashMap<>();
        }
    }

    private FinCanvasManager(Activity activity) {
        this.c = activity;
        this.a = LazyKt.lazy(c.b);
        this.b = true;
    }

    private final HashMap<String, ICanvas2D> c() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (HashMap) lazy.getValue();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    public final ICanvas2D a(String canvasId) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        return c().get(canvasId);
    }

    public final void b(ICanvas2D canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        c().remove(canvas.getG());
    }

    public final OffscreenCanvas2D a(String canvasId, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        OffscreenCanvas2D offscreenCanvas2D = new OffscreenCanvas2D(this.c, canvasId, new z0(i, i2), null, 8, null);
        a(offscreenCanvas2D);
        return offscreenCanvas2D;
    }

    public final void a(ICanvas2D canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        c().put(canvas.getG(), canvas);
    }

    public /* synthetic */ FinCanvasManager(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }
}
