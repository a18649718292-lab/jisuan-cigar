package com.finogeeks.lib.applet.p004e.client;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Process;
import android.os.RemoteException;
import android.view.View;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.g0;
import com.finogeeks.lib.applet.f.c.h0;
import com.finogeeks.lib.applet.f.c.t;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.webview.WebView;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.bt;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RemoteDebugManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020<H\u0002J\b\u0010>\u001a\u00020<H\u0002J\b\u0010?\u001a\u00020<H\u0002J\u000e\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020\u0004J\b\u0010B\u001a\u00020<H\u0002J\u000e\u0010C\u001a\u00020<2\u0006\u0010A\u001a\u00020\u0004J\u0010\u0010D\u001a\u00020<2\u0006\u0010E\u001a\u00020\u0004H\u0002J \u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0004H\u0002J\u0010\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020:H\u0002J\u0016\u0010K\u001a\u00020<2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00040MH\u0002J\n\u0010N\u001a\u0004\u0018\u00010:H\u0002J\u0010\u0010O\u001a\u00020<2\u0006\u0010P\u001a\u00020\u0004H\u0002J\u0010\u0010Q\u001a\u00020<2\u0006\u0010R\u001a\u00020\nH\u0002J\b\u0010S\u001a\u00020<H\u0002J\u0018\u0010T\u001a\u00020<2\u0006\u0010G\u001a\u00020U2\u0006\u0010V\u001a\u00020\u0004H\u0002J\u0010\u0010W\u001a\u00020<2\u0006\u0010G\u001a\u00020UH\u0002J\u000e\u0010X\u001a\u00020<2\u0006\u0010Y\u001a\u00020\u0015J0\u0010Z\u001a\u00020<2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u000105J\u0006\u0010[\u001a\u00020<J\b\u0010\\\u001a\u00020<H\u0002J\b\u0010]\u001a\u00020<H\u0002J\u0010\u0010^\u001a\u00020<2\u0006\u0010_\u001a\u00020`H\u0002J\b\u0010a\u001a\u00020<H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR#\u0010\u001f\u001a\n !*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b\"\u0010#R!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b'\u0010(R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b+\u0010(R!\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b.\u0010(R\u000e\u00100\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u000405X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/finogeeks/lib/applet/debugger/client/RemoteDebugManager;", "", "()V", "TAG", "", q2.b, "Landroid/app/Activity;", "channelId", "connectingServerSockets", "", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;", "currentDomWebViewId", "domLock", "domSocket", "exitDialog", "Landroid/app/Dialog;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "isJ2V8Debug", "", "j2v8DebuggerHandler", "Landroid/os/Handler;", "networkLock", "networkSocket", "networkSocketHasOpened", "objectMapper", "Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;", "getObjectMapper", "()Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;", "objectMapper$delegate", "Lkotlin/Lazy;", "okHttpClient", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "getOkHttpClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "okHttpClient$delegate", "pendingDomMessages", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getPendingDomMessages", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "pendingDomMessages$delegate", "pendingNetworkMessages", "getPendingNetworkMessages", "pendingNetworkMessages$delegate", "pendingRuntimeMessages", "getPendingRuntimeMessages", "pendingRuntimeMessages$delegate", "runtimeLock", "runtimeSocket", "runtimeSocketHasOpened", "serverSocket", "serverUrls", "", "started", "stethoServerSocketBound", "stethoStarted", "unixSocketFactory", "Lcom/finogeeks/lib/applet/debugger/client/UnixSocketFactory;", "closeDomSocket", "", "closeNetworkSocket", "closeRuntimeSocket", "closeServerSocket", "connectToDomSocket", "webViewId", "connectToNetworkSocket", "connectToRuntimeSocket", "connectToServerSocket", "serverUrl", "connectToSocket", "target", "pageId", "createOkHttpClientForUnixSocket", "socketFactory", "getDebugPageList", "callback", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "getUnixSocketFactory", "handleServerOnMessage", "text", "handleServerOnOpen", "webSocket", "notifyDomDocumentUpdated", "pendingMessage", "Lcom/finogeeks/lib/applet/debugger/client/RemoteDebugManager$Target;", "cdp", "sentPendingMessage", "setJ2V8DebuggerHandler", "handler", "start", "stop", "stopAndShowConnectFailureDialog", "stopAndShowDisconnectedDialog", "stopAndShowExitDialog", "resId", "", "stopAndShowIllegalArgumentDialog", "Target", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class RemoteDebugManager {
    private static Dialog A;
    private static Activity b;
    private static Host c;
    private static String d;
    private static volatile boolean e;
    private static boolean f;
    private static boolean g;
    private static Handler h;
    private static boolean i;
    private static com.finogeeks.lib.applet.p004e.client.c r;
    private static g0 t;
    private static g0 u;
    private static g0 v;
    private static g0 w;
    private static volatile boolean x;
    private static volatile boolean y;
    private static volatile String z;
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RemoteDebugManager.class), "pendingNetworkMessages", "getPendingNetworkMessages()Ljava/util/concurrent/CopyOnWriteArrayList;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RemoteDebugManager.class), "pendingRuntimeMessages", "getPendingRuntimeMessages()Ljava/util/concurrent/CopyOnWriteArrayList;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RemoteDebugManager.class), "pendingDomMessages", "getPendingDomMessages()Ljava/util/concurrent/CopyOnWriteArrayList;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RemoteDebugManager.class), "objectMapper", "getObjectMapper()Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RemoteDebugManager.class), "okHttpClient", "getOkHttpClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    public static final RemoteDebugManager B = new RemoteDebugManager();
    private static final Lazy j = LazyKt.lazy(m.b);
    private static final Lazy k = LazyKt.lazy(n.b);
    private static final Lazy l = LazyKt.lazy(l.b);
    private static final Object m = new Object();
    private static final Object n = new Object();
    private static final Object o = new Object();
    private static final Lazy p = LazyKt.lazy(j.b);
    private static final Lazy q = LazyKt.lazy(k.b);
    private static final List<g0> s = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$a */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    enum a {
        NETWORK,
        RUNTIME,
        DOM
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$b */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/finogeeks/lib/applet/debugger/client/RemoteDebugManager$connectToDomSocket$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "", "onSuccess", "", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b extends FinSimpleCallback<String> {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$b$a */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ JSONObject c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(JSONObject jSONObject) {
                super(0);
                this.c = jSONObject;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
                String str = b.this.a;
                String strOptString = this.c.optString("id");
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"id\")");
                remoteDebugManager.a("dom", str, strOptString);
            }
        }

        b(String str) {
            this.a = str;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            JSONArray jSONArray = new JSONArray(result);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(ProtocolActivity.EXTRA_TITLE) : null, this.a)) {
                    f1.a(new a(jSONObjectOptJSONObject));
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$d */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/finogeeks/lib/applet/debugger/client/RemoteDebugManager$connectToRuntimeSocket$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "", "onSuccess", "", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d extends FinSimpleCallback<String> {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$d$a */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ JSONObject c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(JSONObject jSONObject) {
                super(0);
                this.c = jSONObject;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
                String str = d.this.a;
                String strOptString = this.c.optString("id");
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"id\")");
                remoteDebugManager.a("runtime", str, strOptString);
            }
        }

        d(String str) {
            this.a = str;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            JSONArray jSONArray = new JSONArray(result);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(ProtocolActivity.EXTRA_TITLE) : null, this.a)) {
                    f1.a(new a(jSONObjectOptJSONObject));
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$e */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class e implements Runnable {
        public static final e b = new e();

        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (RemoteDebugManager.c(RemoteDebugManager.B).isEmpty()) {
                RemoteDebugManager.B.n();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$h */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    public static final class h implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ FinSimpleCallback a;

        h(FinSimpleCallback finSimpleCallback) {
            this.a = finSimpleCallback;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            FLog.e$default("RemoteDebugManager", "getDebugPageList onFailure error:" + e, null, 4, null);
            this.a.onError(0, e.toString());
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            d0 d0VarA = response.a();
            String strR = d0VarA != null ? d0VarA.r() : null;
            if (strR == null || strR.length() == 0) {
                this.a.onError(0, "json is null or empty");
            } else {
                this.a.onSuccess(strR);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$i */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class i extends Lambda implements Function0<Unit> {
        public static final i b = new i();

        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RemoteDebugManager.B.o();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$j */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class j extends Lambda implements Function0<com.finogeeks.lib.applet.p004e.h.a> {
        public static final j b = new j();

        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.p004e.h.a invoke() {
            return new com.finogeeks.lib.applet.p004e.h.a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$k */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class k extends Lambda implements Function0<x> {
        public static final k b = new k();

        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            return new x.b().d(10L, TimeUnit.SECONDS).c(10L, TimeUnit.SECONDS).a(10L, TimeUnit.SECONDS).b(20L, TimeUnit.SECONDS).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$l */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class l extends Lambda implements Function0<CopyOnWriteArrayList<String>> {
        public static final l b = new l();

        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<String> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$m */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class m extends Lambda implements Function0<CopyOnWriteArrayList<String>> {
        public static final m b = new m();

        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<String> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$n */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class n extends Lambda implements Function0<CopyOnWriteArrayList<String>> {
        public static final n b = new n();

        n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<String> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$o */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onBind"}, k = 3, mv = {1, 1, 16})
    static final class o implements com.finogeeks.lib.applet.e.j.e.a {
        public static final o a = new o();

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$o$a */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        static final class a extends Lambda implements Function0<Unit> {
            public static final a b = new a();

            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
                RemoteDebugManager.g = true;
                if (RemoteDebugManager.f(RemoteDebugManager.B)) {
                    RemoteDebugManager.B.f();
                }
            }
        }

        o() {
        }

        @Override // com.finogeeks.lib.applet.e.j.e.a
        public final void a() {
            f1.a(a.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$p */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onConfirm"}, k = 3, mv = {1, 1, 16})
    static final class p implements com.finogeeks.lib.applet.widget.e.f {
        final /* synthetic */ Host a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$p$a */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        static final class a implements Runnable {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RemoteDebugManager.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            static final class RunnableC0058a implements Runnable {

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$p$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RemoteDebugManager.kt */
                static final class C0059a extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
                    C0059a() {
                        super(1);
                    }

                    public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
                        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                        try {
                            receiver.finishRunningApplet(p.this.a.getAppId());
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
                        a(hVar);
                        return Unit.INSTANCE;
                    }
                }

                RunnableC0058a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    p.this.a.a("finishRunningApplet", new C0059a());
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                HostBase.a(p.this.a, false, 1, null);
                f1.a().postDelayed(new RunnableC0058a(), 1000L);
            }
        }

        p(Host host) {
            this.a = host;
        }

        @Override // com.finogeeks.lib.applet.widget.e.f
        public final void a(String str, boolean z) {
            f1.a().postDelayed(new a(), 250L);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$q */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    static final class q implements DialogInterface.OnDismissListener {
        public static final q b = new q();

        q() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
            RemoteDebugManager.A = null;
        }
    }

    private RemoteDebugManager() {
    }

    public static final /* synthetic */ List c(RemoteDebugManager remoteDebugManager) {
        return s;
    }

    public static final /* synthetic */ g0 e(RemoteDebugManager remoteDebugManager) {
        return t;
    }

    public static final /* synthetic */ boolean f(RemoteDebugManager remoteDebugManager) {
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.finogeeks.lib.applet.p004e.h.a g() {
        Lazy lazy = p;
        KProperty kProperty = a[3];
        return (com.finogeeks.lib.applet.p004e.h.a) lazy.getValue();
    }

    private final x h() {
        Lazy lazy = q;
        KProperty kProperty = a[4];
        return (x) lazy.getValue();
    }

    private final CopyOnWriteArrayList<String> i() {
        Lazy lazy = l;
        KProperty kProperty = a[2];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    private final CopyOnWriteArrayList<String> j() {
        Lazy lazy = j;
        KProperty kProperty = a[0];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    private final CopyOnWriteArrayList<String> k() {
        Lazy lazy = k;
        KProperty kProperty = a[1];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    private final com.finogeeks.lib.applet.p004e.client.c l() {
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        FLog.i$default("RemoteDebugManager", "notifyDomDocumentUpdated", null, 4, null);
        String string = ((JSONObject) g().a(new com.finogeeks.lib.applet.p004e.client.d.c(new com.finogeeks.lib.applet.p004e.client.d.a("dom", new com.finogeeks.lib.applet.p004e.f.i.g.b(null, "DOM.documentUpdated", null))), JSONObject.class)).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "objectMapper.convertValu…t::class.java).toString()");
        g0 g0Var = t;
        FLog.i$default("RemoteDebugManager", "sent to server:" + string + " \n" + (g0Var != null ? Boolean.valueOf(g0Var.a(string)) : null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        a(R.string.fin_applet_remote_debug_connect_failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        a(R.string.fin_applet_remote_debug_disconnected);
    }

    private final void p() {
        a(R.string.fin_applet_remote_debug_illegal_argument);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$f */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0015"}, d2 = {"com/finogeeks/lib/applet/debugger/client/RemoteDebugManager$connectToServerSocket$socket$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocketListener;", "onClosed", "", "webSocket", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;", "code", "", "reason", "", "onClosing", "onFailure", bt.aG, "", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "onMessage", "bytes", "Lcom/finogeeks/lib/applet/externallib/okio/ByteString;", "text", "onOpen", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class f extends h0 {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$f$a */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        static final class a extends Lambda implements Function0<Unit> {
            public static final a b = new a();

            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RemoteDebugManager.B.e();
                RemoteDebugManager.B.o();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$f$b */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        static final class b extends Lambda implements Function0<Unit> {
            public static final b b = new b();

            b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RemoteDebugManager.B.e();
                RemoteDebugManager.B.o();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$f$c */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ g0 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(g0 g0Var) {
                super(0);
                this.b = g0Var;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (RemoteDebugManager.e(RemoteDebugManager.B) == null) {
                    RemoteDebugManager.c(RemoteDebugManager.B).remove(this.b);
                    if (RemoteDebugManager.c(RemoteDebugManager.B).isEmpty()) {
                        RemoteDebugManager.B.n();
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(this.b, RemoteDebugManager.e(RemoteDebugManager.B))) {
                    RemoteDebugManager.B.e();
                    RemoteDebugManager.B.o();
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$f$d */
        /* JADX INFO: compiled from: RemoteDebugManager.kt */
        static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ g0 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(g0 g0Var) {
                super(0);
                this.b = g0Var;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RemoteDebugManager.B.a(this.b);
            }
        }

        f(String str) {
            this.a = str;
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, c0 response) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(response, "response");
            FLog.i$default("RemoteDebugManager", "serverSocket:" + this.a + " onOpen", null, 4, null);
            f1.a(new d(webSocket));
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void b(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.i$default("RemoteDebugManager", "serverSocket:" + this.a + " onClosing code:" + i + ", reason:" + reason, null, 4, null);
            if (i == 4000) {
                return;
            }
            f1.a(b.b);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, String text) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(text, "text");
            FLog.i$default("RemoteDebugManager", "serverSocket onMessage:" + text, null, 4, null);
            RemoteDebugManager.B.d(text);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, com.finogeeks.lib.applet.f.d.f bytes) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(bytes, "bytes");
            FLog.i$default("RemoteDebugManager", "serverSocket onMessage bytes:" + bytes, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.i$default("RemoteDebugManager", "serverSocket:" + this.a + " onClosed code:" + i + ", reason:" + reason, null, 4, null);
            if (i == 4000) {
                return;
            }
            f1.a(a.b);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, Throwable t, c0 c0Var) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.e$default("RemoteDebugManager", "serverSocket:" + this.a + " onFailure error:" + t + ", response:" + c0Var, null, 4, null);
            f1.a(new c(webSocket));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObject = new JSONObject(str);
        int iOptInt = jSONObject.optInt("type", -1);
        if (iOptInt != 0) {
            if (iOptInt != 2 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null || !Intrinsics.areEqual(jSONObjectOptJSONObject.optString("event"), "peerSocketClosed") || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) == null) {
                return;
            }
            String strOptString = jSONObjectOptJSONObject2.optString("channelId");
            String str2 = d;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelId");
            }
            if (Intrinsics.areEqual(strOptString, str2)) {
                f1.a(i.b);
                return;
            }
            return;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject4.optJSONObject("data")) == null) {
            return;
        }
        String string = jSONObjectOptJSONObject3.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "cdpJsonObject.toString()");
        String strOptString2 = jSONObjectOptJSONObject4.optString("target");
        if (strOptString2 == null) {
            return;
        }
        int iHashCode = strOptString2.hashCode();
        if (iHashCode == 99650) {
            if (strOptString2.equals("dom")) {
                String method = jSONObjectOptJSONObject3.optString("method");
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                if (StringsKt.startsWith$default(method, "Network.", false, 2, (Object) null)) {
                    return;
                }
                if (z == null) {
                    a(a.DOM, string);
                    return;
                }
                synchronized (o) {
                    RemoteDebugManager remoteDebugManager = B;
                    if (!remoteDebugManager.i().isEmpty()) {
                        remoteDebugManager.a(a.DOM);
                    }
                    g0 g0Var = w;
                    FLog.i$default("RemoteDebugManager", "write to domSocket:" + string + " \n" + (g0Var != null ? Boolean.valueOf(g0Var.a(string)) : null), null, 4, null);
                    Unit unit = Unit.INSTANCE;
                }
                return;
            }
            return;
        }
        if (iHashCode != 1550962648) {
            if (iHashCode == 1843485230 && strOptString2.equals("network")) {
                if (!x) {
                    a(a.NETWORK, string);
                    return;
                }
                synchronized (m) {
                    RemoteDebugManager remoteDebugManager2 = B;
                    if (!remoteDebugManager2.j().isEmpty()) {
                        remoteDebugManager2.a(a.NETWORK);
                    }
                    g0 g0Var2 = u;
                    FLog.i$default("RemoteDebugManager", "write to networkSocket:" + string + " \n" + (g0Var2 != null ? Boolean.valueOf(g0Var2.a(string)) : null), null, 4, null);
                    Unit unit2 = Unit.INSTANCE;
                }
                return;
            }
            return;
        }
        if (strOptString2.equals("runtime")) {
            if (i) {
                Handler handler = h;
                if (handler != null) {
                    handler.sendMessage(handler.obtainMessage(1, string));
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("data");
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("method") : null, com.finogeeks.lib.applet.p004e.j2v8.c.j.b())) {
                        handler.sendMessage(handler.obtainMessage(4, string));
                        return;
                    }
                    return;
                }
                return;
            }
            String method2 = jSONObjectOptJSONObject3.optString("method");
            Intrinsics.checkExpressionValueIsNotNull(method2, "method");
            if (StringsKt.startsWith$default(method2, "Network.", false, 2, (Object) null)) {
                return;
            }
            if (!y) {
                a(a.RUNTIME, string);
                return;
            }
            synchronized (n) {
                RemoteDebugManager remoteDebugManager3 = B;
                if (!remoteDebugManager3.k().isEmpty()) {
                    remoteDebugManager3.a(a.RUNTIME);
                }
                g0 g0Var3 = v;
                FLog.i$default("RemoteDebugManager", "write to runtimeSocket:" + string + " \n" + (g0Var3 != null ? Boolean.valueOf(g0Var3.a(string)) : null), null, 4, null);
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        g0 g0Var = t;
        if (g0Var != null) {
            g0Var.a(4000, "close");
        }
        t = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        c();
        String strA = com.finogeeks.lib.applet.p004e.j.a.a("_ide_remote");
        com.finogeeks.lib.applet.p004e.client.c cVarL = l();
        if (cVarL != null) {
            t tVarA = cVarL.a(strA, "inspector", null, null);
            FLog.i$default("RemoteDebugManager", "connectToNetworkSocket", null, 4, null);
            u = a(cVarL).a(new a0.a().a(tVarA).a(), new c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$c */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    public static final class c extends h0 {
        c() {
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, c0 response) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(response, "response");
            FLog.i$default("RemoteDebugManager", "networkSocket onOpen", null, 4, null);
            RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
            RemoteDebugManager.x = true;
            RemoteDebugManager.B.a(a.NETWORK);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void b(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.i$default("RemoteDebugManager", "networkSocket onClosing code:" + i + ", reason:" + reason, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, String text) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(text, "text");
            FLog.i$default("RemoteDebugManager", "networkSocket onMessage:" + text, null, 4, null);
            String string = ((JSONObject) RemoteDebugManager.B.g().a(new com.finogeeks.lib.applet.p004e.client.d.c(new com.finogeeks.lib.applet.p004e.client.d.a("network", new JSONObject(text))), JSONObject.class)).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "objectMapper.convertValu…t::class.java).toString()");
            g0 g0VarE = RemoteDebugManager.e(RemoteDebugManager.B);
            FLog.i$default("RemoteDebugManager", "sent to server:" + string + " \n" + (g0VarE != null ? Boolean.valueOf(g0VarE.a(string)) : null), null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, com.finogeeks.lib.applet.f.d.f bytes) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(bytes, "bytes");
            FLog.i$default("RemoteDebugManager", "networkSocket onMessage bytes:" + bytes, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.i$default("RemoteDebugManager", "networkSocket onClosed code:" + i + ", reason:" + reason, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, Throwable t, c0 c0Var) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.e$default("RemoteDebugManager", "networkSocket onFailure error:" + t + ", response:" + c0Var, null, 4, null);
        }
    }

    private final void c(String str) {
        if (e) {
            e();
            FLog.i$default("RemoteDebugManager", "connectToServerSocket url:" + str, null, 4, null);
            try {
                a0 a0VarA = new a0.a().b(str).a();
                Intrinsics.checkExpressionValueIsNotNull(a0VarA, "Request.Builder()\n      …\n                .build()");
                g0 socket = h().a(a0VarA, new f(str));
                List<g0> list = s;
                Intrinsics.checkExpressionValueIsNotNull(socket, "socket");
                list.add(socket);
            } catch (Exception e2) {
                e2.printStackTrace();
                FLog.e$default("RemoteDebugManager", "connectToServerSocket error:" + e2, null, 4, null);
                f1.a().post(e.b);
            }
        }
    }

    public final void b(String webViewId) {
        Intrinsics.checkParameterIsNotNull(webViewId, "webViewId");
        if (e) {
            d();
            a(new d(webViewId));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.d.a$g */
    /* JADX INFO: compiled from: RemoteDebugManager.kt */
    public static final class g extends h0 {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        g(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, c0 response) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(response, "response");
            FLog.i$default("RemoteDebugManager", this.a + " onOpen", null, 4, null);
            if (Intrinsics.areEqual(this.b, "runtime")) {
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
                RemoteDebugManager.y = true;
                RemoteDebugManager.B.a(a.RUNTIME);
            } else {
                RemoteDebugManager remoteDebugManager2 = RemoteDebugManager.B;
                RemoteDebugManager.z = this.c;
                RemoteDebugManager.B.a(a.DOM);
                RemoteDebugManager.B.m();
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void b(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.i$default("RemoteDebugManager", this.a + " onClosing code:" + i + ", reason:" + reason, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, String text) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(text, "text");
            FLog.i$default("RemoteDebugManager", this.a + " onMessage:" + text, null, 4, null);
            JSONObject jSONObject = new JSONObject(text);
            String method = jSONObject.optString("method");
            Intrinsics.checkExpressionValueIsNotNull(method, "method");
            if (StringsKt.startsWith$default(method, "Network.", false, 2, (Object) null)) {
                return;
            }
            String string = ((JSONObject) RemoteDebugManager.B.g().a(new com.finogeeks.lib.applet.p004e.client.d.c(new com.finogeeks.lib.applet.p004e.client.d.a(this.b, jSONObject)), JSONObject.class)).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "objectMapper.convertValu…              .toString()");
            g0 g0VarE = RemoteDebugManager.e(RemoteDebugManager.B);
            FLog.i$default("RemoteDebugManager", "sent to server:" + string + " \n" + (g0VarE != null ? Boolean.valueOf(g0VarE.a(string)) : null), null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, com.finogeeks.lib.applet.f.d.f bytes) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(bytes, "bytes");
            FLog.i$default("RemoteDebugManager", this.a + " onMessage bytes:" + bytes, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            FLog.i$default("RemoteDebugManager", this.a + " onClosed code:" + i + ", reason:" + reason, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, Throwable t, c0 c0Var) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(t, "t");
            if (t instanceof EOFException) {
                FLog.i$default("RemoteDebugManager", this.a + " onFailure(EOF close)", null, 4, null);
                return;
            }
            FLog.e$default("RemoteDebugManager", this.a + " onFailure error:" + t + ", response:" + c0Var, null, 4, null);
        }
    }

    private final x a(com.finogeeks.lib.applet.p004e.client.c cVar) {
        x xVarA = new x.b().a((SocketFactory) cVar).a((com.finogeeks.lib.applet.f.c.o) cVar).a(Proxy.NO_PROXY).a();
        Intrinsics.checkExpressionValueIsNotNull(xVarA, "OkHttpClient.Builder()\n …OXY)\n            .build()");
        return xVarA;
    }

    private final void b() {
        g0 g0Var = w;
        if (g0Var != null) {
            g0Var.a(4000, "close");
        }
        w = null;
    }

    public final void a(Activity activity, Host host, String str, List<String> list) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(host, "host");
        b = activity;
        c = host;
        if (str == null) {
            FLog.e$default("RemoteDebugManager", "channelId is null!", null, 4, null);
            p();
            return;
        }
        if (list == null || list.isEmpty()) {
            FLog.e$default("RemoteDebugManager", "serverUrls is null or empty!", null, 4, null);
            p();
            return;
        }
        e = true;
        j().clear();
        k().clear();
        i().clear();
        i = false;
        d = str;
        r = new com.finogeeks.lib.applet.p004e.client.c();
        if (!f) {
            WebView.INSTANCE.a(true);
            com.finogeeks.lib.applet.p004e.a.a(activity.getApplicationContext(), o.a);
            f = true;
        }
        if (g && u == null) {
            f();
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            B.c((String) it.next());
        }
    }

    private final void c() {
        x = false;
        g0 g0Var = u;
        if (g0Var != null) {
            g0Var.a(4000, "close");
        }
        u = null;
    }

    private final void d() {
        y = false;
        g0 g0Var = v;
        if (g0Var != null) {
            g0Var.a(4000, "close");
        }
        v = null;
    }

    public final void a(Handler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        i = true;
        h = handler;
    }

    public final void a() {
        RemoteDebugManager remoteDebugManager;
        if (e) {
            Dialog dialog = A;
            if (dialog != null) {
                dialog.dismiss();
            }
            A = null;
            b = null;
            c = null;
            r = null;
            for (g0 g0Var : s) {
                FLog.i$default("RemoteDebugManager", "close connecting serverSocket:" + g0Var.a().g(), null, 4, null);
                g0Var.a(4000, "close connecting serverSocket");
            }
            s.clear();
            e();
            c();
            b();
            d();
            Handler handler = h;
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(5));
            }
            h = null;
            com.finogeeks.lib.applet.p004e.j2v8.k.i.d();
            z = null;
            synchronized (m) {
                remoteDebugManager = B;
                remoteDebugManager.j().clear();
                Unit unit = Unit.INSTANCE;
            }
            synchronized (n) {
                remoteDebugManager.k().clear();
                Unit unit2 = Unit.INSTANCE;
            }
            synchronized (o) {
                remoteDebugManager.i().clear();
                Unit unit3 = Unit.INSTANCE;
            }
            e = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(g0 g0Var) {
        if (t != null) {
            return;
        }
        for (g0 g0Var2 : s) {
            if (!Intrinsics.areEqual(g0Var2, g0Var)) {
                FLog.i$default("RemoteDebugManager", "close connecting serverSocket:" + g0Var2.a().g(), null, 4, null);
                g0Var2.a(4000, "close connecting serverSocket");
            }
        }
        s.clear();
        com.finogeeks.lib.applet.p004e.client.e.a aVar = com.finogeeks.lib.applet.p004e.client.e.a.a;
        String str = d;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelId");
        }
        String strA = aVar.a(str);
        boolean zA = g0Var.a(strA);
        FLog.i$default("RemoteDebugManager", "serverSocket send:" + strA + " \n" + zA, null, 4, null);
        if (zA) {
            t = g0Var;
            Handler handler = h;
            if (handler != null) {
                com.finogeeks.lib.applet.p004e.j2v8.k.i.a(g0Var);
                handler.sendMessage(handler.obtainMessage(3));
                return;
            }
            return;
        }
        n();
    }

    private final void a(FinSimpleCallback<String> finSimpleCallback) {
        String str = "webview_devtools_remote_" + Process.myPid();
        com.finogeeks.lib.applet.p004e.client.c cVarL = l();
        if (cVarL != null) {
            a(cVarL).a(new a0.a().a(cVarL.a(str, "json", null, null)).a("Host", "").a()).a(new h(finSimpleCallback));
        }
    }

    public final void a(String webViewId) {
        Intrinsics.checkParameterIsNotNull(webViewId, "webViewId");
        if (e && !Intrinsics.areEqual(webViewId, z)) {
            b();
            a(new b(webViewId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3) {
        if (e) {
            String str4 = Intrinsics.areEqual(str, "runtime") ? "runtimeSocket" : "domSocket";
            String str5 = "webview_devtools_remote_" + Process.myPid();
            com.finogeeks.lib.applet.p004e.client.c cVarL = l();
            if (cVarL != null) {
                t tVarA = cVarL.a(str5, "devtools", "page", str3);
                FLog.i$default("RemoteDebugManager", "connectToSocket(" + str + ") pageId=" + str3, null, 4, null);
                g0 g0VarA = a(cVarL).a(new a0.a().a(tVarA).a(), new g(str4, str, str2));
                if (Intrinsics.areEqual(str, "runtime")) {
                    v = g0VarA;
                } else {
                    w = g0VarA;
                }
            }
        }
    }

    private final void a(a aVar, String str) {
        int i2 = com.finogeeks.lib.applet.p004e.client.b.a[aVar.ordinal()];
        if (i2 == 1) {
            synchronized (m) {
                FLog.i$default("RemoteDebugManager", "pending network message:" + str, null, 4, null);
                B.j().add(str);
            }
            return;
        }
        if (i2 != 2) {
            synchronized (o) {
                FLog.i$default("RemoteDebugManager", "pending dom message:" + str, null, 4, null);
                B.i().add(str);
            }
            return;
        }
        synchronized (n) {
            FLog.i$default("RemoteDebugManager", "pending runtime message:" + str, null, 4, null);
            B.k().add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(a aVar) {
        int i2 = com.finogeeks.lib.applet.p004e.client.b.b[aVar.ordinal()];
        if (i2 == 1) {
            synchronized (m) {
                for (String str : B.j()) {
                    g0 g0Var = u;
                    FLog.i$default("RemoteDebugManager", "write pending to networkSocket:" + str + " \n" + (g0Var != null ? Boolean.valueOf(g0Var.a(str)) : null), null, 4, null);
                }
                B.j().clear();
                Unit unit = Unit.INSTANCE;
            }
            return;
        }
        if (i2 != 2) {
            synchronized (o) {
                for (String str2 : B.i()) {
                    g0 g0Var2 = w;
                    FLog.i$default("RemoteDebugManager", "write pending to domSocket:" + str2 + " \n" + (g0Var2 != null ? Boolean.valueOf(g0Var2.a(str2)) : null), null, 4, null);
                }
                B.i().clear();
                Unit unit2 = Unit.INSTANCE;
            }
            return;
        }
        synchronized (n) {
            for (String str3 : B.k()) {
                g0 g0Var3 = v;
                FLog.i$default("RemoteDebugManager", "write pending to runtimeSocket:" + str3 + " \n" + (g0Var3 != null ? Boolean.valueOf(g0Var3.a(str3)) : null), null, 4, null);
            }
            B.k().clear();
            Unit unit3 = Unit.INSTANCE;
        }
    }

    private final void a(int i2) {
        Host host;
        Activity activity = b;
        if (activity == null || (host = c) == null) {
            return;
        }
        Dialog dialog = A;
        if (Intrinsics.areEqual((Object) (dialog != null ? Boolean.valueOf(dialog.isShowing()) : null), (Object) true)) {
            return;
        }
        a();
        String string = activity.getString(R.string.fin_applet_remote_debug_confirm_exit);
        Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…emote_debug_confirm_exit)");
        String strB = u.b(string, FinAppEnv.INSTANCE.getFinAppConfig().getAppletText());
        com.finogeeks.lib.applet.widget.e eVar = new com.finogeeks.lib.applet.widget.e(activity);
        A = eVar;
        eVar.a(Integer.MAX_VALUE);
        eVar.setTitle(i2);
        eVar.a(strB);
        eVar.a(R.string.fin_applet_confirm, new p(host));
        eVar.a(R.string.fin_applet_cancel, (View.OnClickListener) null);
        eVar.setOnDismissListener(q.b);
        eVar.setCancelable(false);
        eVar.show();
    }
}
