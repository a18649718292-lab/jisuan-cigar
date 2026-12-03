package com.finogeeks.lib.applet.sdk.api;

import java.net.InetAddress;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IAppletNetWorkConfigHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0018\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkConfigHandler;", "", "()V", "delegateAPIs", "", "Lcom/finogeeks/lib/applet/sdk/api/NetWorkAPI;", "getInetAddressFromDNS", "Ljava/net/InetAddress;", "hostname", "", "getProxySelector", "Ljava/net/ProxySelector;", "getSocketFactory", "Ljavax/net/SocketFactory;", "isAPIDelegated", "", "api", "isAPIDelegated$finapplet_release", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class IAppletNetWorkConfigHandler {
    public List<NetWorkAPI> delegateAPIs() {
        return CollectionsKt.listOf((Object[]) new NetWorkAPI[]{NetWorkAPI.Request, NetWorkAPI.UploadFile, NetWorkAPI.DownloadFile, NetWorkAPI.ImageLoad});
    }

    public List<InetAddress> getInetAddressFromDNS(String hostname) {
        Intrinsics.checkParameterIsNotNull(hostname, "hostname");
        return null;
    }

    public abstract ProxySelector getProxySelector();

    public abstract SocketFactory getSocketFactory();

    public final boolean isAPIDelegated$finapplet_release(NetWorkAPI api) {
        Intrinsics.checkParameterIsNotNull(api, "api");
        return delegateAPIs().contains(api);
    }
}
