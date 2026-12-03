package com.finogeeks.lib.applet.sdk.impl;

import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.sdk.api.IExtensionApiManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ExtensionApiManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u0016\u0010\u0016\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0016J \u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rH\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u0016\u0010\u001b\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0016R'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR:\u0010\u000b\u001a.\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r0\fj\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/impl/ExtensionApiManagerImpl;", "Lcom/finogeeks/lib/applet/sdk/api/IExtensionApiManager;", "()V", "apiMap", "", "", "Lcom/finogeeks/lib/applet/interfaces/IApi;", "getApiMap", "()Ljava/util/Map;", "apiMap$delegate", "Lkotlin/Lazy;", "localAppletApiWhiteListMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getLocalAppletApiWhiteList", "appId", "getRegisteredApis", "", "registerApi", "", "api", "registerApis", "apiList", "setLocalAppletApiWhiteList", "list", "unregisterApi", "unregisterApis", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ExtensionApiManagerImpl implements IExtensionApiManager {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ExtensionApiManagerImpl.class), "apiMap", "getApiMap()Ljava/util/Map;"))};
    private final Lazy a = LazyKt.lazy(a.b);
    private final HashMap<String, List<String>> b = new HashMap<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.f$a */
    /* JADX INFO: compiled from: ExtensionApiManagerImpl.kt */
    static final class a extends Lambda implements Function0<Map<String, IApi>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, IApi> invoke() {
            return new LinkedHashMap();
        }
    }

    private final Map<String, IApi> a() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (Map) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IExtensionApiManager
    public List<String> getLocalAppletApiWhiteList(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return this.b.get(appId);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IExtensionApiManager
    public Map<String, IApi> getRegisteredApis() {
        return a();
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IExtensionApiManager
    public void registerApi(IApi api) {
        Intrinsics.checkParameterIsNotNull(api, "api");
        String[] strArrApis = api.apis();
        if (strArrApis == null || strArrApis.length == 0) {
            return;
        }
        for (String str : strArrApis) {
            if (str != null && !StringsKt.isBlank(str)) {
                if (a().containsKey(str)) {
                    a().remove(str);
                }
                a().put(str, api);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IExtensionApiManager
    public void registerApis(List<? extends IApi> apiList) {
        Intrinsics.checkParameterIsNotNull(apiList, "apiList");
        if (apiList.isEmpty()) {
            return;
        }
        Iterator<? extends IApi> it = apiList.iterator();
        while (it.hasNext()) {
            registerApi(it.next());
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IExtensionApiManager
    public void setLocalAppletApiWhiteList(String appId, List<String> list) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.b.put(appId, list);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IExtensionApiManager
    public void unregisterApi(IApi api) {
        String[] strArrApis;
        Intrinsics.checkParameterIsNotNull(api, "api");
        if (a().isEmpty() || (strArrApis = api.apis()) == null || strArrApis.length == 0) {
            return;
        }
        for (String str : strArrApis) {
            a().remove(str);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IExtensionApiManager
    public void unregisterApis(List<? extends IApi> apiList) {
        Intrinsics.checkParameterIsNotNull(apiList, "apiList");
        if (a().isEmpty()) {
            return;
        }
        Iterator<T> it = apiList.iterator();
        while (it.hasNext()) {
            unregisterApi((IApi) it.next());
        }
    }
}
