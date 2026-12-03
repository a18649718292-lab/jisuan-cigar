package com.finogeeks.mop.plugins.client;

import com.finogeeks.mop.plugins.b.impl.PluginManagerImpl;
import com.finogeeks.mop.plugins.sdk.api.IPluginManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FinPluginClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/finogeeks/mop/plugins/client/FinPluginClient;", "", "()V", "pluginManager", "Lcom/finogeeks/mop/plugins/sdk/api/IPluginManager;", "getPluginManager", "()Lcom/finogeeks/mop/plugins/sdk/api/IPluginManager;", "pluginManager$delegate", "Lkotlin/Lazy;", "plugins_release"}, k = 1, mv = {1, 1, 16})
public final class FinPluginClient {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinPluginClient.class), "pluginManager", "getPluginManager()Lcom/finogeeks/mop/plugins/sdk/api/IPluginManager;"))};
    public static final FinPluginClient INSTANCE = new FinPluginClient();

    /* JADX INFO: renamed from: pluginManager$delegate, reason: from kotlin metadata */
    private static final Lazy pluginManager = LazyKt.lazy(new Function0<PluginManagerImpl>() { // from class: com.finogeeks.mop.plugins.client.FinPluginClient$pluginManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PluginManagerImpl invoke() {
            return new PluginManagerImpl();
        }
    });

    private FinPluginClient() {
    }

    public final IPluginManager getPluginManager() {
        Lazy lazy = pluginManager;
        KProperty kProperty = $$delegatedProperties[0];
        return (IPluginManager) lazy.getValue();
    }
}
