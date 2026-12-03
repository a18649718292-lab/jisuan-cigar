package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.graphics.Bitmap;
import com.finogeeks.lib.applet.sdk.model.Performance;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: MoreMenuHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\"\u009b\u0001\u0010\u0000\u001a\u0081\u0001\u0012\u0004\u0012\u00020\u0002\u0012w\u0012u\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00030\u00018@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"miniProgramTypeMenuDataCallbacks", "", "", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "appId", "path", "menuItemId", Performance.EntryName.APP_INFO, "Landroid/graphics/Bitmap;", "bitmap", "", "getMiniProgramTypeMenuDataCallbacks", "()Ljava/util/Map;", "miniProgramTypeMenuDataCallbacks$delegate", "Lkotlin/Lazy;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class e {
    static final /* synthetic */ KProperty[] a = {Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(e.class, "finapplet_release"), "miniProgramTypeMenuDataCallbacks", "getMiniProgramTypeMenuDataCallbacks()Ljava/util/Map;"))};
    private static final Lazy b = LazyKt.lazy(a.b);

    /* JADX INFO: compiled from: MoreMenuHelper.kt */
    static final class a extends Lambda implements Function0<Map<String, Function5<? super String, ? super String, ? super String, ? super String, ? super Bitmap, ? extends Unit>>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, Function5<? super String, ? super String, ? super String, ? super String, ? super Bitmap, ? extends Unit>> invoke() {
            return new LinkedHashMap();
        }
    }

    public static final Map<String, Function5<String, String, String, String, Bitmap, Unit>> a() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (Map) lazy.getValue();
    }
}
