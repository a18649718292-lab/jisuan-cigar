package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAppletTraceManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J4\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000f0\u0007H&J8\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H&¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletTraceManager;", "", "deleteAllAppletTraceLogFiles", "", f.X, "Landroid/content/Context;", "callback", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "deleteAppletTraceLogFile", "", ImageEditeActivity.EXTRA_FILE_PATH, "", "getAppletTraceLogs", "apiServer", "appId", "", "reportAppletTraceLog", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAppletTraceManager {
    void deleteAllAppletTraceLogFiles(Context context, FinCallback<Object> callback);

    boolean deleteAppletTraceLogFile(Context context, String filePath);

    void getAppletTraceLogs(Context context, String apiServer, String appId, FinCallback<List<String>> callback);

    void reportAppletTraceLog(Context context, String apiServer, String appId, String filePath, FinCallback<Object> callback);
}
