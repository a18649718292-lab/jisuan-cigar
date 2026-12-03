package com.finogeeks.lib.applet.sdk.p013event.helper;

import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.sdk.p013event.handler.ExtFinEventHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExtFinEventHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eJ0\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/event/helper/ExtFinEventHelper;", "", "()V", "notifyPageSubscribeHandler", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "event", "", "params", "viewIds", "", "sign", "extra", "Lorg/json/JSONObject;", "notifyServiceSubscribeHandler", "viewId", "", "registerEventHandler", "handler", "Lcom/finogeeks/lib/applet/sdk/event/handler/ExtFinEventHandler;", "unregisterEventHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ExtFinEventHelper {
    public static final ExtFinEventHelper INSTANCE = new ExtFinEventHelper();

    private ExtFinEventHelper() {
    }

    public static /* synthetic */ void notifyPageSubscribeHandler$default(ExtFinEventHelper extFinEventHelper, Host host, String str, String str2, int[] iArr, String str3, JSONObject jSONObject, int i, Object obj) {
        if ((i & 32) != 0) {
            jSONObject = null;
        }
        extFinEventHelper.notifyPageSubscribeHandler(host, str, str2, iArr, str3, jSONObject);
    }

    public final void notifyPageSubscribeHandler(Host host, String event, String params, int[] viewIds, String sign, JSONObject extra) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(sign, "sign");
        RealFinEventHelper.c.a(host, event, params, viewIds, sign, extra);
    }

    public final void notifyServiceSubscribeHandler(Host host, String event, String params, int viewId, String sign) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(sign, "sign");
        RealFinEventHelper.c.a(host, event, params, viewId, sign);
    }

    public final void registerEventHandler(ExtFinEventHandler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        RealFinEventHelper.c.a(handler);
    }

    public final void unregisterEventHandler(ExtFinEventHandler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        RealFinEventHelper.c.b(handler);
    }
}
