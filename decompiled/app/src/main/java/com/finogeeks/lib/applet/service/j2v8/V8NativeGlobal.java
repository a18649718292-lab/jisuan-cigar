package com.finogeeks.lib.applet.service.j2v8;

import android.app.Activity;
import com.eclipsesource.v8.V8Object;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.FinAppHomeActivityScope;
import com.huawei.hms.network.embedded.q2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: V8NativeGlobal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\n*\u0001%\u0018\u00002\u00020\u0001:\u0001<B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u001a\u001a\u00020\b2\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0018\"\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0018\"\u00020\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0014R0\u00104\u001a\u001e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200j\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R0\u00106\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020100j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000201`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0018\u0010\t\u001a\u00020\b*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0018\u0010;\u001a\u00020\u000e*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/V8NativeGlobal;", "", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;", "j2V8Engine", "<init>", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;)V", "", "taskId", "", "clearInterval", "(I)V", "clearTimeout", "", "canvasId", "Lcom/eclipsesource/v8/V8Object;", "createCanvas", "(Ljava/lang/String;)Lcom/eclipsesource/v8/V8Object;", "createImage", "()Lcom/eclipsesource/v8/V8Object;", "onPause", "()V", "onResume", "", "args", "setInterval", "([Ljava/lang/Object;)I", "setTimeout", "toV8Object", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "getActivity", "()Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "Lcom/finogeeks/lib/applet/service/AppService;", "getAppService", "()Lcom/finogeeks/lib/applet/service/AppService;", "appService", "com/finogeeks/lib/applet/service/j2v8/V8NativeGlobal$imageDecoder$1", "imageDecoder", "Lcom/finogeeks/lib/applet/service/j2v8/V8NativeGlobal$imageDecoder$1;", "", "isTimeoutPaused", "Z", "Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;", "getJ2V8Engine", "()Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;", "getMyV8Obj", "myV8Obj", "Ljava/util/HashMap;", "Ljava/lang/Runnable;", "", "Lkotlin/collections/HashMap;", "pausedTaskMap", "Ljava/util/HashMap;", "taskMap", "getTaskId", "(Ljava/lang/Runnable;)I", "getTempFuncName", "(Ljava/lang/Runnable;)Ljava/lang/String;", "tempFuncName", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class V8NativeGlobal {
    private final HashMap<Runnable, Long> a;
    private final J2V8Engine b;
    public static final b d = new b(null);
    private static final FinAppHomeActivityScope<V8NativeGlobal> c = new FinAppHomeActivityScope<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.d$a */
    /* JADX INFO: compiled from: V8NativeGlobal.kt */
    public static final class a extends LifecycleObserverAdapter {
        a() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            super.onPause();
            V8NativeGlobal.this.d();
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            super.onResume();
            V8NativeGlobal.this.e();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.d$b */
    /* JADX INFO: compiled from: V8NativeGlobal.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/V8NativeGlobal$Companion;", "", "()V", "TAG", "", "scope", "Lcom/finogeeks/lib/applet/utils/FinAppHomeActivityScope;", "Lcom/finogeeks/lib/applet/service/j2v8/V8NativeGlobal;", "obtain", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "j2V8Engine", "Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;", "tryObtain", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.d$b$a */
        /* JADX INFO: compiled from: V8NativeGlobal.kt */
        static final class a extends Lambda implements Function1<Activity, V8NativeGlobal> {
            final /* synthetic */ FinAppHomeActivity b;
            final /* synthetic */ J2V8Engine c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(FinAppHomeActivity finAppHomeActivity, J2V8Engine j2V8Engine) {
                super(1);
                this.b = finAppHomeActivity;
                this.c = j2V8Engine;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final V8NativeGlobal invoke(Activity it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return new V8NativeGlobal(this.b, this.c, null);
            }
        }

        private b() {
        }

        public final V8NativeGlobal a(FinAppHomeActivity activity, J2V8Engine j2V8Engine) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(j2V8Engine, "j2V8Engine");
            return (V8NativeGlobal) V8NativeGlobal.c.a((Activity) activity, (Function1) new a(activity, j2V8Engine));
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.d$c */
    /* JADX INFO: compiled from: V8NativeGlobal.kt */
    public static final class c implements com.finogeeks.lib.applet.g.v8.d {
        c(V8NativeGlobal v8NativeGlobal) {
            new Regex("data:\\w+/\\w+;base64,");
        }
    }

    private V8NativeGlobal(FinAppHomeActivity finAppHomeActivity, J2V8Engine j2V8Engine) {
        this.b = j2V8Engine;
        new HashMap();
        this.a = new HashMap<>();
        new c(this);
        c().getE().getLifecycleRegistry().addObserver(new a());
    }

    private final AppService c() {
        return this.b.getD();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void e() {
        if (!this.a.isEmpty()) {
            for (Map.Entry<Runnable, Long> entry : this.a.entrySet()) {
                c().postDelayed(entry.getKey(), entry.getValue().longValue());
            }
            this.a.clear();
        }
    }

    public final V8Object a() {
        V8Object v8Object = new V8Object(this.b.q());
        com.finogeeks.lib.applet.g.v8.i.a.a(v8Object, this);
        return v8Object;
    }

    public /* synthetic */ V8NativeGlobal(FinAppHomeActivity finAppHomeActivity, J2V8Engine j2V8Engine, DefaultConstructorMarker defaultConstructorMarker) {
        this(finAppHomeActivity, j2V8Engine);
    }
}
