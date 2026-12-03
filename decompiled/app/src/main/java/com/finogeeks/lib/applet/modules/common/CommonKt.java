package com.finogeeks.lib.applet.modules.common;

import android.content.Context;
import android.os.Build;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.EventRecorder;
import com.finogeeks.lib.applet.modules.report.FinAppProcessEventRecorder;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Common.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0011\u001a\u00020\u0001*\u00020\u0012\"\u001b\u0010\u0000\u001a\u00020\u00018@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\u0006\u001a\u00020\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\b\u0010\t\"#\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0005\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"androidSystemVersion", "", "getAndroidSystemVersion", "()Ljava/lang/String;", "androidSystemVersion$delegate", "Lkotlin/Lazy;", "eventRecorder", "Lcom/finogeeks/lib/applet/modules/report/AbsEventRecorder;", "getEventRecorder", "()Lcom/finogeeks/lib/applet/modules/report/AbsEventRecorder;", "eventRecorder$delegate", "gSon", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGSon", "()Lcom/google/gson/Gson;", "gSon$delegate", "broadcastPermission", "Landroid/content/Context;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class CommonKt {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(CommonKt.class, "finapplet_release"), "gSon", "getGSon()Lcom/google/gson/Gson;")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(CommonKt.class, "finapplet_release"), "androidSystemVersion", "getAndroidSystemVersion()Ljava/lang/String;")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(CommonKt.class, "finapplet_release"), "eventRecorder", "getEventRecorder()Lcom/finogeeks/lib/applet/modules/report/AbsEventRecorder;"))};
    private static final Lazy gSon$delegate = LazyKt.lazy(c.b);
    private static final Lazy androidSystemVersion$delegate = LazyKt.lazy(a.b);
    private static final Lazy eventRecorder$delegate = LazyKt.lazy(b.b);

    /* JADX INFO: compiled from: Common.kt */
    static final class a extends Lambda implements Function0<String> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Android " + Build.VERSION.RELEASE;
        }
    }

    /* JADX INFO: compiled from: Common.kt */
    static final class b extends Lambda implements Function0<AbsEventRecorder> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AbsEventRecorder invoke() {
            return FinAppEnv.INSTANCE.isAppletProcess() ? new FinAppProcessEventRecorder() : new EventRecorder();
        }
    }

    /* JADX INFO: compiled from: Common.kt */
    static final class c extends Lambda implements Function0<Gson> {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new GsonBuilder().create();
        }
    }

    public static final String broadcastPermission(Context broadcastPermission) {
        Intrinsics.checkParameterIsNotNull(broadcastPermission, "$this$broadcastPermission");
        return broadcastPermission.getPackageName() + ".permission.FIN_APPLET_RECEIVER";
    }

    public static final String getAndroidSystemVersion() {
        Lazy lazy = androidSystemVersion$delegate;
        KProperty kProperty = $$delegatedProperties[1];
        return (String) lazy.getValue();
    }

    public static final AbsEventRecorder getEventRecorder() {
        Lazy lazy = eventRecorder$delegate;
        KProperty kProperty = $$delegatedProperties[2];
        return (AbsEventRecorder) lazy.getValue();
    }

    public static final Gson getGSon() {
        Lazy lazy = gSon$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return (Gson) lazy.getValue();
    }
}
