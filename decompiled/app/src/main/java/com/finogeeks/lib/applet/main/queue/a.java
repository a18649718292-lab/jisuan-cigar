package com.finogeeks.lib.applet.main.queue;

import com.finogeeks.lib.applet.sdk.model.Performance;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Config.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\"!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\b\u0010\u0004\"!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000b\u0010\u0004¨\u0006\r"}, d2 = {"finAppletApiEventTypes", "", "", "getFinAppletApiEventTypes", "()[Ljava/lang/String;", "finAppletApiEventTypes$delegate", "Lkotlin/Lazy;", "finAppletApiRouteEvents", "getFinAppletApiRouteEvents", "finAppletApiRouteEvents$delegate", "otherEvents", "getOtherEvents", "otherEvents$delegate", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class a {
    static final /* synthetic */ KProperty[] a = {Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(a.class, "finapplet_release"), "finAppletApiRouteEvents", "getFinAppletApiRouteEvents()[Ljava/lang/String;")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(a.class, "finapplet_release"), "otherEvents", "getOtherEvents()[Ljava/lang/String;")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(a.class, "finapplet_release"), "finAppletApiEventTypes", "getFinAppletApiEventTypes()[Ljava/lang/String;"))};
    private static final Lazy b = LazyKt.lazy(b.b);
    private static final Lazy c = LazyKt.lazy(c.b);
    private static final Lazy d = LazyKt.lazy(C0139a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.l.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Config.kt */
    static final class C0139a extends Lambda implements Function0<String[]> {
        public static final C0139a b = new C0139a();

        C0139a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return (String[]) ArraysKt.plus((Object[]) a.d(), (Object[]) a.e());
        }
    }

    /* JADX INFO: compiled from: Config.kt */
    static final class c extends Lambda implements Function0<String[]> {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[0];
        }
    }

    public static final String[] c() {
        Lazy lazy = d;
        KProperty kProperty = a[2];
        return (String[]) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] d() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (String[]) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] e() {
        Lazy lazy = c;
        KProperty kProperty = a[1];
        return (String[]) lazy.getValue();
    }

    /* JADX INFO: compiled from: Config.kt */
    static final class b extends Lambda implements Function0<String[]> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[]{Performance.EntryName.APP_LAUNCH, "reLaunch", "navigateTo", "navigateBack", "redirectTo", "switchTab", "dismissPip"};
        }
    }
}
