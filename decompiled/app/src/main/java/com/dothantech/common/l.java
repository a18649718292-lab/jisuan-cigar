package com.dothantech.common;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DzClass.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    private static w a = w.a("DzClass");

    private static Field a(Class<?> cls, String str) {
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    return declaredField;
                }
                continue;
            } catch (NoSuchFieldException | Exception unused) {
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static boolean a(Object obj, String str) {
        return a((Class<?>) null, obj, str, false);
    }

    private static boolean a(Class<?> cls, Object obj, String str, boolean z) {
        Field fieldA;
        if (obj != null) {
            cls = obj.getClass();
        }
        if (cls != null && (fieldA = a(cls, str)) != null) {
            try {
                return fieldA.getBoolean(obj);
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static Object b(Object obj, String str) {
        return a((Class<?>) null, obj, str, (Object) null);
    }

    private static Object a(Class<?> cls, Object obj, String str, Object obj2) {
        Field fieldA;
        if (obj != null) {
            cls = obj.getClass();
        }
        if (cls != null && (fieldA = a(cls, str)) != null) {
            try {
                return fieldA.get(obj);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                }
                continue;
            } catch (NoSuchMethodException | Exception unused) {
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static Object a(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            a.d("DzClass.invokeMethod(%s, %s, ..) failed for IllegalAccessException %s", method.getName(), obj, e.toString());
            return null;
        } catch (IllegalArgumentException e2) {
            a.d("DzClass.invokeMethod(%s, %s, ..) failed for IllegalArgumentException %s", method.getName(), obj, e2.toString());
            return null;
        } catch (InvocationTargetException e3) {
            a.d("DzClass.invokeMethod(%s, %s, ..) failed for InvocationTargetException %s", method.getName(), obj, e3.toString());
            return null;
        }
    }
}
