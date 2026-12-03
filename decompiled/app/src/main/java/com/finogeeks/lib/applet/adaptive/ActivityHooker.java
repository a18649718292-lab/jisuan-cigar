package com.finogeeks.lib.applet.adaptive;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.finogeeks.lib.applet.modules.ext.j;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.a.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ActivityHooker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/adaptive/ActivityHooker;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "onDestroy", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/finogeeks/lib/applet/adaptive/ActivityHooker$Callback;", "callback", "addCallback", "(Lcom/finogeeks/lib/applet/adaptive/ActivityHooker$Callback;)V", "removeCallback", "Ljava/util/LinkedList;", "callbacks", "Ljava/util/LinkedList;", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ActivityHooker extends Fragment {
    public static final b d = new b(null);
    private final LinkedList<a> b = new LinkedList<>();
    private HashMap c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.a$a */
    /* JADX INFO: compiled from: ActivityHooker.kt */
    public interface a {
        void onConfigurationChanged(Configuration configuration);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.a$b */
    /* JADX INFO: compiled from: ActivityHooker.kt */
    public static final class b {
        private b() {
        }

        public final ActivityHooker a(FragmentActivity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("com.finogeeks.lib.applet.TAG_HOOKER");
            if (!(fragmentFindFragmentByTag instanceof ActivityHooker)) {
                fragmentFindFragmentByTag = null;
            }
            ActivityHooker activityHooker = (ActivityHooker) fragmentFindFragmentByTag;
            if (activityHooker != null) {
                return activityHooker;
            }
            ActivityHooker activityHooker2 = new ActivityHooker();
            supportFragmentManager.beginTransaction().add(activityHooker2, "com.finogeeks.lib.applet.TAG_HOOKER").commitNowAllowingStateLoss();
            return activityHooker2;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.a$c */
    /* JADX INFO: compiled from: ActivityHooker.kt */
    static final class c extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ Configuration b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Configuration configuration) {
            super(1);
            this.b = configuration;
        }

        public final void a(a it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.onConfigurationChanged(this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    public void a() {
        HashMap map = this.c;
        if (map != null) {
            map.clear();
        }
    }

    public final void a(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.b.contains(callback)) {
            return;
        }
        this.b.add(callback);
    }

    public final void b(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.b.remove(callback);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        j.a(this.b, new c(newConfig));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.b.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }
}
