package com.finogeeks.lib.applet.service.j2v8.executor;

import com.eclipsesource.v8.V8;
import com.finogeeks.lib.applet.g.canvas.CanvasView;
import com.finogeeks.lib.applet.g.v8.V8WebCanvasView;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.n;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: J2V8GameExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ(\u0010\u0017\u001a\u00020\u00062\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/executor/J2V8GameExecutor;", "Lcom/finogeeks/lib/applet/service/j2v8/executor/IJ2V8Executor;", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "<init>", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;)V", "", "start", "()V", "Ljava/lang/Runnable;", "task", "cancelTask", "(Ljava/lang/Runnable;)V", "postTask", "", "delay", "postTaskDelayed", "(Ljava/lang/Runnable;J)V", "shutdown", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/game/v8/V8WebCanvasView;", "Lkotlin/ExtensionFunctionType;", "callback", "v8WebCanvas", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "Lcom/finogeeks/lib/applet/main/GameManager;", "getGameManager", "()Lcom/finogeeks/lib/applet/main/GameManager;", "gameManager", "Lcom/eclipsesource/v8/V8;", "v8runtime", "Lcom/eclipsesource/v8/V8;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class J2V8GameExecutor implements com.finogeeks.lib.applet.service.j2v8.executor.a {
    private V8 b;
    private final FinAppHomeActivity c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.c$a */
    /* JADX INFO: compiled from: J2V8GameExecutor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.c$b */
    /* JADX INFO: compiled from: J2V8GameExecutor.kt */
    static final class b extends Lambda implements Function1<V8WebCanvasView, Unit> {
        final /* synthetic */ Runnable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable) {
            super(1);
            this.b = runnable;
        }

        public final void a(V8WebCanvasView receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(V8WebCanvasView v8WebCanvasView) {
            a(v8WebCanvasView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.c$c */
    /* JADX INFO: compiled from: J2V8GameExecutor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/game/v8/V8WebCanvasView;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function1<V8WebCanvasView, Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.c$c$a */
        /* JADX INFO: compiled from: J2V8GameExecutor.kt */
        public static final class a implements CanvasView.a {
            final /* synthetic */ V8WebCanvasView b;

            a(V8WebCanvasView v8WebCanvasView) {
                this.b = v8WebCanvasView;
            }

            @Override // com.finogeeks.lib.applet.g.canvas.CanvasView.a
            public void a() {
                FLog.d$default("J2V8GameExecutor", "onThreadDestroyed", null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.g.canvas.CanvasView.a
            public void b() {
                if (J2V8GameExecutor.this.b == null) {
                    J2V8GameExecutor j2V8GameExecutor = J2V8GameExecutor.this;
                    V8 v8CreateV8RuntimeForFinogeeks = V8.createV8RuntimeForFinogeeks((String) null, c1.d(j2V8GameExecutor.c.getApplicationContext(), n.a()));
                    Intrinsics.checkExpressionValueIsNotNull(v8CreateV8RuntimeForFinogeeks, "V8.createV8RuntimeForFin…                        )");
                    j2V8GameExecutor.b = v8CreateV8RuntimeForFinogeeks;
                    this.b.b(J2V8GameExecutor.c(J2V8GameExecutor.this));
                    J2V8GameExecutor j2V8GameExecutor2 = J2V8GameExecutor.this;
                    j2V8GameExecutor2.a(J2V8GameExecutor.c(j2V8GameExecutor2));
                    this.b.b(this);
                }
            }

            @Override // com.finogeeks.lib.applet.g.canvas.CanvasView.a
            public void c() {
                FLog.d$default("J2V8GameExecutor", "onSurfaceDestroyed", null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.g.canvas.CanvasView.a
            public void d() {
                FLog.d$default("J2V8GameExecutor", "onThreadCreated", null, 4, null);
            }
        }

        c() {
            super(1);
        }

        public final void a(V8WebCanvasView receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(new a(receiver));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(V8WebCanvasView v8WebCanvasView) {
            a(v8WebCanvasView);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public J2V8GameExecutor(FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.c = activity;
        try {
            System.load(c1.d(activity.getApplicationContext(), n.a()));
        } catch (Throwable th) {
            FLog.e("J2V8GameExecutor", "load j2v8 so failed", th);
        }
        FLog.d$default("J2V8GameExecutor", "J2V8GameExecutor init --->", null, 4, null);
    }

    public static final /* synthetic */ V8 c(J2V8GameExecutor j2V8GameExecutor) {
        V8 v8 = j2V8GameExecutor.b;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8runtime");
        }
        return v8;
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.executor.a
    public void a() {
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.executor.a
    public void start() {
        a(new c());
    }

    private final GameManager b() {
        return GameManager.r.a(this.c);
    }

    private final void a(Function1<? super V8WebCanvasView, Unit> function1) {
        b().b(function1);
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.executor.a
    public void a(Runnable task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        a(new b(task));
    }
}
