package com.finogeeks.lib.applet.sdk.p013event.handler;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinEventHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0016J&\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0016J&\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0016¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/event/handler/FinEventHandler;", "", "customInvoke", "event", "", "any", "invoke", "callbackId", "publish", "viewIds", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface FinEventHandler {

    /* JADX INFO: compiled from: FinEventHandler.kt */
    public static final class a {
        public static Object a(FinEventHandler finEventHandler, String event, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return null;
        }

        public static Object a(FinEventHandler finEventHandler, String event, String str, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return null;
        }

        public static Object b(FinEventHandler finEventHandler, String event, String str, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return null;
        }
    }

    Object customInvoke(String event, Object any);

    Object invoke(String event, String callbackId, Object any);

    Object publish(String event, String viewIds, Object any);
}
