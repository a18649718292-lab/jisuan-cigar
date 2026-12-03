package com.finogeeks.lib.applet.api.network;

import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletUsrDirProvider;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.j;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.n;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.sdk.api.DelegateResult;
import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler;
import com.finogeeks.lib.applet.sdk.api.NetWorkAPI;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.OkHttpUtil;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.k0;
import com.finogeeks.lib.applet.utils.m;
import com.finogeeks.lib.applet.utils.m0;
import com.finogeeks.lib.applet.utils.t0;
import com.finogeeks.lib.applet.utils.x;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DownloadModuleHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u0004\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&JQ\u0010.\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\u000e2\u0006\u0010)\u001a\u00020(2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010*2\u0006\u0010-\u001a\u00020,2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0012¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010=\u001a\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/DownloadModuleHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;", "requestHandler", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "taskId", ImageEditeActivity.EXTRA_FILE_PATH, "tempDir", "", "delegateDownloadFile", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;Lcom/finogeeks/lib/applet/client/FinAppInfo;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "event", "downloadFile", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "response", "getContentDispositionFileName", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "getDownloadFileDelegate", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/client/FinAppConfig;)Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;", "ext", "getSaveFileName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/io/File;", "tempFile", "getSendTempFileName", "(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "tempFileName", "", "statusCode", "", Scopes.PROFILE, "Lcom/finogeeks/lib/applet/api/network/HeaderWrapper;", "headerWrapper", "handleResponse", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Lcom/finogeeks/lib/applet/api/network/HeaderWrapper;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "handleResponseHeader", "(ILcom/finogeeks/lib/applet/api/network/HeaderWrapper;Ljava/lang/String;)V", "onAbort", "(Ljava/lang/String;)V", "onDestroy", "()V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "requests", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "Lkotlin/Lazy;", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;", "usrDirProvider$delegate", "getUsrDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;", "usrDirProvider", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DownloadModuleHandler {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DownloadModuleHandler.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DownloadModuleHandler.class), "usrDirProvider", "getUsrDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;"))};
    private final ConcurrentHashMap<String, com.finogeeks.lib.applet.f.c.e> a;
    private final Lazy b;
    private final Lazy c;
    private final Host d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$a */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$b */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    public static final class b implements IAppletNetWorkRequestHandler.ResultDispatchCallback {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        b(ICallback iCallback, String str, String str2, String str3) {
            this.b = iCallback;
            this.c = str;
            this.d = str2;
            this.e = str3;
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
            if (str == null || str.length() == 0) {
                CallbackHandlerKt.fail(this.b, "downloadFile path is not empty");
                return;
            }
            try {
                File file = new File(str);
                if (!file.exists() || !file.isFile()) {
                    CallbackHandlerKt.fail(this.b, "downloadFile is not exists");
                    return;
                }
                NetWorkConfig netWorkConfig = NetWorkConfig.a;
                if (map == null) {
                    map = MapsKt.emptyMap();
                }
                com.finogeeks.lib.applet.api.network.i iVarA = netWorkConfig.a(map);
                DownloadModuleHandler.this.a(i, iVarA, this.c);
                File file2 = new File(this.e, DownloadModuleHandler.this.a(n.b(file), this.d));
                FilesKt.copyTo$default(file, file2, true, 0, 4, null);
                DownloadModuleHandler.this.a(DownloadModuleHandler.this.a(file2, this.d), i, this.d, null, iVarA, this.b);
            } catch (Exception e) {
                e.printStackTrace();
                ICallback iCallback2 = this.b;
                String message = e.getMessage();
                CallbackHandlerKt.fail(iCallback2, message != null ? message : "");
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$c */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016¨\u0006\b"}, d2 = {"com/finogeeks/lib/applet/api/network/DownloadModuleHandler$delegateDownloadFile$2", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ProgressDispatchCallback;", "dispatchProgress", "", "progressInfo", "", "", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements IAppletNetWorkRequestHandler.ProgressDispatchCallback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$c$a */
        /* JADX INFO: compiled from: DownloadModuleHandler.kt */
        static final class a implements Runnable {
            final /* synthetic */ Map c;

            a(Map map) {
                this.c = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DownloadModuleHandler.this.d.sendToServiceJSBridge("onTaskProgressUpdate", CommonKt.getGSon().toJson(this.c), 0, null);
            }
        }

        c() {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler.ProgressDispatchCallback
        public void dispatchProgress(Map<String, ? extends Object> progressInfo) {
            Intrinsics.checkParameterIsNotNull(progressInfo, "progressInfo");
            f1.a().post(new a(progressInfo));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$d */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/network/DownloadModuleHandler$downloadFile$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ Ref.ObjectRef g;
        final /* synthetic */ boolean h;
        final /* synthetic */ Ref.ObjectRef i;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$d$a */
        /* JADX INFO: compiled from: DownloadModuleHandler.kt */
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
                    CallbackHandlerKt.unknownHost(d.this.b, "downloadFile:fail download fail:");
                } else if (this.d.b()) {
                    CallbackHandlerKt.fail(d.this.b, "abort");
                } else {
                    IOException iOException = this.c;
                    if (iOException instanceof SocketTimeoutException) {
                        CallbackHandlerKt.fail(d.this.b, "time out");
                    } else if (iOException instanceof SSLPeerUnverifiedException) {
                        d dVar = d.this;
                        dVar.b.onFail(CallbackHandlerKt.apiFail(dVar.c, iOException));
                    } else {
                        ICallback iCallback = d.this.b;
                        String message = iOException.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        CallbackHandlerKt.fail(iCallback, message);
                    }
                }
                FLog.e$default("DownloadModuleHandler", "download onFailure : " + this.c.getLocalizedMessage(), null, 4, null);
            }
        }

        d(ICallback iCallback, String str, String str2, String str3, String str4, Ref.ObjectRef objectRef, boolean z, Ref.ObjectRef objectRef2) {
            this.b = iCallback;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
            this.g = objectRef;
            this.h = z;
            this.i = objectRef2;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            f1.a().post(new a(e, call));
            DownloadModuleHandler.this.a.remove(this.d);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d0 A[Catch: Exception -> 0x00c3, TryCatch #7 {Exception -> 0x00c3, blocks: (B:33:0x00b8, B:37:0x00c6, B:39:0x00d0, B:41:0x00e3, B:44:0x00ea, B:46:0x00f5), top: B:64:0x00b8 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0120  */
        /* JADX WARN: Code duplicated, block: B:55:0x0156  */
        /* JADX WARN: Code duplicated, block: B:64:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) throws Throwable {
            InputStream inputStreamA;
            String strB;
            FileOutputStream fileOutputStream;
            File file;
            Map<String, Object> mapA;
            com.finogeeks.lib.applet.api.network.f fVar;
            Boolean boolValueOf;
            String strB2;
            File file2;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            int iD = response.d();
            NetWorkConfig netWorkConfig = NetWorkConfig.a;
            s sVarQ = response.q();
            Intrinsics.checkExpressionValueIsNotNull(sVarQ, "response.headers()");
            com.finogeeks.lib.applet.api.network.i iVarA = NetWorkConfig.a.a(netWorkConfig.a(sVarQ));
            DownloadModuleHandler downloadModuleHandler = DownloadModuleHandler.this;
            String taskId = this.e;
            Intrinsics.checkExpressionValueIsNotNull(taskId, "taskId");
            downloadModuleHandler.a(iD, iVarA, taskId);
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    strB = m0.b(response);
                    try {
                        DownloadModuleHandler downloadModuleHandler2 = DownloadModuleHandler.this;
                        String filePath = this.f;
                        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
                        file = new File((String) this.g.element, downloadModuleHandler2.a(strB, filePath));
                        File parentFile = file.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        d0 d0VarA = response.a();
                        if (d0VarA == null) {
                            Intrinsics.throwNpe();
                        }
                        inputStreamA = d0VarA.a();
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[4096];
                                Ref.IntRef intRef = new Ref.IntRef();
                                while (true) {
                                    int i = inputStreamA.read(bArr);
                                    intRef.element = i;
                                    if (i < 0) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, intRef.element);
                                    }
                                }
                                fileOutputStream.flush();
                                x.a(inputStreamA, fileOutputStream);
                            } catch (IOException unused) {
                                x.a(inputStreamA, fileOutputStream);
                                file = null;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream2 = fileOutputStream;
                                x.a(inputStreamA, fileOutputStream2);
                                throw th;
                            }
                        } catch (IOException unused2) {
                            fileOutputStream = null;
                            x.a(inputStreamA, fileOutputStream);
                            file = null;
                            if (file != null) {
                                if (strB != null) {
                                    try {
                                        boolValueOf = Boolean.valueOf(StringsKt.endsWith$default(strB, "bin", false, 2, (Object) null));
                                    } catch (Exception e) {
                                        FLog.e$default("DownloadModuleHandler", "download onResponse : " + e.getLocalizedMessage(), null, 4, null);
                                    }
                                } else {
                                    boolValueOf = null;
                                }
                                if (Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                                    String strE = com.finogeeks.lib.applet.utils.s.e(file.getAbsolutePath());
                                    Intrinsics.checkExpressionValueIsNotNull(strE, "getFileType(tempFileAbsolutePath)");
                                    strB2 = n.b(strE);
                                    if (strB2 != null) {
                                        String name = file.getName();
                                        Intrinsics.checkExpressionValueIsNotNull(name, "tempFile.name");
                                        file2 = new File((String) this.g.element, StringsKt.replace$default(name, ".bin", '.' + strB2, false, 4, (Object) null));
                                        if (file.renameTo(file2)) {
                                            file = file2;
                                        }
                                    }
                                }
                            }
                            if (this.h) {
                                mapA = null;
                            } else {
                                mapA = null;
                            }
                            DownloadModuleHandler downloadModuleHandler3 = DownloadModuleHandler.this;
                            String filePath2 = this.f;
                            Intrinsics.checkExpressionValueIsNotNull(filePath2, "filePath");
                            downloadModuleHandler3.a(downloadModuleHandler3.a(file, filePath2), iD, this.f, mapA, iVarA, this.b);
                            DownloadModuleHandler.this.a.remove(this.d);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (IOException unused3) {
                        inputStreamA = null;
                    }
                } catch (IOException unused4) {
                    strB = null;
                    inputStreamA = null;
                }
                if (file != null) {
                    if (strB != null) {
                        boolValueOf = Boolean.valueOf(StringsKt.endsWith$default(strB, "bin", false, 2, (Object) null));
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                        String strE2 = com.finogeeks.lib.applet.utils.s.e(file.getAbsolutePath());
                        Intrinsics.checkExpressionValueIsNotNull(strE2, "getFileType(tempFileAbsolutePath)");
                        strB2 = n.b(strE2);
                        if (strB2 != null && strB2.length() != 0) {
                            String name2 = file.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name2, "tempFile.name");
                            file2 = new File((String) this.g.element, StringsKt.replace$default(name2, ".bin", '.' + strB2, false, 4, (Object) null));
                            if (file.renameTo(file2)) {
                                file = file2;
                            }
                        }
                    }
                }
                if (this.h || (fVar = (com.finogeeks.lib.applet.api.network.f) this.i.element) == null) {
                    mapA = null;
                } else {
                    mapA = fVar.a(DownloadModuleHandler.this.d.getL());
                }
                DownloadModuleHandler downloadModuleHandler4 = DownloadModuleHandler.this;
                String filePath3 = this.f;
                Intrinsics.checkExpressionValueIsNotNull(filePath3, "filePath");
                downloadModuleHandler4.a(downloadModuleHandler4.a(file, filePath3), iD, this.f, mapA, iVarA, this.b);
                DownloadModuleHandler.this.a.remove(this.d);
            } catch (Throwable th3) {
                th = th3;
                inputStreamA = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$e */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    public static final class e implements t0 {
        private long a;
        final /* synthetic */ String c;

        e(String str) {
            this.c = str;
        }

        @Override // com.finogeeks.lib.applet.utils.t0
        public void a(long j, long j2, boolean z) {
            if (System.currentTimeMillis() - this.a >= 200 || z) {
                this.a = System.currentTimeMillis();
                if (DownloadModuleHandler.this.a.containsKey(this.c)) {
                    Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("taskId", this.c));
                    long j3 = (((long) 100) * j) / (j2 != 0 ? j2 : 1L);
                    if (j3 < 0) {
                        j3 = 0;
                    }
                    mapMutableMapOf.put("progress", Long.valueOf(j3));
                    mapMutableMapOf.put("totalBytesWritten", Long.valueOf(j));
                    if (j2 < 0) {
                        j2 = 0;
                    }
                    mapMutableMapOf.put("totalBytesExpectedToWrite", Long.valueOf(j2));
                    DownloadModuleHandler.this.d.sendToServiceJSBridge("onTaskProgressUpdate", CommonKt.getGSon().toJson(mapMutableMapOf), 0, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$f */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    static final class f implements Runnable {
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ com.finogeeks.lib.applet.api.network.i d;
        final /* synthetic */ String e;
        final /* synthetic */ Map f;
        final /* synthetic */ ICallback g;

        f(String str, int i, com.finogeeks.lib.applet.api.network.i iVar, String str2, Map map, ICallback iCallback) {
            this.b = str;
            this.c = i;
            this.d = iVar;
            this.e = str2;
            this.f = map;
            this.g = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.b;
            if (str != null && !StringsKt.isBlank(str)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("statusCode", this.c);
                    jSONObject.put("header", this.d.b());
                    jSONObject.put("cookies", this.d.a());
                    String str2 = this.e;
                    if (str2 == null || str2.length() == 0) {
                        jSONObject.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, this.b);
                    } else {
                        jSONObject.put(ImageEditeActivity.EXTRA_FILE_PATH, this.e);
                    }
                    if (this.f != null) {
                        jSONObject.put(Scopes.PROFILE, new JSONObject(this.f));
                    }
                    this.g.onSuccess(jSONObject);
                    return;
                } catch (JSONException unused) {
                    FLog.e$default("DownloadModuleHandler", "downloadFile assemble result exception!", null, 4, null);
                }
            }
            this.g.onFail();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$g */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    static final class g implements Runnable {
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ JSONObject e;
        final /* synthetic */ JSONArray f;

        g(int i, String str, JSONObject jSONObject, JSONArray jSONArray) {
            this.c = i;
            this.d = str;
            this.e = jSONObject;
            this.f = jSONArray;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string = new JSONObject().put("statusCode", this.c).put("taskId", this.d).put("header", this.e).put("cookies", this.f).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …kiesJSONArray).toString()");
            DownloadModuleHandler.this.d.sendToServiceJSBridge("onTaskHeadersReceived", string, 0, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$h */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    static final class h extends Lambda implements Function0<AppletTempDirProvider> {
        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            return AppletTempDirProvider.INSTANCE.createByAppConfig(DownloadModuleHandler.this.d.getL(), DownloadModuleHandler.this.d.getAppConfig());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.h$i */
    /* JADX INFO: compiled from: DownloadModuleHandler.kt */
    static final class i extends Lambda implements Function0<AppletUsrDirProvider> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletUsrDirProvider invoke() {
            return AppletUsrDirProvider.INSTANCE.createByAppConfig(DownloadModuleHandler.this.d.getL(), DownloadModuleHandler.this.d.getAppConfig());
        }
    }

    static {
        new a(null);
    }

    public DownloadModuleHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.d = host;
        this.a = new ConcurrentHashMap<>();
        this.b = LazyKt.lazy(new h());
        this.c = LazyKt.lazy(new i());
    }

    private final AppletTempDirProvider b() {
        Lazy lazy = this.b;
        KProperty kProperty = e[0];
        return (AppletTempDirProvider) lazy.getValue();
    }

    private final AppletUsrDirProvider c() {
        Lazy lazy = this.c;
        KProperty kProperty = e[1];
        return (AppletUsrDirProvider) lazy.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v18, types: [T, com.finogeeks.lib.applet.api.t.f] */
    public final void a(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppConfig finAppConfig = this.d.getFinAppConfig();
        FinAppInfo c2 = this.d.getC();
        String filePath = param.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        if (filePath != null && filePath.length() != 0 && !StringsKt.startsWith$default(filePath, "finfile://usr/", false, 2, (Object) null)) {
            CallbackHandlerKt.fail(callback, "permission denied, open " + filePath);
            return;
        }
        String taskId = param.optString("taskId");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? absolutePath = b().getDirForWrite().getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "tempDirProvider.getDirForWrite().absolutePath");
        objectRef.element = absolutePath;
        if (filePath != null && filePath.length() != 0) {
            ?? absolutePath2 = c().getDirForWrite().getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "usrDirProvider.getDirForWrite().absolutePath");
            objectRef.element = absolutePath2;
        }
        if (TextUtils.isEmpty((String) objectRef.element)) {
            callback.onFail();
            return;
        }
        IAppletNetWorkRequestHandler iAppletNetWorkRequestHandlerA = a(event, finAppConfig);
        if (iAppletNetWorkRequestHandlerA != null) {
            Intrinsics.checkExpressionValueIsNotNull(taskId, "taskId");
            Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
            a(iAppletNetWorkRequestHandlerA, c2, param, callback, taskId, filePath, (String) objectRef.element);
            return;
        }
        String strOptString = param.optString(ImagesContract.URL);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            callback.onFail();
            return;
        }
        long jOptLong = param.optLong("timeout");
        if (jOptLong <= 0) {
            jOptLong = 60000;
        }
        if (!URLUtil.isValidUrl(strOptString)) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "Not a web url(" + strOptString + g4.l));
            return;
        }
        DomainChecker domainChecker = this.d.v().getDomainChecker();
        if (domainChecker == null) {
            callback.onFail();
            return;
        }
        com.finogeeks.lib.applet.i.domain.b bVarB = domainChecker.b(strOptString);
        if (!bVarB.b()) {
            CallbackHandlerKt.illegalDomain(callback, event, bVarB);
            return;
        }
        JSONObject jSONObjectOptJSONObject = param.optJSONObject("header");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("User-Agent", RequestModuleHandler.f.a(this.d.getL())));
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
        boolean zOptBoolean = param.optBoolean("enableProfile", true);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        if (zOptBoolean) {
            objectRef2.element = new com.finogeeks.lib.applet.api.network.f();
        }
        a0 a0VarA = new a0.a().a(s.a((Map<String, String>) mapMutableMapOf)).b(strOptString).a();
        com.finogeeks.lib.applet.f.c.x.b bVarT = this.d.v().getOkHttpUtil().a().t();
        Intrinsics.checkExpressionValueIsNotNull(bVarT, "host.finContext.okHttpUt…            .newBuilder()");
        com.finogeeks.lib.applet.f.c.x.b bVarB2 = k0.a(bVarT, new e(taskId), null, 2, null).a(jOptLong, TimeUnit.MILLISECONDS).c(jOptLong, TimeUnit.MILLISECONDS).d(jOptLong, TimeUnit.MILLISECONDS).b(new com.finogeeks.lib.applet.p004e.b());
        Intrinsics.checkExpressionValueIsNotNull(bVarB2, "host.finContext.okHttpUt…ptor(StethoInterceptor())");
        com.finogeeks.lib.applet.f.c.x.b bVarA = m0.a(bVarB2, finAppConfig, NetWorkAPI.DownloadFile);
        if (finAppConfig.isIgnoreWebviewCertAuth()) {
            t.a(bVarA);
        }
        if (zOptBoolean) {
            com.finogeeks.lib.applet.api.network.f fVar = (com.finogeeks.lib.applet.api.network.f) objectRef2.element;
            if (fVar == null) {
                Intrinsics.throwNpe();
            }
            bVarA.a(fVar);
            bVarA.a(new j(1, 5L, TimeUnit.MINUTES));
        }
        com.finogeeks.lib.applet.f.c.e call = bVarA.a().a(a0VarA);
        String strValueOf = (taskId == null || taskId.length() == 0) ? String.valueOf(System.currentTimeMillis()) : taskId;
        ConcurrentHashMap<String, com.finogeeks.lib.applet.f.c.e> concurrentHashMap = this.a;
        Intrinsics.checkExpressionValueIsNotNull(call, "call");
        concurrentHashMap.put(strValueOf, call);
        call.a(new d(callback, event, strValueOf, taskId, filePath, objectRef, zOptBoolean, objectRef2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, com.finogeeks.lib.applet.api.network.i iVar, String str) {
        f1.a().post(new g(i2, str, iVar.b(), iVar.a()));
    }

    private final void a(IAppletNetWorkRequestHandler iAppletNetWorkRequestHandler, FinAppInfo finAppInfo, JSONObject jSONObject, ICallback iCallback, String str, String str2, String str3) {
        iAppletNetWorkRequestHandler.getDownloadFileResult(finAppInfo, jSONObject, new b(iCallback, str, str2, str3), new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i2, String str2, Map<String, ? extends Object> map, com.finogeeks.lib.applet.api.network.i iVar, ICallback iCallback) {
        f1.a().post(new f(str, i2, iVar, str2, map, iCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str, String str2) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        return str2.length() > 0 ? StringsKt.substringAfter$default(str2, "finfile://usr/", (String) null, 2, (Object) null) : "tmp_" + b0.a(string) + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(File file, String str) {
        if (file == null || !file.exists()) {
            return null;
        }
        return str.length() > 0 ? str : FinFileResourceUtil.SCHEME + file.getName();
    }

    private final IAppletNetWorkRequestHandler a(String str, FinAppConfig finAppConfig) {
        IAppletNetWorkRequestHandler iAppletNetWorkRequestHandlerA = com.finogeeks.lib.applet.api.network.c.b.a(finAppConfig.getNetWorkRequestHandlerClass());
        if (Intrinsics.areEqual(str, "downloadFile") && iAppletNetWorkRequestHandlerA != null && iAppletNetWorkRequestHandlerA.isAPIDelegated(IAppletNetWorkRequestHandler.DelegateNetWorkAPI.DownloadFile)) {
            return iAppletNetWorkRequestHandlerA;
        }
        return null;
    }

    public final void a(String taskId) {
        Intrinsics.checkParameterIsNotNull(taskId, "taskId");
        com.finogeeks.lib.applet.f.c.e eVar = this.a.get(taskId);
        if (eVar != null) {
            eVar.cancel();
        }
        this.a.remove(taskId);
    }

    public final void a() {
        Collection<com.finogeeks.lib.applet.f.c.e> collectionValues = this.a.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "requests.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.finogeeks.lib.applet.f.c.e) it.next()).cancel();
        }
        this.a.clear();
    }
}
