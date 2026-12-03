package com.finogeeks.lib.applet.sdk.api;

import com.finogeeks.lib.applet.interfaces.IApi;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IExtensionWebApiManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH&J\u0016\u0010\f\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H&J \u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH&J\u0016\u0010\u0011\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H&¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IExtensionWebApiManager;", "", "getLocalAppletApiWhiteList", "", "", "appId", "getRegisteredApis", "", "Lcom/finogeeks/lib/applet/interfaces/IApi;", "registerApi", "", "api", "registerApis", "apiList", "setLocalAppletApiWhiteList", "list", "unregisterApi", "unregisterApis", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IExtensionWebApiManager {
    List<String> getLocalAppletApiWhiteList(String appId);

    Map<String, IApi> getRegisteredApis();

    void registerApi(IApi api);

    void registerApis(List<? extends IApi> apiList);

    void setLocalAppletApiWhiteList(String appId, List<String> list);

    void unregisterApi(IApi api);

    void unregisterApis(List<? extends IApi> apiList);
}
