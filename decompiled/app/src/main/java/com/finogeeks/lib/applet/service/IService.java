package com.finogeeks.lib.applet.service;

import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/finogeeks/lib/applet/service/IService;", "Lcom/finogeeks/lib/applet/jsbridge/IJSBridgeEventSender;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IService extends IJSBridgeEventSender {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.b$a */
    /* JADX INFO: compiled from: IService.kt */
    public static final class a {
        public static void a(IService iService, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IJSBridgeEventSender.a.a(iService, str, str2, num, valueCallback);
        }

        public static void b(IService iService, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IJSBridgeEventSender.a.b(iService, str, str2, num, valueCallback);
        }
    }
}
