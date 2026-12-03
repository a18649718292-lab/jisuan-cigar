package com.finogeeks.lib.applet.jsbridge;

import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: JSEventListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J \u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J<\u0010\r\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0011H&JA\u0010\u0012\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0011H&¢\u0006\u0002\u0010\u0015J<\u0010\u0016\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0011H&¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;", "", "onApplyUpdate", "", "onLaunchCalled", "onPageEvent", "event", "", "params", "callback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "onServiceReady", "onServiceStart", "sendToPageJSBridge", "viewIds", "", "valueCallback", "Landroid/webkit/ValueCallback;", "sendToServiceJSBridge", "viewId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/webkit/ValueCallback;)V", "sendToWebJSBridge", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface JSEventListener {
    void a(String str, String str2, ICallback iCallback);

    void a(String str, String str2, int[] iArr, ValueCallback<String> valueCallback);

    void b(String str, String str2, int[] iArr, ValueCallback<String> valueCallback);

    void d();

    void e();

    void j();

    void k();

    void sendToServiceJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.b$a */
    /* JADX INFO: compiled from: JSEventListener.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(JSEventListener jSEventListener, String str, String str2, int[] iArr, ValueCallback valueCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendToPageJSBridge");
            }
            if ((i & 4) != 0) {
                iArr = null;
            }
            if ((i & 8) != 0) {
                valueCallback = null;
            }
            jSEventListener.b(str, str2, iArr, valueCallback);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(JSEventListener jSEventListener, String str, String str2, int[] iArr, ValueCallback valueCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendToWebJSBridge");
            }
            if ((i & 4) != 0) {
                iArr = null;
            }
            if ((i & 8) != 0) {
                valueCallback = null;
            }
            jSEventListener.a(str, str2, iArr, valueCallback);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(JSEventListener jSEventListener, String str, String str2, Integer num, ValueCallback valueCallback, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    num = null;
                }
                if ((i & 8) != 0) {
                    valueCallback = null;
                }
                jSEventListener.sendToServiceJSBridge(str, str2, num, valueCallback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendToServiceJSBridge");
        }
    }
}
