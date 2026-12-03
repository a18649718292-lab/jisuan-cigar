package com.finogeeks.lib.applet.modules.userprofile;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import org.json.JSONObject;

/* JADX INFO: compiled from: IUserProfileHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/userprofile/IUserProfileHandler;", "", "getUserProfileWithAppletInfo", "", f.X, "Landroid/content/Context;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "callback", "Lcom/finogeeks/lib/applet/modules/userprofile/IUserProfileHandler$UserProfileCallback;", "Companion", "UserProfileCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IUserProfileHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: IUserProfileHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/userprofile/IUserProfileHandler$Companion;", "", "()V", "TAG", "", "getInstance", "Lcom/finogeeks/lib/applet/modules/userprofile/IUserProfileHandler;", "className", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "IUserProfileHandler";

        private Companion() {
        }

        public final IUserProfileHandler getInstance(String className) {
            if (className == null) {
                return null;
            }
            try {
                if (className.length() == 0) {
                    return null;
                }
                Object objNewInstance = Class.forName(className).newInstance();
                if (objNewInstance != null) {
                    return (IUserProfileHandler) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.modules.userprofile.IUserProfileHandler");
            } catch (Exception e) {
                e.printStackTrace();
                FLog.e(TAG, "create IUserProfileHandler fail", e);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: IUserProfileHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/modules/userprofile/IUserProfileHandler$UserProfileCallback;", "", "onError", "", NotificationCompat.CATEGORY_MESSAGE, "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "Lorg/json/JSONObject;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface UserProfileCallback {
        void onError(String msg);

        void onSuccess(JSONObject result);
    }

    void getUserProfileWithAppletInfo(Context context, FinAppInfo finAppInfo, UserProfileCallback callback);
}
