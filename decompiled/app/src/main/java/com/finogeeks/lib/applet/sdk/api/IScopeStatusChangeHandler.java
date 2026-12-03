package com.finogeeks.lib.applet.sdk.api;

import android.app.Activity;
import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IScopeStatusChangeHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IScopeStatusChangeHandler;", "", "onScopeStatusChange", "", f.X, "Landroid/content/Context;", "appId", "", "scope", "status", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IScopeStatusChangeHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: IScopeStatusChangeHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IScopeStatusChangeHandler$Companion;", "", "()V", "TAG", "", "getInstance", "Lcom/finogeeks/lib/applet/sdk/api/IScopeStatusChangeHandler;", f.X, "Landroid/content/Context;", "getInstance$finapplet_release", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "IScopeStatusChangeHandler";

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003b  */
        public final /* synthetic */ IScopeStatusChangeHandler getInstance$finapplet_release(Context context) {
            String scopeStatusChangeHandlerClass;
            AppHost appHostA;
            FinAppConfig finAppConfig;
            Intrinsics.checkParameterIsNotNull(context, "context");
            if (FinAppClient.INSTANCE.isFinAppProcess(context)) {
                Activity appletProcessActivity = FinAppProcessClient.INSTANCE.getAppletProcessActivity();
                if (!(appletProcessActivity instanceof FinAppHomeActivity)) {
                    appletProcessActivity = null;
                }
                FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) appletProcessActivity;
                if (finAppHomeActivity == null || (appHostA = finAppHomeActivity.a()) == null || (finAppConfig = appHostA.getFinAppConfig()) == null) {
                    scopeStatusChangeHandlerClass = null;
                } else {
                    scopeStatusChangeHandlerClass = finAppConfig.getScopeStatusChangeHandlerClass();
                }
            } else {
                FinAppConfig finAppConfig2 = FinAppClient.INSTANCE.getFinAppConfig();
                if (finAppConfig2 != null) {
                    scopeStatusChangeHandlerClass = finAppConfig2.getScopeStatusChangeHandlerClass();
                } else {
                    scopeStatusChangeHandlerClass = null;
                }
            }
            if (scopeStatusChangeHandlerClass == null) {
                return null;
            }
            try {
                Object objNewInstance = Class.forName(scopeStatusChangeHandlerClass).newInstance();
                if (objNewInstance != null) {
                    return (IScopeStatusChangeHandler) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IScopeStatusChangeHandler");
            } catch (Exception e) {
                FLog.e(TAG, null, e);
                return null;
            }
        }
    }

    void onScopeStatusChange(Context context, String appId, String scope, AppletScopeBean.Status status);
}
