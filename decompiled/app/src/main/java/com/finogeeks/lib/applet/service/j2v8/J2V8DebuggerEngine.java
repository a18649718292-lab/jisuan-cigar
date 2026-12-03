package com.finogeeks.lib.applet.service.j2v8;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.fragment.app.FragmentActivity;
import com.eclipsesource.v8.V8;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.model.DebugInfo;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.client.RemoteDebugManager;
import com.finogeeks.lib.applet.p004e.j2v8.V8Messenger;
import com.finogeeks.lib.applet.p009page.view.webview.WebViewManager;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.c1;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.w9;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0001RB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010#\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\r2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0017¢\u0006\u0004\b%\u0010\fJ\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\fJ\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\fJ;\u0010-\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020)0(2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b-\u0010.J?\u00102\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u001e\u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\r000/2\u0006\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u00103J/\u00106\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b;\u0010\u0019J\u001f\u0010>\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\fJ\u000f\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010\fR\u001a\u0010B\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010M¨\u0006S"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/J2V8DebuggerEngine;", "Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "<init>", "(Lcom/finogeeks/lib/applet/service/AppService;)V", "", "size", "", "createAudioDataBuffer", "(I)V", "releaseAudioDataBuffer", "()V", "", "target", "", "buffer", "", "isLastFrame", "injectAudioDataBuffer", "(Ljava/lang/String;[BZ)V", "destroy", "Ljava/lang/Runnable;", "task", "cancelTask", "(Ljava/lang/Runnable;)V", "checkExecuteJSQueueActions", "createBigDataBuffer", "key", "createZipDataBuffer", "(Ljava/lang/String;I)V", "script", "uri", "Landroid/webkit/ValueCallback;", "valueCallback", "executeJavaScript", "(Ljava/lang/String;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "init", "initHandler", "initV8", "", "", "map", w9.n, "id", "injectArrayBufferMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "Lkotlin/Triple;", "tripleList", "injectArrayBufferTriple", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "width", "height", "injectBigDataBuffer", "(Ljava/lang/String;[BII)V", WiseOpenHianalyticsData.UNION_RESULT, "onReceivedMessageFromDevTools", "(Ljava/lang/String;)V", "postTask", "", "delay", "postTaskDelayed", "(Ljava/lang/Runnable;J)V", "releaseBigDataBuffer", "releaseZipDataBuffer", "bridgeTag", "Ljava/lang/String;", "getBridgeTag", "()Ljava/lang/String;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "isDebuggerEnabled", "Z", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger;", "v8Messenger", "Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger;", "v8ThreadHandler", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class J2V8DebuggerEngine extends J2V8Engine {
    private Handler n;
    private HandlerThread o;
    private Handler p;
    private V8Messenger q;
    private volatile boolean r;
    private final String s;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$a */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$b */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class b extends Lambda implements Function1<Runnable, Unit> {
        b() {
            super(1);
        }

        public final void a(Runnable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            J2V8DebuggerEngine.d(J2V8DebuggerEngine.this).post(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Runnable runnable) {
            a(runnable);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$c */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class c implements Runnable {
        final /* synthetic */ int c;

        c(int i) {
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.super.createAudioDataBuffer(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$d */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class d implements Runnable {
        final /* synthetic */ int c;

        d(int i) {
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.super.a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$e */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.this.q().release(false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$f */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class f implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ ValueCallback e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$f$a */
        /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
        static final class a extends Lambda implements Function1<Runnable, Unit> {
            public static final a b = new a();

            a() {
                super(1);
            }

            public final void a(Runnable it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                it.run();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Runnable runnable) {
                a(runnable);
                return Unit.INSTANCE;
            }
        }

        f(String str, String str2, ValueCallback valueCallback) {
            this.c = str;
            this.d = str2;
            this.e = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.this.a(a.b);
            J2V8DebuggerEngine.super.a(this.c, this.d, (ValueCallback<String>) this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$g */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class g implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ ValueCallback e;

        g(String str, String str2, ValueCallback valueCallback) {
            this.c = str;
            this.d = str2;
            this.e = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.super.a(this.c, this.d, (ValueCallback<String>) this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$h */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    public static final class h extends Handler {
        h(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws JSONException {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            int i = msg.what;
            if (i == 1) {
                Object obj = msg.obj;
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                J2V8DebuggerEngine.this.b((String) obj);
                return;
            }
            if (i == 2) {
                Object obj2 = msg.obj;
                if (obj2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                com.finogeeks.lib.applet.p004e.j2v8.k.i.a((String) obj2);
                return;
            }
            if (i == 3) {
                J2V8DebuggerEngine.this.v();
                return;
            }
            if (i == 4) {
                J2V8DebuggerEngine.this.r = true;
                J2V8DebuggerEngine.this.t();
            } else {
                if (i != 5) {
                    return;
                }
                J2V8DebuggerEngine.this.r = true;
                J2V8DebuggerEngine.this.t();
                com.finogeeks.lib.applet.p004e.j2v8.k.i.c();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$i */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    public static final class i extends Handler {
        i(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            super.handleMessage(msg);
            if (msg.what != 6) {
                return;
            }
            Object obj = msg.obj;
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            J2V8DebuggerEngine.c(J2V8DebuggerEngine.this).a((String) obj);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$j */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class j implements Runnable {
        final /* synthetic */ Ref.ObjectRef c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$j$a */
        /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                J2V8DebuggerEngine.this.a();
            }
        }

        j(Ref.ObjectRef objectRef) {
            this.c = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine j2V8DebuggerEngine = J2V8DebuggerEngine.this;
            V8 v8CreateV8RuntimeForFinogeeks = V8.createV8RuntimeForFinogeeks((String) null, c1.d(j2V8DebuggerEngine.d().getApplicationContext(), com.finogeeks.lib.applet.utils.n.a()));
            Intrinsics.checkExpressionValueIsNotNull(v8CreateV8RuntimeForFinogeeks, "V8.createV8RuntimeForFin…          )\n            )");
            j2V8DebuggerEngine.a(v8CreateV8RuntimeForFinogeeks);
            J2V8DebuggerEngine j2V8DebuggerEngine2 = J2V8DebuggerEngine.this;
            j2V8DebuggerEngine2.q = new V8Messenger(j2V8DebuggerEngine2.q(), J2V8DebuggerEngine.b(J2V8DebuggerEngine.this));
            com.finogeeks.lib.applet.p004e.j2v8.k.i.a(J2V8DebuggerEngine.c(J2V8DebuggerEngine.this), J2V8DebuggerEngine.d(J2V8DebuggerEngine.this));
            J2V8DebuggerEngine j2V8DebuggerEngine3 = J2V8DebuggerEngine.this;
            j2V8DebuggerEngine3.a(j2V8DebuggerEngine3.q(), (String) this.c.element);
            J2V8DebuggerEngine.this.a(true);
            if (J2V8DebuggerEngine.this.r) {
                J2V8DebuggerEngine.this.a();
            } else {
                J2V8DebuggerEngine.this.b(new a());
            }
            J2V8DebuggerEngine.this.t();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$k */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class k implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        k(String str, Map map, String str2, String str3) {
            this.c = str;
            this.d = map;
            this.e = str2;
            this.f = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.super.a(this.c, (Map<String, Object>) this.d, this.e, this.f);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$l */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class l implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ List d;
        final /* synthetic */ String e;

        l(String str, List list, String str2) {
            this.c = str;
            this.d = list;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.super.a(this.c, (List<? extends Triple<String, ? extends Object, String>>) this.d, this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$m */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class m implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ byte[] d;
        final /* synthetic */ boolean e;

        m(String str, byte[] bArr, boolean z) {
            this.c = str;
            this.d = bArr;
            this.e = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.super.injectAudioDataBuffer(this.c, this.d, this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.b$n */
    /* JADX INFO: compiled from: J2V8DebuggerEngine.kt */
    static final class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8DebuggerEngine.super.releaseAudioDataBuffer();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J2V8DebuggerEngine(AppService appService) {
        super(appService);
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        try {
            System.load(c1.d(d().getApplicationContext(), com.finogeeks.lib.applet.utils.n.a()));
            u();
        } catch (Throwable th) {
            FLog.e("J2V8DebuggerEngine", "load j2v8 so failed", th);
        }
        this.s = "J2V8DebuggerEngine";
    }

    public static final /* synthetic */ V8Messenger c(J2V8DebuggerEngine j2V8DebuggerEngine) {
        V8Messenger v8Messenger = j2V8DebuggerEngine.q;
        if (v8Messenger == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Messenger");
        }
        return v8Messenger;
    }

    public static final /* synthetic */ Handler d(J2V8DebuggerEngine j2V8DebuggerEngine) {
        Handler handler = j2V8DebuggerEngine.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        return handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (getH() && this.r) {
            a(new b());
        }
    }

    private final void u() {
        this.n = new h(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.CharSequence, java.lang.String] */
    public final void v() {
        HandlerThread handlerThread = new HandlerThread("v8Thread");
        this.o = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.o;
        if (handlerThread2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerThread");
        }
        this.p = new i(handlerThread2.getLooper());
        com.finogeeks.lib.applet.p004e.j2v8.k.a(new com.finogeeks.lib.applet.p004e.i.a(this));
        ?? userAgent = FinAppEnv.INSTANCE.getUserAgent();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = userAgent;
        if (TextUtils.isEmpty(userAgent)) {
            WebViewManager.a(k().getWebViewManager(), i(), false, 2, (Object) null);
            objectRef.element = FinAppEnv.INSTANCE.getUserAgent();
        }
        Handler handler = this.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler.post(new j(objectRef));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void createAudioDataBuffer(int size) {
        Handler handler = this.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler.post(new c(size));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.IJSEngine
    public void destroy() {
        super.destroy();
        Handler handler = this.n;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainHandler");
        }
        handler.removeCallbacksAndMessages(null);
        Handler handler2 = this.p;
        if (handler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler2.removeCallbacksAndMessages(null);
        Handler handler3 = this.p;
        if (handler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler3.post(new e());
        try {
            HandlerThread handlerThread = this.o;
            if (handlerThread == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handlerThread");
            }
            handlerThread.quitSafely();
        } catch (Throwable th) {
            FLog.e("J2V8DebuggerEngine", "quit handler", th);
        }
        a(false);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    /* JADX INFO: renamed from: getBridgeTag, reason: from getter */
    public String getO() {
        return this.s;
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void injectAudioDataBuffer(String target, byte[] buffer, boolean isLastFrame) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        Handler handler = this.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler.post(new m(target, buffer, isLastFrame));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void releaseAudioDataBuffer() {
        Handler handler = this.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler.post(new n());
    }

    public static final /* synthetic */ Handler b(J2V8DebuggerEngine j2V8DebuggerEngine) {
        Handler handler = j2V8DebuggerEngine.n;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainHandler");
        }
        return handler;
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void b() {
        if (Intrinsics.areEqual(i().getAppType(), "remoteDebug")) {
            DebugInfo debugInfo = i().getDebugInfo();
            RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
            FragmentActivity fragmentActivityD = d();
            if (fragmentActivityD != null) {
                remoteDebugManager.a((FinAppHomeActivity) fragmentActivityD, getB(), debugInfo != null ? debugInfo.getChannelId() : null, debugInfo != null ? debugInfo.getUrl() : null);
                RemoteDebugManager remoteDebugManager2 = RemoteDebugManager.B;
                Handler handler = this.n;
                if (handler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainHandler");
                }
                remoteDebugManager2.a(handler);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
        }
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void a(String script, String str, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        if (StringsKt.isBlank(script)) {
            return;
        }
        if (getH() && this.r) {
            Handler handler = this.p;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
            }
            handler.post(new f(script, str, valueCallback));
            return;
        }
        a(new g(script, str, valueCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) throws JSONException {
        if (str != "") {
            JSONObject jSONObject = new JSONObject(str);
            String method = jSONObject.getString("method");
            Intrinsics.checkExpressionValueIsNotNull(method, "method");
            if (StringsKt.startsWith$default(method, "Runtime", false, 2, (Object) null) && method.equals(com.finogeeks.lib.applet.p004e.j2v8.d.c.a())) {
                return;
            }
            if (Intrinsics.areEqual(method, com.finogeeks.lib.applet.p004e.j2v8.c.j.e())) {
                long jOptLong = jSONObject.optLong("id");
                V8Messenger v8Messenger = this.q;
                if (v8Messenger == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v8Messenger");
                }
                V8Messenger.a(v8Messenger, Long.valueOf(jOptLong), method, jSONObject.optJSONObject("params"), false, 8, null);
                return;
            }
            if (Intrinsics.areEqual(method, com.finogeeks.lib.applet.p004e.j2v8.c.j.b())) {
                com.finogeeks.lib.applet.p004e.j2v8.k.i.b(method, jSONObject);
            }
            if (Intrinsics.areEqual(method, com.finogeeks.lib.applet.p004e.j2v8.c.j.h())) {
                com.finogeeks.lib.applet.p004e.j2v8.k.i.b(method, jSONObject);
            }
            if (Intrinsics.areEqual(method, com.finogeeks.lib.applet.p004e.j2v8.c.j.d())) {
                com.finogeeks.lib.applet.p004e.j2v8.k.i.b(method, jSONObject);
            }
            Handler handler = this.p;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
            }
            Handler handler2 = this.p;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
            }
            handler.sendMessage(handler2.obtainMessage(6, str));
        }
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void a(int i2) {
        Handler handler = this.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler.post(new d(i2));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void a(String target, List<? extends Triple<String, ? extends Object, String>> tripleList, String id) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(tripleList, "tripleList");
        Intrinsics.checkParameterIsNotNull(id, "id");
        Handler handler = this.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler.post(new l(target, tripleList, id));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void a(String target, Map<String, Object> map, String encoding, String id) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(map, "map");
        Intrinsics.checkParameterIsNotNull(encoding, "encoding");
        Intrinsics.checkParameterIsNotNull(id, "id");
        Handler handler = this.p;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8ThreadHandler");
        }
        handler.post(new k(target, map, encoding, id));
    }
}
