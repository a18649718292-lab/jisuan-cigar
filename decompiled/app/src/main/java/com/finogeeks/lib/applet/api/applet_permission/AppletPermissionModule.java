package com.finogeeks.lib.applet.api.applet_permission;

import android.content.Context;
import android.content.Intent;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletSubscribeDialogCallback;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.AppletTemplateAuthReq;
import com.finogeeks.lib.applet.p012rest.model.AppletTemplateListResp;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateReportAuthInfo;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.IScopeSettingHandler;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletPermissionModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u0011J'\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ[\u0010'\u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2 \u0010\"\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010!\u0012\u0004\u0012\u00020\u000f0 2\u001a\u0010&\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020\u000f0#H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u001cJ\u001f\u0010+\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010\u001cJ%\u0010-\u001a\u00020\u000f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0016\u00103\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101¨\u00065"}, d2 = {"Lcom/finogeeks/lib/applet/api/applet_permission/AppletPermissionModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "authorize", "getSetting", "openSetting", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "finalAuthTemplateList", "Lkotlin/Function1;", "", "onSuccess", "Lkotlin/Function2;", "", "Lcom/finogeeks/lib/applet/rest/model/ApiError;", "onError", "reportSubscribeMessage", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "resultJson", "requestSubscribeList", "requestSubscribeMessage", "originTmplList", "showSubscribeDialog", "(Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "hasHandleSubscribeMessage", "Z", "Lcom/finogeeks/lib/applet/main/host/Host;", "isEnterBackground", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletPermissionModule extends BaseApi {
    private boolean a;
    private boolean b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$a */
    /* JADX INFO: compiled from: AppletPermissionModule.kt */
    public static final class a extends LifecycleObserverAdapter {
        a() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStart() {
            AppletPermissionModule.this.b = false;
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStop() {
            AppletPermissionModule.this.b = true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$b */
    /* JADX INFO: compiled from: AppletPermissionModule.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$c */
    /* JADX INFO: compiled from: AppletPermissionModule.kt */
    static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ AppletScopeBean c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AppletScopeManager appletScopeManager, AppletScopeBean appletScopeBean, ICallback iCallback, String str) {
            super(1);
            this.b = appletScopeManager;
            this.c = appletScopeBean;
            this.d = iCallback;
            this.e = str;
        }

        public final void a(boolean z) {
            this.b.authResultCallback(this.c.getScope(), z);
            if (z) {
                this.d.onSuccess(CallbackHandlerKt.apiOk(this.e));
            } else {
                CallbackHandlerKt.authDeny(this.d, this.e);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$d */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class d implements com.finogeeks.lib.applet.f.e.d<ApiResponse<Map<String, ? extends Integer>>> {
        final /* synthetic */ Function1 a;
        final /* synthetic */ Function2 b;

        public d(Function1 function1, Function2 function2) {
            this.a = function1;
            this.b = function2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<Map<String, ? extends Integer>>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            this.b.invoke(t, null);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<Map<String, ? extends Integer>>> call, l<ApiResponse<Map<String, ? extends Integer>>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<Map<String, ? extends Integer>> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<kotlin.collections.Map<kotlin.String, kotlin.Int>?>");
                }
                this.a.invoke(apiResponseA.getData());
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            this.b.invoke(new Throwable(errorMsg), apiErrorConvert);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$e */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class e implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletTemplateListResp>> {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ JSONObject d;
        final /* synthetic */ JSONObject e;
        final /* synthetic */ ICallback f;

        public e(JSONObject jSONObject, JSONObject jSONObject2, ICallback iCallback, JSONObject jSONObject3, JSONObject jSONObject4, ICallback iCallback2) {
            this.a = jSONObject;
            this.b = jSONObject2;
            this.c = iCallback;
            this.d = jSONObject3;
            this.e = jSONObject4;
            this.f = iCallback2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletTemplateListResp>> call, Throwable t) throws JSONException {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            this.d.put("subscriptionsSetting", this.e);
            this.f.onSuccess(this.d);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletTemplateListResp>> call, l<ApiResponse<AppletTemplateListResp>> response) throws JSONException {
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
                this.d.put("subscriptionsSetting", this.e);
                this.f.onSuccess(this.d);
                return;
            }
            ApiResponse<AppletTemplateListResp> apiResponseA = response.a();
            if (apiResponseA == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.AppletTemplateListResp>");
            }
            AppletTemplateListResp data = apiResponseA.getData();
            if ((data != null ? data.getList() : null) == null) {
                this.a.put("subscriptionsSetting", this.b);
                this.c.onSuccess(this.a);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            for (TemplateInfo templateInfo : data.getList()) {
                if (templateInfo.getMessageTemplateId().length() != 0) {
                    templateInfo.updateAuthResult();
                    jSONObject.put(templateInfo.getMessageTemplateId(), templateInfo.getAuthResult());
                }
            }
            this.b.put("itemSettings", jSONObject);
            this.a.put("subscriptionsSetting", this.b);
            this.c.onSuccess(this.a);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$f */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class f implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletTemplateListResp>> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ ICallback c;

        public f(ICallback iCallback, AppletPermissionModule appletPermissionModule, ICallback iCallback2) {
            this.b = iCallback;
            this.c = iCallback2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletTemplateListResp>> call, Throwable t) throws JSONException {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            JSONObject jSONObject = new JSONObject();
            if (u.b((CharSequence) null) && StringsKt.equals$default(null, "ECODE_MESSAGE_TEMPLATE_NOT_EXIST", false, 2, null)) {
                jSONObject.put("errCode", Error.ErrorCodeServiceUnavailable);
                jSONObject.put("errMsg", "No template data return, verify the template id exist");
                this.c.onFail(jSONObject);
                AppletPermissionModule.this.a = false;
                return;
            }
            if (u.b((CharSequence) null) && StringsKt.equals$default(null, "ECODE_MESSAGE_TEMPLATE_MINI_APP_IS_TEMP", false, 2, null)) {
                jSONObject.put("errCode", 10001);
                jSONObject.put("errMsg", "Subscription messages are not supported for preview MiniPrograms that are not linked to a real MiniProgramID");
                this.c.onFail(jSONObject);
                AppletPermissionModule.this.a = false;
                return;
            }
            if (u.b((CharSequence) null) && StringsKt.equals$default(null, "ECODE_MESSAGE_TEMPLATE_COMMON_ERR", false, 2, null)) {
                jSONObject.put("errCode", Error.ErrorCodeServiceUnavailable);
                jSONObject.put("errMsg", "No template data return, verify the template id exist");
                this.c.onFail(jSONObject);
                AppletPermissionModule.this.a = false;
                return;
            }
            jSONObject.put("errCode", 10002);
            jSONObject.put("errMsg", "Request list fail");
            this.c.onFail(jSONObject);
            AppletPermissionModule.this.a = false;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletTemplateListResp>> call, l<ApiResponse<AppletTemplateListResp>> response) throws JSONException {
            String errorMsg;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            String str = "No template data return, verify the template id exist";
            if (response.d()) {
                ApiResponse<AppletTemplateListResp> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.AppletTemplateListResp>");
                }
                AppletTemplateListResp data = apiResponseA.getData();
                if ((data != null ? data.getList() : null) == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errCode", 10002);
                    jSONObject.put("errMsg", "Request list fail");
                    this.b.onFail(jSONObject);
                    AppletPermissionModule.this.a = false;
                    return;
                }
                List<TemplateInfo> list = data.getList();
                if (!list.isEmpty()) {
                    AppletPermissionModule.this.a(list, this.b);
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errCode", Error.ErrorCodeServiceUnavailable);
                jSONObject2.put("errMsg", "No template data return, verify the template id exist");
                this.b.onFail(jSONObject2);
                AppletPermissionModule.this.a = false;
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg2 = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg2)) {
                errorMsg2 = apiErrorConvert.getBodyError();
            }
            new Throwable(errorMsg2);
            JSONObject jSONObject3 = new JSONObject();
            if (u.b((CharSequence) (apiErrorConvert != null ? apiErrorConvert.getErrcode() : null))) {
                if (StringsKt.equals$default(apiErrorConvert != null ? apiErrorConvert.getErrcode() : null, "ECODE_MESSAGE_TEMPLATE_NOT_EXIST", false, 2, null)) {
                    jSONObject3.put("errCode", Error.ErrorCodeServiceUnavailable);
                    jSONObject3.put("errMsg", "No template data return, verify the template id exist");
                    this.c.onFail(jSONObject3);
                    AppletPermissionModule.this.a = false;
                    return;
                }
            }
            if (u.b((CharSequence) (apiErrorConvert != null ? apiErrorConvert.getErrcode() : null))) {
                if (StringsKt.equals$default(apiErrorConvert != null ? apiErrorConvert.getErrcode() : null, "ECODE_MESSAGE_TEMPLATE_MINI_APP_IS_TEMP", false, 2, null)) {
                    jSONObject3.put("errCode", 10001);
                    jSONObject3.put("errMsg", "Subscription messages are not supported for preview MiniPrograms that are not linked to a real MiniProgramID");
                    this.c.onFail(jSONObject3);
                    AppletPermissionModule.this.a = false;
                    return;
                }
            }
            if (u.b((CharSequence) (apiErrorConvert != null ? apiErrorConvert.getErrcode() : null))) {
                if (StringsKt.equals$default(apiErrorConvert != null ? apiErrorConvert.getErrcode() : null, "ECODE_MESSAGE_TEMPLATE_COMMON_ERR", false, 2, null)) {
                    jSONObject3.put("errCode", Error.ErrorCodeServiceUnavailable);
                    if (apiErrorConvert != null && (errorMsg = apiErrorConvert.getErrorMsg()) != null) {
                        str = errorMsg;
                    }
                    jSONObject3.put("errMsg", str);
                    this.c.onFail(jSONObject3);
                    AppletPermissionModule.this.a = false;
                    return;
                }
            }
            jSONObject3.put("errCode", 10002);
            jSONObject3.put("errMsg", "Request list fail");
            this.c.onFail(jSONObject3);
            AppletPermissionModule.this.a = false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$g */
    /* JADX INFO: compiled from: AppletPermissionModule.kt */
    static final class g extends Lambda implements Function1<Map<String, ? extends Integer>, Unit> {
        final /* synthetic */ List c;
        final /* synthetic */ JSONObject d;
        final /* synthetic */ ICallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(List list, JSONObject jSONObject, ICallback iCallback) {
            super(1);
            this.c = list;
            this.d = jSONObject;
            this.e = iCallback;
        }

        public final void a(Map<String, Integer> map) throws JSONException {
            String str;
            if (map == null) {
                for (TemplateInfo templateInfo : this.c) {
                    this.d.put(templateInfo.getMessageTemplateId(), templateInfo.getAuthResult());
                }
                this.e.onSuccess(this.d);
                AppletPermissionModule.this.a = false;
                return;
            }
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                String key = entry.getKey();
                int iIntValue = entry.getValue().intValue();
                if (iIntValue == 1) {
                    str = "accept";
                } else if (iIntValue != 2) {
                    str = iIntValue != 3 ? null : "ban";
                } else {
                    str = "reject";
                }
                if (str != null) {
                    this.d.put(key, str);
                }
            }
            this.e.onSuccess(this.d);
            AppletPermissionModule.this.a = false;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Integer> map) throws JSONException {
            a(map);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$h */
    /* JADX INFO: compiled from: AppletPermissionModule.kt */
    static final class h extends Lambda implements Function2<Throwable, ApiError, Unit> {
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ICallback iCallback) {
            super(2);
            this.c = iCallback;
        }

        public final void a(Throwable th, ApiError apiError) throws JSONException {
            String errorMsg;
            Intrinsics.checkParameterIsNotNull(th, "<anonymous parameter 0>");
            JSONObject jSONObject = new JSONObject();
            String str = "Request subscribe fail";
            if (u.b((CharSequence) (apiError != null ? apiError.getErrcode() : null))) {
                if (StringsKt.equals$default(apiError != null ? apiError.getErrcode() : null, "ECODE_MESSAGE_TEMPLATE_COMMON_ERR", false, 2, null)) {
                    jSONObject.put("errCode", Error.ErrorCodeInvalidDeviceType);
                    if (apiError != null && (errorMsg = apiError.getErrorMsg()) != null) {
                        str = errorMsg;
                    }
                    jSONObject.put("errMsg", str);
                    this.c.onFail(jSONObject);
                    AppletPermissionModule.this.a = false;
                    return;
                }
            }
            jSONObject.put("errCode", Error.ErrorCodeInvalidDeviceType);
            jSONObject.put("errMsg", "Request subscribe fail");
            this.c.onFail(jSONObject);
            AppletPermissionModule.this.a = false;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th, ApiError apiError) throws JSONException {
            a(th, apiError);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$i */
    /* JADX INFO: compiled from: AppletPermissionModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/api/applet_permission/AppletPermissionModule$showSubscribeDialog$3", "Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletSubscribeDialogCallback;", "onComplete", "", "finalAuthTemplateList", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class i implements AppletSubscribeDialogCallback {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$i$a */
        /* JADX INFO: compiled from: AppletPermissionModule.kt */
        static final class a extends Lambda implements Function1<Map<String, ? extends Integer>, Unit> {
            a() {
                super(1);
            }

            public final void a(Map<String, Integer> map) throws JSONException {
                String str;
                if (map == null) {
                    i iVar = i.this;
                    iVar.c.onSuccess(iVar.b);
                    AppletPermissionModule.this.a = false;
                    return;
                }
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    String key = entry.getKey();
                    int iIntValue = entry.getValue().intValue();
                    if (iIntValue == 1) {
                        str = "accept";
                    } else if (iIntValue != 2) {
                        str = iIntValue != 3 ? null : "ban";
                    } else {
                        str = "reject";
                    }
                    if (str != null) {
                        i.this.b.put(key, str);
                    }
                }
                i iVar2 = i.this;
                iVar2.c.onSuccess(iVar2.b);
                AppletPermissionModule.this.a = false;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Integer> map) throws JSONException {
                a(map);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g.a$i$b */
        /* JADX INFO: compiled from: AppletPermissionModule.kt */
        static final class b extends Lambda implements Function2<Throwable, ApiError, Unit> {
            b() {
                super(2);
            }

            public final void a(Throwable th, ApiError apiError) throws JSONException {
                String errorMsg;
                Intrinsics.checkParameterIsNotNull(th, "<anonymous parameter 0>");
                JSONObject jSONObject = new JSONObject();
                String str = "Request subscribe fail";
                if (u.b((CharSequence) (apiError != null ? apiError.getErrcode() : null))) {
                    if (StringsKt.equals$default(apiError != null ? apiError.getErrcode() : null, "ECODE_MESSAGE_TEMPLATE_COMMON_ERR", false, 2, null)) {
                        jSONObject.put("errCode", Error.ErrorCodeInvalidDeviceType);
                        if (apiError != null && (errorMsg = apiError.getErrorMsg()) != null) {
                            str = errorMsg;
                        }
                        jSONObject.put("errMsg", str);
                        i.this.c.onFail(jSONObject);
                        AppletPermissionModule.this.a = false;
                        return;
                    }
                }
                jSONObject.put("errCode", Error.ErrorCodeInvalidDeviceType);
                jSONObject.put("errMsg", "Request subscribe fail");
                i.this.c.onFail(jSONObject);
                AppletPermissionModule.this.a = false;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th, ApiError apiError) throws JSONException {
                a(th, apiError);
                return Unit.INSTANCE;
            }
        }

        i(JSONObject jSONObject, ICallback iCallback) {
            this.b = jSONObject;
            this.c = iCallback;
        }

        @Override // com.finogeeks.lib.applet.modules.applet_scope.callback.AppletSubscribeDialogCallback
        public void onComplete(List<TemplateInfo> finalAuthTemplateList) throws JSONException {
            Intrinsics.checkParameterIsNotNull(finalAuthTemplateList, "finalAuthTemplateList");
            for (TemplateInfo templateInfo : finalAuthTemplateList) {
                this.b.put(templateInfo.getMessageTemplateId(), templateInfo.getAuthResult());
            }
            AppletPermissionModule.this.a(finalAuthTemplateList, new a(), new b());
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletPermissionModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        host.getLifecycleRegistry().addObserver(new a());
    }

    private final void c(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String userId = this.c.getFinAppConfig().getUserId();
        if (userId == null || userId.length() == 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", 10000);
            jSONObject2.put("errMsg", "UserId not set");
            iCallback.onFail(jSONObject2);
            return;
        }
        if (!(jSONObject.opt("tmplIds") instanceof JSONArray)) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("errCode", 10001);
            jSONObject3.put("errMsg", "parameter error: parameter.tmplIds should be Array");
            iCallback.onFail(jSONObject3);
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tmplIds");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("errCode", 10001);
            jSONObject4.put("errMsg", "TmplIds can't be empty");
            iCallback.onFail(jSONObject4);
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            String string = jSONArrayOptJSONArray.getString(i2);
            if (string == null || string.length() == 0 || string.equals("null")) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("errCode", Error.ErrorCodeDeviceNumLimit);
                jSONObject5.put("errMsg", "Invalid template id");
                iCallback.onFail(jSONObject5);
                return;
            }
            linkedHashSet.add(string);
        }
        if (this.b) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("errCode", Error.ErrorCodeLicenseDomainInvalid);
            jSONObject6.put("errMsg", "Cannot show subscribe message UI");
            iCallback.onFail(jSONObject6);
            return;
        }
        if (linkedHashSet.size() > 3) {
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("errCode", Error.ErrorCodeAppIsForbidden);
            jSONObject7.put("errMsg", "Templates count out of max bounds");
            iCallback.onFail(jSONObject7);
            return;
        }
        if (this.a) {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("errMsg", "last call has not ended");
            iCallback.onFail(jSONObject8);
            return;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.toList(linkedHashSet), ",", null, null, 0, null, null, 62, null);
        FinStoreConfig finStoreConfigX = this.c.x();
        String appId = this.c.getC().getAppId();
        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(userId);
        if (strEncodeContentBySM == null) {
            strEncodeContentBySM = "";
        }
        this.a = true;
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(finStoreConfigX);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        AppletApi.a.a(appletApiA, json, appId, strEncodeContentBySM, strJoinToString$default, 0L, (String) null, (String) null, 112, (Object) null).a(new f(iCallback, this, iCallback));
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -1272165862) {
            if (event.equals("getSetting")) {
                b(event, param, callback);
            }
        } else if (iHashCode == 725240844) {
            if (event.equals("requestSubscribeMessage")) {
                c(param, callback);
            }
        } else if (iHashCode == 1475610601) {
            if (event.equals("authorize")) {
                a(event, param, callback);
            }
        } else if (iHashCode == 1789114534 && event.equals("openSetting")) {
            a(param, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        super.onActivityResult(requestCode, resultCode, data, callback);
        if (requestCode == 1024 && callback != null) {
            String stringExtra = data != null ? data.getStringExtra(AppletScopeSettingActivity.EXTRA_OPEN_SETTING_RESULT) : null;
            if (stringExtra == null || stringExtra.length() == 0) {
                callback.onSuccess(CallbackHandlerKt.apiOk("openSetting"));
                return;
            }
            try {
                callback.onSuccess(new JSONObject(stringExtra));
            } catch (Exception e2) {
                e2.printStackTrace();
                callback.onSuccess(CallbackHandlerKt.apiOk("openSetting"));
            }
        }
    }

    private final void b(String str, JSONObject jSONObject, ICallback iCallback) throws JSONException {
        Object next;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        List<AppletScopeBean> appletScopeList = new AppletScopeManager(context, this.c.getAppId()).getAppletScopeList(false);
        Iterator<T> it = appletScopeList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AppletScopeBean) next).getScope(), AppletScopeBean.SCOPE_USER_LOCATION));
        boolean z = next != null;
        JSONObject jSONObject2 = new JSONObject();
        for (AppletScopeBean appletScopeBean : appletScopeList) {
            if (appletScopeBean.isLocationScope() || appletScopeBean.isLocationBackgroundScope()) {
                AppletScopeBean.Status combineLocationScopeStatus = AppletScopeBean.INSTANCE.getCombineLocationScopeStatus(appletScopeList);
                if (!appletScopeBean.isLocationScope()) {
                    if (!z && combineLocationScopeStatus.isAtLeastAllowWhenUsing()) {
                        jSONObject2.put(AppletScopeBean.SCOPE_USER_LOCATION, true);
                    }
                    jSONObject2.put(appletScopeBean.getScope(), appletScopeBean.isAllow());
                } else if (combineLocationScopeStatus.isAtLeastAllowWhenUsing()) {
                    jSONObject2.put(appletScopeBean.getScope(), true);
                } else {
                    jSONObject2.put(appletScopeBean.getScope(), appletScopeBean.isAllow());
                }
            } else {
                jSONObject2.put(appletScopeBean.getScope(), appletScopeBean.isAllow());
            }
        }
        JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
        jSONObjectApiOk.put("authSetting", jSONObject2);
        if (jSONObject.optBoolean("withSubscriptions", false)) {
            b(jSONObjectApiOk, iCallback);
        } else {
            iCallback.onSuccess(jSONObjectApiOk);
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"openSetting", "getSetting", "authorize", "requestSubscribeMessage"};
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        boolean zOptBoolean = jSONObject.optBoolean("withSubscriptions", false);
        FinAppInfo c2 = this.c.getC();
        IScopeSettingHandler companion = IScopeSettingHandler.INSTANCE.getInstance(this.c.getFinAppConfig().getScopeSettingHandlerClass());
        if (companion != null) {
            FinApplet finApplet = c2.toFinApplet();
            Intrinsics.checkExpressionValueIsNotNull(finApplet, "finAppInfo.toFinApplet()");
            if (companion.customizeSettingPageOnAppletInfo(finApplet)) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                FinApplet finApplet2 = c2.toFinApplet();
                Intrinsics.checkExpressionValueIsNotNull(finApplet2, "finAppInfo.toFinApplet()");
                companion.openCustomizeSettingPage(context, finApplet2);
                return;
            }
        }
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        String appId = c2.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        iCallback.startActivityForResult(IntentsKt.a(context2, appId, c2.getAppTitle(), zOptBoolean, true), 1024);
    }

    public final void a(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String scope = param.optString("scope");
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, this.c.getAppId());
        Intrinsics.checkExpressionValueIsNotNull(scope, "scope");
        AppletScopeBean appletScopeBeanIsScopeValid = appletScopeManager.isScopeValid(scope);
        if (appletScopeBeanIsScopeValid == null) {
            CallbackHandlerKt.invalidScope(callback, event);
            return;
        }
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(appletScopeBeanIsScopeValid);
        appletScopeManager.requestScope(this.c, scopeRequest, new c(appletScopeManager, appletScopeBeanIsScopeValid, callback, event));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<TemplateInfo> list, Function1<? super Map<String, Integer>, Unit> function1, Function2<? super Throwable, ? super ApiError, Unit> function2) {
        ArrayList arrayList = new ArrayList();
        Iterator<TemplateInfo> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TemplateInfo next = it.next();
            if (next.getMessageTemplateId().length() != 0 && next.getEnableStatus() != 2) {
                ArrayList arrayList2 = new ArrayList();
                for (TemplateChannelInfo templateChannelInfo : next.getChannels()) {
                    if (templateChannelInfo.getChannelStatus() == 1) {
                        arrayList2.add(templateChannelInfo.getChannelCode());
                    }
                }
                arrayList.add(new TemplateReportAuthInfo(next.getMessageTemplateId(), arrayList2.size() <= 0 ? 2 : 1, next.getAuthorizationType(), arrayList2));
            }
        }
        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(this.c.getFinAppConfig().getUserId());
        if (strEncodeContentBySM == null) {
            strEncodeContentBySM = "";
        }
        String appId = this.c.getC().getAppId();
        AppletTemplateAuthReq appletTemplateAuthReq = new AppletTemplateAuthReq(appId != null ? appId : "", strEncodeContentBySM, 1, arrayList);
        appletTemplateAuthReq.generateSign(this.c.x().getSdkSecret(), this.c.x().getCryptType());
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(this.c.x());
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(host.finStoreConfig)");
        appletApiA.a(json, appletTemplateAuthReq).a(new d(function1, function2));
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        FinStoreConfig finStoreConfigX = this.c.x();
        String appId = this.c.getC().getAppId();
        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(this.c.getFinAppConfig().getUserId());
        if (strEncodeContentBySM == null) {
            strEncodeContentBySM = "";
        }
        String str = strEncodeContentBySM;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("mainSwitch", true);
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(finStoreConfigX);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        AppletApi.a.a(appletApiA, json, appId, str, 0L, (String) null, (String) null, 56, (Object) null).a(new e(jSONObject, jSONObject2, iCallback, jSONObject, jSONObject2, iCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<TemplateInfo> list, ICallback iCallback) throws JSONException {
        boolean z;
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (TemplateInfo templateInfo : list) {
            if (u.b((CharSequence) templateInfo.getMessageTemplateId()) && u.b((CharSequence) templateInfo.getTitle())) {
                arrayList.add(templateInfo);
                linkedHashSet.add(Integer.valueOf(templateInfo.getSubscribeType()));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", Error.ErrorCodeServiceUnavailable);
            jSONObject.put("errMsg", "No template data return, verify the template id exist");
            iCallback.onFail(jSONObject);
            this.a = false;
            return;
        }
        int size = linkedHashSet.size();
        boolean z2 = true;
        if (size > 1) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", Error.ErrorCodeAppPayExpire);
            jSONObject2.put("errMsg", "Templates type must be same");
            iCallback.onFail(jSONObject2);
            this.a = false;
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        Iterator<TemplateInfo> it = arrayList.iterator();
        boolean z3 = false;
        while (true) {
            if (!it.hasNext()) {
                z2 = z3;
                z = false;
                break;
            }
            TemplateInfo next = it.next();
            if (next.getEnableStatus() == 2) {
                next.updateAuthResult();
                jSONObject3.put(next.getMessageTemplateId(), next.getAuthResult());
            } else if (next.getAuthorizationType() != 2) {
                z = true;
                break;
            } else {
                next.updateAuthResult();
                jSONObject3.put(next.getMessageTemplateId(), next.getAuthResult());
                z3 = true;
            }
        }
        if (!z2) {
            iCallback.onSuccess(jSONObject3);
            this.a = false;
        } else if (!z) {
            a(arrayList, new g(arrayList, jSONObject3, iCallback), new h(iCallback));
        } else {
            if (com.finogeeks.lib.applet.modules.ext.a.d(this.c.getL())) {
                return;
            }
            new AppletSubscribeMessageDialog(this.c.getL(), this.c.getC(), arrayList, this.c.getFinAppConfig(), new i(jSONObject3, iCallback)).show();
        }
    }
}
