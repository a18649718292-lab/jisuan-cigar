package com.finogeeks.lib.applet.utils;

import android.app.Activity;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.t, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppHomeActivityScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J)\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0002\u0010\tJ'\u0010\n\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\u0010\fJ)\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/utils/FinAppHomeActivityScope;", "T", "Lcom/finogeeks/lib/applet/utils/ActivityScope;", "()V", "obtainOrCreate", q2.b, "Landroid/app/Activity;", "create", "Lkotlin/Function1;", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "obtainOrCreateForMiniApp", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tryObtainOrCreateForMiniApp", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppHomeActivityScope<T> extends ActivityScope<T> {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.t$a */
    /* JADX INFO: compiled from: FinAppHomeActivityScope.kt */
    static final class a extends Lambda implements Function1<Activity, T> {
        final /* synthetic */ Function1 b;
        final /* synthetic */ FinAppHomeActivity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, FinAppHomeActivity finAppHomeActivity) {
            super(1);
            this.b = function1;
            this.c = finAppHomeActivity;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return (T) this.b.invoke(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.t$b */
    /* JADX INFO: compiled from: FinAppHomeActivityScope.kt */
    static final class b extends Lambda implements Function1<Activity, T> {
        final /* synthetic */ Function1 b;
        final /* synthetic */ FinAppHomeActivity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1 function1, FinAppHomeActivity finAppHomeActivity) {
            super(1);
            this.b = function1;
            this.c = finAppHomeActivity;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return (T) this.b.invoke(this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.finogeeks.lib.applet.utils.ActivityScope
    public T a(Activity activity, Function1<? super Activity, ? extends T> create) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(create, "create");
        if (activity instanceof FinAppHomeActivity) {
            return a((FinAppHomeActivity) activity, (Function1) create);
        }
        throw new IllegalArgumentException("Only accept FinAppHomeActivity");
    }

    public final T b(FinAppHomeActivity activity, Function1<? super FinAppHomeActivity, ? extends T> create) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(create, "create");
        return b((Activity) activity, (Function1) new b(create, activity));
    }

    public final T a(FinAppHomeActivity activity, Function1<? super FinAppHomeActivity, ? extends T> create) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(create, "create");
        return (T) super.a((Activity) activity, (Function1) new a(create, activity));
    }
}
