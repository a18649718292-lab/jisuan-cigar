package com.finogeeks.lib.applet.sdk.api;

import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.sdk.model.Performance;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: IAppletToolManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0013J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nH&J \u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH&J*\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager;", "", "addConsoleLog", "", "logMsg", "", "logLevel", "Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager$LogLevel;", "appletId", "callback", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "reportEvent", "", "eventId", "data", "Lorg/json/JSONObject;", "reportInternalEvent", Performance.EntryName.APP_INFO, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "LogLevel", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAppletToolManager {

    /* JADX INFO: compiled from: IAppletToolManager.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void addConsoleLog$default(IAppletToolManager iAppletToolManager, String str, LogLevel logLevel, String str2, FinSimpleCallback finSimpleCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addConsoleLog");
            }
            if ((i & 8) != 0) {
                finSimpleCallback = null;
            }
            iAppletToolManager.addConsoleLog(str, logLevel, str2, finSimpleCallback);
        }
    }

    /* JADX INFO: compiled from: IAppletToolManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager$LogLevel;", "", "(Ljava/lang/String;I)V", "LOG", "WARN", "ERROR", "INFO", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum LogLevel {
        LOG,
        WARN,
        ERROR,
        INFO
    }

    void addConsoleLog(String logMsg, LogLevel logLevel, String appletId, FinSimpleCallback<String> callback);

    boolean reportEvent(String appletId, String eventId, JSONObject data);

    boolean reportInternalEvent(String appletId, String eventId, JSONObject data, FinAppInfo appInfo);
}
