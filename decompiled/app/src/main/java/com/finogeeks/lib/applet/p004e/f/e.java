package com.finogeeks.lib.applet.p004e.f;

import com.finogeeks.lib.applet.p004e.f.i.b;
import com.finogeeks.lib.applet.p004e.f.i.c;
import com.finogeeks.lib.applet.p004e.f.i.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MethodDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private Map<String, a> a;
    private final com.finogeeks.lib.applet.p004e.h.a b;
    private final Iterable<com.finogeeks.lib.applet.p004e.f.k.a> c;

    /* JADX INFO: compiled from: MethodDispatcher.java */
    private static class a {
        private final com.finogeeks.lib.applet.p004e.h.a a;
        private final com.finogeeks.lib.applet.p004e.f.k.a b;
        private final Method c;

        public a(com.finogeeks.lib.applet.p004e.h.a aVar, com.finogeeks.lib.applet.p004e.f.k.a aVar2, Method method) {
            this.a = aVar;
            this.b = aVar2;
            this.c = method;
        }

        public JSONObject a(c cVar, @Nullable JSONObject jSONObject) throws IllegalAccessException, InvocationTargetException {
            Object objInvoke = this.c.invoke(this.b, cVar, jSONObject);
            return objInvoke != null ? (JSONObject) this.a.a((d) objInvoke, JSONObject.class) : new JSONObject();
        }
    }

    public e(com.finogeeks.lib.applet.p004e.h.a aVar, Iterable<com.finogeeks.lib.applet.p004e.f.k.a> iterable) {
        this.b = aVar;
        this.c = iterable;
    }

    private synchronized a a(String str) {
        if (this.a == null) {
            this.a = a(this.b, this.c);
        }
        return this.a.get(str);
    }

    public JSONObject a(c cVar, String str, @Nullable JSONObject jSONObject) throws Throwable {
        a aVarA = a(str);
        if (aVarA != null) {
            try {
                return aVarA.a(cVar, jSONObject);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                com.finogeeks.lib.applet.p004e.e.a.a(cause, b.class);
                com.finogeeks.lib.applet.p004e.e.a.a(cause);
                throw null;
            } catch (JSONException e3) {
                throw new b(new com.finogeeks.lib.applet.p004e.f.i.g.a(com.finogeeks.lib.applet.p004e.f.i.g.a.EnumC0062a.INTERNAL_ERROR, e3.toString(), null));
            }
        }
        throw new b(new com.finogeeks.lib.applet.p004e.f.i.g.a(com.finogeeks.lib.applet.p004e.f.i.g.a.EnumC0062a.METHOD_NOT_FOUND, "Not implemented: " + str, null));
    }

    private static Map<String, a> a(com.finogeeks.lib.applet.p004e.h.a aVar, Iterable<com.finogeeks.lib.applet.p004e.f.k.a> iterable) {
        com.finogeeks.lib.applet.p004e.e.d.a(aVar);
        HashMap map = new HashMap();
        for (com.finogeeks.lib.applet.p004e.f.k.a aVar2 : (Iterable) com.finogeeks.lib.applet.p004e.e.d.a(iterable)) {
            Class<?> cls = aVar2.getClass();
            String simpleName = cls.getSimpleName();
            for (Method method : cls.getMethods()) {
                if (a(method)) {
                    map.put(simpleName + "." + method.getName(), new a(aVar, aVar2, method));
                }
            }
        }
        return Collections.unmodifiableMap(map);
    }

    private static boolean a(Method method) {
        if (!method.isAnnotationPresent(com.finogeeks.lib.applet.p004e.f.k.b.class)) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        String str = method.getDeclaringClass().getSimpleName() + "." + method.getName();
        com.finogeeks.lib.applet.p004e.e.d.a(parameterTypes.length == 2, "%s: expected 2 args, got %s", str, Integer.valueOf(parameterTypes.length));
        com.finogeeks.lib.applet.p004e.e.d.a(parameterTypes[0].equals(c.class), "%s: expected 1st arg of JsonRpcPeer, got %s", str, parameterTypes[0].getName());
        com.finogeeks.lib.applet.p004e.e.d.a(parameterTypes[1].equals(JSONObject.class), "%s: expected 2nd arg of JSONObject, got %s", str, parameterTypes[1].getName());
        Class<?> returnType = method.getReturnType();
        if (!returnType.equals(Void.TYPE)) {
            com.finogeeks.lib.applet.p004e.e.d.a(d.class.isAssignableFrom(returnType), "%s: expected JsonRpcResult return type, got %s", str, returnType.getName());
        }
        return true;
    }
}
