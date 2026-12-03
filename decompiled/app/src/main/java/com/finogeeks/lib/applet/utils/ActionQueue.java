package com.finogeeks.lib.applet.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ActionQueue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J)\u0010\b\u001a\u00020\u00072!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00070\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0012J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000eJ \u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u001b\u001a\u00020\u0010R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/utils/ActionQueue;", "", "()V", "actions", "", "Lcom/finogeeks/lib/applet/utils/ActionQueue$Action;", "clearCallbacks", "", "executeActions", com.umeng.ccg.a.z, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "getDelay", "", "index", "", "getRunnable", "Ljava/lang/Runnable;", "post", "runnable", "postAtFrontOfQueue", "postDelayed", "delayMillis", "atFront", "", "removeCallbacks", "size", "Action", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ActionQueue {
    private List<a> a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.b$a */
    /* JADX INFO: compiled from: ActionQueue.kt */
    public static final class a {
        private final Runnable a;

        public a(Runnable runnable, long j) {
            Intrinsics.checkParameterIsNotNull(runnable, "runnable");
            this.a = runnable;
        }

        public final Runnable a() {
            return this.a;
        }
    }

    public final void a(Runnable runnable) {
        Intrinsics.checkParameterIsNotNull(runnable, "runnable");
        a(runnable, 0L);
    }

    public final void b(Runnable runnable) {
        Intrinsics.checkParameterIsNotNull(runnable, "runnable");
        a(runnable, 0L, true);
    }

    public final void a(Runnable runnable, long j) {
        Intrinsics.checkParameterIsNotNull(runnable, "runnable");
        a(runnable, j, false);
    }

    private final void a(Runnable runnable, long j, boolean z) {
        a aVar = new a(runnable, j);
        synchronized (this) {
            if (this.a == null) {
                this.a = new ArrayList();
            }
            if (z) {
                List<a> list = this.a;
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                list.add(0, aVar);
                Unit unit = Unit.INSTANCE;
            } else {
                List<a> list2 = this.a;
                if (list2 == null) {
                    Intrinsics.throwNpe();
                }
                Boolean.valueOf(list2.add(aVar));
            }
        }
    }

    public final void a() {
        synchronized (this) {
            List<a> list = this.a;
            if (list != null) {
                list.clear();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void a(Function1<? super a, Unit> action) {
        Intrinsics.checkParameterIsNotNull(action, "action");
        synchronized (this) {
            List<a> list = this.a;
            List list2 = list != null ? CollectionsKt.toList(list) : null;
            this.a = null;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    action.invoke((a) it.next());
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
