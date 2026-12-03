package com.finogeeks.lib.applet.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.huawei.hms.network.embedded.q2;
import kotlin.Deprecated;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private static String a;

    public static final String a(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final String b() {
        return a;
    }

    public static final String c(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final ActivityManager.MemoryInfo d(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getSystemService(q2.b);
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    public static final void e(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (a == null) {
            a = c(context);
        }
    }

    @Deprecated(message = "客户对调用getRunningAppProcesses方法比较敏感，应该用其他方式代替")
    public static final boolean f(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getSystemService(q2.b);
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) systemService).getRunningAppProcesses()) {
            if (Intrinsics.areEqual(runningAppProcessInfo.processName, context.getPackageName())) {
                return runningAppProcessInfo.importance != 100;
            }
        }
        return false;
    }

    public static final String b(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.checkExpressionValueIsNotNull(packageName, "context.packageName");
        return a(context, packageName);
    }

    public static final Context c() {
        Activity appletActivity = FinAppEnv.INSTANCE.getAppletActivity();
        return appletActivity != null ? appletActivity : FinAppClient.INSTANCE.getApplication$finapplet_release();
    }

    public static final String a(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            Intrinsics.checkExpressionValueIsNotNull(applicationInfo, "packageManager.getApplicationInfo(packageName, 0)");
            return packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final String a() {
        if (Build.VERSION.SDK_INT < 23) {
            String str = Build.SUPPORTED_ABIS[0];
            Intrinsics.checkExpressionValueIsNotNull(str, "Build.SUPPORTED_ABIS[0]");
            return str;
        }
        if (Process.is64Bit()) {
            String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
            Intrinsics.checkExpressionValueIsNotNull(strArr, "Build.SUPPORTED_64_BIT_ABIS");
            if (!(strArr.length == 0)) {
                String str2 = Build.SUPPORTED_64_BIT_ABIS[0];
                Intrinsics.checkExpressionValueIsNotNull(str2, "Build.SUPPORTED_64_BIT_ABIS[0]");
                return str2;
            }
        } else {
            String[] strArr2 = Build.SUPPORTED_32_BIT_ABIS;
            Intrinsics.checkExpressionValueIsNotNull(strArr2, "Build.SUPPORTED_32_BIT_ABIS");
            if (!(strArr2.length == 0)) {
                String str3 = Build.SUPPORTED_32_BIT_ABIS[0];
                Intrinsics.checkExpressionValueIsNotNull(str3, "Build.SUPPORTED_32_BIT_ABIS[0]");
                return str3;
            }
        }
        return "";
    }
}
