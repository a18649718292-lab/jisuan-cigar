package com.finogeeks.lib.applet.jsbridge;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.lifecycle.LifecycleRegistry;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: JSInterface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J&\u0010\u0018\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0007J\b\u0010\u001a\u001a\u00020\u0013H\u0002J$\u0010\u001b\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J&\u0010\u001c\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0007R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/jsbridge/JSInterface;", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "jsBridge", "Lcom/finogeeks/lib/applet/jsbridge/IJSBridge;", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/jsbridge/IJSBridge;)V", "asyncHandler", "Landroid/os/Handler;", "handler", "handlerThread", "Landroid/os/HandlerThread;", "isDestroyed", "", "isGame", "canLogEvent", "event", "", "initHandlerThread", "", "invokeHandler", "params", "callbackId", "", "publishHandler", "viewIds", "quitHandlerThread", "webInvokeHandler", "webPublishHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class JSInterface {
    private final Handler a;
    private final boolean b;
    private HandlerThread c;
    private Handler d;
    private boolean e;
    private final IJSBridge f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.c$a */
    /* JADX INFO: compiled from: JSInterface.kt */
    public static final class a extends LifecycleObserverAdapter {
        a() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            JSInterface.this.b();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.c$b */
    /* JADX INFO: compiled from: JSInterface.kt */
    static final class b implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;

        b(String str, String str2, int i) {
            this.c = str;
            this.d = str2;
            this.e = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSInterface.this.f.b(this.c, this.d, String.valueOf(this.e));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.c$c */
    /* JADX INFO: compiled from: JSInterface.kt */
    static final class c implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;

        c(String str, String str2, int i) {
            this.c = str;
            this.d = str2;
            this.e = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSInterface.this.f.b(this.c, this.d, String.valueOf(this.e));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.c$d */
    /* JADX INFO: compiled from: JSInterface.kt */
    static final class d implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        d(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.e = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSInterface.this.f.d(this.c, this.d, this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.c$e */
    /* JADX INFO: compiled from: JSInterface.kt */
    static final class e implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;

        e(String str, String str2, int i) {
            this.c = str;
            this.d = str2;
            this.e = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSInterface.this.f.a(this.c, this.d, String.valueOf(this.e));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.jsbridge.c$f */
    /* JADX INFO: compiled from: JSInterface.kt */
    static final class f implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        f(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.e = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSInterface.this.f.c(this.c, this.d, this.e);
        }
    }

    public JSInterface(Host host, IJSBridge jsBridge) {
        LifecycleRegistry lifecycleRegistry;
        FinAppInfo c2;
        Intrinsics.checkParameterIsNotNull(jsBridge, "jsBridge");
        this.f = jsBridge;
        this.a = new Handler(Looper.getMainLooper());
        this.b = Intrinsics.areEqual((Object) ((host == null || (c2 = host.getC()) == null) ? null : Boolean.valueOf(c2.isGame())), (Object) true);
        if (host == null || (lifecycleRegistry = host.getLifecycleRegistry()) == null) {
            return;
        }
        lifecycleRegistry.addObserver(new a());
    }

    @JavascriptInterface
    public final String invokeHandler(String event, String params, int callbackId) {
        if (a(event)) {
            FLog.d$default(this.f.getBridgeTag(), "invoke event:" + event + " params:" + params + " callbackId:" + callbackId, null, 4, null);
        }
        String strA = this.f.a(event, params);
        if (strA == null || strA.length() == 0) {
            if (this.b && Intrinsics.areEqual(event, "innerAudio")) {
                a();
                Handler handler = this.d;
                if (handler != null) {
                    handler.post(new b(event, params, callbackId));
                }
            } else {
                this.a.post(new c(event, params, callbackId));
            }
        }
        return strA;
    }

    @JavascriptInterface
    public final void publishHandler(String event, String params, String viewIds) {
        if (a(event)) {
            FLog.d$default(this.f.getBridgeTag(), "publish event:" + event + " viewIds:" + viewIds, null, 4, null);
        }
        this.a.post(new d(event, params, viewIds));
    }

    @JavascriptInterface
    public final void webInvokeHandler(String event, String params, int callbackId) {
        if (a(event)) {
            FLog.d$default(this.f.getBridgeTag(), "webInvoke event:" + event + " params:" + params + " callbackId:" + callbackId, null, 4, null);
        }
        this.a.post(new e(event, params, callbackId));
    }

    @JavascriptInterface
    public final void webPublishHandler(String event, String params, String viewIds) {
        if (a(event)) {
            FLog.d$default(this.f.getBridgeTag(), "webPublish event:" + event + " viewIds:" + viewIds, null, 4, null);
        }
        this.a.post(new f(event, params, viewIds));
    }

    private final void a() {
        if (!this.e && this.c == null) {
            HandlerThread handlerThread = new HandlerThread("JSInterface-HandlerThread");
            handlerThread.start();
            this.d = new Handler(handlerThread.getLooper());
            this.c = handlerThread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.c = null;
        this.d = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0049 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean a(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1314177483:
                    if (str.equals("updateTraceEvents")) {
                        return false;
                    }
                    break;
                case -1182294596:
                    if (str.equals("custom_event_vdSync")) {
                        return false;
                    }
                    break;
                case -859225905:
                    if (str.equals("addPerformance")) {
                        return false;
                    }
                    break;
                case -848078064:
                    if (str.equals("custom_event_consoleForwardLogs")) {
                        return false;
                    }
                    break;
                case -746971728:
                    if (str.equals("reportApmMonitor")) {
                        return false;
                    }
                    break;
                case 347617535:
                    if (str.equals("base64ToTempFilePath")) {
                        return false;
                    }
                    break;
                case 1347518174:
                    if (str.equals("custom_event_vdSyncBatch")) {
                        return false;
                    }
                    break;
            }
        }
        return true;
    }
}
