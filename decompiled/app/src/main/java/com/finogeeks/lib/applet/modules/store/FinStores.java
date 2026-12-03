package com.finogeeks.lib.applet.modules.store;

import android.app.Application;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.p012rest.model.LicenseConfig;
import com.finogeeks.lib.applet.p012rest.model.LicenseConfigInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinStores.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/store/FinStores;", "", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppConfig;)V", "", "apiServer", "Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "getFinStore", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "", "appStoreNumLimit$delegate", "Lkotlin/Lazy;", "getAppStoreNumLimit", "()I", "appStoreNumLimit", "getDefaultFinStore", "()Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "defaultFinStore", "", "finStores", "Ljava/util/List;", "getFinStores", "()Ljava/util/List;", "", "isAppStoreNumValid", "()Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinStores {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStores.class), "appStoreNumLimit", "getAppStoreNumLimit()I"))};
    private final List<IFinStore> a;
    private final Lazy b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.b$a */
    /* JADX INFO: compiled from: FinStores.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.b$b */
    /* JADX INFO: compiled from: FinStores.kt */
    static final class b extends Lambda implements Function0<Integer> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            LicenseConfigInfo config;
            Iterator<T> it = FinStores.this.b().iterator();
            int iMin = LicenseConfigInfo.APP_STORE_NUM_DEFAULT;
            while (it.hasNext()) {
                LicenseConfig a = ((IFinStore) it.next()).a().getA();
                iMin = Math.min(iMin, s.a((a == null || (config = a.getConfig()) == null) ? null : Integer.valueOf(config.getAppStoreNumLimit()), Integer.valueOf(LicenseConfigInfo.APP_STORE_NUM_DEFAULT)).intValue());
            }
            return iMin;
        }
    }

    static {
        new a(null);
    }

    public FinStores(Application application, FinAppConfig finAppConfig) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        List<FinStoreConfig> finStoreConfigs = finAppConfig.getFinStoreConfigs();
        Intrinsics.checkExpressionValueIsNotNull(finStoreConfigs, "finAppConfig.finStoreConfigs");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(finStoreConfigs, 10));
        for (FinStoreConfig finStoreConfig : finStoreConfigs) {
            Intrinsics.checkExpressionValueIsNotNull(finStoreConfig, "finStoreConfig");
            arrayList.add(new FinStoreImpl(application, finAppConfig, finStoreConfig));
        }
        this.a = arrayList;
        this.b = LazyKt.lazy(new b());
    }

    private final int d() {
        Lazy lazy = this.b;
        KProperty kProperty = c[0];
        return ((Number) lazy.getValue()).intValue();
    }

    public final IFinStore a() {
        return this.a.get(0);
    }

    public final List<IFinStore> b() {
        return this.a;
    }

    public final boolean c() {
        return this.a.size() <= d();
    }

    public final IFinStore a(String apiServer) {
        Object next;
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((IFinStore) next).getI().getApiServer(), apiServer)) {
                return (IFinStore) next;
            }
        }
        next = null;
        return (IFinStore) next;
    }
}
