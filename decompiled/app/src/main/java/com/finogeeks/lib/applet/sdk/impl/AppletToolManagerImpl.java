package com.finogeeks.lib.applet.sdk.impl;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppManager;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.ipc.FinAppAIDLRouter;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.ipc.FinAppProcessPool;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.sdk.api.IAppletToolManager;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.utils.f1;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletToolManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0016\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/impl/AppletToolManagerImpl;", "Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager;", "<init>", "()V", "", "logMsg", "Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager$LogLevel;", "logLevel", "appletId", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "callback", "", "addConsoleLog", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager$LogLevel;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "eventId", "Lorg/json/JSONObject;", "data", "", "reportEvent", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)Z", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", Performance.EntryName.APP_INFO, "reportInternalEvent", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/client/FinAppInfo;)Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletToolManagerImpl implements IAppletToolManager {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.c$a */
    /* JADX INFO: compiled from: AppletToolManagerImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.c$b */
    /* JADX INFO: compiled from: AppletToolManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/sdk/impl/AppletToolManagerImpl$addConsoleLog$1", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "onCancel", "", "onFailure", "code", "", "message", "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b extends com.finogeeks.lib.applet.ipc.f.a {
        final /* synthetic */ FinSimpleCallback a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.c$b$a */
        /* JADX INFO: compiled from: AppletToolManagerImpl.kt */
        static final class a implements Runnable {
            final /* synthetic */ int c;
            final /* synthetic */ String d;

            a(int i, String str) {
                this.c = i;
                this.d = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FinSimpleCallback finSimpleCallback = b.this.a;
                if (finSimpleCallback != null) {
                    int i = this.c;
                    String str = this.d;
                    if (str == null) {
                        str = "";
                    }
                    finSimpleCallback.onError(i, str);
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppletToolManagerImpl.kt */
        static final class RunnableC0204b implements Runnable {
            final /* synthetic */ String c;

            RunnableC0204b(String str) {
                this.c = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FinSimpleCallback finSimpleCallback = b.this.a;
                if (finSimpleCallback != null) {
                    String str = this.c;
                    if (str == null) {
                        str = "";
                    }
                    finSimpleCallback.onSuccess(str);
                }
            }
        }

        b(FinSimpleCallback finSimpleCallback) {
            this.a = finSimpleCallback;
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void a(int i, String str) {
            f1.a().post(new a(i, str));
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onCancel() {
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onSuccess(String result) {
            f1.a().post(new RunnableC0204b(result));
        }
    }

    static {
        new a(null);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletToolManager
    public void addConsoleLog(String logMsg, IAppletToolManager.LogLevel logLevel, String appletId, FinSimpleCallback<String> callback) {
        String str;
        String string;
        String string2;
        Intrinsics.checkParameterIsNotNull(logMsg, "logMsg");
        Intrinsics.checkParameterIsNotNull(logLevel, "logLevel");
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        FinAppProcess finAppProcessA = FinAppProcessPool.d.a(appletId, false);
        if (finAppProcessA == null) {
            if (callback != null) {
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string2 = contextC.getString(R.string.fin_applet_not_find_by_id)) == null) {
                    string2 = "mini-app not found with appId";
                }
                callback.onError(Error.ErrorCodeAppletNotFound, u.a(string2, null, 1, null));
                return;
            }
            return;
        }
        int i = d.a[logLevel.ordinal()];
        if (i == 1) {
            str = "log";
        } else if (i == 2) {
            str = "warn";
        } else if (i == 3) {
            str = com.umeng.analytics.pro.f.U;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "info";
        }
        try {
            FinAppAIDLRouter.h.a(finAppProcessA, "javascript:console." + str + "(\"[FromSDK]\",\"" + u.a(logMsg, 4096) + "\")", new b(callback));
        } catch (Exception e) {
            e.printStackTrace();
            if (callback != null) {
                Context contextC2 = com.finogeeks.lib.applet.utils.f.c();
                if (contextC2 == null || (string = contextC2.getString(R.string.fin_applet_error_code_unknown)) == null) {
                    string = "unknown error";
                }
                callback.onError(Error.ErrorCodeUnknown, string);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletToolManager
    public boolean reportEvent(String appletId, String eventId, JSONObject data) throws JSONException {
        FinApplet applet;
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release == null || (applet = finAppManager$finapplet_release.getApplet(appletId, FinAppletType.RELEASE)) == null) {
            return false;
        }
        data.put("eventName", eventId);
        FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appletId, false, 2, null);
        if (finAppProcessA != null) {
            FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
            String string = data.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "data.toString()");
            finAppAIDLRouter.a(finAppProcessA, eventId, string);
            return true;
        }
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String id = applet.getId();
        if (id == null) {
            id = "";
        }
        String str = id;
        String version = applet.getVersion();
        Integer numValueOf = Integer.valueOf(applet.getSequence());
        Boolean boolValueOf = Boolean.valueOf(applet.getInGrayRelease());
        String frameworkVersion = applet.getFrameworkVersion();
        String groupId = applet.getGroupId();
        String apiUrl = applet.getApiUrl();
        Intrinsics.checkExpressionValueIsNotNull(apiUrl, "finApplet.apiUrl");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string2 = data.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "data.toString()");
        eventRecorder.a(str, version, numValueOf, boolValueOf, frameworkVersion, groupId, apiUrl, jCurrentTimeMillis, string2, data.optInt(TypedValues.TransitionType.S_FROM, 0), IEventRecorder.c.DIRECT);
        return true;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletToolManager
    public boolean reportInternalEvent(String appletId, String eventId, JSONObject data, FinAppInfo appInfo) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        FinApplet applet = finAppManager$finapplet_release != null ? finAppManager$finapplet_release.getApplet(appletId, FinAppletType.RELEASE) : null;
        if (applet == null || (strOptString = applet.getApiUrl()) == null) {
            strOptString = data.optString("apiUrl");
        }
        String apiUrl = strOptString;
        FLog.d$default("AppletToolManagerImpl", "reportInternalEvent: apiUrl:" + apiUrl + " appletId:" + appletId + " eventId:" + eventId, null, 4, null);
        Intrinsics.checkExpressionValueIsNotNull(apiUrl, "apiUrl");
        if (apiUrl.length() == 0) {
            return false;
        }
        if (applet == null || (strOptString2 = applet.getVersion()) == null) {
            strOptString2 = data.optString("appletVersion");
        }
        int sequence = applet != null ? applet.getSequence() : data.optInt("appletSequence", -1);
        boolean inGrayRelease = applet != null ? applet.getInGrayRelease() : data.optBoolean("isGrayVersion", false);
        if (applet == null || (strOptString3 = applet.getFrameworkVersion()) == null) {
            strOptString3 = data.optString("frameworkVersion");
        }
        String str = strOptString3;
        if (applet == null || (strOptString4 = applet.getGroupId()) == null) {
            strOptString4 = data.optString("organId");
        }
        String str2 = strOptString4;
        long jA = s.a(Long.valueOf(data.optLong("timestamp", System.currentTimeMillis())), 0L, 1, null);
        int from = appInfo != null ? appInfo.getFrom() : data.optInt(TypedValues.TransitionType.S_FROM, 0);
        long jA2 = s.a(Long.valueOf(data.optLong("appletShowDuration", 0L)), 0L, 1, null);
        long jA3 = s.a(Long.valueOf(data.optLong("pageShowDuration", 0L)), 0L, 1, null);
        long jA4 = s.a(Long.valueOf(data.optLong("launchDuration", 0L)), 0L, 1, null);
        long jA5 = s.a(Long.valueOf(data.optLong("pageLoadDuration", 0L)), 0L, 1, null);
        long jA6 = s.a(Long.valueOf(data.optLong("appletOpenTime", 0L)), 0L, 1, null);
        String startType = data.optString("startType", EventKt.APPLET_START_TYPE_COLD);
        String path = data.optString("pagePath");
        String pageId = data.optString("pageId", UUID.randomUUID().toString());
        switch (eventId) {
            case "applet_hide":
                AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
                Integer numValueOf = Integer.valueOf(sequence);
                Boolean boolValueOf = Boolean.valueOf(inGrayRelease);
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                eventRecorder.a(appletId, strOptString2, numValueOf, boolValueOf, str, str2, apiUrl, jA, jA2, path, from, IEventRecorder.c.DIRECT);
                return true;
            case "applet_show":
                CommonKt.getEventRecorder().a(appletId, strOptString2, Integer.valueOf(sequence), Boolean.valueOf(inGrayRelease), str, str2, apiUrl, jA, from, IEventRecorder.c.DIRECT);
                return true;
            case "applet_launch":
                CommonKt.getEventRecorder().c(appletId, strOptString2, Integer.valueOf(sequence), Boolean.valueOf(inGrayRelease), str, str2, apiUrl, jA, from, IEventRecorder.c.DIRECT);
                return true;
            case "applet_close":
                AbsEventRecorder eventRecorder2 = CommonKt.getEventRecorder();
                Integer numValueOf2 = Integer.valueOf(sequence);
                Boolean boolValueOf2 = Boolean.valueOf(inGrayRelease);
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                eventRecorder2.a(appletId, strOptString2, numValueOf2, boolValueOf2, str, str2, apiUrl, jA, jA6, jA, path, from, IEventRecorder.c.DIRECT);
                return true;
            case "applet_start":
                AbsEventRecorder eventRecorder3 = CommonKt.getEventRecorder();
                Integer numValueOf3 = Integer.valueOf(sequence);
                Boolean boolValueOf3 = Boolean.valueOf(inGrayRelease);
                Intrinsics.checkExpressionValueIsNotNull(startType, "startType");
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                eventRecorder3.a(appletId, strOptString2, numValueOf3, boolValueOf3, str, str2, apiUrl, jA4, "", jA, startType, path, from, IEventRecorder.c.DIRECT);
                return true;
            case "page_hide":
                AbsEventRecorder eventRecorder4 = CommonKt.getEventRecorder();
                Integer numValueOf4 = Integer.valueOf(sequence);
                Boolean boolValueOf4 = Boolean.valueOf(inGrayRelease);
                Intrinsics.checkExpressionValueIsNotNull(pageId, "pageId");
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                eventRecorder4.b(appletId, strOptString2, numValueOf4, boolValueOf4, str, str2, apiUrl, pageId, path, jA, jA3, from, IEventRecorder.c.DIRECT);
                return true;
            case "page_load":
                AbsEventRecorder eventRecorder5 = CommonKt.getEventRecorder();
                Integer numValueOf5 = Integer.valueOf(sequence);
                Boolean boolValueOf5 = Boolean.valueOf(inGrayRelease);
                Intrinsics.checkExpressionValueIsNotNull(pageId, "pageId");
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                eventRecorder5.a(appletId, strOptString2, numValueOf5, boolValueOf5, str, str2, apiUrl, pageId, path, jA, jA5, from, IEventRecorder.c.DIRECT);
                return true;
            case "page_show":
                AbsEventRecorder eventRecorder6 = CommonKt.getEventRecorder();
                Integer numValueOf6 = Integer.valueOf(sequence);
                Boolean boolValueOf6 = Boolean.valueOf(inGrayRelease);
                Intrinsics.checkExpressionValueIsNotNull(pageId, "pageId");
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                eventRecorder6.a(appletId, strOptString2, numValueOf6, boolValueOf6, str, str2, apiUrl, pageId, path, jA, from, IEventRecorder.c.DIRECT);
                return true;
            default:
                return false;
        }
    }
}
