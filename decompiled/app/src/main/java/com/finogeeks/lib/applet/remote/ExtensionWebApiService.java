package com.finogeeks.lib.applet.remote;

import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.interfaces.IApi;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ExtensionWebApiService extends a {
    @Override // com.finogeeks.lib.applet.remote.a
    public Map<String, IApi> a() {
        return FinAppClient.INSTANCE.getExtensionWebApiManager().getRegisteredApis();
    }

    @Override // com.finogeeks.lib.applet.remote.a
    public List<String> a(String str) {
        return FinAppClient.INSTANCE.getExtensionWebApiManager().getLocalAppletApiWhiteList(str);
    }
}
