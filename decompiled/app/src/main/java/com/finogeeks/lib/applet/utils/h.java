package com.finogeeks.lib.applet.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Async.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00030\u0005\u001aT\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\u00032\u0006\u0010\b\u001a\u0002H\u00072'\u0010\u0004\u001a#\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u0011H\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00030\t¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"async", "Lcom/finogeeks/lib/applet/utils/Async;", "", "O", "block", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/utils/ProgressUpdater;", "I", "params", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "input", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lcom/finogeeks/lib/applet/utils/Async;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class h {

    /* JADX INFO: Add missing generic type declarations: [O] */
    /* JADX INFO: compiled from: Async.kt */
    static final class a<O> extends Lambda implements Function2<u0, Unit, O> {
        final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1) {
            super(2);
            this.b = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final O invoke(u0 progressUpdater, Unit unit) {
            Intrinsics.checkParameterIsNotNull(progressUpdater, "progressUpdater");
            Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
            return (O) this.b.invoke(progressUpdater);
        }
    }

    public static final <O> Async<Unit, O> a(Function1<? super u0, ? extends O> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return a(Unit.INSTANCE, new a(block));
    }

    public static final <I, O> Async<I, O> a(I i, Function2<? super u0, ? super I, ? extends O> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return new Async<>(i, block);
    }
}
