package com.finogeeks.lib.applet.modules.log;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.state.IFinAppletState;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.xlog.XLogLevel;
import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FLogUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u001a\u001a\u0010\u0007\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0000\u001a6\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¨\u0006\u0013"}, d2 = {"logAppletStatus", "", "appId", "", TypedValues.TransitionType.S_FROM, "Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", TypedValues.TransitionType.S_TO, "logDownloadRequest", ImagesContract.URL, "logDownloadResponse", "success", "", "fileName", f.U, "logFinSdkInit", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "logOfflinePackage", NotificationCompat.CATEGORY_MESSAGE, "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class FLogUtilsKt {
    public static final void logAppletStatus(String str, IFinAppletState from, IFinAppletState to) {
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(to, "to");
        FLog.i$default(FLogCommonTag.APPLET_STATUS, "[appId=" + str + "] from " + IFinAppletState.a.a(from) + " to " + IFinAppletState.a.a(to), null, 4, null);
    }

    public static final void logDownloadRequest(String str, String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        FLog.i$default(FLogCommonTag.DOWNLOAD, "[appId=" + str + "] will download url:" + url, null, 4, null);
    }

    public static final void logDownloadResponse(boolean z, String str, String url, String str2, String str3) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (z) {
            FLog.i$default(FLogCommonTag.DOWNLOAD, "[appId=" + str + "] download success url:" + url + " fileName:" + str2, null, 4, null);
            return;
        }
        FLog.w$default(FLogCommonTag.DOWNLOAD, "[appId=" + str + "] download fail url:" + url + " fileName:" + str2 + " error:" + str3, null, 4, null);
    }

    public static final void logFinSdkInit(FinAppConfig finAppConfig) {
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        if (!FLog.INSTANCE.isEnableLog() || FLog.INSTANCE.getLogLevel().compareTo(XLogLevel.LEVEL_INFO) > 0) {
            return;
        }
        FLog.i$default(FLogCommonTag.SDK_INIT, CommonKt.getGSon().toJson(finAppConfig), null, 4, null);
    }

    public static final void logOfflinePackage(String msg) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        FLog.i$default(FLogCommonTag.OFFLINE_PACKAGE, msg, null, 4, null);
    }
}
