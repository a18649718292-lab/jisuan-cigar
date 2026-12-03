package com.finogeeks.lib.applet.jsbridge;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IJSBridge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\u001e\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016J$\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016J&\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016J&\u0010\u000f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\u0010\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J$\u0010\u0011\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/jsbridge/IJSBridge;", "", "bridgeTag", "", "getBridgeTag", "()Ljava/lang/String;", "callback", "", "callbackId", WiseOpenHianalyticsData.UNION_RESULT, "invoke", "event", "params", "publish", "viewIds", "publishToWeb", "webCallback", "webInvoke", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IJSBridge {

    /* JADX INFO: compiled from: IJSBridge.kt */
    public static final class a {
        public static void a(IJSBridge iJSBridge, String str, String str2) {
        }

        public static void a(IJSBridge iJSBridge, String str, String str2, String str3) {
        }

        public static void b(IJSBridge iJSBridge, String str, String str2, String callbackId) {
            Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
        }
    }

    String a(String str, String str2);

    void a(String str, String str2, String str3);

    void b(String str, String str2);

    void b(String str, String str2, String str3);

    void c(String str, String str2);

    void c(String str, String str2, String str3);

    void d(String str, String str2, String str3);

    String getBridgeTag();
}
