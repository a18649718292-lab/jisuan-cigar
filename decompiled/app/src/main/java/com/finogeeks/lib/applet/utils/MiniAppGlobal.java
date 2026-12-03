package com.finogeeks.lib.applet.utils;

import android.app.Activity;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.huawei.hms.network.embedded.q2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.f0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MiniAppGlobal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JP\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002H\u00040\b2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u0002H\u00040\u000b¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/utils/MiniAppGlobal;", "", "()V", "obtain", "T", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "cache", "", "", "generator", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MiniAppGlobal {
    public static final MiniAppGlobal a = new MiniAppGlobal();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.f0$a */
    /* JADX INFO: compiled from: MiniAppGlobal.kt */
    public static final class a extends c {
        final /* synthetic */ Map a;
        final /* synthetic */ String b;

        a(Function1 function1, FinAppHomeActivity finAppHomeActivity, Map map, String str) {
            this.a = map;
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.utils.c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            if (activity instanceof FinAppHomeActivity) {
                FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) activity;
                if (Intrinsics.areEqual(finAppHomeActivity.a().getAppId(), this.b)) {
                    this.a.remove(this.b);
                    finAppHomeActivity.getApplication().unregisterActivityLifecycleCallbacks(this);
                }
            }
        }
    }

    private MiniAppGlobal() {
    }

    public final synchronized <T> T a(FinAppHomeActivity activity, Map<String, T> cache, Function1<? super FinAppHomeActivity, ? extends T> generator) {
        T tInvoke;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(cache, "cache");
        Intrinsics.checkParameterIsNotNull(generator, "generator");
        String appId = activity.a().getAppId();
        tInvoke = cache.get(appId);
        if (tInvoke == null) {
            tInvoke = generator.invoke(activity);
            cache.put(appId, tInvoke);
            activity.getApplication().registerActivityLifecycleCallbacks(new a(generator, activity, cache, appId));
        }
        return tInvoke;
    }
}
