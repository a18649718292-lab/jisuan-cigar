package com.finogeeks.lib.applet.modules.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.request.EachPermissionRequest;
import com.finogeeks.lib.applet.modules.permission.request.GroupPermissionRequest;
import com.finogeeks.lib.applet.modules.permission.request.PermissionRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0004\u001a-\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u000b*\u00020\u00072\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002¢\u0006\u0002\u0010\f\u001a\u0099\u0001\u0010\r\u001a\u00020\u000e*\u00020\u00072\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001020\b\u0002\u0010\u0011\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00122\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"filterDeprecatedPermissions", "", "", "permissions", "([Ljava/lang/String;)[Ljava/lang/String;", "askForPermissions", "Lcom/finogeeks/lib/applet/modules/permission/request/GroupPermissionRequest;", "Landroid/app/Activity;", "scopeDetailDesc", "(Landroid/app/Activity;Ljava/lang/String;[Ljava/lang/String;)Lcom/finogeeks/lib/applet/modules/permission/request/GroupPermissionRequest;", "askForPermissionsForEach", "Lcom/finogeeks/lib/applet/modules/permission/request/EachPermissionRequest;", "(Landroid/app/Activity;[Ljava/lang/String;)Lcom/finogeeks/lib/applet/modules/permission/request/EachPermissionRequest;", "checkPermissions", "", "granted", "Lkotlin/Function0;", "showRationale", "Lkotlin/Function3;", "denied", "Lkotlin/Function1;", "disableRequestPermissions", "(Landroid/app/Activity;[Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "isPermissionGranted", "", "Landroid/content/Context;", "permission", "(Landroid/content/Context;[Ljava/lang/String;)Z", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class PermissionKt {
    public static final GroupPermissionRequest askForPermissions(Activity askForPermissions, String str, String... permissions) {
        Intrinsics.checkParameterIsNotNull(askForPermissions, "$this$askForPermissions");
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        if (str != null && StringsKt.startsWith$default(str, "android.permission.", false, 2, (Object) null)) {
            throw new IllegalArgumentException("param:scopeDetailDesc value is wrong!");
        }
        GroupPermissionRequest groupPermissionRequest = new GroupPermissionRequest(str, (String[]) Arrays.copyOf(permissions, permissions.length));
        PermissionsFragment.INSTANCE.obtain(askForPermissions, groupPermissionRequest);
        return groupPermissionRequest;
    }

    public static final EachPermissionRequest askForPermissionsForEach(Activity askForPermissionsForEach, String... permissions) {
        Intrinsics.checkParameterIsNotNull(askForPermissionsForEach, "$this$askForPermissionsForEach");
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        EachPermissionRequest eachPermissionRequest = new EachPermissionRequest(null, (String[]) Arrays.copyOf(permissions, permissions.length));
        PermissionsFragment.INSTANCE.obtain(askForPermissionsForEach, eachPermissionRequest);
        return eachPermissionRequest;
    }

    @Deprecated(message = "Do not use this method, especially in ext sdk, this may cause \"NoSuchMethodError\". Use askForPermissions or askForPermissionsForEach instead.")
    public static final void checkPermissions(Activity activity, String... strArr) {
        checkPermissions$default(activity, strArr, null, null, null, null, 30, null);
    }

    @Deprecated(message = "Do not use this method, especially in ext sdk, this may cause \"NoSuchMethodError\". Use askForPermissions or askForPermissionsForEach instead.")
    public static final void checkPermissions(Activity activity, String[] strArr, Function0<Unit> function0) {
        checkPermissions$default(activity, strArr, function0, null, null, null, 28, null);
    }

    @Deprecated(message = "Do not use this method, especially in ext sdk, this may cause \"NoSuchMethodError\". Use askForPermissions or askForPermissionsForEach instead.")
    public static final void checkPermissions(Activity activity, String[] strArr, Function0<Unit> function0, Function3<? super Activity, ? super String[], ? super Function0<Unit>, Unit> function3) {
        checkPermissions$default(activity, strArr, function0, function3, null, null, 24, null);
    }

    @Deprecated(message = "Do not use this method, especially in ext sdk, this may cause \"NoSuchMethodError\". Use askForPermissions or askForPermissionsForEach instead.")
    public static final void checkPermissions(Activity activity, String[] strArr, Function0<Unit> function0, Function3<? super Activity, ? super String[], ? super Function0<Unit>, Unit> function3, Function1<? super String[], Unit> function1) {
        checkPermissions$default(activity, strArr, function0, function3, function1, null, 16, null);
    }

    @Deprecated(message = "Do not use this method, especially in ext sdk, this may cause \"NoSuchMethodError\". Use askForPermissions or askForPermissionsForEach instead.")
    public static final void checkPermissions(final Activity checkPermissions, final String[] permissions, final Function0<Unit> function0, final Function3<? super Activity, ? super String[], ? super Function0<Unit>, Unit> function3, final Function1<? super String[], Unit> function1, final Function0<Unit> function2) {
        Intrinsics.checkParameterIsNotNull(checkPermissions, "$this$checkPermissions");
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        checkPermissions.runOnUiThread(new Runnable() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionKt.checkPermissions.1
            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = permissions;
                if (strArr.length == 0) {
                    Function0 function4 = function0;
                    if (function4 != null) {
                        return;
                    }
                    return;
                }
                if (PermissionKt.isPermissionGranted(checkPermissions, (String[]) Arrays.copyOf(strArr, strArr.length))) {
                    Function0 function5 = function0;
                    if (function5 != null) {
                        return;
                    }
                    return;
                }
                if (!FinAppProcess.INSTANCE.a(checkPermissions)) {
                    FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                    if (Intrinsics.areEqual((Object) (finAppConfig != null ? Boolean.valueOf(finAppConfig.isDisableRequestPermissions()) : null), (Object) true)) {
                        Function0 function6 = function2;
                        if (function6 != null) {
                            return;
                        }
                        return;
                    }
                } else if (FinAppEnv.INSTANCE.getFinAppConfig().isDisableRequestPermissions()) {
                    Function0 function7 = function2;
                    if (function7 != null) {
                        return;
                    }
                    return;
                }
                Activity activity = checkPermissions;
                String[] strArr2 = permissions;
                PermissionKt.askForPermissions(activity, null, (String[]) Arrays.copyOf(strArr2, strArr2.length)).onShowRationale(new Function2<List<? extends String>, PermissionRequest.RationaleHandler, Unit>() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionKt.checkPermissions.1.1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list, PermissionRequest.RationaleHandler rationaleHandler) {
                        invoke2((List<String>) list, rationaleHandler);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<String> list, final PermissionRequest.RationaleHandler handler) {
                        Intrinsics.checkParameterIsNotNull(list, "list");
                        Intrinsics.checkParameterIsNotNull(handler, "handler");
                        FLog.d$default("PermissionKt", "checkPermissions-onShowRationale " + CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null), null, 4, null);
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        Function3 function8 = function3;
                        if (function8 == null) {
                            handler.proceed();
                            return;
                        }
                        Activity activity2 = checkPermissions;
                        Object[] array = list.toArray(new String[0]);
                        if (array == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        function8.invoke(activity2, array, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionKt.checkPermissions.1.1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                handler.proceed();
                            }
                        });
                    }
                }).onGranted(function0).onDenied(function1).go();
            }
        });
    }

    public static /* synthetic */ void checkPermissions$default(Activity activity, String[] strArr, Function0 function0, Function3 function3, Function1 function1, Function0 function2, int i, Object obj) {
        checkPermissions(activity, strArr, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? null : function3, (i & 8) != 0 ? null : function1, (i & 16) != 0 ? null : function2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String[] filterDeprecatedPermissions(String[] permissions) {
        int i;
        int i2;
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        ArrayList arrayList = new ArrayList();
        for (String str : permissions) {
            switch (str.hashCode()) {
                case -1142799244:
                    if (!str.equals(PermissionConfig.READ_MEDIA_VISUAL_USER_SELECTED) || Build.VERSION.SDK_INT >= 34) {
                        arrayList.add(str);
                    }
                    break;
                case -406040016:
                    if (!str.equals(PermissionConfig.READ_EXTERNAL_STORAGE) || ((i = Build.VERSION.SDK_INT) >= 23 && i < 33)) {
                        arrayList.add(str);
                    }
                    break;
                case 175802396:
                    if (!str.equals(PermissionConfig.READ_MEDIA_IMAGES) || Build.VERSION.SDK_INT >= 33) {
                        arrayList.add(str);
                    }
                    break;
                case 710297143:
                    if (!str.equals(PermissionConfig.READ_MEDIA_VIDEO) || Build.VERSION.SDK_INT >= 33) {
                        arrayList.add(str);
                    }
                    break;
                case 1365911975:
                    if (!str.equals(PermissionConfig.WRITE_EXTERNAL_STORAGE) || ((i2 = Build.VERSION.SDK_INT) >= 23 && i2 < 29)) {
                        arrayList.add(str);
                    }
                    break;
                default:
                    arrayList.add(str);
                    break;
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        FLog.d$default("PermissionKt", "permissions: " + ArraysKt.joinToString$default(permissions, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + " -> result: " + ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null);
        return strArr;
    }

    public static final boolean isPermissionGranted(Context isPermissionGranted, String... permission) {
        Intrinsics.checkParameterIsNotNull(isPermissionGranted, "$this$isPermissionGranted");
        Intrinsics.checkParameterIsNotNull(permission, "permission");
        for (String str : permission) {
            if (ContextCompat.checkSelfPermission(isPermissionGranted, str) != 0) {
                return false;
            }
        }
        return true;
    }
}
