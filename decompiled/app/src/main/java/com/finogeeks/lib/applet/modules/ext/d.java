package com.finogeeks.lib.applet.modules.ext;

import android.content.Context;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Async.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a.\u0010\u0004\u001a\u00020\u0005\"\b\b\u0000\u0010\u0006*\u00020\u0007*\b\u0012\u0004\u0012\u0002H\u00060\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\u00030\u0001\u001a9\u0010\n\u001a\u00020\u0005\"\b\b\u0000\u0010\u0006*\u00020\u0007*\b\u0012\u0004\u0012\u0002H\u00060\b2\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r\u001aR\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f\"\u0004\b\u0000\u0010\u0006*\u0002H\u00062\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u001d\u0010\u0011\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\b\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0012\u001aZ\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f\"\u0004\b\u0000\u0010\u0006*\u0002H\u00062\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u001d\u0010\u0011\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\b\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0015\u001aX\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00170\u000f\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0017*\u0002H\u00062\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u001d\u0010\u0011\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\b\u0012\u0004\u0012\u0002H\u00170\u0001¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0012\u001a`\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00170\u000f\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0017*\u0002H\u00062\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u001d\u0010\u0011\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\b\u0012\u0004\u0012\u0002H\u00170\u0001¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0015\u001a,\u0010\u0018\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\b2\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\u0006\u0012\u0004\u0012\u00020\u00030\u0001\u001a#\u0010\u0019\u001a\u00020\u0003*\u00020\f2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\r\u001a*\u0010\u001a\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\u00030\u0001\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"crashLogger", "Lkotlin/Function1;", "", "", "activityUiThread", "", "T", "Landroid/app/Activity;", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "f", "activityUiThreadWithContext", "Lkotlin/Function2;", "Landroid/content/Context;", "Lkotlin/ExtensionFunctionType;", "doAsync", "Ljava/util/concurrent/Future;", "exceptionHandler", "task", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/concurrent/Future;", "executorService", "Ljava/util/concurrent/ExecutorService;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/ExecutorService;Lkotlin/jvm/functions/Function1;)Ljava/util/concurrent/Future;", "doAsyncResult", "R", "onComplete", "runOnUiThread", "uiThread", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class d {
    private static final Function1<Throwable, Unit> a = a.b;

    /* JADX INFO: compiled from: Async.kt */
    static final class a extends Lambda implements Function1<Throwable, Unit> {
        public static final a b = new a();

        a() {
            super(1);
        }

        public final void a(Throwable throwable) {
            Intrinsics.checkParameterIsNotNull(throwable, "throwable");
            throwable.printStackTrace();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Async.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1 b;
        final /* synthetic */ com.finogeeks.lib.applet.modules.ext.b c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1 function1, com.finogeeks.lib.applet.modules.ext.b bVar, Function1 function2) {
            super(0);
            this.b = function1;
            this.c = bVar;
            this.d = function2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
            } catch (Throwable th) {
                Function1 function1 = this.d;
                if ((function1 != null ? (Unit) function1.invoke(th) : null) != null) {
                    return;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: compiled from: Async.kt */
    static final class c implements Runnable {
        final /* synthetic */ Context b;
        final /* synthetic */ Function1 c;

        c(Context context, Function1 function1) {
            this.b = context;
            this.c = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.invoke(this.b);
        }
    }

    public static final void a(Context runOnUiThread, Function1<? super Context, Unit> f) {
        Intrinsics.checkParameterIsNotNull(runOnUiThread, "$this$runOnUiThread");
        Intrinsics.checkParameterIsNotNull(f, "f");
        if (Looper.getMainLooper() == Looper.myLooper()) {
            f.invoke(runOnUiThread);
        } else {
            l.b.a().post(new c(runOnUiThread, f));
        }
    }

    public static /* synthetic */ Future a(Object obj, Function1 function1, Function1 function2, int i, Object obj2) {
        if ((i & 1) != 0) {
            function1 = a;
        }
        return a(obj, function1, function2);
    }

    public static final <T> Future<Unit> a(T t, Function1<? super Throwable, Unit> function1, Function1<? super com.finogeeks.lib.applet.modules.ext.b<T>, Unit> task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        return f.b.a(new b(task, new com.finogeeks.lib.applet.modules.ext.b(new WeakReference(t)), function1));
    }
}
