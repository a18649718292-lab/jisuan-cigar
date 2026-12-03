package com.finogeeks.lib.applet.api.network;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.p009page.view.webview.FinAppletUserAgent;
import com.finogeeks.lib.applet.sdk.api.DelegateResult;
import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler;
import com.finogeeks.lib.applet.sdk.api.NetWorkAPI;
import com.finogeeks.lib.applet.utils.OkHttpUtil;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.k0;
import com.finogeeks.lib.applet.utils.l;
import com.finogeeks.lib.applet.utils.m;
import com.finogeeks.lib.applet.utils.m0;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RequestModuleHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001LB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010 \u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J}\u0010-\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u00132\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160&0%2\b\u0010(\u001a\u0004\u0018\u00010\u00162\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010%2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u000e¢\u0006\u0004\b1\u00102J1\u00105\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010BR#\u0010G\u001a\n C*\u0004\u0018\u000109098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010FR \u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/RequestModuleHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;", "requestHandler", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "delegateRequest", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;Lcom/finogeeks/lib/applet/client/FinAppInfo;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lorg/json/JSONArray;", "nativeBuffers", "", "getNativeBuffers", "(Lorg/json/JSONArray;)[B", "", "event", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "getRequestDelegate", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/client/FinAppConfig;)Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;", "taskId", "chunked", "", "isComplete", "handleChunkResponse", "(Ljava/lang/String;[BZ)V", "", "statusCode", "bytes", "", "", "headers", "responseType", Scopes.PROFILE, "enableChunked", "Ljava/nio/charset/Charset;", "decodeCharset", "handleResponse", "(I[BLjava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZLjava/nio/charset/Charset;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onAbort", "(Ljava/lang/String;)V", "onDestroy", "()V", "Ljavax/net/SocketFactory;", "skt", FLogCommonTag.REQUEST, "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;Ljavax/net/SocketFactory;)V", "", "timeout", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "timeOutConfig", "(J)Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "getHandler", "()Landroid/os/Handler;", "handler", "Lcom/finogeeks/lib/applet/main/host/Host;", "kotlin.jvm.PlatformType", "okHttpClient$delegate", "getOkHttpClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "okHttpClient", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "requests", "Ljava/util/concurrent/ConcurrentHashMap;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class RequestModuleHandler {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RequestModuleHandler.class), "okHttpClient", "getOkHttpClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RequestModuleHandler.class), "handler", "getHandler()Landroid/os/Handler;"))};
    public static final a f = new a(null);
    private final Lazy a;
    private final Lazy b;
    private final ConcurrentHashMap<String, com.finogeeks.lib.applet.f.c.e> c;
    private final Host d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$a */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    public static final class a {
        private a() {
        }

        private final String a() {
            return "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.BRAND + ' ' + Build.MODEL + ") AppleWebKit/537.36 (KHTML, like Gecko) Mobile/15A372 Chrome/67.0.3396.99 Safari/537.36";
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return FinAppletUserAgent.a.b(context, a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$b */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    public static final class b implements IAppletNetWorkRequestHandler.ResultDispatchCallback {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean e;

        b(ICallback iCallback, String str, String str2, boolean z) {
            this.b = iCallback;
            this.c = str;
            this.d = str2;
            this.e = z;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler.ResultDispatchCallback
        public void dispatchResult(DelegateResult delegateResult, int i, String str, Map<String, ? extends List<String>> map, String str2) {
            byte[] bytes;
            Intrinsics.checkParameterIsNotNull(delegateResult, "delegateResult");
            if (delegateResult != DelegateResult.SUCCESS) {
                ICallback iCallback = this.b;
                if (str2 == null) {
                    str2 = "";
                }
                CallbackHandlerKt.fail(iCallback, str2);
                return;
            }
            RequestModuleHandler requestModuleHandler = RequestModuleHandler.this;
            if (str != null) {
                Charset charset = Charsets.UTF_8;
                if (str == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                bytes = str.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            } else {
                bytes = null;
            }
            byte[] bArr = bytes;
            if (map == null) {
                map = MapsKt.emptyMap();
            }
            requestModuleHandler.a(i, bArr, map, this.c, null, this.d, this.e, Charsets.UTF_8, this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$c */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    public static final class c implements IAppletNetWorkRequestHandler.ChunkedDispatchCallback {
        final /* synthetic */ String b;

        c(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler.ChunkedDispatchCallback
        public void dispatchChunked(byte[] bArr, boolean z) throws JSONException {
            RequestModuleHandler requestModuleHandler = RequestModuleHandler.this;
            String taskId = this.b;
            Intrinsics.checkExpressionValueIsNotNull(taskId, "taskId");
            requestModuleHandler.a(taskId, bArr, z);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$d */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    static final class d implements Runnable {
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ JSONObject e;
        final /* synthetic */ JSONArray f;

        d(int i, String str, JSONObject jSONObject, JSONArray jSONArray) {
            this.c = i;
            this.d = str;
            this.e = jSONObject;
            this.f = jSONArray;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string = new JSONObject().put("statusCode", this.c).put("taskId", this.d).put("header", this.e).put("cookies", this.f).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …              .toString()");
            RequestModuleHandler.this.d.sendToServiceJSBridge("onTaskHeadersReceived", string, 0, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$e */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    static final class e implements Runnable {
        final /* synthetic */ ICallback b;
        final /* synthetic */ JSONObject c;

        e(ICallback iCallback, JSONObject jSONObject) {
            this.b = iCallback;
            this.c = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.onSuccess(this.c);
            FLog.d$default("RequestModuleHandler", "request onResponse : " + this.c, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$f */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    static final class f implements Runnable {
        final /* synthetic */ JSONException b;
        final /* synthetic */ ICallback c;

        f(JSONException jSONException, ICallback iCallback) {
            this.b = jSONException;
            this.c = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FLog.e$default("RequestModuleHandler", "request onResponse : " + this.b, null, 4, null);
            this.c.onFail();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$g */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    static final class g extends Lambda implements Function0<Handler> {
        public static final g b = new g();

        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$h */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    static final class h extends Lambda implements Function0<x> {
        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            FinAppConfig finAppConfig = RequestModuleHandler.this.d.getFinAppConfig();
            x.b bVarB = RequestModuleHandler.this.d.v().getOkHttpUtil().a().t().a(60000L, TimeUnit.MILLISECONDS).c(60000L, TimeUnit.MILLISECONDS).d(60000L, TimeUnit.MILLISECONDS).b(new com.finogeeks.lib.applet.p004e.b());
            Intrinsics.checkExpressionValueIsNotNull(bVarB, "host.finContext.okHttpUt…ptor(StethoInterceptor())");
            x.b bVarA = m0.a(bVarB, finAppConfig, NetWorkAPI.Request);
            if (finAppConfig.isIgnoreWebviewCertAuth()) {
                t.a(bVarA);
            }
            return bVarA.a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$i */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    static final class i implements u {
        final /* synthetic */ s a;

        i(RequestModuleHandler requestModuleHandler, SocketFactory socketFactory, s sVar, boolean z, String str, boolean z2, Ref.ObjectRef objectRef) {
            this.a = sVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.u
        public final c0 a(u.a aVar) {
            a0.a aVarF = aVar.a().f();
            String strA = this.a.a("Cookie");
            if (strA == null) {
                Intrinsics.throwNpe();
            }
            return aVar.a(aVarF.b("Cookie", strA).a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$j */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    public static final class j implements l {
        final /* synthetic */ String b;

        j(SocketFactory socketFactory, s sVar, boolean z, String str, boolean z2, Ref.ObjectRef objectRef) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.utils.l
        public void a(byte[] bArr, long j, boolean z) throws JSONException {
            RequestModuleHandler requestModuleHandler = RequestModuleHandler.this;
            String taskId = this.b;
            Intrinsics.checkExpressionValueIsNotNull(taskId, "taskId");
            requestModuleHandler.a(taskId, bArr, z);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$k */
    /* JADX INFO: compiled from: RequestModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/network/RequestModuleHandler$request$callbackNetWork$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class k implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ Ref.ObjectRef g;
        final /* synthetic */ JSONObject h;
        final /* synthetic */ String i;
        final /* synthetic */ boolean j;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$k$a */
        /* JADX INFO: compiled from: RequestModuleHandler.kt */
        static final class a implements Runnable {
            final /* synthetic */ IOException c;
            final /* synthetic */ com.finogeeks.lib.applet.f.c.e d;

            a(IOException iOException, com.finogeeks.lib.applet.f.c.e eVar) {
                this.c = iOException;
                this.d = eVar;
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.c instanceof UnknownHostException) {
                    CallbackHandlerKt.unknownHost(k.this.b, "request:fail");
                } else if (this.d.b()) {
                    CallbackHandlerKt.fail(k.this.b, "abort");
                } else {
                    IOException iOException = this.c;
                    if (iOException instanceof SocketTimeoutException) {
                        CallbackHandlerKt.fail(k.this.b, "time out");
                    } else if (iOException instanceof SSLPeerUnverifiedException) {
                        k kVar = k.this;
                        kVar.b.onFail(CallbackHandlerKt.apiFail(kVar.c, iOException));
                    } else {
                        ICallback iCallback = k.this.b;
                        String localizedMessage = iOException.getLocalizedMessage();
                        if (localizedMessage == null) {
                            localizedMessage = "";
                        }
                        CallbackHandlerKt.fail(iCallback, localizedMessage);
                    }
                }
                FLog.e$default("RequestModuleHandler", "request onFailure : " + this.c.getLocalizedMessage(), null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.m$k$b */
        /* JADX INFO: compiled from: RequestModuleHandler.kt */
        static final class b implements Runnable {
            final /* synthetic */ Exception c;

            b(Exception exc) {
                this.c = exc;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ICallback iCallback = k.this.b;
                String localizedMessage = this.c.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "";
                }
                CallbackHandlerKt.fail(iCallback, localizedMessage);
            }
        }

        k(ICallback iCallback, String str, String str2, String str3, boolean z, Ref.ObjectRef objectRef, JSONObject jSONObject, String str4, boolean z2) {
            this.b = iCallback;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = z;
            this.g = objectRef;
            this.h = jSONObject;
            this.i = str4;
            this.j = z2;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            RequestModuleHandler.this.b().post(new a(e, call));
            RequestModuleHandler.this.c.remove(this.d);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0063  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
            Charset charsetA;
            String strR;
            byte[] bytes;
            byte[] bArr;
            com.finogeeks.lib.applet.api.network.f fVar;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            FLog.d$default("RequestModuleHandler", "onResponse start", null, 4, null);
            try {
                int iD = response.d();
                d0 d0VarA = response.a();
                v vVarE = d0VarA != null ? d0VarA.e() : null;
                if (vVarE == null || (charsetA = vVarE.a(Charsets.UTF_8)) == null) {
                    charsetA = Charsets.UTF_8;
                }
                Intrinsics.checkExpressionValueIsNotNull(charsetA, "contentType?.charset(Cha….UTF_8) ?: Charsets.UTF_8");
                if (Intrinsics.areEqual(this.e, "arraybuffer")) {
                    if (d0VarA != null) {
                        bytes = d0VarA.b();
                        bArr = bytes;
                    } else {
                        bArr = null;
                    }
                } else if (d0VarA == null || (strR = d0VarA.r()) == null) {
                    bArr = null;
                } else {
                    if (strR == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    bytes = strR.getBytes(charsetA);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                    bArr = bytes;
                }
                NetWorkConfig netWorkConfig = NetWorkConfig.a;
                s sVarQ = response.q();
                Intrinsics.checkExpressionValueIsNotNull(sVarQ, "response.headers()");
                RequestModuleHandler.this.a(iD, bArr, netWorkConfig.a(sVarQ), this.e, (!this.f || (fVar = (com.finogeeks.lib.applet.api.network.f) this.g.element) == null) ? null : fVar.a(RequestModuleHandler.this.d.getL()), this.i, this.j, this.h.optBoolean("requestCharsetDecode", false) ? charsetA : Charsets.UTF_8, this.b);
            } catch (Exception e) {
                FLog.e$default("RequestModuleHandler", "onResponse : " + e.getLocalizedMessage(), null, 4, null);
                RequestModuleHandler.this.b().post(new b(e));
            }
            RequestModuleHandler.this.c.remove(this.d);
        }
    }

    public RequestModuleHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.d = host;
        this.a = LazyKt.lazy(new h());
        this.b = LazyKt.lazy(g.b);
        this.c = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler b() {
        Lazy lazy = this.b;
        KProperty kProperty = e[1];
        return (Handler) lazy.getValue();
    }

    private final x c() {
        Lazy lazy = this.a;
        KProperty kProperty = e[0];
        return (x) lazy.getValue();
    }

    public static /* synthetic */ void a(RequestModuleHandler requestModuleHandler, String str, JSONObject jSONObject, ICallback iCallback, SocketFactory socketFactory, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            socketFactory = null;
        }
        requestModuleHandler.a(str, jSONObject, iCallback, socketFactory);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0150 A[Catch: Exception -> 0x028d, TryCatch #0 {Exception -> 0x028d, blocks: (B:3:0x001d, B:7:0x003d, B:8:0x0047, B:10:0x004b, B:12:0x005d, B:14:0x0061, B:16:0x006b, B:18:0x006f, B:20:0x00a7, B:21:0x00aa, B:25:0x00b5, B:27:0x00c5, B:29:0x00cb, B:30:0x00ce, B:32:0x0106, B:33:0x010d, B:38:0x011b, B:40:0x0121, B:65:0x018c, B:67:0x0196, B:69:0x019c, B:70:0x019f, B:72:0x01a4, B:82:0x01be, B:42:0x012d, B:44:0x013b, B:46:0x0141, B:48:0x0147, B:52:0x0150, B:57:0x015c, B:61:0x0178, B:63:0x0185, B:64:0x0189, B:58:0x016a, B:59:0x0171, B:55:0x0158, B:60:0x0172, B:24:0x00b1), top: B:130:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0157  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158 A[Catch: Exception -> 0x028d, TryCatch #0 {Exception -> 0x028d, blocks: (B:3:0x001d, B:7:0x003d, B:8:0x0047, B:10:0x004b, B:12:0x005d, B:14:0x0061, B:16:0x006b, B:18:0x006f, B:20:0x00a7, B:21:0x00aa, B:25:0x00b5, B:27:0x00c5, B:29:0x00cb, B:30:0x00ce, B:32:0x0106, B:33:0x010d, B:38:0x011b, B:40:0x0121, B:65:0x018c, B:67:0x0196, B:69:0x019c, B:70:0x019f, B:72:0x01a4, B:82:0x01be, B:42:0x012d, B:44:0x013b, B:46:0x0141, B:48:0x0147, B:52:0x0150, B:57:0x015c, B:61:0x0178, B:63:0x0185, B:64:0x0189, B:58:0x016a, B:59:0x0171, B:55:0x0158, B:60:0x0172, B:24:0x00b1), top: B:130:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:57:0x015c A[Catch: Exception -> 0x028d, TryCatch #0 {Exception -> 0x028d, blocks: (B:3:0x001d, B:7:0x003d, B:8:0x0047, B:10:0x004b, B:12:0x005d, B:14:0x0061, B:16:0x006b, B:18:0x006f, B:20:0x00a7, B:21:0x00aa, B:25:0x00b5, B:27:0x00c5, B:29:0x00cb, B:30:0x00ce, B:32:0x0106, B:33:0x010d, B:38:0x011b, B:40:0x0121, B:65:0x018c, B:67:0x0196, B:69:0x019c, B:70:0x019f, B:72:0x01a4, B:82:0x01be, B:42:0x012d, B:44:0x013b, B:46:0x0141, B:48:0x0147, B:52:0x0150, B:57:0x015c, B:61:0x0178, B:63:0x0185, B:64:0x0189, B:58:0x016a, B:59:0x0171, B:55:0x0158, B:60:0x0172, B:24:0x00b1), top: B:130:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:58:0x016a A[Catch: Exception -> 0x028d, TryCatch #0 {Exception -> 0x028d, blocks: (B:3:0x001d, B:7:0x003d, B:8:0x0047, B:10:0x004b, B:12:0x005d, B:14:0x0061, B:16:0x006b, B:18:0x006f, B:20:0x00a7, B:21:0x00aa, B:25:0x00b5, B:27:0x00c5, B:29:0x00cb, B:30:0x00ce, B:32:0x0106, B:33:0x010d, B:38:0x011b, B:40:0x0121, B:65:0x018c, B:67:0x0196, B:69:0x019c, B:70:0x019f, B:72:0x01a4, B:82:0x01be, B:42:0x012d, B:44:0x013b, B:46:0x0141, B:48:0x0147, B:52:0x0150, B:57:0x015c, B:61:0x0178, B:63:0x0185, B:64:0x0189, B:58:0x016a, B:59:0x0171, B:55:0x0158, B:60:0x0172, B:24:0x00b1), top: B:130:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0172 A[Catch: Exception -> 0x028d, TryCatch #0 {Exception -> 0x028d, blocks: (B:3:0x001d, B:7:0x003d, B:8:0x0047, B:10:0x004b, B:12:0x005d, B:14:0x0061, B:16:0x006b, B:18:0x006f, B:20:0x00a7, B:21:0x00aa, B:25:0x00b5, B:27:0x00c5, B:29:0x00cb, B:30:0x00ce, B:32:0x0106, B:33:0x010d, B:38:0x011b, B:40:0x0121, B:65:0x018c, B:67:0x0196, B:69:0x019c, B:70:0x019f, B:72:0x01a4, B:82:0x01be, B:42:0x012d, B:44:0x013b, B:46:0x0141, B:48:0x0147, B:52:0x0150, B:57:0x015c, B:61:0x0178, B:63:0x0185, B:64:0x0189, B:58:0x016a, B:59:0x0171, B:55:0x0158, B:60:0x0172, B:24:0x00b1), top: B:130:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0185 A[Catch: Exception -> 0x028d, TryCatch #0 {Exception -> 0x028d, blocks: (B:3:0x001d, B:7:0x003d, B:8:0x0047, B:10:0x004b, B:12:0x005d, B:14:0x0061, B:16:0x006b, B:18:0x006f, B:20:0x00a7, B:21:0x00aa, B:25:0x00b5, B:27:0x00c5, B:29:0x00cb, B:30:0x00ce, B:32:0x0106, B:33:0x010d, B:38:0x011b, B:40:0x0121, B:65:0x018c, B:67:0x0196, B:69:0x019c, B:70:0x019f, B:72:0x01a4, B:82:0x01be, B:42:0x012d, B:44:0x013b, B:46:0x0141, B:48:0x0147, B:52:0x0150, B:57:0x015c, B:61:0x0178, B:63:0x0185, B:64:0x0189, B:58:0x016a, B:59:0x0171, B:55:0x0158, B:60:0x0172, B:24:0x00b1), top: B:130:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0189 A[Catch: Exception -> 0x028d, TryCatch #0 {Exception -> 0x028d, blocks: (B:3:0x001d, B:7:0x003d, B:8:0x0047, B:10:0x004b, B:12:0x005d, B:14:0x0061, B:16:0x006b, B:18:0x006f, B:20:0x00a7, B:21:0x00aa, B:25:0x00b5, B:27:0x00c5, B:29:0x00cb, B:30:0x00ce, B:32:0x0106, B:33:0x010d, B:38:0x011b, B:40:0x0121, B:65:0x018c, B:67:0x0196, B:69:0x019c, B:70:0x019f, B:72:0x01a4, B:82:0x01be, B:42:0x012d, B:44:0x013b, B:46:0x0141, B:48:0x0147, B:52:0x0150, B:57:0x015c, B:61:0x0178, B:63:0x0185, B:64:0x0189, B:58:0x016a, B:59:0x0171, B:55:0x0158, B:60:0x0172, B:24:0x00b1), top: B:130:0x001d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, com.finogeeks.lib.applet.api.t.f] */
    public final void a(String event, JSONObject param, ICallback callback, SocketFactory socketFactory) {
        v vVarB;
        Charset charsetA;
        b0 b0VarA;
        a0.a aVarB;
        x.b bVarT;
        Ref.ObjectRef objectRef;
        x xVarA;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        try {
            FinAppConfig finAppConfig = this.d.getFinAppConfig();
            FinAppInfo c2 = this.d.getC();
            byte[] bArrA = a(param.optJSONArray("__nativeBuffers__"));
            IAppletNetWorkRequestHandler iAppletNetWorkRequestHandlerA = a(event, finAppConfig);
            if (iAppletNetWorkRequestHandlerA != null) {
                if (bArrA != null) {
                    param.put("arrayBufferData", new String(bArrA, Charsets.UTF_8));
                }
                a(iAppletNetWorkRequestHandlerA, c2, param, callback);
                return;
            }
            String strOptString = param.optString(ImagesContract.URL);
            DomainChecker domainChecker = this.d.v().getDomainChecker();
            if (domainChecker == null) {
                callback.onFail();
                return;
            }
            com.finogeeks.lib.applet.i.domain.b bVarC = domainChecker.c(strOptString);
            if (!bVarC.b()) {
                CallbackHandlerKt.illegalDomain(callback, event, bVarC);
                return;
            }
            JSONObject jSONObjectOptJSONObject = param.optJSONObject("header");
            String dataStr = param.optString("data");
            String strOptString2 = param.optString("responseType");
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("User-Agent", f.a(this.d.getL())));
            Map<String, String> mapA = OkHttpUtil.d.a(jSONObjectOptJSONObject);
            if (m.a(mapA, "User-Agent")) {
                mapMutableMapOf.remove("User-Agent");
            }
            Map<String, String> header = finAppConfig.getHeader();
            if (header == null) {
                header = MapsKt.emptyMap();
            }
            mapMutableMapOf.putAll(header);
            mapMutableMapOf.putAll(mapA);
            String strA = RefererUtil.a(c2);
            if (!m.a(mapMutableMapOf, "Referer") && strA.length() > 0) {
                mapMutableMapOf.put("Referer", strA);
            }
            s sVarA = s.a((Map<String, String>) mapMutableMapOf);
            a0.a aVarA = new a0.a().a(sVarA);
            String strOptString3 = param.optString("method");
            String strOptString4 = param.optString("taskId");
            long jOptLong = param.optLong("timeout");
            boolean zOptBoolean = param.optBoolean("enableChunked");
            boolean zOptBoolean2 = param.optBoolean("enableProfile", true);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = null;
            if (zOptBoolean2) {
                objectRef2.element = new com.finogeeks.lib.applet.api.network.f();
            }
            String str = TextUtils.isEmpty(strOptString3) ? "GET" : strOptString3;
            if (Intrinsics.areEqual("GET", str)) {
                aVarA.b(strOptString).b();
                objectRef2 = objectRef2;
            } else {
                String strOptString5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("content-type", "application/json") : null;
                if (TextUtils.isEmpty(strOptString5)) {
                    vVarB = null;
                } else {
                    vVarB = v.b(strOptString5);
                    charsetA = vVarB != null ? vVarB.a() : null;
                    if (bArrA == null) {
                        Intrinsics.checkExpressionValueIsNotNull(dataStr, "dataStr");
                        if (charsetA != null) {
                            charsetA = Charsets.UTF_8;
                        }
                        if (dataStr != null) {
                            byte[] bytes = dataStr.getBytes(charsetA);
                            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                            b0VarA = b0.a(vVarB, bytes);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    } else {
                        b0VarA = b0.a((v) null, bArrA);
                    }
                    aVarB = aVarA.b(strOptString);
                    if (StringsKt.equals(str, "head", true)) {
                        aVarB.c();
                    } else {
                        aVarB.a(str, b0VarA);
                    }
                }
                if (bArrA == null) {
                    Intrinsics.checkExpressionValueIsNotNull(dataStr, "dataStr");
                    if (charsetA != null) {
                        charsetA = Charsets.UTF_8;
                    }
                    if (dataStr != null) {
                        byte[] bytes2 = dataStr.getBytes(charsetA);
                        Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                        b0VarA = b0.a(vVarB, bytes2);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                } else {
                    b0VarA = b0.a((v) null, bArrA);
                }
                aVarB = aVarA.b(strOptString);
                if (StringsKt.equals(str, "head", true)) {
                    aVarB.c();
                } else {
                    aVarB.a(str, b0VarA);
                }
            }
            a0 a0VarA = aVarA.a();
            x xVarA2 = a(jOptLong);
            if (socketFactory != null) {
                bVarT = xVarA2.t();
                if (bVarT == null) {
                    Intrinsics.throwNpe();
                }
                bVarT.a(socketFactory);
            } else {
                bVarT = null;
            }
            String strA2 = sVarA.a("Cookie");
            if (strA2 != null) {
                try {
                    if (strA2.length() != 0) {
                        if (bVarT == null) {
                            bVarT = xVarA2.t();
                        }
                        x.b bVar = bVarT;
                        if (bVar == null) {
                            Intrinsics.throwNpe();
                        }
                        bVar.b(new i(this, socketFactory, sVarA, zOptBoolean, strOptString4, zOptBoolean2, objectRef2));
                        bVarT = bVar;
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    callback.onFail();
                }
            }
            if (zOptBoolean) {
                if (bVarT == null) {
                    bVarT = xVarA2.t();
                }
                x.b bVar2 = bVarT;
                if (bVar2 == null) {
                    Intrinsics.throwNpe();
                }
                k0.a(bVar2, null, new j(socketFactory, sVarA, zOptBoolean, strOptString4, zOptBoolean2, objectRef2), 1, null);
                bVarT = bVar2;
            }
            if (zOptBoolean2) {
                if (bVarT == null) {
                    bVarT = xVarA2.t();
                }
                if (bVarT == null) {
                    Intrinsics.throwNpe();
                }
                objectRef = objectRef2;
                com.finogeeks.lib.applet.api.network.f fVar = (com.finogeeks.lib.applet.api.network.f) objectRef.element;
                if (fVar == null) {
                    Intrinsics.throwNpe();
                }
                bVarT.a(fVar);
                bVarT.a(new com.finogeeks.lib.applet.f.c.j(1, 5L, TimeUnit.MINUTES));
            } else {
                objectRef = objectRef2;
            }
            if (bVarT != null && (xVarA = bVarT.a()) != null) {
                xVarA2 = xVarA;
            }
            com.finogeeks.lib.applet.f.c.e call = xVarA2.a(a0VarA);
            String strValueOf = (strOptString4 == null || strOptString4.length() == 0) ? String.valueOf(System.currentTimeMillis()) : strOptString4;
            try {
                ConcurrentHashMap<String, com.finogeeks.lib.applet.f.c.e> concurrentHashMap = this.c;
                Intrinsics.checkExpressionValueIsNotNull(call, "call");
                concurrentHashMap.put(strValueOf, call);
                k kVar = new k(callback, event, strValueOf, strOptString2, zOptBoolean2, objectRef, param, strOptString4, zOptBoolean);
                if (socketFactory != null) {
                    try {
                        c0 response = call.c();
                        Intrinsics.checkExpressionValueIsNotNull(response, "response");
                        kVar.onResponse(call, response);
                    } catch (IOException e3) {
                        kVar.onFailure(call, e3);
                    }
                } else {
                    call.a(kVar);
                }
            } catch (Exception e4) {
                e = e4;
                e.printStackTrace();
                callback.onFail();
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    private final byte[] a(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray != null && jSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("key");
            String base64 = jSONObjectOptJSONObject.optString("base64");
            if (Intrinsics.areEqual(strOptString, "data")) {
                Intrinsics.checkExpressionValueIsNotNull(base64, "base64");
                if (!StringsKt.isBlank(base64)) {
                    return Base64.decode(base64, 2);
                }
            }
        }
        return null;
    }

    public final IAppletNetWorkRequestHandler a(String event, FinAppConfig finAppConfig) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        IAppletNetWorkRequestHandler iAppletNetWorkRequestHandlerA = com.finogeeks.lib.applet.api.network.c.b.a(finAppConfig.getNetWorkRequestHandlerClass());
        if (Intrinsics.areEqual(event, FLogCommonTag.REQUEST) && iAppletNetWorkRequestHandlerA != null && iAppletNetWorkRequestHandlerA.isAPIDelegated(IAppletNetWorkRequestHandler.DelegateNetWorkAPI.Request)) {
            return iAppletNetWorkRequestHandlerA;
        }
        return null;
    }

    private final void a(IAppletNetWorkRequestHandler iAppletNetWorkRequestHandler, FinAppInfo finAppInfo, JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("responseType");
        String strOptString2 = jSONObject.optString("taskId");
        iAppletNetWorkRequestHandler.getRequestResult(finAppInfo, jSONObject, new b(iCallback, strOptString, strOptString2, jSONObject.optBoolean("enableChunked")), new c(strOptString2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, byte[] bArr, boolean z) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("taskId", str);
        if (bArr != null && !z) {
            String string = Arrays.toString(bArr);
            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
            jSONObjectPut.put("data", string);
        }
        if (z) {
            jSONObjectPut.put("isLastChunk", true);
        }
        String string2 = jSONObjectPut.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "JSONObject()\n           …}\n            .toString()");
        this.d.sendToServiceJSBridge("onTaskChunkReceived", string2, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    public final void a(int i2, byte[] bArr, Map<String, ? extends List<String>> map, String str, Map<String, ? extends Object> map2, String str2, boolean z, Charset charset, ICallback iCallback) {
        String string;
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("statusCode", i2);
            if (bArr == null) {
                string = "";
            } else {
                double length = ((double) bArr.length) / 1048576.0d;
                if (length > 6 && !z) {
                    FLog.d$default("RequestModuleHandler", "request data size : " + length + " mb", null, 4, null);
                    CallbackHandlerKt.fail(iCallback, "The data is too large, please enable chunked download. set enableChunked = true and receive data on 'onChunkReceived' callback");
                    return;
                }
                if (z) {
                    string = "";
                } else if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != 3556653) {
                        if (iHashCode == 1154818009 && str.equals("arraybuffer")) {
                            string = Arrays.toString(bArr);
                        }
                    } else {
                        if (str.equals("text")) {
                            str3 = new String(bArr, charset);
                        }
                        string = str3;
                    }
                    str3 = new String(bArr, charset);
                    string = str3;
                } else {
                    str3 = new String(bArr, charset);
                    string = str3;
                }
            }
            FLog.d$default("RequestModuleHandler", "request data length : " + string.length(), null, 4, null);
            jSONObject.put("data", string);
            if (map2 != null) {
                jSONObject.put(Scopes.PROFILE, new JSONObject(map2));
            }
            com.finogeeks.lib.applet.api.network.i iVarA = NetWorkConfig.a.a(map);
            JSONObject jSONObjectB = iVarA.b();
            JSONArray jSONArrayA = iVarA.a();
            b().post(new d(i2, str2, jSONObjectB, jSONArrayA));
            jSONObject.put("cookies", jSONArrayA);
            jSONObject.put("header", jSONObjectB);
            b().post(new e(iCallback, jSONObject));
        } catch (JSONException e2) {
            b().post(new f(e2, iCallback));
        }
    }

    private final x a(long j2) {
        if (j2 > 0 && j2 != 60000) {
            x xVarA = c().t().a(j2, TimeUnit.MILLISECONDS).c(j2, TimeUnit.MILLISECONDS).d(j2, TimeUnit.MILLISECONDS).a();
            Intrinsics.checkExpressionValueIsNotNull(xVarA, "okHttpClient.newBuilder(…nit.MILLISECONDS).build()");
            return xVarA;
        }
        x okHttpClient = c();
        Intrinsics.checkExpressionValueIsNotNull(okHttpClient, "okHttpClient");
        return okHttpClient;
    }

    public final void a(String taskId) {
        Intrinsics.checkParameterIsNotNull(taskId, "taskId");
        com.finogeeks.lib.applet.f.c.e eVar = this.c.get(taskId);
        if (eVar != null) {
            eVar.cancel();
        }
        this.c.remove(taskId);
    }

    public final void a() {
        Collection<com.finogeeks.lib.applet.f.c.e> collectionValues = this.c.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "requests.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.finogeeks.lib.applet.f.c.e) it.next()).cancel();
        }
        this.c.clear();
    }
}
