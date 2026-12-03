package com.finogeeks.lib.applet.jsbridge;

import android.webkit.ValueCallback;
import com.huawei.hms.network.embedded.g4;
import kotlin.Metadata;

/* JADX INFO: compiled from: IJSBridgeEventSender.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JA\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000bJA\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000bJA\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/jsbridge/IJSBridgeEventSender;", "Lcom/finogeeks/lib/applet/jsbridge/IJSExecutor;", "sendToPageJSBridge", "", "event", "", "params", "viewId", "", "valueCallback", "Landroid/webkit/ValueCallback;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/webkit/ValueCallback;)V", "sendToServiceJSBridge", "sendToWebJSBridge", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IJSBridgeEventSender extends IJSExecutor {
    void sendToPageJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback);

    void sendToServiceJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback);

    void sendToWebJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback);

    /* JADX INFO: compiled from: IJSBridgeEventSender.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(IJSBridgeEventSender iJSBridgeEventSender, String str, String str2, Integer num, ValueCallback valueCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendToPageJSBridge");
            }
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                valueCallback = null;
            }
            iJSBridgeEventSender.sendToPageJSBridge(str, str2, num, valueCallback);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(IJSBridgeEventSender iJSBridgeEventSender, String str, String str2, Integer num, ValueCallback valueCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendToServiceJSBridge");
            }
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                valueCallback = null;
            }
            iJSBridgeEventSender.sendToServiceJSBridge(str, str2, num, valueCallback);
        }

        public static void c(IJSBridgeEventSender iJSBridgeEventSender, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            iJSBridgeEventSender.sendToPageJSBridge(str, str2, num, valueCallback);
        }

        public static void a(IJSBridgeEventSender iJSBridgeEventSender, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            String str3;
            if (num == null) {
                str3 = "javascript:FinChatJSBridge.subscribeHandler('" + str + "'," + str2 + g4.l;
            } else {
                str3 = "javascript:FinChatJSBridge.subscribeHandler('" + str + "'," + str2 + ',' + num + g4.l;
            }
            iJSBridgeEventSender.executeJavaScript(str3, valueCallback);
        }

        public static void b(IJSBridgeEventSender iJSBridgeEventSender, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            String str3;
            if (num == null) {
                str3 = "javascript:ServiceJSBridge.subscribeHandler('" + str + "'," + str2 + g4.l;
            } else {
                str3 = "javascript:ServiceJSBridge.subscribeHandler('" + str + "'," + str2 + ',' + num + g4.l;
            }
            iJSBridgeEventSender.executeJavaScript(str3, valueCallback);
        }
    }
}
