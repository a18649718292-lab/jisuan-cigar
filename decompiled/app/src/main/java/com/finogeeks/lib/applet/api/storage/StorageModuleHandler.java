package com.finogeeks.lib.applet.api.storage;

import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.a0.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: StorageModuleHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0010J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0018J\u001f\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b$\u0010\u0012J%\u0010%\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010\u0010J\u001f\u0010&\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b&\u0010\u0012R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010/\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103¨\u00065"}, d2 = {"Lcom/finogeeks/lib/applet/api/storage/StorageModuleHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/api/SyncApi;", "syncApi", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/api/SyncApi;)V", "", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "batchGetStorage", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "batchGetStorageSync", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "batchSetStorage", "batchSetStorageSync", "clearStorage", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "clearStorageSync", "(Ljava/lang/String;)Ljava/lang/String;", "getStorage", "getStorageInfo", "getStorageInfoSync", "getStorageSync", "", "loadPreferenceSize", "()I", "migratePrefsData", "()V", "removeStorage", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "removeStorageSync", "setStorage", "setStorageSync", "Landroidx/fragment/app/FragmentActivity;", f.X, "Landroidx/fragment/app/FragmentActivity;", "curSize", "I", "Lcom/finogeeks/lib/applet/main/host/Host;", "getPreferenceName", "()Ljava/lang/String;", "preferenceName", "Ljava/io/File;", "spFile", "Ljava/io/File;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class StorageModuleHandler {
    private final FragmentActivity a;
    private int b;
    private File c;
    private final Host d;
    private final SyncApi e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.a0.b$a */
    /* JADX INFO: compiled from: StorageModuleHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public StorageModuleHandler(Host host, SyncApi syncApi) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(syncApi, "syncApi");
        this.d = host;
        this.e = syncApi;
        this.a = host.getL();
        c();
        this.b = b();
    }

    private final String a() {
        return AppletScopeManager.INSTANCE.getLocalMD5PreferenceName(this.d.getAppId(), u.g(this.d.getFinAppConfig().getUserId()));
    }

    private final void c() {
        PrefDelegate.a.a(PrefDelegate.g, this.a, AppletScopeManager.INSTANCE.getLocalPreferenceName(this.d.getAppId(), u.g(this.d.getFinAppConfig().getUserId())), a(), false, 8, null);
    }

    public final String b(String event, JSONObject param) {
        String strOptString;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        FLog.d$default("StorageModuleHandler", "batchSetStorageSync event=" + event + " params=" + param, null, 4, null);
        if (StringsKt.isBlank(a())) {
            return this.e.getFailureRes(event, "PreferenceName is " + a());
        }
        if (this.b >= 10485760) {
            return this.e.getFailureRes(event, this.a.getString(R.string.fin_applet_all_data_max_ten_mb));
        }
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("data");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return this.e.getFailureRes(event, "data is null or empty");
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && ((strOptString = jSONObjectOptJSONObject.optString("key")) == null || StringsKt.isBlank(strOptString))) {
                return this.e.getFailureRes(event, "internal error set DB data fail");
            }
        }
        SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
        int length2 = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length2; i2++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString2 = jSONObjectOptJSONObject2.optString("key");
                if (strOptString2 == null || StringsKt.isBlank(strOptString2)) {
                    return this.e.getFailureRes(event, "internal error set DB data fail");
                }
                String strOptString3 = jSONObjectOptJSONObject2.optString("data");
                if (strOptString3 == null || strOptString3.length() == 0) {
                    return this.e.getFailureRes(event, "value is null");
                }
                if (strOptString2.length() + strOptString3.length() > 1048576) {
                    return this.e.getFailureRes(event, this.a.getString(R.string.fin_applet_single_key_max_one_mb));
                }
                sharedPreferences.edit().putString(strOptString2, strOptString3).apply();
                this.b = b();
            }
        }
        return this.e.getSuccessRes(event).toString();
    }

    public final void d(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (StringsKt.isBlank(a())) {
            callback.onFail();
            return;
        }
        if (this.b >= 10485760) {
            callback.onFail(new JSONObject().put("errMsg", event + ":fail " + this.a.getString(R.string.fin_applet_all_data_max_ten_mb)));
            return;
        }
        String strOptString = param.optString("key");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            CallbackHandlerKt.fail(callback, "key is empty");
            return;
        }
        String strOptString2 = param.optString("data");
        if (strOptString2 == null || strOptString2.length() == 0) {
            callback.onFail();
            return;
        }
        int length = strOptString.length() + strOptString2.length();
        FLog.d$default("StorageModuleHandler", "setStorage dataSize : " + length, null, 4, null);
        if (length > 1048576) {
            callback.onFail(new JSONObject().put("errMsg", event + ":fail " + this.a.getString(R.string.fin_applet_single_key_max_one_mb)));
            return;
        }
        this.a.getSharedPreferences(a(), 0).edit().putString(strOptString, strOptString2).apply();
        this.b = b();
        FLog.d$default("StorageModuleHandler", "setStorage mCurSize : " + this.b, null, 4, null);
        callback.onSuccess(null);
    }

    public final String e(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (StringsKt.isBlank(a())) {
            return this.e.getFailureRes(event, "PreferenceName is " + a());
        }
        if (this.b >= 10485760) {
            return this.e.getFailureRes(event, this.a.getString(R.string.fin_applet_all_data_max_ten_mb));
        }
        String strOptString = param.optString("key");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return this.e.getFailureRes(event, "key is empty");
        }
        String strOptString2 = param.optString("data");
        if (strOptString2 == null || strOptString2.length() == 0) {
            return this.e.getFailureRes(event, "data is " + strOptString2);
        }
        if (strOptString.length() + strOptString2.length() > 1048576) {
            return this.e.getFailureRes(event, this.a.getString(R.string.fin_applet_single_key_max_one_mb));
        }
        this.a.getSharedPreferences(a(), 0).edit().putString(strOptString, strOptString2).apply();
        this.b = b();
        FLog.d$default("StorageModuleHandler", "setStorageSync mCurSize : " + this.b, null, 4, null);
        return this.e.getSuccessRes(event).toString();
    }

    public final String a(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        FLog.d$default("StorageModuleHandler", "batchGetStorageSync event=" + event + " params=" + param, null, 4, null);
        if (StringsKt.isBlank(a())) {
            return this.e.getFailureRes(event, "PreferenceName is " + a());
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            JSONArray jSONArrayOptJSONArray = param.optJSONArray("data");
            if (jSONArrayOptJSONArray != null) {
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                        if (sharedPreferences.contains(strOptString)) {
                            jSONArray.put(sharedPreferences.getString(strOptString, ""));
                        } else {
                            jSONArray.put((Object) null);
                        }
                    }
                    return this.e.getFailureRes(event, "key is empty");
                }
                return this.e.getSuccessRes(event).put("data", jSONArray).toString();
            }
            return this.e.getFailureRes(event, "empty keys");
        } catch (Throwable th) {
            th.printStackTrace();
            return this.e.getFailureRes(event, th.getLocalizedMessage());
        }
    }

    public final void c(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (StringsKt.isBlank(a())) {
            callback.onFail();
            return;
        }
        String strOptString = param.optString("key");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            CallbackHandlerKt.fail(callback, "key is empty");
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            if (!sharedPreferences.contains(strOptString)) {
                callback.onFail(new JSONObject().put("errMsg", event + ":fail data not found"));
                return;
            }
            callback.onSuccess(new JSONObject().put("data", sharedPreferences.getString(strOptString, "")).put("dataType", "String"));
        } catch (JSONException unused) {
            FLog.e$default("StorageModuleHandler", "getStorage assemble result exception!", null, 4, null);
            callback.onFail();
        }
    }

    public final String c(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (StringsKt.isBlank(a())) {
            return this.e.getFailureRes(event, "PreferenceName is " + a());
        }
        String strOptString = param.optString("key");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return this.e.getFailureRes(event, "key is empty");
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            if (!sharedPreferences.contains(strOptString)) {
                return this.e.getFailureRes(event, "data not found");
            }
            return this.e.getSuccessRes(event).put("data", sharedPreferences.getString(strOptString, "")).put("dataType", "String").toString();
        } catch (JSONException e) {
            FLog.e$default("StorageModuleHandler", "getStorage assemble result exception!", null, 4, null);
            return this.e.getFailureRes(event, e.getLocalizedMessage());
        }
    }

    public final void a(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("StorageModuleHandler", "batchGetStorageSync event=" + event + " params=" + param, null, 4, null);
        if (StringsKt.isBlank(a())) {
            callback.onFail(CallbackHandlerKt.apiFail("PreferenceName is " + a()));
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            JSONArray jSONArrayOptJSONArray = param.optJSONArray("keyList");
            if (jSONArrayOptJSONArray == null) {
                callback.onFail(CallbackHandlerKt.apiFail(event, "empty keys"));
                return;
            }
            JSONArray jSONArray = new JSONArray();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                    if (sharedPreferences.contains(strOptString)) {
                        jSONArray.put(sharedPreferences.getString(strOptString, ""));
                    } else {
                        jSONArray.put((Object) null);
                    }
                }
                callback.onFail(CallbackHandlerKt.apiFail(event, "key is empty"));
                return;
            }
            callback.onSuccess(CallbackHandlerKt.apiOk(event).put("dataList", jSONArray));
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            th.printStackTrace();
            String localizedMessage = th.getLocalizedMessage();
            callback.onFail(CallbackHandlerKt.apiFail(event, localizedMessage != null ? localizedMessage : ""));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final String d(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (StringsKt.isBlank(a())) {
            return this.e.getFailureRes(event, "PreferenceName is " + a());
        }
        String strOptString = param.optString("key");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return this.e.getFailureRes(event, "key is empty");
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            String string = sharedPreferences.getString(strOptString, "");
            sharedPreferences.edit().remove(strOptString).apply();
            this.b = b();
            FLog.d$default("StorageModuleHandler", "removeStorageSync mCurSize : " + this.b, null, 4, null);
            return this.e.getSuccessRes(event).put("data", string).toString();
        } catch (JSONException e) {
            FLog.e$default("StorageModuleHandler", "removeStorage assemble result exception!", null, 4, null);
            this.b = b();
            FLog.d$default("StorageModuleHandler", "removeStorageSync mCurSize : " + this.b, null, 4, null);
            return this.e.getFailureRes(event, e.getLocalizedMessage());
        }
    }

    public final void b(String event, JSONObject param, ICallback callback) {
        String strOptString;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("StorageModuleHandler", "batchSetStorage event=" + event + " params=" + param, null, 4, null);
        if (StringsKt.isBlank(a())) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "PreferenceName is " + a()));
            return;
        }
        if (this.b >= 10485760) {
            String string = this.a.getString(R.string.fin_applet_all_data_max_ten_mb);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…plet_all_data_max_ten_mb)");
            callback.onFail(CallbackHandlerKt.apiFail(event, string));
            return;
        }
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("data");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && ((strOptString = jSONObjectOptJSONObject.optString("key")) == null || StringsKt.isBlank(strOptString))) {
                    callback.onFail(CallbackHandlerKt.apiFail(event, "internal error set DB data fail"));
                    return;
                }
            }
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            int length2 = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString2 = jSONObjectOptJSONObject2.optString("key");
                    if (strOptString2 == null || StringsKt.isBlank(strOptString2)) {
                        callback.onFail(CallbackHandlerKt.apiFail(event, "internal error set DB data fail"));
                        return;
                    }
                    String strOptString3 = jSONObjectOptJSONObject2.optString("data");
                    if (strOptString3 == null || strOptString3.length() == 0) {
                        callback.onFail(CallbackHandlerKt.apiFail(event, "value is null"));
                        return;
                    } else {
                        if (strOptString2.length() + strOptString3.length() > 1048576) {
                            String string2 = this.a.getString(R.string.fin_applet_single_key_max_one_mb);
                            Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.stri…et_single_key_max_one_mb)");
                            callback.onFail(CallbackHandlerKt.apiFail(event, string2));
                            return;
                        }
                        sharedPreferences.edit().putString(strOptString2, strOptString3).apply();
                        this.b = b();
                    }
                }
            }
            callback.onSuccess(null);
            return;
        }
        callback.onFail(CallbackHandlerKt.apiFail(event, "data is null or empty"));
    }

    public final void a(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (StringsKt.isBlank(a())) {
            callback.onFail();
            return;
        }
        String strOptString = param.optString("key");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            CallbackHandlerKt.fail(callback, "key is empty");
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            String string = sharedPreferences.getString(strOptString, "");
            sharedPreferences.edit().remove(strOptString).apply();
            this.b = b();
            callback.onSuccess(new JSONObject().put("data", string));
        } catch (JSONException unused) {
            FLog.e$default("StorageModuleHandler", "removeStorage assemble result exception!", null, 4, null);
            this.b = b();
            callback.onFail();
        }
    }

    public final void a(ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.a.getSharedPreferences(a(), 0).edit().clear().apply();
        File file = this.c;
        if (file != null) {
            file.delete();
        }
        this.b = 0;
        callback.onSuccess(null);
    }

    public final String a(String event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.a.getSharedPreferences(a(), 0).edit().clear().apply();
        File file = this.c;
        if (file != null) {
            file.delete();
        }
        this.b = 0;
        String string = this.e.getSuccessRes(event).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "syncApi.getSuccessRes(event).toString()");
        return string;
    }

    public final void b(ICallback callback) {
        Map<String, ?> all;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (StringsKt.isBlank(a())) {
            callback.onFail();
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            JSONArray jSONArray = new JSONArray((Collection) ((sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? null : all.keySet()));
            JSONObject jSONObject = new JSONObject();
            this.b = b();
            jSONObject.put("keys", jSONArray).put("currentSize", this.b / 1024).put("limitSize", 10240);
            callback.onSuccess(jSONObject);
        } catch (JSONException unused) {
            FLog.e$default("StorageModuleHandler", "getStorageInfo assemble result exception!", null, 4, null);
            callback.onFail();
        }
    }

    public final String b(String event) {
        Map<String, ?> all;
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (StringsKt.isBlank(a())) {
            String failureRes = this.e.getFailureRes(event, "PreferenceName is " + a());
            Intrinsics.checkExpressionValueIsNotNull(failureRes, "syncApi.getFailureRes(ev…Name is $preferenceName\")");
            return failureRes;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(a(), 0);
            JSONArray jSONArray = new JSONArray((Collection) ((sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? null : all.keySet()));
            this.b = b();
            String string = this.e.getSuccessRes(event).put("keys", jSONArray).put("currentSize", this.b / 1024).put("limitSize", 10240).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "syncApi.getSuccessRes(ev…_LIMIT / 1024).toString()");
            return string;
        } catch (JSONException e) {
            FLog.e$default("StorageModuleHandler", "getStorageInfo assemble result exception!", null, 4, null);
            String failureRes2 = this.e.getFailureRes(event, e.getLocalizedMessage());
            Intrinsics.checkExpressionValueIsNotNull(failureRes2, "syncApi.getFailureRes(event, e.localizedMessage)");
            return failureRes2;
        }
    }

    private final int b() {
        Set<Map.Entry<String, ?>> setEntrySet;
        int length = 0;
        SharedPreferences preference = this.a.getSharedPreferences(a(), 0);
        Intrinsics.checkExpressionValueIsNotNull(preference, "preference");
        Map<String, ?> all = preference.getAll();
        if (all != null && (setEntrySet = all.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                length = length + ((String) entry.getKey()).length() + String.valueOf(entry.getValue()).length();
            }
        }
        return length;
    }
}
