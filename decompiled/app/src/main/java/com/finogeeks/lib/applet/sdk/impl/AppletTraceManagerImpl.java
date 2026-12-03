package com.finogeeks.lib.applet.sdk.impl;

import android.content.Context;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.f.f.f.q;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.netdisk.NetDiskManager;
import com.finogeeks.lib.applet.netdisk.NetDiskUploadResponse;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.AppletTraceReportReq;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.IAppletTraceManager;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.s;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/impl/AppletTraceManagerImpl;", "Lcom/finogeeks/lib/applet/sdk/api/IAppletTraceManager;", "<init>", "()V", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "", "apiServer", "appId", ImageEditeActivity.EXTRA_FILE_PATH, "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", "callback", "", "reportAppletTraceLog", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "", "getAppletTraceLogs", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "", "deleteAppletTraceLogFile", "(Landroid/content/Context;Ljava/lang/String;)Z", "deleteAllAppletTraceLogFiles", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletTraceManagerImpl implements IAppletTraceManager {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$a */
    /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$b */
    /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/sdk/impl/AppletTraceManagerImpl;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<AppletTraceManagerImpl>, Unit> {
        final /* synthetic */ Context b;
        final /* synthetic */ FinCallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$b$a */
        /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
        static final class a extends Lambda implements Function1<Context, Unit> {
            a() {
                super(1);
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                b.this.c.onSuccess(null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
        static final class C0205b extends Lambda implements Function1<Context, Unit> {
            final /* synthetic */ Exception c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0205b(Exception exc) {
                super(1);
                this.c = exc;
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                b.this.c.onError(-1, "deleteAllAppletTraceLogFiles fail: " + this.c.getMessage());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, FinCallback finCallback) {
            super(1);
            this.b = context;
            this.c = finCallback;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<AppletTraceManagerImpl> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                s.b(c1.e(this.b));
                com.finogeeks.lib.applet.modules.ext.d.a(this.b, new a());
            } catch (Exception e) {
                e.printStackTrace();
                com.finogeeks.lib.applet.modules.ext.d.a(this.b, new C0205b(e));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<AppletTraceManagerImpl> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$c */
    /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/sdk/impl/AppletTraceManagerImpl;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<AppletTraceManagerImpl>, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ File c;
        final /* synthetic */ Context d;
        final /* synthetic */ FinCallback e;
        final /* synthetic */ FinStoreConfig f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$c$a */
        /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
        static final class a extends Lambda implements Function1<Context, Unit> {
            a() {
                super(1);
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                c.this.e.onError(-4, "Filed to zip file.");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$c$b */
        /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"reportAppletTraceLog", "", "recordId", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class b extends Lambda implements Function1<String, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$c$b$a */
            /* JADX INFO: compiled from: RestUtil.kt */
            public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<Object>> {
                public a(b bVar) {
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<Object>> call, Throwable t) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(t, "t");
                    FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                    c cVar = c.this;
                    cVar.e.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(cVar.d, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<Object>> call, l<ApiResponse<Object>> response) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(response, "response");
                    if (response.d()) {
                        if (response.a() == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<kotlin.Any?>");
                        }
                        c.this.e.onSuccess(null);
                        return;
                    }
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    new Throwable(errorMsg);
                    if (apiErrorConvert != null) {
                        c cVar = c.this;
                        cVar.e.onError(apiErrorConvert.getErrorLocalCode(cVar.d), apiErrorConvert.getErrorMsg(c.this.d));
                    } else {
                        c cVar2 = c.this;
                        cVar2.e.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(cVar2.d, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                    }
                }
            }

            b() {
                super(1);
            }

            public final void a(String recordId) {
                Intrinsics.checkParameterIsNotNull(recordId, "recordId");
                String finAppStoreConfigJson = CommonKt.getGSon().toJson(c.this.f);
                String strA = com.finogeeks.lib.applet.modules.common.c.a(c.this.d);
                if (strA == null) {
                    strA = "none";
                }
                String str = strA;
                FinAppConfig finAppConfigA = com.finogeeks.lib.applet.main.b.a();
                String strG = u.g(finAppConfigA != null ? finAppConfigA.getUserId() : null);
                if (strG.length() != 0) {
                    strG = FinClipSDKCoreUtil.b.a().encodeContentBySM(strG);
                }
                String encryptedUserId = strG;
                c cVar = c.this;
                String str2 = cVar.b;
                String strB = new DeviceManager(cVar.d).b();
                StringBuilder sb = new StringBuilder();
                sb.append(ContextKt.windowWidth(c.this.d));
                sb.append('x');
                sb.append(ContextKt.windowHeight(c.this.d));
                String string = sb.toString();
                Intrinsics.checkExpressionValueIsNotNull(encryptedUserId, "encryptedUserId");
                AppletTraceReportReq appletTraceReportReq = new AppletTraceReportReq(recordId, str2, strB, "2.54.3", "Android", string, str, encryptedUserId);
                appletTraceReportReq.generateSign(c.this.f.getSdkSecret(), c.this.f.getCryptType());
                AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                Intrinsics.checkExpressionValueIsNotNull(finAppStoreConfigJson, "finAppStoreConfigJson");
                appletApiA.a(finAppStoreConfigJson, appletTraceReportReq).a(new a(this));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                a(str);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.e$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppletTraceManagerImpl.kt */
        public static final class C0206c extends FinSimpleCallback<NetDiskUploadResponse> {
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            C0206c(String str, b bVar) {
                this.b = str;
                this.c = bVar;
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                try {
                    s.b(this.b);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                c.this.e.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onSuccess(NetDiskUploadResponse result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                try {
                    s.b(this.b);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.c.a(result.getPath());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, File file, Context context, FinCallback finCallback, FinStoreConfig finStoreConfig) {
            super(1);
            this.b = str;
            this.c = file;
            this.d = context;
            this.e = finCallback;
            this.f = finStoreConfig;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<AppletTraceManagerImpl> receiver) throws IOException {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String password = FinClipSDKCoreUtil.b.a().encodeContentBySM(this.b);
            try {
                String str = this.c.getAbsolutePath() + ".zip";
                Intrinsics.checkExpressionValueIsNotNull(password, "password");
                if (password == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                char[] charArray = password.toCharArray();
                Intrinsics.checkExpressionValueIsNotNull(charArray, "(this as java.lang.String).toCharArray()");
                com.finogeeks.lib.applet.f.f.a aVar = new com.finogeeks.lib.applet.f.f.a(str, charArray);
                q qVar = new q();
                qVar.a(true);
                qVar.a(com.finogeeks.lib.applet.f.f.f.r.e.AES);
                qVar.a(com.finogeeks.lib.applet.f.f.f.r.c.NORMAL);
                aVar.a(this.c, qVar);
                NetDiskManager.INSTANCE.getInstance().uploadFile(this.d, this.f, new File(str), new C0206c(str, new b()));
            } catch (Exception e) {
                e.printStackTrace();
                FLog.w$default("AppletTraceManagerImpl", "Filed to zip file:" + e.getMessage(), null, 4, null);
                com.finogeeks.lib.applet.modules.ext.d.a(this.d, new a());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<AppletTraceManagerImpl> bVar) throws IOException {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletTraceManager
    public void deleteAllAppletTraceLogFiles(Context context, FinCallback<Object> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new b(context, callback), 1, null);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletTraceManager
    public boolean deleteAppletTraceLogFile(Context context, String filePath) throws IOException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        if (StringsKt.isBlank(filePath)) {
            return false;
        }
        File file = new File(filePath);
        if (file.exists() && file.isFile()) {
            String logFilePath = file.getCanonicalPath();
            String logDirPath = new File(c1.e(context)).getCanonicalPath();
            Intrinsics.checkExpressionValueIsNotNull(logFilePath, "logFilePath");
            Intrinsics.checkExpressionValueIsNotNull(logDirPath, "logDirPath");
            if (!StringsKt.startsWith$default(logFilePath, logDirPath, false, 2, (Object) null)) {
                return false;
            }
            try {
                return file.delete();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletTraceManager
    public void getAppletTraceLogs(Context context, String apiServer, String appId, FinCallback<List<String>> callback) {
        FinStoreConfig finStoreConfig;
        List<FinStoreConfig> finStoreConfigs;
        Object next;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppConfig finAppConfigA = com.finogeeks.lib.applet.main.b.a();
        if (finAppConfigA == null || (finStoreConfigs = finAppConfigA.getFinStoreConfigs()) == null) {
            finStoreConfig = null;
        } else {
            Iterator<T> it = finStoreConfigs.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FinStoreConfig) next).getApiServer(), apiServer));
            finStoreConfig = (FinStoreConfig) next;
        }
        if (finStoreConfig == null) {
            callback.onError(Error.ErrorCodeAppApiServerMismatched, ContextKt.getLocalResString(context, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]));
            return;
        }
        FinAppConfig finAppConfigA2 = com.finogeeks.lib.applet.main.b.a();
        String strA = c1.a(context, finStoreConfig.getStoreName(), appId, finAppConfigA2 != null ? finAppConfigA2.getUserId() : null, false);
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File(strA).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(file, "file");
                if (file.isFile()) {
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                    arrayList.add(absolutePath);
                }
            }
        }
        callback.onSuccess(arrayList);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletTraceManager
    public void reportAppletTraceLog(Context context, String apiServer, String appId, String filePath, FinCallback<Object> callback) throws IOException {
        FinStoreConfig finStoreConfig;
        List<FinStoreConfig> finStoreConfigs;
        Object next;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppConfig finAppConfigA = com.finogeeks.lib.applet.main.b.a();
        if (finAppConfigA == null || (finStoreConfigs = finAppConfigA.getFinStoreConfigs()) == null) {
            finStoreConfig = null;
        } else {
            Iterator<T> it = finStoreConfigs.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FinStoreConfig) next).getApiServer(), apiServer));
            finStoreConfig = (FinStoreConfig) next;
        }
        if (finStoreConfig == null) {
            callback.onError(Error.ErrorCodeAppApiServerMismatched, ContextKt.getLocalResString(context, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]));
            return;
        }
        if (StringsKt.isBlank(filePath)) {
            callback.onError(-1, "Trace log does not exist.");
            return;
        }
        File file = new File(filePath);
        if (!file.exists() || !file.isFile()) {
            callback.onError(-2, "Trace log does not exist.");
            return;
        }
        String logFilePath = file.getCanonicalPath();
        String logDirPath = new File(c1.e(context)).getCanonicalPath();
        Intrinsics.checkExpressionValueIsNotNull(logFilePath, "logFilePath");
        Intrinsics.checkExpressionValueIsNotNull(logDirPath, "logDirPath");
        if (StringsKt.startsWith$default(logFilePath, logDirPath, false, 2, (Object) null)) {
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new c(appId, file, context, callback, finStoreConfig), 1, null);
        } else {
            callback.onError(-3, "Trace log does not exist.");
        }
    }
}
