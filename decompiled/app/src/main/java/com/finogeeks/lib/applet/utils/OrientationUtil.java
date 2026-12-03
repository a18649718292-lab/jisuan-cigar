package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.about.AboutAppletActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeLocationSettingActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeManageActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity;
import com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerActivity;
import com.finogeeks.lib.applet.modules.store.FinAppletTypeInfoActivity;
import com.finogeeks.lib.applet.modules.webview.WebViewActivity;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrientationUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/utils/OrientationUtil;", "", "()V", "checkConfigOrientation", "", q2.b, "Lcom/finogeeks/lib/applet/modules/base/BaseActivity;", "configOrientation", "shouldConfig", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class OrientationUtil {
    public static final OrientationUtil a = new OrientationUtil();

    private OrientationUtil() {
    }

    private final boolean b(BaseActivity baseActivity) {
        return (baseActivity instanceof AboutAppletActivity) || (baseActivity instanceof AppletScopeLocationSettingActivity) || (baseActivity instanceof AppletScopeManageActivity) || (baseActivity instanceof AppletScopeSettingActivity) || (baseActivity instanceof FeedBackBaseActivity) || (baseActivity instanceof FinAppletTypeInfoActivity) || (baseActivity instanceof MediaViewerActivity) || (baseActivity instanceof WebViewActivity);
    }

    @JvmStatic
    public static final void configOrientation(BaseActivity activity) {
        int commonUISupportOrientation;
        FinAppConfig.UIConfig uiConfig;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (FinAppEnv.INSTANCE.isAppletProcess()) {
            FinAppConfig.UIConfig uiConfig2 = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
            Intrinsics.checkExpressionValueIsNotNull(uiConfig2, "FinAppEnv.finAppConfig.uiConfig");
            commonUISupportOrientation = uiConfig2.getCommonUISupportOrientation();
        } else {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            commonUISupportOrientation = (finAppConfig == null || (uiConfig = finAppConfig.getUiConfig()) == null) ? -3 : uiConfig.getCommonUISupportOrientation();
        }
        if (commonUISupportOrientation > -2) {
            activity.setRequestedOrientation(commonUISupportOrientation);
        }
    }

    public final void a(BaseActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (b(activity)) {
            configOrientation(activity);
        }
    }
}
