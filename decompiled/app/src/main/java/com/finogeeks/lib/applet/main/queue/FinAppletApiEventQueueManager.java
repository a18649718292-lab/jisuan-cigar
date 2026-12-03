package com.finogeeks.lib.applet.main.queue;

import android.os.Looper;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.l.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletApiEventQueueManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J<\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0003R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEventQueueManager;", "Lcom/finogeeks/lib/applet/main/queue/IFinAppletApiEventQueueManager;", "<init>", "()V", "Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEvent;", "event", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isDiscarded", "", "fallback", "addEvent", "(Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEvent;Lkotlin/jvm/functions/Function1;)V", "handleEvents", "isBusy", "()Z", "isMainThread", "isValidEvent", "(Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEvent;)Z", "onRouteEvent", "", "key", "signal", "(Ljava/lang/String;)V", "tryHandleNextEvents", "Ljava/util/LinkedList;", "events$delegate", "Lkotlin/Lazy;", "getEvents", "()Ljava/util/LinkedList;", f.ax, "handlingEvent", "Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEvent;", "receivedKeyEvent", "Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletApiEventQueueManager implements e {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletApiEventQueueManager.class), f.ax, "getEvents()Ljava/util/LinkedList;"))};
    private final Lazy a = LazyKt.lazy(b.b);
    private com.finogeeks.lib.applet.main.queue.b b;
    private boolean c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.l.d$a */
    /* JADX INFO: compiled from: FinAppletApiEventQueueManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.l.d$b */
    /* JADX INFO: compiled from: FinAppletApiEventQueueManager.kt */
    static final class b extends Lambda implements Function0<LinkedList<com.finogeeks.lib.applet.main.queue.b>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinkedList<com.finogeeks.lib.applet.main.queue.b> invoke() {
            return new LinkedList<>();
        }
    }

    static {
        new a(null);
    }

    private final void b(com.finogeeks.lib.applet.main.queue.b bVar, Function1<? super Boolean, Unit> function1) {
        FLog.d$default("EventQueueManager", "addEvent " + bVar, null, 4, null);
        if (!a(bVar)) {
            if (function1 != null) {
                function1.invoke(false);
                return;
            }
            return;
        }
        d();
        if (bVar.e()) {
            b().addFirst(bVar);
            this.c = true;
            c();
            return;
        }
        if (!b().isEmpty()) {
            if (!bVar.d()) {
                b().addLast(bVar);
                return;
            } else {
                if (function1 != null) {
                    function1.invoke(true);
                    return;
                }
                return;
            }
        }
        if (bVar.d() && this.b != null) {
            if (function1 != null) {
                function1.invoke(true);
            }
        } else {
            b().addLast(bVar);
            if (this.c) {
                c();
            }
        }
    }

    private final void c() {
        FinAppletApiEventHandler.a aVarC;
        d();
        if (b().isEmpty()) {
            FLog.d$default("EventQueueManager", "handleEvents queue is empty", null, 4, null);
            return;
        }
        if (this.b != null) {
            FLog.d$default("EventQueueManager", "handleEvents handlingEvent is " + this.b, null, 4, null);
            return;
        }
        this.b = b().removeFirst();
        StringBuilder sb = new StringBuilder("handleEvents ");
        com.finogeeks.lib.applet.main.queue.b bVar = this.b;
        sb.append(bVar != null ? bVar.b() : null);
        FLog.d$default("EventQueueManager", sb.toString(), null, 4, null);
        com.finogeeks.lib.applet.main.queue.b bVar2 = this.b;
        if (bVar2 == null || (aVarC = bVar2.c()) == null) {
            aVarC = FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT;
        }
        FLog.d$default("EventQueueManager", "handleEvents handle result " + aVarC, null, 4, null);
        if (aVarC == FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT) {
            e();
        }
    }

    private final boolean d() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(mainLooper, "Looper.getMainLooper()");
        return Intrinsics.areEqual(threadCurrentThread, mainLooper.getThread());
    }

    private final void e() {
        this.b = null;
        c();
    }

    @Override // com.finogeeks.lib.applet.main.queue.e
    public void a(com.finogeeks.lib.applet.main.queue.b event, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        b(event, function1);
    }

    public final LinkedList<com.finogeeks.lib.applet.main.queue.b> b() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (LinkedList) lazy.getValue();
    }

    private final boolean a(com.finogeeks.lib.applet.main.queue.b bVar) {
        String strB = bVar.b();
        return (StringsKt.isBlank(strB) ^ true) && ArraysKt.contains(com.finogeeks.lib.applet.main.queue.a.c(), strB);
    }

    @Override // com.finogeeks.lib.applet.main.queue.e
    public void a(String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        com.finogeeks.lib.applet.main.queue.b bVar = this.b;
        if (bVar == null || !Intrinsics.areEqual(bVar.a(), key)) {
            return;
        }
        e();
    }

    @Override // com.finogeeks.lib.applet.main.queue.e
    public boolean a() {
        return (this.b == null && b().isEmpty()) ? false : true;
    }
}
