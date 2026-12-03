package com.finogeeks.lib.applet.api.crypto;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.UserCryptoKey;
import com.finogeeks.lib.applet.p012rest.model.UserCryptoKeyReq;
import com.finogeeks.lib.applet.p012rest.model.UserCryptoKeyResp;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.GsonBuilder;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CryptoModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/api/crypto/CryptoModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getLatestUserKey", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "sm4Encrypt", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/rest/model/UserCryptoKey;", "userCryptoKey", "Lcom/finogeeks/lib/applet/rest/model/UserCryptoKey;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CryptoModule extends BaseApi {
    private UserCryptoKey a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$a */
    /* JADX INFO: compiled from: CryptoModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$b */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class b implements com.finogeeks.lib.applet.f.e.d<ApiResponse<UserCryptoKeyResp>> {
        final /* synthetic */ d a;
        final /* synthetic */ e b;
        final /* synthetic */ d c;

        public b(d dVar, e eVar, d dVar2) {
            this.a = dVar;
            this.b = eVar;
            this.c = dVar2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<UserCryptoKeyResp>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            this.c.a(-1, null);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<UserCryptoKeyResp>> call, l<ApiResponse<UserCryptoKeyResp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<UserCryptoKeyResp> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.UserCryptoKeyResp>");
                }
                UserCryptoKeyResp data = apiResponseA.getData();
                if (data == null) {
                    this.a.a(-1, "UserCryptoKeyResp is null");
                    return;
                } else {
                    this.b.a(new UserCryptoKey(data.getEncryptKey(), data.getIv(), data.getVersion(), data.getExpireTime()));
                    return;
                }
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            new Throwable(errorMsg);
            this.c.a(apiErrorConvert != null ? apiErrorConvert.getStatusCode() : -1, apiErrorConvert != null ? apiErrorConvert.getErrorMsg() : null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$c */
    /* JADX INFO: compiled from: CryptoModule.kt */
    static final class c extends Lambda implements Function1<UserCryptoKey, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(UserCryptoKey userCryptoKey) {
            Intrinsics.checkParameterIsNotNull(userCryptoKey, "userCryptoKey");
            FLog.d$default("InnerApi", "getLatestUserKey onSuccess", null, 4, null);
            this.b.onSuccess(new JSONObject().put("encryptKey", userCryptoKey.getEncryptKey()).put("iv", userCryptoKey.getIv()).put("version", userCryptoKey.getVersion()).put("expireTime", userCryptoKey.getExpireTime()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UserCryptoKey userCryptoKey) {
            a(userCryptoKey);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$d */
    /* JADX INFO: compiled from: CryptoModule.kt */
    static final class d extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ICallback iCallback) {
            super(2);
            this.b = iCallback;
        }

        public final void a(int i, String str) {
            FLog.d$default("InnerApi", "getLatestUserKey onFailure " + i + ' ' + str, null, 4, null);
            CallbackHandlerKt.fail(this.b, i + ' ' + str);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            a(num.intValue(), str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$e */
    /* JADX INFO: compiled from: CryptoModule.kt */
    static final class e extends Lambda implements Function1<UserCryptoKey, Unit> {
        final /* synthetic */ c c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(c cVar) {
            super(1);
            this.c = cVar;
        }

        public final void a(UserCryptoKey userCryptoKey) {
            Intrinsics.checkParameterIsNotNull(userCryptoKey, "userCryptoKey");
            CryptoModule.this.a = userCryptoKey;
            this.c.a(userCryptoKey);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UserCryptoKey userCryptoKey) {
            a(userCryptoKey);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$f */
    /* JADX INFO: compiled from: CryptoModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<h, Unit> {
        final /* synthetic */ FinAppInfo b;
        final /* synthetic */ e c;
        final /* synthetic */ d d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$f$a */
        /* JADX INFO: compiled from: CryptoModule.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                f.this.d.a(i, str);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                f.this.d.a(-1, "Canceled");
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                e eVar = f.this.c;
                Object objFromJson = CommonKt.getGSon().fromJson(result, (Class<Object>) UserCryptoKey.class);
                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson<UserCrypto…serCryptoKey::class.java)");
                eVar.a((UserCryptoKey) objFromJson);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.i.a$f$b */
        /* JADX INFO: compiled from: CryptoModule.kt */
        public static final class b implements ExclusionStrategy {
            b() {
            }

            @Override // com.google.gson.ExclusionStrategy
            public boolean shouldSkipClass(Class<?> clazz) {
                Intrinsics.checkParameterIsNotNull(clazz, "clazz");
                return false;
            }

            @Override // com.google.gson.ExclusionStrategy
            public boolean shouldSkipField(FieldAttributes f) {
                Intrinsics.checkParameterIsNotNull(f, "f");
                return Intrinsics.areEqual(f.getName(), "appJson") || Intrinsics.areEqual(f.getName(), "packages") || Intrinsics.areEqual(f.getName(), "info");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(FinAppInfo finAppInfo, e eVar, d dVar) {
            super(1);
            this.b = finAppInfo;
            this.c = eVar;
            this.d = dVar;
        }

        public final void a(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.b(new GsonBuilder().setExclusionStrategies(new b()).create().toJson(this.b), new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CryptoModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"getLatestUserKey", "sm4Encrypt"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -79037461) {
            if (event.equals("sm4Encrypt")) {
                a(param, callback);
            }
        } else if (iHashCode == 650785111 && event.equals("getLatestUserKey")) {
            a(callback);
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String plainText = jSONObject.optString("plainText");
        Intrinsics.checkExpressionValueIsNotNull(plainText, "plainText");
        if (plainText.length() == 0) {
            CallbackHandlerKt.fail(iCallback, "plainText is empty");
            return;
        }
        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(plainText);
        if (strEncodeContentBySM == null || strEncodeContentBySM.length() == 0) {
            CallbackHandlerKt.fail(iCallback, "encrypt failed");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(WiseOpenHianalyticsData.UNION_RESULT, strEncodeContentBySM);
        iCallback.onSuccess(jSONObject2);
    }

    private final void a(ICallback iCallback) {
        c cVar = new c(iCallback);
        d dVar = new d(iCallback);
        e eVar = new e(cVar);
        UserCryptoKey userCryptoKey = this.a;
        if (userCryptoKey != null && userCryptoKey.getExpireTime() > System.currentTimeMillis()) {
            cVar.a(userCryptoKey);
            return;
        }
        FinAppInfo c2 = this.b.getC();
        if (Intrinsics.areEqual(c2.getRequestType(), IFinAppletRequest.Type.LOCAL_INTERFACE.name())) {
            this.b.a("getLatestUserKey", new f(c2, eVar, dVar));
            return;
        }
        FinStoreConfig finStoreConfig = c2.getFinStoreConfig();
        String userId = this.b.getFinAppConfig().getUserId();
        String strEncodeContentBySM = null;
        if (finStoreConfig.getEncryptUserId()) {
            strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(userId);
            userId = null;
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(finStoreConfig);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        String appId = c2.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        UserCryptoKeyReq userCryptoKeyReq = new UserCryptoKeyReq(appId, userId, strEncodeContentBySM);
        userCryptoKeyReq.generateSign(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType());
        appletApiA.a(json, userCryptoKeyReq).a(new b(dVar, eVar, dVar));
    }
}
