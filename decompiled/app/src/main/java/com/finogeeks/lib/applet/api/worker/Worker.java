package com.finogeeks.lib.applet.api.worker;

import android.content.Context;
import android.view.View;
import android.webkit.WebResourceResponse;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebViewClient;
import com.huawei.hms.network.embedded.c0;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t*\u0001%\u0018\u00002\u00020\u0001:\u0003789B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R?\u00100\u001a&\u0012\f\u0012\n **\u0004\u0018\u00010)0) **\u0012\u0012\f\u0012\n **\u0004\u0018\u00010)0)\u0018\u00010+0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/api/worker/Worker;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "workerId", "", c0.j, "Lcom/finogeeks/lib/applet/api/worker/Worker$Callback;", "callback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;JLjava/lang/String;Lcom/finogeeks/lib/applet/api/worker/Worker$Callback;)V", "", "initWebView", "()V", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_MESSAGE, "postWorkerMessage", "(Lorg/json/JSONObject;)V", "event", "params", "sendToWorkerJSBridge", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "Lcom/finogeeks/lib/applet/service/AppService;", "getAppService", "()Lcom/finogeeks/lib/applet/service/AppService;", "appService", "Lcom/finogeeks/lib/applet/api/worker/Worker$Callback;", "getCallback", "()Lcom/finogeeks/lib/applet/api/worker/Worker$Callback;", "Landroidx/fragment/app/FragmentActivity;", com.umeng.analytics.pro.f.X, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "isPageLoaded", "Z", "com/finogeeks/lib/applet/api/worker/Worker$jsBridge$1", "jsBridge", "Lcom/finogeeks/lib/applet/api/worker/Worker$jsBridge$1;", "", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "", "postWorkerMsgTasks$delegate", "Lkotlin/Lazy;", "getPostWorkerMsgTasks", "()Ljava/util/List;", "postWorkerMsgTasks", "Lcom/finogeeks/lib/applet/api/worker/Worker$WorkerWebView;", "webView$delegate", "getWebView", "()Lcom/finogeeks/lib/applet/api/worker/Worker$WorkerWebView;", "webView", "J", "Callback", "Companion", "WorkerWebView", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class Worker {
    static final /* synthetic */ KProperty[] i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Worker.class), "webView", "getWebView()Lcom/finogeeks/lib/applet/api/worker/Worker$WorkerWebView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Worker.class), "postWorkerMsgTasks", "getPostWorkerMsgTasks()Ljava/util/List;"))};
    private final FragmentActivity a;
    private final Lazy b;
    private boolean c;
    private final Lazy d;
    private final e e;
    private final Host f;
    private final long g;
    private final a h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$a */
    /* JADX INFO: compiled from: Worker.kt */
    public interface a {
        void a();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$b */
    /* JADX INFO: compiled from: Worker.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$c */
    /* JADX INFO: compiled from: Worker.kt */
    private static final class c extends FinWebView {
        private HashMap b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, FinAppConfig finAppConfig, FinAppInfo finAppInfo) {
            super(context, finAppConfig, false, finAppInfo);
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView, com.finogeeks.lib.applet.webview.WebView
        public void _$_clearFindViewByIdCache() {
            HashMap map = this.b;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView, com.finogeeks.lib.applet.webview.WebView
        public View _$_findCachedViewById(int i) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            View view = (View) this.b.get(Integer.valueOf(i));
            if (view != null) {
                return view;
            }
            View viewFindViewById = findViewById(i);
            this.b.put(Integer.valueOf(i), viewFindViewById);
            return viewFindViewById;
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView
        public String tag() {
            return "WorkerWebView";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$d */
    /* JADX INFO: compiled from: Worker.kt */
    public static final class d extends WebViewClient {
        d() {
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public void onPageFinished(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            super.onPageFinished(webView, str);
            Worker.this.getH().a();
            Worker.this.c = true;
            while (true) {
                List postWorkerMsgTasks = Worker.this.c();
                Intrinsics.checkExpressionValueIsNotNull(postWorkerMsgTasks, "postWorkerMsgTasks");
                if (!(!postWorkerMsgTasks.isEmpty())) {
                    return;
                } else {
                    ((Runnable) Worker.this.c().remove(0)).run();
                }
            }
        }

        @Override // com.finogeeks.lib.applet.webview.WebViewClient
        public WebResourceResponse shouldInterceptRequest(IWebView webView, String str) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            AppConfig appConfig = Worker.this.f.getAppConfig();
            String miniAppSourcePath = appConfig.getMiniAppSourcePath(Worker.this.a);
            Intrinsics.checkExpressionValueIsNotNull(miniAppSourcePath, "appConfig.getMiniAppSourcePath(context)");
            if (str != null) {
                File frameworkDir = appConfig.getFrameworkDir(Worker.this.a);
                Intrinsics.checkExpressionValueIsNotNull(frameworkDir, "appConfig.getFrameworkDir(context)");
                String absolutePath = frameworkDir.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "appConfig.getFrameworkDir(context).absolutePath");
                boolean zA = d1.a(Worker.this.f.getC(), Worker.this.a);
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) absolutePath, false, 2, (Object) null) && !StringsKt.endsWith$default(str, "service.html", false, 2, (Object) null) && zA) {
                    File streamLoadFrameworkFile = appConfig.getStreamLoadFrameworkFile(Worker.this.a);
                    Intrinsics.checkExpressionValueIsNotNull(streamLoadFrameworkFile, "appConfig.getStreamLoadFrameworkFile(context)");
                    return (!streamLoadFrameworkFile.exists() || streamLoadFrameworkFile.length() <= 0) ? super.shouldInterceptRequest(webView, str) : d1.b(Worker.this.a, str, appConfig);
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) miniAppSourcePath, false, 2, (Object) null) && com.finogeeks.lib.applet.m.a.a.a(appConfig.getAppId())) {
                    return d1.a(Worker.this.f, str, appConfig);
                }
                super.shouldInterceptRequest(webView, str);
            }
            return super.shouldInterceptRequest(webView, str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$e */
    /* JADX INFO: compiled from: Worker.kt */
    public static final class e extends com.finogeeks.lib.applet.jsbridge.a {
        private final String b = "Worker";

        e() {
        }

        @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
        public String a(String str, String str2) throws JSONException {
            if (str2 != null && Intrinsics.areEqual(str, "postWorkerMessage")) {
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("workerId", Worker.this.g);
                IJSBridgeEventSender.a.b(Worker.this.b(), "onWorkerMessage", jSONObject.toString(), null, null, 12, null);
            }
            return null;
        }

        @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
        /* JADX INFO: renamed from: getBridgeTag */
        public String getS() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$f */
    /* JADX INFO: compiled from: Worker.kt */
    static final class f extends Lambda implements Function1<JSONObject, Unit> {
        f() {
            super(1);
        }

        public final void a(JSONObject msg) {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            msg.remove("workerId");
            Worker.this.a("onWorkerMessage", msg);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
            a(jSONObject);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$g */
    /* JADX INFO: compiled from: Worker.kt */
    static final class g implements Runnable {
        final /* synthetic */ f b;
        final /* synthetic */ JSONObject c;

        g(f fVar, JSONObject jSONObject) {
            this.b = fVar;
            this.c = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$h */
    /* JADX INFO: compiled from: Worker.kt */
    static final class h extends Lambda implements Function0<List<Runnable>> {
        public static final h b = new h();

        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Runnable> invoke() {
            return Collections.synchronizedList(new LinkedList());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.a$i */
    /* JADX INFO: compiled from: Worker.kt */
    static final class i extends Lambda implements Function0<c> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final c invoke() {
            return new c(Worker.this.a, Worker.this.f.getFinAppConfig(), Worker.this.f.getC());
        }
    }

    static {
        new b(null);
    }

    public Worker(Host host, long j, String source, a callback) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.f = host;
        this.g = j;
        this.h = callback;
        FragmentActivity l = host.getL();
        this.a = l;
        this.b = LazyKt.lazy(new i());
        this.d = LazyKt.lazy(h.b);
        this.e = new e();
        e();
        d().loadDataWithBaseURL(s.l(host.getAppConfig().getMiniAppSourcePath(l)) + File.separator, "\n            <!DOCTYPE html>\n            <html>\n            <head>\n              <meta name=\"content-type\" content=\"text/html; charset=utf-8\">\n              <meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />\n              <meta id=\"viewport\" name=\"viewport\" content=\"width=device-width,user-scalable=no,initial-scale=1,maximum-scale=1,minimum-scale=1,viewport-fit=cover\">\n              <script charset=\"utf-8\" src=\"../../../framework/script/worker.js\" type=\"text/javascript\"></script>\n              <script charset=\"utf-8\" src=\"" + source + "\" type=\"text/javascript\"></script>\n            </head>\n            <body>\n                Worker\n            </body>\n            </html>\n        ", "text/html", "UTF-8", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Runnable> c() {
        Lazy lazy = this.d;
        KProperty kProperty = i[1];
        return (List) lazy.getValue();
    }

    private final c d() {
        Lazy lazy = this.b;
        KProperty kProperty = i[0];
        return (c) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppService b() {
        return this.f.u().m();
    }

    private final void e() {
        d().setWebViewClient(new d());
        d().setJSBridge(this.f, this.e);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getH() {
        return this.h;
    }

    public final void a(JSONObject msg) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        f fVar = new f();
        if (!this.c) {
            c().add(new g(fVar, msg));
        } else {
            fVar.a(msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, JSONObject jSONObject) {
        d().executeJavaScript("javascript:window.WorkerBridge.subscribeHandler('" + str + "', " + jSONObject + g4.l, null);
    }
}
