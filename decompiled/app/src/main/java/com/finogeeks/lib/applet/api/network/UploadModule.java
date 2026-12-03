package com.finogeeks.lib.applet.api.network;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.c.w;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.sdk.api.DelegateResult;
import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler;
import com.finogeeks.lib.applet.sdk.api.NetWorkAPI;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.OkHttpUtil;
import com.finogeeks.lib.applet.utils.ProgressRequestBody;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.m;
import com.finogeeks.lib.applet.utils.m0;
import com.finogeeks.lib.applet.utils.r0;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.base.common.trans.FileBinary;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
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
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n, reason: from Kotlin metadata */
/* JADX INFO: compiled from: UploadModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001>B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010\f\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#JM\u0010*\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\t2\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0(0'2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R#\u00109\u001a\n 4*\u0004\u0018\u000100008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R \u0010<\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/UploadModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", ImageEditeActivity.EXTRA_FILE_PATH, "convertFilePath", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;", "requestHandler", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "taskId", "delegateUploadFile", "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;Lcom/finogeeks/lib/applet/client/FinAppInfo;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "getUploadFileDelegate", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/client/FinAppConfig;)Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;", "", "statusCode", "respData", "", "", "headers", "handleResponse", "(ILjava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onAbort", "(Ljava/lang/String;)V", "", "timeout", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "timeOutConfig", "(J)Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "Lcom/finogeeks/lib/applet/main/host/Host;", "kotlin.jvm.PlatformType", "okHttpClient$delegate", "Lkotlin/Lazy;", "getOkHttpClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "okHttpClient", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "requests", "Ljava/util/concurrent/ConcurrentHashMap;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class UploadModule extends BaseApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UploadModule.class), "okHttpClient", "getOkHttpClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    private final Lazy a;
    private final ConcurrentHashMap<String, com.finogeeks.lib.applet.f.c.e> b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$a */
    /* JADX INFO: compiled from: UploadModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$b */
    /* JADX INFO: compiled from: UploadModule.kt */
    public static final class b implements IAppletNetWorkRequestHandler.ResultDispatchCallback {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        b(ICallback iCallback, String str) {
            this.b = iCallback;
            this.c = str;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler.ResultDispatchCallback
        public void dispatchResult(DelegateResult delegateResult, int i, String str, Map<String, ? extends List<String>> map, String str2) {
            Intrinsics.checkParameterIsNotNull(delegateResult, "delegateResult");
            if (delegateResult != DelegateResult.SUCCESS) {
                ICallback iCallback = this.b;
                if (str2 == null) {
                    str2 = "";
                }
                CallbackHandlerKt.fail(iCallback, str2);
                return;
            }
            UploadModule uploadModule = UploadModule.this;
            if (map == null) {
                map = MapsKt.emptyMap();
            }
            uploadModule.a(i, str, map, this.c, this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$c */
    /* JADX INFO: compiled from: UploadModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016¨\u0006\b"}, d2 = {"com/finogeeks/lib/applet/api/network/UploadModule$delegateUploadFile$2", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ProgressDispatchCallback;", "dispatchProgress", "", "progressInfo", "", "", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements IAppletNetWorkRequestHandler.ProgressDispatchCallback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$c$a */
        /* JADX INFO: compiled from: UploadModule.kt */
        static final class a implements Runnable {
            final /* synthetic */ Map c;

            a(Map map) {
                this.c = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                UploadModule.this.c.sendToServiceJSBridge("onTaskProgressUpdate", CommonKt.getGSon().toJson(this.c), 0, null);
            }
        }

        c() {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler.ProgressDispatchCallback
        public void dispatchProgress(Map<String, ? extends Object> progressInfo) {
            Intrinsics.checkParameterIsNotNull(progressInfo, "progressInfo");
            ((BaseApi) UploadModule.this).handler.post(new a(progressInfo));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$d */
    /* JADX INFO: compiled from: UploadModule.kt */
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
            Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …kiesJSONArray).toString()");
            UploadModule.this.c.sendToServiceJSBridge("onTaskHeadersReceived", string, 0, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$e */
    /* JADX INFO: compiled from: UploadModule.kt */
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
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$f */
    /* JADX INFO: compiled from: UploadModule.kt */
    static final class f implements Runnable {
        final /* synthetic */ ICallback b;

        f(ICallback iCallback) {
            this.b = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.onFail();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$g */
    /* JADX INFO: compiled from: UploadModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/network/UploadModule$invoke$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class g implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$g$a */
        /* JADX INFO: compiled from: UploadModule.kt */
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
                    CallbackHandlerKt.unknownHost(g.this.b, "uploadFile:fail upload fail:");
                } else if (this.d.b()) {
                    CallbackHandlerKt.fail(g.this.b, "abort");
                } else {
                    IOException iOException = this.c;
                    if (iOException instanceof SocketTimeoutException) {
                        CallbackHandlerKt.fail(g.this.b, "time out");
                    } else if (iOException instanceof SSLPeerUnverifiedException) {
                        g gVar = g.this;
                        gVar.b.onFail(CallbackHandlerKt.apiFail(gVar.c, iOException));
                    } else {
                        ICallback iCallback = g.this.b;
                        String message = iOException.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        CallbackHandlerKt.fail(iCallback, message);
                    }
                }
                FLog.e$default("UploadModule", "upload onFailure : " + this.c.getLocalizedMessage(), null, 4, null);
            }
        }

        g(ICallback iCallback, String str, String str2, String str3) {
            this.b = iCallback;
            this.c = str;
            this.d = str2;
            this.e = str3;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            ((BaseApi) UploadModule.this).handler.post(new a(e, call));
            UploadModule.this.b.remove(this.d);
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            int iD = response.d();
            d0 d0VarA = response.a();
            String strR = d0VarA != null ? d0VarA.r() : null;
            NetWorkConfig netWorkConfig = NetWorkConfig.a;
            s sVarQ = response.q();
            Intrinsics.checkExpressionValueIsNotNull(sVarQ, "response.headers()");
            UploadModule.this.a(iD, strR, netWorkConfig.a(sVarQ), this.e, this.b);
            UploadModule.this.b.remove(this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$h */
    /* JADX INFO: compiled from: UploadModule.kt */
    static final class h implements u {
        final /* synthetic */ String a;

        h(String str) {
            this.a = str;
        }

        @Override // com.finogeeks.lib.applet.f.c.u
        public final c0 a(u.a aVar) {
            return aVar.a(aVar.a().f().b("Cookie", this.a).a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$i */
    /* JADX INFO: compiled from: UploadModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"com/finogeeks/lib/applet/api/network/UploadModule$invoke$request$1", "Lcom/finogeeks/lib/applet/utils/ProgressRequestListener;", "lastNotify", "", "getLastNotify", "()J", "setLastNotify", "(J)V", "onRequestProgress", "", "bytesWritten", "contentLength", "done", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class i implements r0 {
        private long a;
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$i$a */
        /* JADX INFO: compiled from: UploadModule.kt */
        static final class a implements Runnable {
            final /* synthetic */ Map c;

            a(Map map) {
                this.c = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                UploadModule.this.c.sendToServiceJSBridge("onTaskProgressUpdate", CommonKt.getGSon().toJson(this.c), 0, null);
            }
        }

        i(String str) {
            this.c = str;
        }

        @Override // com.finogeeks.lib.applet.utils.r0
        public void a(long j, long j2, boolean z) {
            if (System.currentTimeMillis() - this.a >= 200 || z) {
                this.a = System.currentTimeMillis();
                if (UploadModule.this.b.containsKey(this.c)) {
                    Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("taskId", this.c));
                    mapMutableMapOf.put("progress", Long.valueOf((((long) 100) * j) / j2));
                    mapMutableMapOf.put("totalBytesSent", Long.valueOf(j));
                    mapMutableMapOf.put("totalBytesExpectedToSend", Long.valueOf(j2));
                    ((BaseApi) UploadModule.this).handler.post(new a(mapMutableMapOf));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.n$j */
    /* JADX INFO: compiled from: UploadModule.kt */
    static final class j extends Lambda implements Function0<x> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            FinAppConfig finAppConfig = UploadModule.this.c.getFinAppConfig();
            x.b bVarB = UploadModule.this.c.v().getOkHttpUtil().b().t().a(60000L, TimeUnit.MILLISECONDS).c(60000L, TimeUnit.MILLISECONDS).d(60000L, TimeUnit.MILLISECONDS).b(new com.finogeeks.lib.applet.p004e.b());
            Intrinsics.checkExpressionValueIsNotNull(bVarB, "host.finContext.okHttpUt…ptor(StethoInterceptor())");
            x.b bVarA = m0.a(bVarB, finAppConfig, NetWorkAPI.UploadFile);
            if (finAppConfig.isIgnoreWebviewCertAuth()) {
                t.a(bVarA);
            }
            return bVarA.a();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadModule(Context context, Host host) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.a = LazyKt.lazy(new j());
        this.b = new ConcurrentHashMap<>();
    }

    private final x b() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (x) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"uploadFile"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("UploadModule", "invoke " + param, null, 4, null);
        String filePath = param.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        String strOptString = param.optString("taskId");
        String strOptString2 = param.optString("name");
        if (TextUtils.isEmpty(filePath) || TextUtils.isEmpty(strOptString2)) {
            callback.onFail();
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        String strB = b(filePath);
        FinAppConfig finAppConfig = this.c.getFinAppConfig();
        FinAppInfo c2 = this.c.getC();
        IAppletNetWorkRequestHandler iAppletNetWorkRequestHandlerA = a(event, finAppConfig);
        if (iAppletNetWorkRequestHandlerA != null) {
            a(param, strB, iAppletNetWorkRequestHandlerA, c2, strOptString, callback);
            return;
        }
        String strOptString3 = param.optString(ImagesContract.URL);
        DomainChecker domainChecker = this.c.v().getDomainChecker();
        if (domainChecker == null) {
            callback.onFail();
            return;
        }
        if (strOptString3 == null || strOptString3.length() == 0) {
            CallbackHandlerKt.fail(callback, "url is null or nil");
            return;
        }
        if (!URLUtil.isValidUrl(strOptString3)) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "Not a web url(" + strOptString3 + g4.l));
            return;
        }
        com.finogeeks.lib.applet.i.domain.b bVarE = domainChecker.e(strOptString3);
        if (!bVarE.b()) {
            CallbackHandlerKt.illegalDomain(callback, event, bVarE);
            return;
        }
        JSONObject jSONObjectOptJSONObject = param.optJSONObject("header");
        JSONObject jSONObjectOptJSONObject2 = param.optJSONObject("formData");
        long jOptLong = param.optLong("timeout");
        Map<String, String> mapA = OkHttpUtil.d.a(jSONObjectOptJSONObject2);
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("User-Agent", RequestModuleHandler.f.a(this.c.getF0())));
        Map<String, String> mapA2 = OkHttpUtil.d.a(jSONObjectOptJSONObject);
        if (m.a(mapA2, "User-Agent")) {
            mapMutableMapOf.remove("User-Agent");
        }
        Map<String, String> header = finAppConfig.getHeader();
        if (header == null) {
            header = MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(header);
        mapMutableMapOf.putAll(mapA2);
        String strA = RefererUtil.a(c2);
        if (!m.a(mapMutableMapOf, "Referer") && strA.length() > 0) {
            mapMutableMapOf.put("Referer", strA);
        }
        s sVarA = s.a((Map<String, String>) mapMutableMapOf);
        File file = new File(strB);
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(strB);
        if (strGuessContentTypeFromName == null) {
            strGuessContentTypeFromName = FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM;
        }
        w.a aVar = new w.a();
        aVar.a(w.f);
        for (Map.Entry<String, String> entry : mapA.entrySet()) {
            aVar.a(entry.getKey(), entry.getValue());
        }
        aVar.a(strOptString2, file.getName(), b0.a(v.b(strGuessContentTypeFromName), file));
        a0.a aVarB = new a0.a().a(sVarA).b(strOptString3);
        w wVarA = aVar.a();
        Intrinsics.checkExpressionValueIsNotNull(wVarA, "bodyBuilder.build()");
        a0 a0VarA = aVarB.b(new ProgressRequestBody(wVarA, new i(strOptString))).a();
        x xVarA = a(jOptLong);
        String strA2 = sVarA.a("Cookie");
        if (strA2 != null && strA2.length() != 0) {
            xVarA = xVarA.t().b(new h(strA2)).a();
        }
        com.finogeeks.lib.applet.f.c.e call = xVarA.a(a0VarA);
        String strValueOf = (strOptString == null || strOptString.length() == 0) ? String.valueOf(System.currentTimeMillis()) : strOptString;
        ConcurrentHashMap<String, com.finogeeks.lib.applet.f.c.e> concurrentHashMap = this.b;
        Intrinsics.checkExpressionValueIsNotNull(call, "call");
        concurrentHashMap.put(strValueOf, call);
        call.a(new g(callback, event, strValueOf, strOptString));
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        Collection<com.finogeeks.lib.applet.f.c.e> collectionValues = this.b.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "requests.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.finogeeks.lib.applet.f.c.e) it.next()).cancel();
        }
        this.b.clear();
    }

    private final String b(String str) {
        String realFilePath;
        if (StringsKt.startsWith$default(str, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
            AbsAppletDirProvider.Companion companion = AbsAppletDirProvider.INSTANCE;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            realFilePath = companion.convertFinFilePath(context, this.c.getAppConfig(), str);
        } else if (StringsKt.startsWith$default(str, "file:", false, 2, (Object) null)) {
            if (str == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            realFilePath = str.substring(5);
            Intrinsics.checkExpressionValueIsNotNull(realFilePath, "(this as java.lang.String).substring(startIndex)");
        } else if (com.finogeeks.lib.applet.m.a.a.a(this.c.getAppId())) {
            File fileC = d1.c(this.c, str);
            Intrinsics.checkExpressionValueIsNotNull(fileC, "StreamLoadUtil.getStream…etResPath(host, filePath)");
            realFilePath = fileC.getAbsolutePath();
        } else {
            realFilePath = this.c.getAppConfig().getMiniAppSourcePath(getContext()) + str;
        }
        Intrinsics.checkExpressionValueIsNotNull(realFilePath, "realFilePath");
        return realFilePath;
    }

    private final void a(JSONObject jSONObject, String str, IAppletNetWorkRequestHandler iAppletNetWorkRequestHandler, FinAppInfo finAppInfo, String str2, ICallback iCallback) throws JSONException {
        jSONObject.put(ImageEditeActivity.EXTRA_FILE_PATH, str);
        iAppletNetWorkRequestHandler.getUploadFileResult(finAppInfo, jSONObject, new b(iCallback, str2), new c());
    }

    private final IAppletNetWorkRequestHandler a(String str, FinAppConfig finAppConfig) {
        IAppletNetWorkRequestHandler iAppletNetWorkRequestHandlerA = com.finogeeks.lib.applet.api.network.c.b.a(finAppConfig.getNetWorkRequestHandlerClass());
        if (Intrinsics.areEqual(str, "uploadFile") && iAppletNetWorkRequestHandlerA != null && iAppletNetWorkRequestHandlerA.isAPIDelegated(IAppletNetWorkRequestHandler.DelegateNetWorkAPI.UploadFile)) {
            return iAppletNetWorkRequestHandlerA;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str, Map<String, ? extends List<String>> map, String str2, ICallback iCallback) {
        try {
            com.finogeeks.lib.applet.api.network.i iVarA = NetWorkConfig.a.a(map);
            JSONObject jSONObjectB = iVarA.b();
            JSONArray jSONArrayA = iVarA.a();
            this.handler.post(new d(i2, str2, jSONObjectB, jSONArrayA));
            JSONObject jSONObjectPut = new JSONObject().put("header", jSONObjectB).put("cookies", jSONArrayA).put("statusCode", i2);
            if (str == null) {
                str = "";
            }
            this.handler.post(new e(iCallback, jSONObjectPut.put("data", str)));
        } catch (JSONException unused) {
            FLog.e$default("UploadModule", "uploadFile assemble result exception!", null, 4, null);
            this.handler.post(new f(iCallback));
        }
    }

    private final x a(long j2) {
        if (j2 > 0 && j2 != 60000) {
            x xVarA = b().t().a(j2, TimeUnit.MILLISECONDS).c(j2, TimeUnit.MILLISECONDS).d(j2, TimeUnit.MILLISECONDS).a();
            Intrinsics.checkExpressionValueIsNotNull(xVarA, "okHttpClient.newBuilder(…nit.MILLISECONDS).build()");
            return xVarA;
        }
        x okHttpClient = b();
        Intrinsics.checkExpressionValueIsNotNull(okHttpClient, "okHttpClient");
        return okHttpClient;
    }

    public final void a(String taskId) {
        Intrinsics.checkParameterIsNotNull(taskId, "taskId");
        com.finogeeks.lib.applet.f.c.e eVar = this.b.get(taskId);
        if (eVar != null) {
            eVar.cancel();
        }
        this.b.remove(taskId);
    }
}
