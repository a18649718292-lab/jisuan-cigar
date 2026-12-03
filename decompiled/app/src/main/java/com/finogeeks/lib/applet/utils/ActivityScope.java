package com.finogeeks.lib.applet.utils;

import android.app.Activity;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.q2;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ActivityScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0012J+\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0013\u0010\u000fR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/utils/ActivityScope;", "T", "Lcom/finogeeks/lib/applet/utils/ActivityLifecycleCallbacksAdapter;", "<init>", "()V", "Landroid/app/Activity;", q2.b, "", "onActivityDestroyed", "(Landroid/app/Activity;)V", "get", "(Landroid/app/Activity;)Ljava/lang/Object;", "Lkotlin/Function1;", "create", "obtainOrCreate", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "checkStatus", "(Landroid/app/Activity;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tryObtainOrCreate", "Ljava/util/WeakHashMap;", "instanceMap", "Ljava/util/WeakHashMap;", "isRegistered", "Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class ActivityScope<T> extends c {
    private boolean a;
    private final WeakHashMap<Activity, T> b = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.d$a */
    /* JADX INFO: compiled from: ActivityScope.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public T a(Activity activity, Function1<? super Activity, ? extends T> create) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(create, "create");
        if (activity.isDestroyed()) {
            FLog.w$default("ActivityScope", "Do not use obtainOrCreate after the activity is destroyed, or check if activity is destroyed before use", null, 4, null);
        }
        T tA = a(activity, false, create);
        if (tA == null) {
            Intrinsics.throwNpe();
        }
        return tA;
    }

    public final T b(Activity activity, Function1<? super Activity, ? extends T> create) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(create, "create");
        return a(activity, true, create);
    }

    @Override // com.finogeeks.lib.applet.utils.c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        super.onActivityDestroyed(activity);
        this.b.remove(activity);
        if (this.b.isEmpty()) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            this.a = false;
        }
    }

    private final T a(Activity activity, boolean z, Function1<? super Activity, ? extends T> function1) {
        if (z && activity.isDestroyed()) {
            return null;
        }
        if (!this.a) {
            activity.getApplication().registerActivityLifecycleCallbacks(this);
            this.a = true;
        }
        T t = this.b.get(activity);
        if (t != null) {
            return t;
        }
        T tInvoke = function1.invoke(activity);
        this.b.put(activity, tInvoke);
        return tInvoke;
    }
}
