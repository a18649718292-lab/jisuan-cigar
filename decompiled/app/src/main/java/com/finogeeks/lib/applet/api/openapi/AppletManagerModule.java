package com.finogeeks.lib.applet.api.openapi;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.f.c.f;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.AppletInfoReqExt;
import com.finogeeks.lib.applet.p012rest.model.GetAppletVersionListReq;
import com.finogeeks.lib.applet.p012rest.model.GetUserManageAppletListReq;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.OkHttpUtil;
import com.umeng.analytics.pro.bt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletManagerModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001b¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/api/openapi/AppletManagerModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "getAppletVersionList", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getUserAppletList", "Lcom/finogeeks/lib/applet/main/host/Host;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "requests$delegate", "Lkotlin/Lazy;", "getRequests", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "requests", "Lkotlin/Lazy;", "requestsDelegate", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletManagerModule extends BaseApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletManagerModule.class), "requests", "getRequests()Ljava/util/concurrent/CopyOnWriteArrayList;"))};
    private final Lazy<CopyOnWriteArrayList<e>> a;
    private final Lazy b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$a */
    /* JADX INFO: compiled from: AppletManagerModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$b */
    /* JADX INFO: compiled from: AppletManagerModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/openapi/AppletManagerModule$getAppletVersionList$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b implements f {
        final /* synthetic */ ICallback b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$b$a */
        /* JADX INFO: compiled from: AppletManagerModule.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ICallback iCallback = b.this.b;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errMsg", AppletManagerModule.this.getContext().getString(R.string.fin_applet_error_code_net_work_error));
                iCallback.onFail(jSONObject);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppletManagerModule.kt */
        static final class RunnableC0045b implements Runnable {
            final /* synthetic */ JSONObject c;

            RunnableC0045b(JSONObject jSONObject) {
                this.c = jSONObject;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.has("errMsg")) {
                    b.this.b.onFail(this.c);
                } else {
                    b.this.b.onSuccess(this.c);
                }
            }
        }

        b(ICallback iCallback) {
            this.b = iCallback;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            ((BaseApi) AppletManagerModule.this).handler.post(new a());
            AppletManagerModule.this.b().remove(call);
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(e call, c0 response) throws JSONException {
            String strR;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            JSONObject jSONObject = new JSONObject();
            try {
                if (response.s()) {
                    d0 d0VarA = response.a();
                    if (d0VarA == null || (strR = d0VarA.r()) == null) {
                        strR = "";
                    }
                    jSONObject.put("data", new JSONObject(strR));
                } else {
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    Context context = AppletManagerModule.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    jSONObject.put("errMsg", apiErrorConvert.getErrorMsg(context));
                }
            } catch (Exception e) {
                e.printStackTrace();
                jSONObject.put("errMsg", AppletManagerModule.this.getContext().getString(R.string.fin_applet_error_code_response_data_invalid));
            }
            ((BaseApi) AppletManagerModule.this).handler.post(new RunnableC0045b(jSONObject));
            AppletManagerModule.this.b().remove(call);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$c */
    /* JADX INFO: compiled from: AppletManagerModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/openapi/AppletManagerModule$getUserAppletList$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements f {
        final /* synthetic */ ICallback b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$c$a */
        /* JADX INFO: compiled from: AppletManagerModule.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ICallback iCallback = c.this.b;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errMsg", AppletManagerModule.this.getContext().getString(R.string.fin_applet_error_code_net_work_error));
                iCallback.onFail(jSONObject);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$c$b */
        /* JADX INFO: compiled from: AppletManagerModule.kt */
        static final class b implements Runnable {
            final /* synthetic */ JSONObject c;

            b(JSONObject jSONObject) {
                this.c = jSONObject;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.has("errMsg")) {
                    c.this.b.onFail(this.c);
                } else {
                    c.this.b.onSuccess(this.c);
                }
            }
        }

        c(ICallback iCallback) {
            this.b = iCallback;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            ((BaseApi) AppletManagerModule.this).handler.post(new a());
            AppletManagerModule.this.b().remove(call);
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(e call, c0 response) throws JSONException {
            String strR;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            JSONObject jSONObject = new JSONObject();
            try {
                if (response.s()) {
                    d0 d0VarA = response.a();
                    if (d0VarA == null || (strR = d0VarA.r()) == null) {
                        strR = "";
                    }
                    jSONObject.put("data", new JSONObject(strR));
                } else {
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    Context context = AppletManagerModule.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    jSONObject.put("errMsg", apiErrorConvert.getErrorMsg(context));
                }
            } catch (Exception e) {
                e.printStackTrace();
                jSONObject.put("errMsg", AppletManagerModule.this.getContext().getString(R.string.fin_applet_error_code_response_data_invalid));
            }
            ((BaseApi) AppletManagerModule.this).handler.post(new b(jSONObject));
            AppletManagerModule.this.b().remove(call);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.a$d */
    /* JADX INFO: compiled from: AppletManagerModule.kt */
    static final class d extends Lambda implements Function0<CopyOnWriteArrayList<e>> {
        public static final d b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<e> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletManagerModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        Lazy<CopyOnWriteArrayList<e>> lazy = LazyKt.lazy(d.b);
        this.a = lazy;
        this.b = lazy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CopyOnWriteArrayList<e> b() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"manageAppletGetList", "manageAppletGetVersions"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -2119774731) {
            if (event.equals("manageAppletGetList")) {
                b(param, callback);
            }
        } else if (iHashCode == -829024142 && event.equals("manageAppletGetVersions")) {
            a(param, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        if (this.a.isInitialized()) {
            Iterator<T> it = b().iterator();
            while (it.hasNext()) {
                ((e) it.next()).cancel();
            }
            b().clear();
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        Intrinsics.checkExpressionValueIsNotNull(bt.at, "this::class.java.simpleName");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("invoke event:%s, param:%s", Arrays.copyOf(new Object[]{"manageAppletGetVersions", jSONObject}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        FLog.d$default(bt.at, str, null, 4, null);
        FinStoreConfig finStoreConfig = this.c.getC().getFinStoreConfig();
        FinAppConfig finAppConfig = this.c.getFinAppConfig();
        String targetAppId = jSONObject.optString("appId");
        String memberUserId = u.b((CharSequence) finAppConfig.getMemberUserId()) ? finAppConfig.getMemberUserId() : finAppConfig.getUserId();
        if (memberUserId == null || memberUserId.length() == 0) {
            iCallback.onFail();
            return;
        }
        String strEncodeContentBySM = finStoreConfig.getEncryptUserId() ? FinClipSDKCoreUtil.b.a().encodeContentBySM(memberUserId) : null;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AppletInfoReqExt("apiServer", finStoreConfig.getApiServer()));
        if (u.b((CharSequence) strEncodeContentBySM)) {
            if (strEncodeContentBySM == null) {
                Intrinsics.throwNpe();
            }
            arrayList.add(new AppletInfoReqExt("encryptedUserId", strEncodeContentBySM));
        } else {
            arrayList.add(new AppletInfoReqExt("userId", memberUserId));
        }
        Intrinsics.checkExpressionValueIsNotNull(targetAppId, "targetAppId");
        GetAppletVersionListReq getAppletVersionListReq = new GetAppletVersionListReq(targetAppId, arrayList);
        getAppletVersionListReq.generateSign(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType());
        a0.a aVarB = new a0.a().b(finStoreConfig.getApiServer() + "/api/v1/mop/runtime/manage/ver-list");
        Intrinsics.checkExpressionValueIsNotNull(aVarB, "Request.Builder()\n            .url(url)");
        a0 request = t.a(aVarB, finStoreConfig.getSdkKey(), finStoreConfig.getFingerprint(), finStoreConfig.getCryptType()).b(b0.a(v.a("application/json; charset=utf-8"), CommonKt.getGSon().toJson(getAppletVersionListReq))).a();
        OkHttpUtil okHttpUtil = this.c.v().getOkHttpUtil();
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        e eVarA = okHttpUtil.a(request);
        b().add(eVarA);
        eVarA.a(new b(iCallback));
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) {
        Intrinsics.checkExpressionValueIsNotNull(bt.at, "this::class.java.simpleName");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object obj = jSONObject;
        if (jSONObject == null) {
            obj = "";
        }
        String str = String.format("invoke event:%s, param:%s", Arrays.copyOf(new Object[]{"manageAppletGetList", obj}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        FLog.d$default(bt.at, str, null, 4, null);
        FinAppInfo c2 = this.c.getC();
        FinStoreConfig finStoreConfig = c2.getFinStoreConfig();
        FinAppConfig finAppConfig = this.c.getFinAppConfig();
        String appId = c2.getAppId();
        if (appId == null || appId.length() == 0) {
            iCallback.onFail();
            return;
        }
        String memberUserId = u.b((CharSequence) finAppConfig.getMemberUserId()) ? finAppConfig.getMemberUserId() : finAppConfig.getUserId();
        if (memberUserId == null || memberUserId.length() == 0) {
            iCallback.onFail();
            return;
        }
        String strEncodeContentBySM = finStoreConfig.getEncryptUserId() ? FinClipSDKCoreUtil.b.a().encodeContentBySM(memberUserId) : null;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AppletInfoReqExt("apiServer", finStoreConfig.getApiServer()));
        if (u.b((CharSequence) strEncodeContentBySM)) {
            if (strEncodeContentBySM == null) {
                Intrinsics.throwNpe();
            }
            arrayList.add(new AppletInfoReqExt("encryptedUserId", strEncodeContentBySM));
        } else {
            arrayList.add(new AppletInfoReqExt("userId", memberUserId));
        }
        GetUserManageAppletListReq getUserManageAppletListReq = new GetUserManageAppletListReq(appId, arrayList);
        getUserManageAppletListReq.generateSign(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType());
        a0.a aVarB = new a0.a().b(finStoreConfig.getApiServer() + "/api/v1/mop/runtime/manage/app-list");
        Intrinsics.checkExpressionValueIsNotNull(aVarB, "Request.Builder()\n            .url(url)");
        a0 request = t.a(aVarB, finStoreConfig.getSdkKey(), finStoreConfig.getFingerprint(), finStoreConfig.getCryptType()).b(b0.a(v.a("application/json; charset=utf-8"), CommonKt.getGSon().toJson(getUserManageAppletListReq))).a();
        OkHttpUtil okHttpUtil = this.c.v().getOkHttpUtil();
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        e eVarA = okHttpUtil.a(request);
        b().add(eVarA);
        eVarA.a(new c(iCallback));
    }
}
