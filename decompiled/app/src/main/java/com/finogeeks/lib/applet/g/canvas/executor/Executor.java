package com.finogeeks.lib.applet.g.canvas.executor;

import android.os.Handler;
import android.os.HandlerThread;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005*\u0001\u001e\b\u0016\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/game/canvas/executor/Executor;", "Lcom/finogeeks/lib/applet/game/canvas/executor/IExecutor;", "<init>", "()V", "", "isInMyThread", "()Z", "isRunning", "", "onThreadCreated", "onThreadDestroyed", "Ljava/lang/Runnable;", "r", "post", "(Ljava/lang/Runnable;)V", "", "delay", "postDelayed", "(Ljava/lang/Runnable;J)V", "remove", "runOnMyThread", "start", "stop", "Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "getHandler", "()Landroid/os/Handler;", "handler", "Z", "com/finogeeks/lib/applet/game/canvas/executor/Executor$renderThread$1", "renderThread", "Lcom/finogeeks/lib/applet/game/canvas/executor/Executor$renderThread$1;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class Executor implements com.finogeeks.lib.applet.g.canvas.executor.b {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Executor.class), "handler", "getHandler()Landroid/os/Handler;"))};
    private final c b = new c("Rendering");
    private final Lazy c = LazyKt.lazy(new b());
    private boolean d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.d.a$a */
    /* JADX INFO: compiled from: Executor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.d.a$b */
    /* JADX INFO: compiled from: Executor.kt */
    static final class b extends Lambda implements Function0<Handler> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Executor.this.b.getLooper());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.d.a$c */
    /* JADX INFO: compiled from: Executor.kt */
    public static final class c extends HandlerThread {
        c(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            Executor.this.c();
        }
    }

    static {
        new a(null);
    }

    private final Handler g() {
        Lazy lazy = this.c;
        KProperty kProperty = e[0];
        return (Handler) lazy.getValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getD() {
        return this.d;
    }

    public void c() {
    }

    public void c(Runnable r) {
        Intrinsics.checkParameterIsNotNull(r, "r");
        if (a()) {
            r.run();
        } else {
            a(r);
        }
    }

    public void d() {
    }

    public void e() {
        this.b.start();
        this.d = true;
    }

    public void f() {
        this.b.quit();
        this.d = false;
        d();
    }

    public void a(Runnable r) {
        Intrinsics.checkParameterIsNotNull(r, "r");
        g().post(r);
    }

    public void b(Runnable r) {
        Intrinsics.checkParameterIsNotNull(r, "r");
        g().removeCallbacks(r);
    }

    public boolean a() {
        return Intrinsics.areEqual(Thread.currentThread(), this.b);
    }
}
