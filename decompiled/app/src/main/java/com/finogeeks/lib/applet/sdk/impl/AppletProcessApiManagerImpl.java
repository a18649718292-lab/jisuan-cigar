package com.finogeeks.lib.applet.sdk.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletStoreDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletUsrDirProvider;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.PrivacyInfo;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.PrivacyInfoRest;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager;
import com.finogeeks.lib.applet.sdk.api.IAppletProcessHandler;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletProcessApiManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0005J\u001d\u0010\u0010\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\f2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J/\u0010'\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u000eH\u0016¢\u0006\u0004\b'\u0010(J%\u0010-\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u0004\u0018\u00010\u00022\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u00102\u001a\u00020$H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0016\u00109\u001a\u0004\u0018\u0001068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/impl/AppletProcessApiManagerImpl;", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager;", "", "appId", "<init>", "(Ljava/lang/String;)V", "getCurrentAppletId", "()Ljava/lang/String;", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getAppletInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "params", "", "sendCustomEvent", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "callback", "getCurrentWebViewURL", "(Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "getCurrentWebViewUserAgent", "", "reloadCurrentWebView", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessHandler;", "appletProcessHandler", "setAppletProcessHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessHandler;)V", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$FloatWindowConfig;", "floatWindowConfig", "updateFloatWindowConfig", "(Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$FloatWindowConfig;)V", "name", "callInMainProcess", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager$MainProcessCallHandler;", "mainProcessCallHandler", "setMainProcessCallHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager$MainProcessCallHandler;)V", "", "snapShotWholePage", "Landroid/graphics/Bitmap;", "captureAppletPicture", "(Ljava/lang/String;ZLcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/model/PrivacyInfo;", "getPrivacyInfo", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "finFilePath", "getFinFileAbsolutePath", "(Ljava/lang/String;)Ljava/lang/String;", "visible", "changMoreMenuRedDotVisibility", "(Ljava/lang/String;Z)V", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "getFinAppHomeActivity", "()Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "finAppHomeActivity", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletProcessApiManagerImpl implements IAppletProcessApiManager {
    private final String a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b$a */
    /* JADX INFO: compiled from: AppletProcessApiManagerImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b$b */
    /* JADX INFO: compiled from: AppletProcessApiManagerImpl.kt */
    public static final class b extends com.finogeeks.lib.applet.ipc.f.a {
        final /* synthetic */ FinCallback a;

        b(FinCallback finCallback) {
            this.a = finCallback;
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void a(int i, String str) {
            FinCallback finCallback = this.a;
            if (finCallback != null) {
                finCallback.onError(i, u.g(str));
            }
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onCancel() {
            String string;
            FinCallback finCallback = this.a;
            if (finCallback != null) {
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_canceled)) == null) {
                    string = "";
                }
                finCallback.onError(Error.ErrorCodeCanceled, string);
            }
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onSuccess(String str) {
            FinCallback finCallback = this.a;
            if (finCallback != null) {
                finCallback.onSuccess(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b$c */
    /* JADX INFO: compiled from: AppletProcessApiManagerImpl.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FinCallback finCallback) {
            super(0);
            this.b = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            FinCallback finCallback = this.b;
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_capture_bitmap_failed)) == null) {
                string = "Capture bitmap failed";
            }
            finCallback.onError(Error.ErrorCodeCaptureBitmapFailed, string);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b$d */
    /* JADX INFO: compiled from: AppletProcessApiManagerImpl.kt */
    static final class d extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ c b;
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(c cVar, FinCallback finCallback) {
            super(1);
            this.b = cVar;
            this.c = finCallback;
        }

        public final void a(Bitmap bitmap) {
            if (bitmap == null) {
                this.b.invoke2();
            } else {
                this.c.onSuccess(bitmap);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            a(bitmap);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b$e */
    /* JADX INFO: compiled from: AppletProcessApiManagerImpl.kt */
    static final class e<T> implements ValueCallback<String> {
        final /* synthetic */ FinCallback a;

        e(FinCallback finCallback) {
            this.a = finCallback;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            this.a.onSuccess(str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b$f */
    /* JADX INFO: compiled from: AppletProcessApiManagerImpl.kt */
    static final class f<T> implements ValueCallback<String> {
        final /* synthetic */ FinCallback a;

        f(FinCallback finCallback) {
            this.a = finCallback;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            this.a.onSuccess(str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.b$g */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class g implements com.finogeeks.lib.applet.f.e.d<ApiResponse<PrivacyInfoRest>> {
        final /* synthetic */ FinAppInfo a;
        final /* synthetic */ Context b;
        final /* synthetic */ FinSimpleCallback c;
        final /* synthetic */ FinSimpleCallback d;
        final /* synthetic */ Context e;

        public g(FinAppInfo finAppInfo, Context context, FinSimpleCallback finSimpleCallback, FinSimpleCallback finSimpleCallback2, Context context2) {
            this.a = finAppInfo;
            this.b = context;
            this.c = finSimpleCallback;
            this.d = finSimpleCallback2;
            this.e = context2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyInfoRest>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            this.d.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(this.e, R.string.fin_applet_error_code_net_work_error, new Object[0]));
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyInfoRest>> call, l<ApiResponse<PrivacyInfoRest>> response) {
            String htmlStr;
            String customDocName;
            String customDocUrl;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (!response.d()) {
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg);
                if (apiErrorConvert != null) {
                    this.d.onError(apiErrorConvert.getErrorLocalCode(this.e), apiErrorConvert.getErrorMsg(this.e));
                    return;
                } else {
                    this.d.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(this.e, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                    return;
                }
            }
            ApiResponse<PrivacyInfoRest> apiResponseA = response.a();
            if (apiResponseA == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.PrivacyInfoRest>");
            }
            ApiResponse<PrivacyInfoRest> apiResponse = apiResponseA;
            PrivacyInfo privacyInfo = new PrivacyInfo();
            privacyInfo.setDefaultPrivacyName(this.a.getAppTitle() + this.b.getString(R.string.fin_applet_privacy_protect_guide));
            PrivacyInfoRest data = apiResponse.getData();
            String str = "";
            if (data == null || (htmlStr = data.getHtmlStr()) == null) {
                htmlStr = "";
            }
            privacyInfo.setDefaultPrivacyContent(htmlStr);
            PrivacyInfoRest data2 = apiResponse.getData();
            if (data2 == null || (customDocName = data2.getCustomDocName()) == null) {
                customDocName = "";
            }
            privacyInfo.setCustomPrivacyName(customDocName);
            PrivacyInfoRest data3 = apiResponse.getData();
            if (data3 != null && (customDocUrl = data3.getCustomDocUrl()) != null) {
                str = customDocUrl;
            }
            privacyInfo.setCustomPrivacyUrl(str);
            PrivacyInfoRest data4 = apiResponse.getData();
            privacyInfo.setUpdateTime(data4 != null ? data4.getUpdateTime() : 0L);
            this.c.onSuccess(privacyInfo);
        }
    }

    static {
        new a(null);
    }

    public AppletProcessApiManagerImpl(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.a = appId;
    }

    private final FinAppHomeActivity a() {
        return (FinAppHomeActivity) FinAppEnv.INSTANCE.getAppletActivity(this.a);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void callInMainProcess(String name, String params, FinCallback<String> callback) {
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(name, "name");
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA == null || (appHostA = finAppHomeActivityA.a()) == null) {
            return;
        }
        appHostA.a(name, params, new b(callback));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void captureAppletPicture(String appId, boolean snapShotWholePage, FinCallback<Bitmap> callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        c cVar = new c(callback);
        Activity appletActivity = FinAppEnv.INSTANCE.getAppletActivity(appId);
        if (!(appletActivity instanceof FinAppHomeActivity)) {
            appletActivity = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) appletActivity;
        if (finAppHomeActivity == null) {
            cVar.invoke2();
        } else {
            finAppHomeActivity.a().capturePicture(snapShotWholePage, new d(cVar, callback));
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void changMoreMenuRedDotVisibility(String appId, boolean visible) {
        FinAppHomeActivity finAppHomeActivityA;
        AppHost appHostA;
        if (appId == null) {
            finAppHomeActivityA = a();
        } else {
            Activity appletActivity = FinAppEnv.INSTANCE.getAppletActivity(appId);
            if (!(appletActivity instanceof FinAppHomeActivity)) {
                appletActivity = null;
            }
            finAppHomeActivityA = (FinAppHomeActivity) appletActivity;
        }
        if (finAppHomeActivityA == null || (appHostA = finAppHomeActivityA.a()) == null) {
            return;
        }
        appHostA.a(visible);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public FinAppInfo getAppletInfo() {
        AppHost appHostA;
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA == null || (appHostA = finAppHomeActivityA.a()) == null) {
            return null;
        }
        return appHostA.getC();
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public String getCurrentAppletId() {
        AppHost appHostA;
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA == null || (appHostA = finAppHomeActivityA.a()) == null) {
            return null;
        }
        return appHostA.getAppId();
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void getCurrentWebViewURL(FinCallback<String> callback) {
        String string;
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA != null && (appHostA = finAppHomeActivityA.a()) != null) {
            appHostA.a(new e(callback));
            return;
        }
        FinAppHomeActivity finAppHomeActivityA2 = a();
        if (finAppHomeActivityA2 == null || (string = finAppHomeActivityA2.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
            string = "no applet process";
        }
        callback.onError(Error.ErrorCodeNoAppletProcess, u.a(string, null, 1, null));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void getCurrentWebViewUserAgent(FinCallback<String> callback) {
        String string;
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA != null && (appHostA = finAppHomeActivityA.a()) != null) {
            appHostA.b(new f(callback));
            return;
        }
        FinAppHomeActivity finAppHomeActivityA2 = a();
        if (finAppHomeActivityA2 == null || (string = finAppHomeActivityA2.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
            string = "no applet process";
        }
        callback.onError(Error.ErrorCodeNoAppletProcess, u.a(string, null, 1, null));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public String getFinFileAbsolutePath(String finFilePath) {
        String strSubstring;
        AbsAppletDirProvider appletStoreDirProvider;
        Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
        FinAppInfo appletInfo = getAppletInfo();
        if (appletInfo == null) {
            FLog.d$default("AppletProcessApiManagerImpl", "getFinFileAbsolutePath finAppInfo is null", null, 4, null);
            return null;
        }
        if (!StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null) && !StringsKt.startsWith$default(finFilePath, "finfile://tmp_", false, 2, (Object) null) && !StringsKt.startsWith$default(finFilePath, "finfile://store_", false, 2, (Object) null)) {
            FLog.d$default("AppletProcessApiManagerImpl", "getFinFileAbsolutePath finFilePath invalid", null, 4, null);
            return null;
        }
        if (StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null)) {
            strSubstring = finFilePath.substring(14);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        } else {
            strSubstring = finFilePath.substring(10);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        }
        FLog.d$default("AppletProcessApiManagerImpl", "getFinFileAbsolutePath subName:" + strSubstring, null, 4, null);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        String finStoreName = appletInfo.getFinStoreConfig().getStoreName();
        String frameworkVersion = appletInfo.getFrameworkVersion();
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA == null) {
            FLog.d$default("AppletProcessApiManagerImpl", "finAppHomeActivity is null", null, 4, null);
            return null;
        }
        if (StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null)) {
            Intrinsics.checkExpressionValueIsNotNull(finStoreName, "finStoreName");
            Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "frameworkVersion");
            appletStoreDirProvider = new AppletUsrDirProvider(finAppHomeActivityA, finStoreName, frameworkVersion, this.a);
        } else if (StringsKt.startsWith$default(finFilePath, "finfile://tmp_", false, 2, (Object) null)) {
            Intrinsics.checkExpressionValueIsNotNull(finStoreName, "finStoreName");
            Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "frameworkVersion");
            appletStoreDirProvider = new AppletTempDirProvider(finAppHomeActivityA, finStoreName, frameworkVersion, this.a);
        } else {
            Intrinsics.checkExpressionValueIsNotNull(finStoreName, "finStoreName");
            Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "frameworkVersion");
            appletStoreDirProvider = new AppletStoreDirProvider(finAppHomeActivityA, finStoreName, frameworkVersion, this.a);
        }
        String absolutePath = appletStoreDirProvider.getFileCompat(strSubstring).getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            return absolutePath;
        }
        FLog.d$default("AppletProcessApiManagerImpl", "getFinFileAbsolutePath filePath is empty", null, 4, null);
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void getPrivacyInfo(Context context, FinSimpleCallback<PrivacyInfo> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppInfo appletInfo = getAppletInfo();
        if (appletInfo == null) {
            callback.onError(Error.ErrorCodeAppInfoEmpty, u.a(ContextKt.getLocalResString(context, R.string.fin_applet_app_info_is_empty, new Object[0]), null, 1, null));
            return;
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(appletInfo.getFinStoreConfig());
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finAppInfo.finStoreConfig)");
        AppletApi.a.c(appletApiA, json, this.a, 0L, null, null, 28, null).a(new g(appletInfo, context, callback, callback, context));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void reloadCurrentWebView(FinCallback<Object> callback) {
        String string;
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA != null && (appHostA = finAppHomeActivityA.a()) != null) {
            appHostA.a(callback);
            return;
        }
        FinAppHomeActivity finAppHomeActivityA2 = a();
        if (finAppHomeActivityA2 == null || (string = finAppHomeActivityA2.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
            string = "no applet process";
        }
        callback.onError(Error.ErrorCodeNoAppletProcess, u.a(string, null, 1, null));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void sendCustomEvent(String params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intent intent = new Intent("ACTION_SEND_TO_SERVICE_JS_BRIDGE");
        intent.putExtra("event", "onCustomEvent");
        intent.putExtra("params", params);
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA != null) {
            finAppHomeActivityA.sendBroadcast(intent, CommonKt.broadcastPermission(finAppHomeActivityA));
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void setAppletProcessHandler(IAppletProcessHandler appletProcessHandler) {
        Intrinsics.checkParameterIsNotNull(appletProcessHandler, "appletProcessHandler");
        FinAppProcessClient.INSTANCE.setAppletProcessHandler(appletProcessHandler);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void setMainProcessCallHandler(IAppletProcessApiManager.MainProcessCallHandler mainProcessCallHandler) {
        Intrinsics.checkParameterIsNotNull(mainProcessCallHandler, "mainProcessCallHandler");
        FinAppProcessClient.INSTANCE.setMainProcessCallHandler$finapplet_release(mainProcessCallHandler);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager
    public void updateFloatWindowConfig(FinAppConfig.UIConfig.FloatWindowConfig floatWindowConfig) {
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(floatWindowConfig, "floatWindowConfig");
        FinAppHomeActivity finAppHomeActivityA = a();
        if (finAppHomeActivityA == null || (appHostA = finAppHomeActivityA.a()) == null) {
            return;
        }
        FinAppConfig.UIConfig uiConfig = appHostA.getFinAppConfig().getUiConfig();
        if (uiConfig != null) {
            uiConfig.setFloatWindowConfig(floatWindowConfig);
        }
        appHostA.l0();
    }
}
