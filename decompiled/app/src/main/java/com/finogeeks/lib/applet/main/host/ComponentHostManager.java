package com.finogeeks.lib.applet.main.host;

import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.sdk.component.ComponentCallback;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.f;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ComponentHostManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JX\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\u0005J\u0010\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0005J\u0010\u0010&\u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\u0005J\u0010\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\u0005R'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006("}, d2 = {"Lcom/finogeeks/lib/applet/main/host/ComponentHostManager;", "", "()V", "hostMap", "Ljava/util/WeakHashMap;", "", "Lcom/finogeeks/lib/applet/main/host/ComponentHost;", "getHostMap", "()Ljava/util/WeakHashMap;", "hostMap$delegate", "Lkotlin/Lazy;", "runIdHostMap", "Ljava/util/concurrent/ConcurrentHashMap;", "getRunIdHostMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "runIdHostMap$delegate", "createHost", q2.b, "Landroidx/fragment/app/FragmentActivity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "isSingleTask", "", "isSingleProcess", "extensionApiWhiteList", "", f.U, "Lcom/finogeeks/lib/applet/model/Error;", "originalFinAppConfig", "originalFinAppInfo", "callback", "Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", "getHost", "appId", "getHostByRunId", "appRunId", "hasHost", "hasMultiComponentInstance", "removeHost", "removeHostByRunId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ComponentHostManager {
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ComponentHostManager.class), "hostMap", "getHostMap()Ljava/util/WeakHashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ComponentHostManager.class), "runIdHostMap", "getRunIdHostMap()Ljava/util/concurrent/ConcurrentHashMap;"))};
    public static final ComponentHostManager d = new ComponentHostManager();
    private static final Lazy b = LazyKt.lazy(a.b);
    private static final Lazy c = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.b$a */
    /* JADX INFO: compiled from: ComponentHostManager.kt */
    static final class a extends Lambda implements Function0<WeakHashMap<String, ComponentHost>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final WeakHashMap<String, ComponentHost> invoke() {
            return new WeakHashMap<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.b$b */
    /* JADX INFO: compiled from: ComponentHostManager.kt */
    static final class b extends Lambda implements Function0<ConcurrentHashMap<String, ComponentHost>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, ComponentHost> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    private ComponentHostManager() {
    }

    private final WeakHashMap<String, ComponentHost> a() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (WeakHashMap) lazy.getValue();
    }

    private final ConcurrentHashMap<String, ComponentHost> b() {
        Lazy lazy = c;
        KProperty kProperty = a[1];
        return (ConcurrentHashMap) lazy.getValue();
    }

    public final ComponentHost a(FragmentActivity activity, FinAppInfo finAppInfo, boolean z, boolean z2, List<String> list, Error error, String originalFinAppConfig, String originalFinAppInfo, ComponentCallback callback) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(originalFinAppConfig, "originalFinAppConfig");
        Intrinsics.checkParameterIsNotNull(originalFinAppInfo, "originalFinAppInfo");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        ComponentHost componentHost = new ComponentHost(activity, finAppInfo, z, z2, CollectionsKt.toList(FinAppClient.INSTANCE.getExtensionApiManager().getRegisteredApis().keySet()), CollectionsKt.toList(FinAppClient.INSTANCE.getExtensionWebApiManager().getRegisteredApis().keySet()), list, error, originalFinAppConfig, originalFinAppInfo, callback);
        a().put(finAppInfo.getAppId(), componentHost);
        String appRunId = finAppInfo.getAppRunId();
        if (appRunId != null) {
            d.b().put(appRunId, componentHost);
        }
        return componentHost;
    }

    public final ComponentHost b(String appRunId) {
        Intrinsics.checkParameterIsNotNull(appRunId, "appRunId");
        return b().get(appRunId);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x0037 A[ORIG_RETURN, RETURN] */
    public final boolean c(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Collection<ComponentHost> collectionValues = b().values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "runIdHostMap.values");
        for (Object obj : collectionValues) {
            if (Intrinsics.areEqual(((ComponentHost) obj).getC().getAppId(), appId)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final ComponentHost d(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return a().remove(appId);
    }

    public final ComponentHost e(String appRunId) {
        Intrinsics.checkParameterIsNotNull(appRunId, "appRunId");
        return b().remove(appRunId);
    }

    public final ComponentHost a(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return a().get(appId);
    }
}
