package com.finogeeks.lib.applet.modules.ext;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.modules.permission.request.GroupPermissionRequest;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Activity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0012\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0003*\u00020\u0004\u001a3\u0010\b\u001a\u00020\u0003*\u00020\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a\n\u0010\u000e\u001a\u00020\f*\u00020\u0004\u001a\n\u0010\u000f\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0010\u001a\u00020\f*\u00020\u0004\u001a\n\u0010\u0011\u001a\u00020\f*\u00020\u0004\u001a'\u0010\u0012\u001a\u00020\u0003*\u00020\u00042\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0013\u001a\u001a\u0010\u0014\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001\u001a\n\u0010\u0016\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0017\u001a\u00020\u0003*\u00020\u0004\u001a=\u0010\u0018\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u001c\u001aJ\u0010\u001d\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u0018\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0004\u0012\u00020\u00030\"2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010 \u001aB\u0010&\u001a\u00020\u0003*\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u0018\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0004\u0012\u00020\u00030\"2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010 \"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"FLAG_IMAGE", "", "addSystemUiFlags", "", "Landroid/app/Activity;", "flags", "clearSystemUiFlags", "enableDisplayCutout", "fullScreenOnBySystemUiFlags", "frontColor", "backgroundColor", "hideNavigation", "", "(Landroid/app/Activity;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "hasSecureFlag", "hideStatusBar", "isFinishingOrDestroyed", "isFullScreenOn", "setStatusBarTransparent", "(Landroid/app/Activity;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setSystemUiFlags", "mask", "setWindowBackgroundTransparent", "showStatusBar", "updateStatusBar", "uiConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "hideNavigationIfFullscreen", "(Landroid/app/Activity;Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "withReadMediaPermission", "mediaFlags", "onGranted", "Lkotlin/Function0;", "onDenied", "Lkotlin/Function1;", "", "", "onDisabledRequest", "withWriteStoragePermissionsCompat", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class a {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.ext.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Activity.kt */
    static final class C0160a extends Lambda implements Function2<Integer, Integer, Boolean> {
        public static final C0160a b = new C0160a();

        C0160a() {
            super(2);
        }

        public final boolean a(int i, int i2) {
            return (i2 | ((~i2) & i)) == i;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2) {
            return Boolean.valueOf(a(num.intValue(), num2.intValue()));
        }
    }

    public static final void a(Activity activity, FinAppConfig.UIConfig uIConfig, Integer num, Integer num2) {
        a(activity, uIConfig, num, num2, false, 8, null);
    }

    public static /* synthetic */ void a(Activity activity, FinAppConfig.UIConfig uIConfig, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        a(activity, uIConfig, num, num2, z);
    }

    public static final void b(Activity clearSystemUiFlags, int i) {
        Intrinsics.checkParameterIsNotNull(clearSystemUiFlags, "$this$clearSystemUiFlags");
        a(clearSystemUiFlags, 0, i);
    }

    public static final void c(Activity hideStatusBar) {
        Intrinsics.checkParameterIsNotNull(hideStatusBar, "$this$hideStatusBar");
        Window window = hideStatusBar.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "window.decorView");
        decorView.setSystemUiVisibility(4);
    }

    public static final boolean d(Activity isFinishingOrDestroyed) {
        Intrinsics.checkParameterIsNotNull(isFinishingOrDestroyed, "$this$isFinishingOrDestroyed");
        return isFinishingOrDestroyed.isFinishing() || isFinishingOrDestroyed.isDestroyed();
    }

    public static final boolean e(Activity isFullScreenOn) {
        Intrinsics.checkParameterIsNotNull(isFullScreenOn, "$this$isFullScreenOn");
        C0160a c0160a = C0160a.b;
        Window window = isFullScreenOn.getWindow();
        if (window == null) {
            return false;
        }
        int i = window.getAttributes().flags;
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "window.decorView");
        return c0160a.a(i, 1024) || c0160a.a(decorView.getSystemUiVisibility(), 4);
    }

    public static final void f(Activity setWindowBackgroundTransparent) {
        Intrinsics.checkParameterIsNotNull(setWindowBackgroundTransparent, "$this$setWindowBackgroundTransparent");
        Window window = setWindowBackgroundTransparent.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "window.decorView");
        decorView.setBackground(null);
    }

    public static final void g(Activity showStatusBar) {
        Intrinsics.checkParameterIsNotNull(showStatusBar, "$this$showStatusBar");
        Window window = showStatusBar.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "window.decorView");
        decorView.setSystemUiVisibility(0);
    }

    public static final void a(Activity updateStatusBar, FinAppConfig.UIConfig uIConfig, Integer num, Integer num2, boolean z) {
        Intrinsics.checkParameterIsNotNull(updateStatusBar, "$this$updateStatusBar");
        Window window = updateStatusBar.getWindow();
        if (window != null) {
            WindowKt.updateStatusBar$default(window, updateStatusBar, uIConfig, num, num2, false, z, 16, null);
        }
    }

    public static final boolean b(Activity hasSecureFlag) {
        WindowManager.LayoutParams attributes;
        Intrinsics.checkParameterIsNotNull(hasSecureFlag, "$this$hasSecureFlag");
        Window window = hasSecureFlag.getWindow();
        return (((window == null || (attributes = window.getAttributes()) == null) ? 0 : attributes.flags) & 8192) != 0;
    }

    public static final void a(Activity setStatusBarTransparent, Integer num, Integer num2) {
        Intrinsics.checkParameterIsNotNull(setStatusBarTransparent, "$this$setStatusBarTransparent");
        Window window = setStatusBarTransparent.getWindow();
        if (window != null) {
            WindowKt.setStatusBarTransparent$default(window, num, num2, false, 4, null);
        }
    }

    public static /* synthetic */ void a(Activity activity, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        a(activity, num, num2, z);
    }

    public static final void a(Activity fullScreenOnBySystemUiFlags, Integer num, Integer num2, boolean z) {
        Intrinsics.checkParameterIsNotNull(fullScreenOnBySystemUiFlags, "$this$fullScreenOnBySystemUiFlags");
        Window window = fullScreenOnBySystemUiFlags.getWindow();
        if (window != null) {
            WindowKt.fullScreenOnBySystemUiFlags(window, num, num2, z);
        }
    }

    public static final void a(Activity addSystemUiFlags, int i) {
        Intrinsics.checkParameterIsNotNull(addSystemUiFlags, "$this$addSystemUiFlags");
        a(addSystemUiFlags, i, i);
    }

    public static final void a(Activity setSystemUiFlags, int i, int i2) {
        View decorView;
        Intrinsics.checkParameterIsNotNull(setSystemUiFlags, "$this$setSystemUiFlags");
        Window window = setSystemUiFlags.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(decorView, "window?.decorView ?: return");
        decorView.setSystemUiVisibility((i & i2) | (decorView.getSystemUiVisibility() & (~i2)));
    }

    public static final void a(Activity enableDisplayCutout) {
        Window window;
        Intrinsics.checkParameterIsNotNull(enableDisplayCutout, "$this$enableDisplayCutout");
        if (Build.VERSION.SDK_INT >= 28 && (window = enableDisplayCutout.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        }
    }

    public static final void a(Activity withWriteStoragePermissionsCompat, Function0<Unit> onGranted, Function1<? super String[], Unit> onDenied, Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(withWriteStoragePermissionsCompat, "$this$withWriteStoragePermissionsCompat");
        Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
        Intrinsics.checkParameterIsNotNull(onDenied, "onDenied");
        int i = Build.VERSION.SDK_INT;
        if (i >= 23 && i < 29) {
            GroupPermissionRequest groupPermissionRequestOnDenied = PermissionKt.askForPermissions(withWriteStoragePermissionsCompat, null, PermissionConfig.WRITE_EXTERNAL_STORAGE).onGranted(onGranted).onDenied(onDenied);
            if (function0 != null) {
                groupPermissionRequestOnDenied.onDisallowByApplet(function0);
            }
            groupPermissionRequestOnDenied.go();
            return;
        }
        onGranted.invoke();
    }

    public static final void a(Activity withReadMediaPermission, int i, Function0<Unit> onGranted, Function1<? super String[], Unit> onDenied, Function0<Unit> function0) {
        String[] strArr;
        Intrinsics.checkParameterIsNotNull(withReadMediaPermission, "$this$withReadMediaPermission");
        Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
        Intrinsics.checkParameterIsNotNull(onDenied, "onDenied");
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = (i & 2) == 2;
            ArrayList arrayList = new ArrayList();
            if (z) {
                arrayList.add(PermissionConfig.READ_MEDIA_IMAGES);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            strArr = (String[]) array;
        } else {
            strArr = new String[]{PermissionConfig.READ_EXTERNAL_STORAGE};
        }
        GroupPermissionRequest groupPermissionRequestOnDenied = PermissionKt.askForPermissions(withReadMediaPermission, null, (String[]) Arrays.copyOf(strArr, strArr.length)).onGranted(onGranted).onDenied(onDenied);
        if (function0 != null) {
            groupPermissionRequestOnDenied.onDisallowByApplet(function0);
        }
        groupPermissionRequestOnDenied.go();
    }
}
