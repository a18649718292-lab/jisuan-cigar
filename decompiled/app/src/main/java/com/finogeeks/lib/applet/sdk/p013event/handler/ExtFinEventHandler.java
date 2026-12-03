package com.finogeeks.lib.applet.sdk.p013event.handler;

import com.finogeeks.lib.applet.main.host.Host;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtFinEventHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J.\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J.\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/event/handler/ExtFinEventHandler;", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "hostId", "", "getHostId", "()I", "customInvoke", "", "event", "", "any", "eventHandler", "Lcom/finogeeks/lib/applet/sdk/event/handler/FinEventHandler;", "invoke", "params", "callbackId", "publish", "viewIds", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class ExtFinEventHandler {
    private final int hostId;

    public ExtFinEventHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.hostId = host.hashCode();
    }

    public void customInvoke(String event, Object any, FinEventHandler eventHandler) {
        Intrinsics.checkParameterIsNotNull(event, "event");
    }

    public final int getHostId() {
        return this.hostId;
    }

    public void invoke(String event, String params, String callbackId, FinEventHandler eventHandler) {
        Intrinsics.checkParameterIsNotNull(event, "event");
    }

    public void publish(String event, String params, String viewIds, FinEventHandler eventHandler) {
        Intrinsics.checkParameterIsNotNull(event, "event");
    }
}
