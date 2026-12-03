package com.finogeeks.lib.applet.service.j2v8.executor;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.eclipsesource.v8.V8;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.n;
import com.umeng.analytics.pro.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: J2V8AndroidExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0015¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/executor/J2V8AndroidExecutor;", "Landroid/os/HandlerThread;", "Lcom/finogeeks/lib/applet/service/j2v8/executor/IJ2V8Executor;", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "", "onLooperPrepared", "()V", "Ljava/lang/Runnable;", "task", "cancelTask", "(Ljava/lang/Runnable;)V", "postTask", "", "delay", "postTaskDelayed", "(Ljava/lang/Runnable;J)V", "shutdown", "Landroid/content/Context;", "Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "getHandler", "()Landroid/os/Handler;", "handler", "Lcom/eclipsesource/v8/V8;", "v8", "Lcom/eclipsesource/v8/V8;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class J2V8AndroidExecutor extends HandlerThread implements com.finogeeks.lib.applet.service.j2v8.executor.a {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(J2V8AndroidExecutor.class), "handler", "getHandler()Landroid/os/Handler;"))};
    private V8 b;
    private final Lazy c;
    private final Context d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.b$a */
    /* JADX INFO: compiled from: J2V8AndroidExecutor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.b$b */
    /* JADX INFO: compiled from: J2V8AndroidExecutor.kt */
    static final class b extends Lambda implements Function0<Handler> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(J2V8AndroidExecutor.this.getLooper());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.f.b$c */
    /* JADX INFO: compiled from: J2V8AndroidExecutor.kt */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AndroidExecutor.a(J2V8AndroidExecutor.this).release(false);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J2V8AndroidExecutor(Context context) {
        super("V8-Async");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.d = context;
        this.c = LazyKt.lazy(new b());
    }

    public static final /* synthetic */ V8 a(J2V8AndroidExecutor j2V8AndroidExecutor) {
        V8 v8 = j2V8AndroidExecutor.b;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        return v8;
    }

    private final Handler b() {
        Lazy lazy = this.c;
        KProperty kProperty = e[0];
        return (Handler) lazy.getValue();
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        try {
            System.load(c1.d(this.d.getApplicationContext(), n.a()));
        } catch (Throwable th) {
            FLog.e("J2V8AndroidExecutor", "load j2v8 so failed", th);
        }
        V8 v8CreateV8RuntimeForFinogeeks = V8.createV8RuntimeForFinogeeks((String) null, c1.d(this.d.getApplicationContext(), n.a()));
        Intrinsics.checkExpressionValueIsNotNull(v8CreateV8RuntimeForFinogeeks, "V8.createV8RuntimeForFin…s.getCPUArch())\n        )");
        this.b = v8CreateV8RuntimeForFinogeeks;
        if (v8CreateV8RuntimeForFinogeeks == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        a(v8CreateV8RuntimeForFinogeeks);
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.executor.a
    public void a() {
        b().removeCallbacksAndMessages(null);
        b().post(new c());
        quitSafely();
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.executor.a
    public void a(Runnable task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        b().post(task);
    }
}
