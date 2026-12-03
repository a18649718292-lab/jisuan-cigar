package com.finogeeks.lib.applet.i.backgroudfetch;

import android.app.Application;
import android.webkit.URLUtil;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.d.filestore.BackgroundFetchStore;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.BackgroundFetchData;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.ipc.FinAppAIDLRouter;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.ipc.FinAppProcessPool;
import com.finogeeks.lib.applet.ipc.f;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.api.IAppletApiManager;
import com.finogeeks.lib.applet.utils.ExecutorUtils;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJa\u0010\u0019\u001a\u00020\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J9\u0010)\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010(\u001a\u00020'2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b)\u0010*R#\u00101\u001a\n ,*\u0004\u0018\u00010+0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/modules/backgroudfetch/BackgroundFetchInitializer;", "", "<init>", "()V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "Landroid/app/Application;", "application", "", "backgroundFetchPeriod", "", "canGetPeriodicFetchData", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Landroid/app/Application;I)Z", "", "fetchUrl", "fetchType", "apiUrl", "appId", "userId", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Lcom/finogeeks/lib/applet/db/entity/BackgroundFetchData;", "finCallback", "", "executeGetFetchData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppInfo;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "executeGetPeriodicFetchDataTask", "(ILandroid/app/Application;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "executeGetPreFetchData", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "getBackgroundFetchApplets", "(Landroid/app/Application;)Ljava/util/List;", "isDebugMode", "()Z", ImagesContract.URL, "Lcom/finogeeks/lib/applet/db/filestore/BackgroundFetchStore;", "backgroundFetchStore", "requestFetchData", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/db/filestore/BackgroundFetchStore;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "okHttpClient$delegate", "Lkotlin/Lazy;", "getOkHttpClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "okHttpClient", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundFetchInitializer {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundFetchInitializer.class), "okHttpClient", "getOkHttpClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    private final Lazy a = LazyKt.lazy(new d());

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a$a */
    /* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a$b */
    /* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "times", "", "<anonymous parameter 1>", "Ljava/util/concurrent/ScheduledExecutorService;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function2<Long, ScheduledExecutorService, Unit> {
        final /* synthetic */ Application c;
        final /* synthetic */ int d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a$b$a */
        /* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/finogeeks/lib/applet/modules/backgroudfetch/BackgroundFetchInitializer$executeGetPeriodicFetchDataTask$1$1$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/db/entity/BackgroundFetchData;", "onSuccess", "", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends FinSimpleCallback<BackgroundFetchData> {
            final /* synthetic */ String a;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
            public static final class BinderC0090a extends f.a {
                BinderC0090a() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void a(int i, String str) {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onCancel() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onSuccess(String str) {
                }
            }

            a(String str) {
                this.a = str;
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(BackgroundFetchData result) throws JSONException {
                FinAppInfo.StartParams startParams;
                FinAppInfo.StartParams startParams2;
                FinAppInfo.StartParams startParams3;
                Intrinsics.checkParameterIsNotNull(result, "result");
                super.onSuccess(result);
                FinAppProcessPool finAppProcessPool = FinAppProcessPool.d;
                String appId = this.a;
                Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
                String str = null;
                FinAppProcess finAppProcessA = FinAppProcessPool.a(finAppProcessPool, appId, false, 2, null);
                if (finAppProcessA != null) {
                    IAppletApiManager appletApiManager = FinAppClient.INSTANCE.getAppletApiManager();
                    String appId2 = this.a;
                    Intrinsics.checkExpressionValueIsNotNull(appId2, "appId");
                    FinAppInfo appletInfoFromRunning = appletApiManager.getAppletInfoFromRunning(appId2);
                    JSONObject jSONObjectPut = new JSONObject().put("fetchType", result.getFetchType()).put("fetchedData", result.getFetchedData()).put("timeStamp", result.getTimeStamp()).put("path", (appletInfoFromRunning == null || (startParams3 = appletInfoFromRunning.getStartParams()) == null) ? null : startParams3.pageURL).put(SearchIntents.EXTRA_QUERY, (appletInfoFromRunning == null || (startParams2 = appletInfoFromRunning.getStartParams()) == null) ? null : startParams2.launchParams);
                    if (appletInfoFromRunning != null && (startParams = appletInfoFromRunning.getStartParams()) != null) {
                        str = startParams.scene;
                    }
                    FinAppAIDLRouter.h.a(finAppProcessA, "onBackgroundFetchData", jSONObjectPut.put(com.umeng.ccg.a.j, str).toString(), (Integer) 0, (f.a) new BinderC0090a());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Application application, int i) {
            super(2);
            this.c = application;
            this.d = i;
        }

        public final void a(long j, ScheduledExecutorService scheduledExecutorService) {
            Intrinsics.checkParameterIsNotNull(scheduledExecutorService, "<anonymous parameter 1>");
            List<FinApplet> listA = BackgroundFetchInitializer.this.a(this.c);
            FLog.d$default("BackgroundFetchInitializer", "executeGetPeriodicFetchDataTask: " + j + " ; usedApplets = " + listA.size(), null, 4, null);
            for (FinApplet finApplet : listA) {
                String backgroundFetchUrl = finApplet.getBackgroundFetchUrl();
                if (URLUtil.isNetworkUrl(backgroundFetchUrl)) {
                    String apiUrl = finApplet.getApiUrl();
                    String appId = finApplet.getId();
                    FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                    String userId = finAppConfig != null ? finAppConfig.getUserId() : null;
                    if (BackgroundFetchInitializer.this.a(finApplet, this.c, this.d)) {
                        FLog.d$default("BackgroundFetchInitializer", "executeGetPeriodicFetchDataTask: apiUrl: " + apiUrl + " ; appId: " + appId + " ; userId: " + userId, null, 4, null);
                        BackgroundFetchInitializer backgroundFetchInitializer = BackgroundFetchInitializer.this;
                        Intrinsics.checkExpressionValueIsNotNull(apiUrl, "apiUrl");
                        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
                        backgroundFetchInitializer.a(backgroundFetchUrl, BackgroundFetchData.PERIODIC, apiUrl, appId, userId, this.c, null, new a(appId));
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long l, ScheduledExecutorService scheduledExecutorService) {
            a(l.longValue(), scheduledExecutorService);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a$c */
    /* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
    public static final class c extends FinSimpleCallback<BackgroundFetchData> {
        final /* synthetic */ FragmentActivity a;
        final /* synthetic */ FinAppInfo b;
        final /* synthetic */ Host c;

        c(FragmentActivity fragmentActivity, FinAppInfo finAppInfo, Host host) {
            this.a = fragmentActivity;
            this.b = finAppInfo;
            this.c = host;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(BackgroundFetchData result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            super.onSuccess(result);
            if (this.a.isFinishing() || this.a.isDestroyed()) {
                return;
            }
            FinAppInfo.StartParams startParams = this.b.getStartParams();
            HostBase.sendToServiceJSBridge$default(this.c, "onBackgroundFetchData", new JSONObject().put("fetchType", result.getFetchType()).put("fetchedData", result.getFetchedData()).put("timeStamp", result.getTimeStamp()).put("path", startParams != null ? startParams.pageURL : null).put(SearchIntents.EXTRA_QUERY, startParams != null ? startParams.launchParams : null).put(com.umeng.ccg.a.j, startParams != null ? startParams.scene : null).toString(), 0, null, 8, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a$d */
    /* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
    static final class d extends Lambda implements Function0<x> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            x.b bVarD = new x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            Intrinsics.checkExpressionValueIsNotNull(bVarD, "OkHttpClient.Builder()\n …ut(100, TimeUnit.SECONDS)");
            return t.b(t.a(bVarD, BackgroundFetchInitializer.this.b(), null, 2, null)).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.b.a$e */
    /* JADX INFO: compiled from: BackgroundFetchInitializer.kt */
    public static final class e implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ FinCallback a;
        final /* synthetic */ String b;
        final /* synthetic */ BackgroundFetchStore c;

        e(FinCallback finCallback, String str, BackgroundFetchStore backgroundFetchStore) {
            this.a = finCallback;
            this.b = str;
            this.c = backgroundFetchStore;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            FLog.e("BackgroundFetchInitializer", "requestFetchData onFailure: ", e);
            FinCallback finCallback = this.a;
            if (finCallback != null) {
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                finCallback.onError(Error.ErrorCodeUnknown, message);
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            d0 d0VarA = response.a();
            String strR = d0VarA != null ? d0VarA.r() : null;
            FLog.d$default("BackgroundFetchInitializer", "requestFetchData onResponse: " + strR, null, 4, null);
            if (response.s()) {
                BackgroundFetchData backgroundFetchData = new BackgroundFetchData(this.b, strR, null, 0L, 12, null);
                this.c.c(backgroundFetchData);
                FinCallback finCallback = this.a;
                if (finCallback != null) {
                    finCallback.onSuccess(backgroundFetchData);
                }
            }
        }
    }

    static {
        new a(null);
    }

    private final x a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (x) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b() {
        if (FinAppEnv.INSTANCE.isAppletProcess()) {
            return FinAppEnv.INSTANCE.getFinAppConfig().isDebugMode();
        }
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig != null) {
            return finAppConfig.isDebugMode();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3, String str4, String str5, Application application, FinAppInfo finAppInfo, FinCallback<BackgroundFetchData> finCallback) {
        FinAppInfo.StartParams startParams;
        FinAppInfo.StartParams startParams2;
        FinAppInfo.StartParams startParams3;
        FLog.d$default("BackgroundFetchInitializer", "executeFetchData: " + str + " ; " + str2 + " ; " + str4 + " ; " + str3, null, 4, null);
        try {
            if (URLUtil.isNetworkUrl(str)) {
                BackgroundFetchStore backgroundFetchStoreA = StoreManager.a.a(StoreManager.n, application, false, 2, null).a(str3, str4, str5);
                BackgroundFetchData backgroundFetchDataE = backgroundFetchStoreA.e(BackgroundFetchData.TOKEN);
                String token = backgroundFetchDataE != null ? backgroundFetchDataE.getToken() : null;
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                com.finogeeks.lib.applet.f.c.t tVarE = com.finogeeks.lib.applet.f.c.t.e(str);
                com.finogeeks.lib.applet.f.c.t.a aVarI = tVarE != null ? tVarE.i() : null;
                if (aVarI != null) {
                    aVarI.b(MLApplicationSetting.BundleKeyConstants.AppInfo.APPID, str4);
                }
                if (token != null && token.length() != 0 && aVarI != null) {
                    aVarI.b(BackgroundFetchData.TOKEN, token);
                }
                if (aVarI != null) {
                    aVarI.b("timestamp", String.valueOf(System.currentTimeMillis()));
                }
                if (Intrinsics.areEqual(str2, BackgroundFetchData.PRE)) {
                    String str6 = (finAppInfo == null || (startParams3 = finAppInfo.getStartParams()) == null) ? null : startParams3.pageURL;
                    String str7 = (finAppInfo == null || (startParams2 = finAppInfo.getStartParams()) == null) ? null : startParams2.launchParams;
                    String str8 = (finAppInfo == null || (startParams = finAppInfo.getStartParams()) == null) ? null : startParams.scene;
                    String appVersion = finAppInfo != null ? finAppInfo.getAppVersion() : null;
                    if (str6 != null && str6.length() != 0 && aVarI != null) {
                        aVarI.b("path", str6);
                    }
                    if (str7 != null && str7.length() != 0 && aVarI != null) {
                        aVarI.b(SearchIntents.EXTRA_QUERY, str7);
                    }
                    if (str8 != null && str8.length() != 0 && aVarI != null) {
                        aVarI.b(com.umeng.ccg.a.j, str8);
                    }
                    if (appVersion != null && appVersion.length() != 0 && aVarI != null) {
                        aVarI.b("customMiniprogramVersion", appVersion);
                    }
                }
                a(String.valueOf(aVarI != null ? aVarI.a() : null), str2, backgroundFetchStoreA, finCallback);
            }
        } catch (Exception e2) {
            FLog.e("BackgroundFetchInitializer", "executeGetPreFetchData: ", e2);
        }
    }

    public final void a(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        FragmentActivity l = host.getL();
        FinAppInfo c2 = host.getC();
        String preFetchUrl = c2.getPreFetchUrl();
        String apiServer = c2.getFinStoreConfig().getApiServer();
        String appId = c2.getAppId();
        String userId = host.getFinAppConfig().getUserId();
        FLog.d$default("BackgroundFetchInitializer", "executeGetPreFetchData: apiUrl: " + apiServer + " ; appId: " + appId + " ; userId: " + userId, null, 4, null);
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        Application application = l.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
        a(preFetchUrl, BackgroundFetchData.PRE, apiServer, appId, userId, application, c2, new c(l, c2, host));
    }

    public final void a(int i, Application application) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        if (i == 0) {
            return;
        }
        ExecutorUtils.a(ExecutorUtils.a, new b(application, i), 0L, 600000L, null, false, null, 56, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(FinApplet finApplet, Application application, int i) {
        String apiUrl = finApplet.getApiUrl();
        String appId = finApplet.getId();
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        String userId = finAppConfig != null ? finAppConfig.getUserId() : null;
        StoreManager storeManagerA = StoreManager.a.a(StoreManager.n, application, false, 2, null);
        Intrinsics.checkExpressionValueIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        BackgroundFetchStore backgroundFetchStoreA = storeManagerA.a(apiUrl, appId, userId);
        BackgroundFetchData backgroundFetchDataE = backgroundFetchStoreA.e(BackgroundFetchData.PERIODIC);
        FLog.d$default("BackgroundFetchInitializer", "canGetPeriodicFetchData periodicData = " + CommonKt.getGSon().toJson(backgroundFetchDataE), null, 4, null);
        if (backgroundFetchDataE == null) {
            backgroundFetchStoreA.c(new BackgroundFetchData(BackgroundFetchData.PERIODIC, null, null, 0L, 14, null));
        } else if (System.currentTimeMillis() - backgroundFetchDataE.getTimeStamp() >= 3600000 * i) {
            return true;
        }
        return false;
    }

    private final void a(String str, String str2, BackgroundFetchStore backgroundFetchStore, FinCallback<BackgroundFetchData> finCallback) {
        a().a(new a0.a().b(str).a()).a(new e(finCallback, str2, backgroundFetchStore));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FinApplet> a(Application application) {
        Object next;
        List<FinApplet> listE = StoreManager.a.a(StoreManager.n, application, false, 2, null).b().e();
        if (listE != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listE) {
                String id = ((FinApplet) obj).getId();
                Object arrayList = linkedHashMap.get(id);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(id, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                List list = (List) ((Map.Entry) it.next()).getValue();
                if (list.size() == 1) {
                    arrayList2.add(list.get(0));
                } else {
                    Iterator it2 = list.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            long timeLastUsed = ((FinApplet) next).getTimeLastUsed();
                            do {
                                Object next2 = it2.next();
                                long timeLastUsed2 = ((FinApplet) next2).getTimeLastUsed();
                                if (timeLastUsed < timeLastUsed2) {
                                    next = next2;
                                    timeLastUsed = timeLastUsed2;
                                }
                            } while (it2.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    FinApplet finApplet = (FinApplet) next;
                    if (finApplet != null) {
                        arrayList2.add(finApplet);
                    } else {
                        arrayList2.add(list.get(0));
                    }
                }
            }
            return arrayList2;
        }
        return CollectionsKt.emptyList();
    }
}
