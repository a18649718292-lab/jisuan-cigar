package com.finogeeks.lib.applet.service.j2v8;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.fragment.app.FragmentActivity;
import com.eclipsesource.v8.V8;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.p009page.view.webview.WebViewManager;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.service.j2v8.executor.J2V8AndroidExecutor;
import com.finogeeks.lib.applet.service.j2v8.executor.J2V8GameExecutor;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: J2V8AsyncEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001CB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\"\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\fJ;\u0010*\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020&0%2\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J?\u0010/\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u001e\u0010.\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0-0,2\u0006\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u00100J/\u00103\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b5\u0010\u0019J\u001f\u00108\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010\fJ\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\fR\u001a\u0010<\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/J2V8AsyncEngine;", "Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "<init>", "(Lcom/finogeeks/lib/applet/service/AppService;)V", "", "size", "", "createAudioDataBuffer", "(I)V", "releaseAudioDataBuffer", "()V", "", "target", "", "buffer", "", "isLastFrame", "injectAudioDataBuffer", "(Ljava/lang/String;[BZ)V", "destroy", "Ljava/lang/Runnable;", "task", "cancelTask", "(Ljava/lang/Runnable;)V", "createBigDataBuffer", "key", "createZipDataBuffer", "(Ljava/lang/String;I)V", "script", "uri", "Landroid/webkit/ValueCallback;", "valueCallback", "executeJavaScript", "(Ljava/lang/String;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "init", "", "", "map", w9.n, "id", "injectArrayBufferMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "Lkotlin/Triple;", "tripleList", "injectArrayBufferTriple", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "width", "height", "injectBigDataBuffer", "(Ljava/lang/String;[BII)V", "postTask", "", "delay", "postTaskDelayed", "(Ljava/lang/Runnable;J)V", "releaseBigDataBuffer", "releaseZipDataBuffer", "bridgeTag", "Ljava/lang/String;", "getBridgeTag", "()Ljava/lang/String;", "Lcom/finogeeks/lib/applet/service/j2v8/executor/IJ2V8Executor;", "v8Executor", "Lcom/finogeeks/lib/applet/service/j2v8/executor/IJ2V8Executor;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class J2V8AsyncEngine extends J2V8Engine {
    private com.finogeeks.lib.applet.service.j2v8.executor.a n;
    private final String o;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$a */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$b */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class b implements Runnable {
        final /* synthetic */ int c;

        b(int i) {
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.createAudioDataBuffer(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$c */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class c implements Runnable {
        final /* synthetic */ int c;

        c(int i) {
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$d */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class d implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ ValueCallback e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$d$a */
        /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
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

        d(String str, String str2, ValueCallback valueCallback) {
            this.c = str;
            this.d = str2;
            this.e = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.this.a(a.b);
            J2V8AsyncEngine.super.a(this.c, this.d, (ValueCallback<String>) this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$e */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class e implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ ValueCallback e;

        e(String str, String str2, ValueCallback valueCallback) {
            this.c = str;
            this.d = str2;
            this.e = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.a(this.c, this.d, (ValueCallback<String>) this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$f */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class f extends Lambda implements Function1<V8, Unit> {
        final /* synthetic */ Ref.ObjectRef c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ref.ObjectRef objectRef) {
            super(1);
            this.c = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(V8 v8) {
            Intrinsics.checkParameterIsNotNull(v8, "v8");
            J2V8AsyncEngine.this.a(v8, (String) this.c.element);
            J2V8AsyncEngine.this.a(true);
            J2V8AsyncEngine.this.a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(V8 v8) {
            a(v8);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$g */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    public static final class g extends J2V8GameExecutor {
        final /* synthetic */ f d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(J2V8AsyncEngine j2V8AsyncEngine, f fVar, FinAppHomeActivity finAppHomeActivity) {
            super(finAppHomeActivity);
            this.d = fVar;
        }

        @Override // com.finogeeks.lib.applet.service.j2v8.executor.a
        public void a(V8 v8) {
            Intrinsics.checkParameterIsNotNull(v8, "v8");
            this.d.a(v8);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$h */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    public static final class h extends J2V8AndroidExecutor {
        final /* synthetic */ f f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(J2V8AsyncEngine j2V8AsyncEngine, f fVar, Context context) {
            super(context);
            this.f = fVar;
        }

        @Override // com.finogeeks.lib.applet.service.j2v8.executor.a
        public void a(V8 v8) {
            Intrinsics.checkParameterIsNotNull(v8, "v8");
            this.f.a(v8);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$i */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class i implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        i(String str, Map map, String str2, String str3) {
            this.c = str;
            this.d = map;
            this.e = str2;
            this.f = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.a(this.c, (Map<String, Object>) this.d, this.e, this.f);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$j */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class j implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ List d;
        final /* synthetic */ String e;

        j(String str, List list, String str2) {
            this.c = str;
            this.d = list;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.a(this.c, (List<? extends Triple<String, ? extends Object, String>>) this.d, this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$k */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class k implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ byte[] d;
        final /* synthetic */ boolean e;

        k(String str, byte[] bArr, boolean z) {
            this.c = str;
            this.d = bArr;
            this.e = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.injectAudioDataBuffer(this.c, this.d, this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$l */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class l implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ byte[] d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;

        l(String str, byte[] bArr, int i, int i2) {
            this.c = str;
            this.d = bArr;
            this.e = i;
            this.f = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.a(this.c, this.d, this.e, this.f);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$m */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.releaseAudioDataBuffer();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.a$n */
    /* JADX INFO: compiled from: J2V8AsyncEngine.kt */
    static final class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            J2V8AsyncEngine.super.s();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J2V8AsyncEngine(AppService appService) {
        super(appService);
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        this.o = "J2V8AsyncEngine";
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void createAudioDataBuffer(int size) {
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new b(size));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.IJSEngine
    public void destroy() {
        super.destroy();
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a();
        a(false);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    /* JADX INFO: renamed from: getBridgeTag, reason: from getter */
    public String getS() {
        return this.o;
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void injectAudioDataBuffer(String target, byte[] buffer, boolean isLastFrame) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new k(target, buffer, isLastFrame));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void releaseAudioDataBuffer() {
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new m());
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void s() {
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new n());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void b() {
        com.finogeeks.lib.applet.service.j2v8.executor.a hVar;
        ?? userAgent = FinAppEnv.INSTANCE.getUserAgent();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = userAgent;
        if (TextUtils.isEmpty(userAgent)) {
            WebViewManager.a(k().getWebViewManager(), i(), false, 2, (Object) null);
            objectRef.element = FinAppEnv.INSTANCE.getUserAgent();
        }
        f fVar = new f(objectRef);
        if (i().isGame()) {
            FragmentActivity fragmentActivityD = d();
            if (fragmentActivityD == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
            }
            hVar = new g(this, fVar, (FinAppHomeActivity) fragmentActivityD);
        } else {
            hVar = new h(this, fVar, d());
        }
        this.n = hVar;
        hVar.start();
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine, com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void a(String script, String str, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        if (StringsKt.isBlank(script)) {
            return;
        }
        if (getH()) {
            com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
            }
            aVar.a(new d(script, str, valueCallback));
            return;
        }
        a(new e(script, str, valueCallback));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void a(int i2) {
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new c(i2));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void a(String target, byte[] buffer, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new l(target, buffer, i2, i3));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void a(String target, Map<String, Object> map, String encoding, String id) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(map, "map");
        Intrinsics.checkParameterIsNotNull(encoding, "encoding");
        Intrinsics.checkParameterIsNotNull(id, "id");
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new i(target, map, encoding, id));
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.J2V8Engine
    public void a(String target, List<? extends Triple<String, ? extends Object, String>> tripleList, String id) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(tripleList, "tripleList");
        Intrinsics.checkParameterIsNotNull(id, "id");
        com.finogeeks.lib.applet.service.j2v8.executor.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8Executor");
        }
        aVar.a(new j(target, tripleList, id));
    }
}
