package com.finogeeks.lib.applet.p004e.h;

import com.finogeeks.lib.applet.p004e.h.b.b;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ObjectMapper.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final Map<Class<?>, Method> a = new IdentityHashMap();

    private JSONArray b(Object obj) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj2 : (List) obj) {
            Object objA = null;
            if (obj2 != null) {
                objA = a(obj2, obj2.getClass(), (Field) null);
            }
            jSONArray.put(objA);
        }
        return jSONArray;
    }

    @Nullable
    private static Method c(Class<?> cls) {
        Method[] methods = cls.getMethods();
        for (int i = 0; i < methods.length; i++) {
            if (methods[i].getAnnotation(b.class) != null) {
                return methods[i];
            }
        }
        return null;
    }

    private static boolean d(Class<?> cls) {
        return cls.isPrimitive() || cls.equals(Boolean.class) || cls.equals(Integer.class) || cls.equals(Character.class) || cls.equals(Byte.class) || cls.equals(Short.class) || cls.equals(Double.class) || cls.equals(Long.class) || cls.equals(Float.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T a(Object obj, Class<T> cls) throws Throwable {
        if (obj == 0) {
            return null;
        }
        if (cls != Object.class && cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        try {
            if (obj instanceof JSONObject) {
                return (T) a((JSONObject) obj, (Class) cls);
            }
            if (cls == JSONObject.class) {
                return (T) a(obj);
            }
            throw new IllegalArgumentException("Expecting either fromValue or toValueType to be a JSONObject");
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        } catch (InstantiationException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchMethodException e3) {
            throw new IllegalArgumentException(e3);
        } catch (InvocationTargetException e4) {
            com.finogeeks.lib.applet.p004e.e.a.a(e4.getCause());
            throw null;
        } catch (JSONException e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    @Nullable
    private Method b(Class<?> cls) {
        Method methodC;
        synchronized (this.a) {
            methodC = this.a.get(cls);
            if (methodC == null && !this.a.containsKey(cls)) {
                methodC = c(cls);
                this.a.put(cls, methodC);
            }
        }
        return methodC;
    }

    private <T> T a(JSONObject jSONObject, Class<T> cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        T tNewInstance = declaredConstructor.newInstance(null);
        for (Field field : cls.getFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                Object objA = a(field, jSONObject.opt(field.getName()));
                try {
                    field.set(tNewInstance, objA);
                } catch (IllegalArgumentException e) {
                    StringBuilder sb = new StringBuilder("Class: ");
                    sb.append(cls.getSimpleName());
                    sb.append(" Field: ");
                    sb.append(field.getName());
                    sb.append(" type ");
                    sb.append(objA != null ? objA.getClass().getName() : "null");
                    throw new IllegalArgumentException(sb.toString(), e);
                }
            }
        }
        return tNewInstance;
    }

    private Object a(Field field, Object obj) {
        if (obj != null) {
            try {
                if (obj == JSONObject.NULL) {
                    return null;
                }
                if (obj.getClass() == field.getType()) {
                    return obj;
                }
                if (obj instanceof JSONObject) {
                    return a(obj, field.getType());
                }
                if (field.getType().isEnum()) {
                    return a((String) obj, field.getType().asSubclass(Enum.class));
                }
                if (obj instanceof JSONArray) {
                    return a(field, (JSONArray) obj);
                }
                if (obj instanceof Number) {
                    Number number = (Number) obj;
                    Class<?> type = field.getType();
                    if (type != Integer.class && type != Integer.TYPE) {
                        if (type != Long.class && type != Long.TYPE) {
                            if (type != Double.class && type != Double.TYPE) {
                                if (type != Float.class && type != Float.TYPE) {
                                    if (type != Byte.class && type != Byte.TYPE) {
                                        if (type != Short.class && type != Short.TYPE) {
                                            throw new IllegalArgumentException("Not setup to handle class " + type.getName());
                                        }
                                        return Short.valueOf(number.shortValue());
                                    }
                                    return Byte.valueOf(number.byteValue());
                                }
                                return Float.valueOf(number.floatValue());
                            }
                            return Double.valueOf(number.doubleValue());
                        }
                        return Long.valueOf(number.longValue());
                    }
                    return Integer.valueOf(number.intValue());
                }
            } catch (IllegalAccessException e) {
                throw new IllegalArgumentException("Unable to set value for field " + field.getName(), e);
            }
        }
        return obj;
    }

    private Enum a(String str, Class<? extends Enum> cls) {
        Method methodB = b((Class<?>) cls);
        if (methodB != null) {
            return a(str, cls, methodB);
        }
        return Enum.valueOf(cls, str);
    }

    private Enum a(String str, Class<? extends Enum> cls, Method method) {
        for (Enum r2 : (Enum[]) cls.getEnumConstants()) {
            try {
                Object objInvoke = method.invoke(r2, null);
                if (objInvoke != null && objInvoke.toString().equals(str)) {
                    return r2;
                }
            } catch (Exception e) {
                throw new IllegalArgumentException(e);
            }
        }
        throw new IllegalArgumentException("No enum constant " + cls.getName() + "." + str);
    }

    private List<Object> a(Field field, JSONArray jSONArray) throws JSONException {
        if (List.class.isAssignableFrom(field.getType())) {
            Type[] actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Class<? extends Enum> cls = (Class) actualTypeArguments[0];
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (cls.isEnum()) {
                        arrayList.add(a(jSONArray.getString(i), cls));
                    } else if (a((Class) cls)) {
                        arrayList.add(jSONArray.get(i));
                    } else {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        if (jSONObject == null) {
                            arrayList.add(null);
                        } else {
                            arrayList.add(a((Object) jSONObject, (Class) cls));
                        }
                    }
                }
                return arrayList;
            }
            throw new IllegalArgumentException("Only able to handle a single type in a list " + field.getName());
        }
        throw new IllegalArgumentException("only know how to deserialize List<?> on field " + field.getName());
    }

    private JSONObject a(Object obj) throws IllegalAccessException, JSONException {
        com.finogeeks.lib.applet.p004e.h.b.a aVar;
        JSONObject jSONObject = new JSONObject();
        for (Field field : obj.getClass().getFields()) {
            if (!Modifier.isStatic(field.getModifiers()) && (aVar = (com.finogeeks.lib.applet.p004e.h.b.a) field.getAnnotation(com.finogeeks.lib.applet.p004e.h.b.a.class)) != null) {
                Object objA = field.get(obj);
                Class<?> type = field.getType();
                if (objA != null) {
                    type = objA.getClass();
                }
                String name = field.getName();
                if (aVar.required() && objA == null) {
                    objA = JSONObject.NULL;
                } else if (objA != JSONObject.NULL) {
                    objA = a(objA, type, field);
                }
                jSONObject.put(name, objA);
            }
        }
        return jSONObject;
    }

    private Object a(Object obj, Class<?> cls, Field field) {
        if (obj == null) {
            return null;
        }
        if (List.class.isAssignableFrom(cls)) {
            return b(obj);
        }
        Method methodB = b(cls);
        if (methodB != null) {
            return methodB.invoke(obj, null);
        }
        if (!a((Class) cls)) {
            return a(obj, JSONObject.class);
        }
        if (!cls.equals(Double.class) && !cls.equals(Float.class)) {
            return obj;
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        if (Double.isNaN(dDoubleValue)) {
            return "NaN";
        }
        if (dDoubleValue == Double.POSITIVE_INFINITY) {
            return "Infinity";
        }
        return dDoubleValue == Double.NEGATIVE_INFINITY ? "-Infinity" : obj;
    }

    private static boolean a(Class cls) {
        return d(cls) || cls.equals(String.class);
    }
}
