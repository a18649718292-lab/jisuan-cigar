package com.finogeeks.mop.plugins.b.impl;

import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.mop.plugins.apis.location.LocationPlugin;
import com.finogeeks.mop.plugins.apis.media.AudioRecordPlugin;
import com.finogeeks.mop.plugins.apis.media.RecordManagerPlugin;
import com.finogeeks.mop.plugins.sdk.api.IPluginManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.mop.plugins.b.a.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PluginManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/mop/plugins/sdk/impl/PluginManagerImpl;", "Lcom/finogeeks/mop/plugins/sdk/api/IPluginManager;", "<init>", "()V", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "Lcom/finogeeks/lib/applet/interfaces/IApi;", "getPlugins", "(Lcom/finogeeks/lib/applet/main/host/Host;)Ljava/util/List;", "Companion", "plugins_release"}, k = 1, mv = {1, 4, 0})
public final class PluginManagerImpl implements IPluginManager {

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.b.a.a$a */
    /* JADX INFO: compiled from: PluginManagerImpl.kt */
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

    @Override // com.finogeeks.mop.plugins.sdk.api.IPluginManager
    public List<IApi> getPlugins(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        FLog.d$default("PluginManagerImpl", "getPlugins", null, 4, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LocationPlugin(host));
        arrayList.add(new AudioRecordPlugin(host));
        arrayList.add(new RecordManagerPlugin(host));
        return arrayList;
    }
}
