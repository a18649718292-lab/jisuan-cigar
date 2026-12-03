package com.finogeeks.lib.applet.service;

import android.os.Build;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.service.j2v8.J2V8AsyncEngine;
import com.finogeeks.lib.applet.service.j2v8.J2V8DebuggerEngine;
import com.finogeeks.lib.applet.service.j2v8.J2V8Engine;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0012J\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0012J\r\u0010!\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u0012R\"\u0010\"\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u0015\"\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010)\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b)\u0010\u0015R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/service/AppService;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/service/IService;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/service/IJSEngine;", "getJSEngine", "()Lcom/finogeeks/lib/applet/service/IJSEngine;", "", "script", "Landroid/webkit/ValueCallback;", "valueCallback", "", "executeJavaScript", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "onDetachedFromWindow", "()V", "", "hasJ2V8Debugger", "()Z", "loadGameService", "path", "loadJSFile", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "packages", "loadPackageJS", "(Ljava/util/List;Landroid/webkit/ValueCallback;)V", "loadSubpackageServiceForWebViewEngine", "loadWholePackageService", "setWebViewBackgroundTransparent", "isServiceReady", "Z", "setServiceReady", "(Z)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost", "()Lcom/finogeeks/lib/applet/main/host/Host;", "isV8Engine", "jsEngine", "Lcom/finogeeks/lib/applet/service/IJSEngine;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppService extends FrameLayout implements IService {
    private final IJSEngine b;
    private final boolean c;
    private boolean d;
    private final Host e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.a$a */
    /* JADX INFO: compiled from: AppService.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppService(Host host) {
        IJSEngine webViewEngine;
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.e = host;
        if (!com.finogeeks.lib.applet.service.j2v8.c.a(host.getL(), host.v().getPackageManager().getF())) {
            FLog.d$default("AppService", "create WebViewEngine", null, 4, null);
            webViewEngine = new WebViewEngine(this);
        } else if (Intrinsics.areEqual(host.getC().getAppType(), "remoteDebug") && j()) {
            FLog.d$default("AppService", "create J2V8DebuggerEngine", null, 4, null);
            webViewEngine = new J2V8DebuggerEngine(this);
        } else {
            FLog.d$default("AppService", "create J2V8AsyncEngine", null, 4, null);
            webViewEngine = new J2V8AsyncEngine(this);
        }
        this.b = webViewEngine;
        this.c = webViewEngine instanceof J2V8Engine;
        webViewEngine.b();
    }

    private final boolean j() {
        Class<?> cls;
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            cls = Class.forName("com.finogeeks.lib.applet.e.g.a");
        } catch (Throwable unused) {
            cls = null;
        }
        return cls != null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void c() {
        IJSEngine iJSEngine = this.b;
        if (iJSEngine instanceof WebViewEngine) {
            iJSEngine.a();
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSExecutor
    public void executeJavaScript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        this.b.executeJavaScript(script, valueCallback);
    }

    /* JADX INFO: renamed from: getHost, reason: from getter */
    public final Host getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: getJSEngine, reason: from getter */
    public final IJSEngine getB() {
        return this.b;
    }

    public final void h() {
        this.b.c();
        this.e.u().h().i();
    }

    public final void i() {
        IJSEngine iJSEngine = this.b;
        if (!(iJSEngine instanceof WebViewEngine)) {
            iJSEngine = null;
        }
        WebViewEngine webViewEngine = (WebViewEngine) iJSEngine;
        if (webViewEngine != null) {
            webViewEngine.q();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
        this.b.destroy();
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToPageJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IService.a.a(this, str, str2, num, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToServiceJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IService.a.b(this, str, str2, num, valueCallback);
    }

    public final void setServiceReady(boolean z) {
        this.d = z;
    }

    public final String a(String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        return this.b.a(path);
    }

    public final void a(List<Package> packages, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(packages, "packages");
        Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
        this.b.a(packages, valueCallback);
    }
}
