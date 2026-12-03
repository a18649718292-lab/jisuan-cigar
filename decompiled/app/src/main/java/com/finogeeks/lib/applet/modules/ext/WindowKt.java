package com.finogeeks.lib.applet.modules.ext;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Window.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a3\u0010\t\u001a\u00020\u0001*\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001aO\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"fullScreenOnBySystemUiFlags", "", "Landroid/view/Window;", "frontColor", "", "backgroundColor", "hideNavigation", "", "(Landroid/view/Window;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "setStatusBarTransparent", "drawSystemBarBackgrounds", "updateStatusBar", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "uiConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "hideNavigationIfFullscreen", "(Landroid/view/Window;Landroid/content/Context;Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;Ljava/lang/Integer;Ljava/lang/Integer;ZZ)V", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class WindowKt {
    public static final void fullScreenOnBySystemUiFlags(Window window) {
        fullScreenOnBySystemUiFlags$default(window, null, null, false, 7, null);
    }

    public static final void fullScreenOnBySystemUiFlags(Window window, Integer num) {
        fullScreenOnBySystemUiFlags$default(window, num, null, false, 6, null);
    }

    public static final void fullScreenOnBySystemUiFlags(Window window, Integer num, Integer num2) {
        fullScreenOnBySystemUiFlags$default(window, num, num2, false, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    public static final void fullScreenOnBySystemUiFlags(Window fullScreenOnBySystemUiFlags, Integer num, Integer num2, boolean z) {
        boolean zIsLightColor;
        Intrinsics.checkParameterIsNotNull(fullScreenOnBySystemUiFlags, "$this$fullScreenOnBySystemUiFlags");
        View decorView = fullScreenOnBySystemUiFlags.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "decorView");
        fullScreenOnBySystemUiFlags.clearFlags(201327616);
        int i = z ? 5638 : 5124;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23 && (i2 >= 24 || !y0.a() || com.finogeeks.lib.applet.utils.i.a(fullScreenOnBySystemUiFlags))) {
            if (num != null) {
                if (ColorUtil.isLightColor(num.intValue())) {
                    zIsLightColor = false;
                } else {
                    zIsLightColor = true;
                }
            } else if (num2 != null) {
                zIsLightColor = ColorUtil.isLightColor(num2.intValue());
            } else if ((decorView.getSystemUiVisibility() & 8192) == 8192) {
                zIsLightColor = true;
            } else {
                zIsLightColor = false;
            }
            if (zIsLightColor) {
                i |= 8192;
            }
        }
        decorView.setSystemUiVisibility(i);
    }

    public static /* synthetic */ void fullScreenOnBySystemUiFlags$default(Window window, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        fullScreenOnBySystemUiFlags(window, num, num2, z);
    }

    public static final void setStatusBarTransparent(Window window, Integer num, Integer num2) {
        setStatusBarTransparent$default(window, num, num2, false, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public static final void setStatusBarTransparent(Window setStatusBarTransparent, Integer num, Integer num2, boolean z) {
        boolean zIsLightColor;
        Intrinsics.checkParameterIsNotNull(setStatusBarTransparent, "$this$setStatusBarTransparent");
        setStatusBarTransparent.clearFlags(201327616);
        View decorView = setStatusBarTransparent.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "decorView");
        if (z) {
            setStatusBarTransparent.addFlags(Integer.MIN_VALUE);
        }
        if (Build.VERSION.SDK_INT < 24 && y0.a() && !com.finogeeks.lib.applet.utils.i.a(setStatusBarTransparent)) {
            setStatusBarTransparent.setStatusBarColor(-16777216);
            decorView.setSystemUiVisibility(0);
            return;
        }
        if (num != null) {
            if (ColorUtil.isLightColor(num.intValue())) {
                zIsLightColor = false;
            } else {
                zIsLightColor = true;
            }
        } else if (num2 != null) {
            zIsLightColor = ColorUtil.isLightColor(num2.intValue());
        } else {
            zIsLightColor = false;
        }
        if (!zIsLightColor) {
            setStatusBarTransparent.setStatusBarColor(0);
            decorView.setSystemUiVisibility(1024);
        } else if (Build.VERSION.SDK_INT >= 23) {
            setStatusBarTransparent.setStatusBarColor(0);
            decorView.setSystemUiVisibility(9216);
        } else {
            setStatusBarTransparent.setStatusBarColor(1291845632);
            decorView.setSystemUiVisibility(1024);
        }
    }

    public static /* synthetic */ void setStatusBarTransparent$default(Window window, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        setStatusBarTransparent(window, num, num2, z);
    }

    public static final void updateStatusBar(Window window, Context context, FinAppConfig.UIConfig uIConfig, Integer num, Integer num2) {
        updateStatusBar$default(window, context, uIConfig, num, num2, false, false, 48, null);
    }

    public static final void updateStatusBar(Window window, Context context, FinAppConfig.UIConfig uIConfig, Integer num, Integer num2, boolean z) {
        updateStatusBar$default(window, context, uIConfig, num, num2, z, false, 32, null);
    }

    public static final void updateStatusBar(Window updateStatusBar, Context context, FinAppConfig.UIConfig uIConfig, Integer num, Integer num2, boolean z, boolean z2) {
        Intrinsics.checkParameterIsNotNull(updateStatusBar, "$this$updateStatusBar");
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (ContextKt.screenOrientation(context) == 2 && (uIConfig == null || uIConfig.isHideLandscapeStatusBar())) {
            fullScreenOnBySystemUiFlags(updateStatusBar, num, num2, z2);
        } else {
            setStatusBarTransparent(updateStatusBar, num, num2, z);
        }
    }

    public static /* synthetic */ void updateStatusBar$default(Window window, Context context, FinAppConfig.UIConfig uIConfig, Integer num, Integer num2, boolean z, boolean z2, int i, Object obj) {
        updateStatusBar(window, context, uIConfig, num, num2, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2);
    }
}
