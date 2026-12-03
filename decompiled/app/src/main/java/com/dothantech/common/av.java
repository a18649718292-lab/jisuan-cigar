package com.dothantech.common;

import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ReflectionLimit.java */
/* JADX INFO: loaded from: classes.dex */
final class av {
    private static Object a;
    private static Method b;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
                Method method2 = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                b = method2;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                if (method != null) {
                    a = method.invoke(null, null);
                }
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
                        Class<?> cls2 = Class.forName("android.app.ActivityThread");
                        Method declaredMethod3 = cls2.getDeclaredMethod("currentActivityThread", null);
                        declaredMethod3.setAccessible(true);
                        Object objInvoke = declaredMethod3.invoke(null, null);
                        Field declaredField = cls2.getDeclaredField("mHiddenApiWarningShown");
                        declaredField.setAccessible(true);
                        declaredField.setBoolean(objInvoke, true);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            e2.printStackTrace();
        }
    }

    public static boolean a() {
        Method method;
        Object obj = a;
        if (obj != null && (method = b) != null) {
            try {
                method.invoke(obj, new String[]{"L"});
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
