package com.finogeeks.lib.applet.api;

import android.content.Context;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.model.Event;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CallbackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003\u001a\u000e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a%\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012\u001a\u0012\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0016\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003\u001a\f\u0010\u0017\u001a\u00020\u0018*\u0004\u0018\u00010\u0015\u001a\n\u0010\u0019\u001a\u00020\u0014*\u00020\u0015\u001a\u0012\u0010\u001a\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u001b\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u001c\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0003\u001a\n\u0010\u001e\u001a\u00020\u0014*\u00020\u0015\u001a\u0012\u0010\u001f\u001a\u00020\u0014*\u00020\u00152\u0006\u0010 \u001a\u00020\u0003\u001a\u001c\u0010\u001f\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H\u0000\u001a\u0012\u0010#\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003\u001a+\u0010$\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010%\u001a\u0012\u0010&\u001a\u00020\u0014*\u00020\u00152\u0006\u0010'\u001a\u00020\u0003\u001a\u0012\u0010(\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006)"}, d2 = {"apiCancel", "Lorg/json/JSONObject;", WiseOpenHianalyticsData.UNION_API_NAME, "", "apiCancelString", "apiFail", "failMsg", "e", "", "apiFailString", "apiMsg", "apiOk", "apiOkString", "apiOkWithErrNumber", "disableAuthorizedMsg", "unauthorizedMsg", "deniedPermissions", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "apiUnimplemented", "", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "authDeny", "callbackDelegate", "Lcom/finogeeks/lib/applet/ipc/IApiCallback;", "cancelAsFail", "disableAuthorized", "disabled", "fail", "errMsg", "forceCellularNetworkError", "illegalDomain", ImagesContract.URL, "checkResult", "Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;", "invalidScope", "unauthorized", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;Ljava/lang/String;[Ljava/lang/String;)V", "unknownHost", "prefix", "userDeny", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class CallbackHandlerKt {

    /* JADX INFO: compiled from: CallbackHandler.kt */
    public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
        final /* synthetic */ ICallback a;

        a(ICallback iCallback) {
            this.a = iCallback;
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void a(int i, String str) {
            ICallback iCallback = this.a;
            if (iCallback != null) {
                iCallback.onFail();
            }
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onCancel() {
            ICallback iCallback = this.a;
            if (iCallback != null) {
                iCallback.onCancel();
            }
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onSuccess(String str) throws JSONException {
            if (str == null) {
                ICallback iCallback = this.a;
                if (iCallback != null) {
                    iCallback.onFail();
                    return;
                }
                return;
            }
            ICallback iCallback2 = this.a;
            if (iCallback2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", new JSONObject(str));
                iCallback2.onSuccess(jSONObject);
            }
        }
    }

    public static final JSONObject apiCancel(String apiName) throws JSONException {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        JSONObject jSONObjectPut = new JSONObject().put("errMsg", apiName + ":cancel");
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(BaseApi…MSG, \"${apiName}:cancel\")");
        return jSONObjectPut;
    }

    public static final String apiCancelString(String apiName) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        String string = new JSONObject().put("errMsg", apiName + ":cancel").toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(BaseApi…Name}:cancel\").toString()");
        return string;
    }

    public static final JSONObject apiFail(String apiName) throws JSONException {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        JSONObject jSONObjectPut = new JSONObject().put("errMsg", apiName + ":fail");
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(BaseApi…R_MSG, \"${apiName}:fail\")");
        return jSONObjectPut;
    }

    public static final String apiFailString(String apiName) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        String string = new JSONObject().put("errMsg", apiName + ":fail").toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(BaseApi…piName}:fail\").toString()");
        return string;
    }

    public static final JSONObject apiMsg(String failMsg) throws JSONException {
        Intrinsics.checkParameterIsNotNull(failMsg, "failMsg");
        JSONObject jSONObjectPut = new JSONObject().put("errMsg", failMsg);
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(BaseApisManager.ERR_MSG, failMsg)");
        return jSONObjectPut;
    }

    public static final JSONObject apiOk(String apiName) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        JSONObject jSONObjectPut = new JSONObject().put("errMsg", apiName + ":ok");
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(BaseApi…ERR_MSG, \"${apiName}:ok\")");
        return jSONObjectPut;
    }

    public static final String apiOkString(String apiName) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        String string = new JSONObject().put("errMsg", apiName + ":ok").toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(BaseApi…{apiName}:ok\").toString()");
        return string;
    }

    public static final JSONObject apiOkWithErrNumber(String apiName) throws JSONException {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        JSONObject jSONObjectPut = apiOk(apiName).put("errno", 0);
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "apiOk(apiName).put(BaseApisManager.ERR_NO, 0)");
        return jSONObjectPut;
    }

    public static final void apiUnimplemented(ICallback apiUnimplemented, String apiName) {
        Intrinsics.checkParameterIsNotNull(apiUnimplemented, "$this$apiUnimplemented");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        fail(apiUnimplemented, apiName + ":fail api not implemented");
    }

    public static final void authDeny(ICallback authDeny, String apiName) {
        Intrinsics.checkParameterIsNotNull(authDeny, "$this$authDeny");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        fail(authDeny, apiName + ":fail auth deny");
    }

    public static final com.finogeeks.lib.applet.ipc.f callbackDelegate(ICallback iCallback) {
        return new a(iCallback);
    }

    public static final void cancelAsFail(ICallback cancelAsFail) {
        Intrinsics.checkParameterIsNotNull(cancelAsFail, "$this$cancelAsFail");
        Event event = cancelAsFail.getEvent();
        Intrinsics.checkExpressionValueIsNotNull(event, "event");
        String name = event.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "event.name");
        cancelAsFail.onFail(apiFail(name, "cancel"));
    }

    public static final void disableAuthorized(ICallback disableAuthorized, String apiName) {
        Intrinsics.checkParameterIsNotNull(disableAuthorized, "$this$disableAuthorized");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        fail(disableAuthorized, disableAuthorizedMsg(apiName));
    }

    public static final String disableAuthorizedMsg(String apiName) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        return apiName + ":fail unauthorized disableauthorized SDK is prohibited from initiating runtime permission requests";
    }

    public static final void disabled(ICallback disabled, String apiName) {
        Intrinsics.checkParameterIsNotNull(disabled, "$this$disabled");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        fail(disabled, apiName + ":fail disabled");
    }

    public static final void fail(ICallback fail, String errMsg) {
        Intrinsics.checkParameterIsNotNull(fail, "$this$fail");
        Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", errMsg);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        fail.onFail(jSONObject);
    }

    public static final void forceCellularNetworkError(ICallback forceCellularNetworkError) throws JSONException {
        Intrinsics.checkParameterIsNotNull(forceCellularNetworkError, "$this$forceCellularNetworkError");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errMsg", "cellular network is unavailable");
        forceCellularNetworkError.onFail(jSONObject);
    }

    public static final void illegalDomain(ICallback illegalDomain, String apiName, com.finogeeks.lib.applet.i.domain.b checkResult) {
        Intrinsics.checkParameterIsNotNull(illegalDomain, "$this$illegalDomain");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        Intrinsics.checkParameterIsNotNull(checkResult, "checkResult");
        if (checkResult.a()) {
            fail(illegalDomain, apiName + ":fail url in blacklist");
            return;
        }
        if (checkResult.c()) {
            fail(illegalDomain, apiName + ":fail url not in domain list");
            return;
        }
        if (checkResult.d()) {
            fail(illegalDomain, apiName + ":fail port exceeds limit");
            return;
        }
        fail(illegalDomain, apiName + ":fail");
    }

    public static final void invalidScope(ICallback invalidScope, String apiName) {
        Intrinsics.checkParameterIsNotNull(invalidScope, "$this$invalidScope");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        fail(invalidScope, apiName + ":fail invalid scope");
    }

    public static final void unauthorized(ICallback iCallback, String str) {
        unauthorized$default(iCallback, str, null, 2, null);
    }

    public static final void unauthorized(ICallback unauthorized, String apiName, String[] strArr) {
        Intrinsics.checkParameterIsNotNull(unauthorized, "$this$unauthorized");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        fail(unauthorized, unauthorizedMsg(apiName, strArr));
    }

    public static /* synthetic */ void unauthorized$default(ICallback iCallback, String str, String[] strArr, int i, Object obj) {
        if ((i & 2) != 0) {
            strArr = null;
        }
        unauthorized(iCallback, str, strArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    public static final String unauthorizedMsg(String apiName, String[] strArr) {
        List arrayList;
        Object obj;
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        StringBuilder sb = new StringBuilder();
        if (strArr == null || (arrayList = ArraysKt.toMutableList(strArr)) == null) {
            arrayList = new ArrayList();
        }
        if (arrayList.contains("android.permission.ACCESS_FINE_LOCATION") && arrayList.contains("android.permission.ACCESS_COARSE_LOCATION")) {
            arrayList.remove("android.permission.ACCESS_FINE_LOCATION");
        }
        Context contextC = com.finogeeks.lib.applet.utils.f.c();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case "android.permission.ACCESS_FINE_LOCATION":
                    if (contextC != null || (string = contextC.getString(R.string.fin_applet_get_locat_info)) == null) {
                        String string = "Get location information";
                    }
                case "android.permission.READ_EXTERNAL_STORAGE":
                    if (contextC != null || (string = contextC.getString(R.string.fin_applet_read_ext_storage)) == null) {
                        String string2 = "Read external storage";
                    }
                case "android.permission.ACCESS_COARSE_LOCATION":
                    if (contextC != null || (string = contextC.getString(R.string.fin_applet_get_locat_info)) == null) {
                        String string3 = "Get location information";
                    }
                case "android.permission.READ_MEDIA_IMAGES":
                    if (contextC != null || (string2 = contextC.getString(R.string.fin_applet_read_ext_storage)) == null) {
                        String string4 = "Read external storage";
                    }
                case "android.permission.CAMERA":
                    if (contextC == null || (string = contextC.getString(R.string.fin_applet_camera)) == null) {
                        String string5 = "Camera";
                    }
                case "android.permission.WRITE_EXTERNAL_STORAGE":
                    if (contextC == null || (string = contextC.getString(R.string.fin_applet_read_write_ext_storage)) == null) {
                        String string6 = "Read and write external storage";
                    }
                case "android.permission.VIBRATE":
                    if (contextC == null || (string = contextC.getString(R.string.fin_applet_vibration)) == null) {
                        String string7 = "Vibration";
                    }
                case "android.permission.RECORD_AUDIO":
                    if (contextC == null || (string = contextC.getString(R.string.fin_applet_record_audio)) == null) {
                        String string8 = "Record audio";
                    }
                default:
                    obj = Unit.INSTANCE;
                    break;
            }
            arrayList2.add(obj);
        }
        if (sb.length() > 0 && StringsKt.last(sb) == 12289) {
            sb.deleteCharAt(StringsKt.getLastIndex(sb));
        }
        if (sb.length() <= 0) {
            return apiName + ":fail unauthorized";
        }
        return apiName + ":fail unauthorized the user has not granted the permission " + ((Object) sb);
    }

    public static /* synthetic */ String unauthorizedMsg$default(String str, String[] strArr, int i, Object obj) {
        if ((i & 2) != 0) {
            strArr = null;
        }
        return unauthorizedMsg(str, strArr);
    }

    public static final void unknownHost(ICallback unknownHost, String prefix) throws JSONException {
        Intrinsics.checkParameterIsNotNull(unknownHost, "$this$unknownHost");
        Intrinsics.checkParameterIsNotNull(prefix, "prefix");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errno", 600001);
        jSONObject.put("errMsg", prefix + "-105:net::ERR_NAME_NOT_RESOLVED");
        unknownHost.onFail(jSONObject);
    }

    public static final void userDeny(ICallback userDeny, String apiName) {
        Intrinsics.checkParameterIsNotNull(userDeny, "$this$userDeny");
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        fail(userDeny, apiName + ":fail user deny");
    }

    public static final JSONObject apiFail(String apiName, String failMsg) throws JSONException {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        Intrinsics.checkParameterIsNotNull(failMsg, "failMsg");
        JSONObject jSONObjectPut = new JSONObject().put("errMsg", apiName + ":fail " + failMsg);
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(BaseApi…{apiName}:fail $failMsg\")");
        return jSONObjectPut;
    }

    public static final String apiFailString(String apiName, String failMsg) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        Intrinsics.checkParameterIsNotNull(failMsg, "failMsg");
        String string = new JSONObject().put("errMsg", apiName + ":fail " + failMsg).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(BaseApi…ail $failMsg\").toString()");
        return string;
    }

    public static final JSONObject apiFail(String apiName, Throwable e) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        Intrinsics.checkParameterIsNotNull(e, "e");
        String localizedMessage = e.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = e.getClass().getName();
            Intrinsics.checkExpressionValueIsNotNull(localizedMessage, "e::class.java.name");
        }
        return apiFail(apiName, localizedMessage);
    }

    public static final void illegalDomain(ICallback illegalDomain, String url) {
        Intrinsics.checkParameterIsNotNull(illegalDomain, "$this$illegalDomain");
        Intrinsics.checkParameterIsNotNull(url, "url");
        fail(illegalDomain, "request:fail invalid url \"" + url + Typography.quote);
    }
}
