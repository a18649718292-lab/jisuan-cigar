package com.finogeeks.lib.applet.modules.ext;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.host.Host;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentSize.kt */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final int a(Activity appScreenHeight) {
        Intrinsics.checkParameterIsNotNull(appScreenHeight, "$this$appScreenHeight");
        View viewFindViewById = appScreenHeight.findViewById(R.id.content);
        int measuredHeight = viewFindViewById != null ? viewFindViewById.getMeasuredHeight() : 0;
        if (measuredHeight != 0) {
            return measuredHeight;
        }
        Resources resources = appScreenHeight.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
        return resources.getDisplayMetrics().heightPixels;
    }

    public static final int b(Activity appScreenWidth) {
        Intrinsics.checkParameterIsNotNull(appScreenWidth, "$this$appScreenWidth");
        View viewFindViewById = appScreenWidth.findViewById(R.id.content);
        int measuredWidth = viewFindViewById != null ? viewFindViewById.getMeasuredWidth() : 0;
        if (measuredWidth != 0) {
            return measuredWidth;
        }
        Resources resources = appScreenWidth.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
        return resources.getDisplayMetrics().widthPixels;
    }

    public static final int a(Host floatAppScreenHeight) {
        Intrinsics.checkParameterIsNotNull(floatAppScreenHeight, "$this$floatAppScreenHeight");
        FinAppConfig.UIConfig uiConfig = floatAppScreenHeight.getFinAppConfig().getUiConfig();
        FinAppConfig.UIConfig.FloatWindowConfig floatWindowConfig = uiConfig != null ? uiConfig.getFloatWindowConfig() : null;
        if (floatWindowConfig != null && floatWindowConfig.floatMode) {
            return floatWindowConfig.height;
        }
        int measuredHeight = (floatAppScreenHeight.p().getMeasuredHeight() - floatAppScreenHeight.p().getPaddingTop()) - floatAppScreenHeight.p().getPaddingBottom();
        if (measuredHeight != 0) {
            return measuredHeight;
        }
        Resources resources = floatAppScreenHeight.getL().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
        return resources.getDisplayMetrics().heightPixels;
    }

    public static final int b(Host floatAppScreenWidth) {
        Intrinsics.checkParameterIsNotNull(floatAppScreenWidth, "$this$floatAppScreenWidth");
        FinAppConfig.UIConfig uiConfig = floatAppScreenWidth.getFinAppConfig().getUiConfig();
        FinAppConfig.UIConfig.FloatWindowConfig floatWindowConfig = uiConfig != null ? uiConfig.getFloatWindowConfig() : null;
        if (floatWindowConfig != null && floatWindowConfig.floatMode) {
            return floatWindowConfig.width;
        }
        int measuredWidth = (floatAppScreenWidth.p().getMeasuredWidth() - floatAppScreenWidth.p().getPaddingLeft()) - floatAppScreenWidth.p().getPaddingRight();
        if (measuredWidth != 0) {
            return measuredWidth;
        }
        Resources resources = floatAppScreenWidth.getL().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
        return resources.getDisplayMetrics().widthPixels;
    }
}
