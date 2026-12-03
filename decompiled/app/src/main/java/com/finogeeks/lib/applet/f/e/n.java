package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.t;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.c.w;
import com.finogeeks.lib.applet.f.e.q.p;
import com.finogeeks.lib.applet.f.e.q.q;
import com.finogeeks.lib.applet.f.e.q.r;
import com.huawei.hms.network.embedded.k6;
import com.huawei.hms.network.embedded.x0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: ServiceMethod.java */
/* JADX INFO: loaded from: classes.dex */
final class n<R, T> {
    static final Pattern m = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
    static final Pattern n = Pattern.compile(k6.l);
    final com.finogeeks.lib.applet.f.c.e.a a;
    final c<R, T> b;
    private final t c;
    private final e<d0, R> d;
    private final String e;
    private final String f;
    private final s g;
    private final v h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final i<?>[] l;

    n(a<R, T> aVar) {
        this.a = aVar.a.b();
        this.b = aVar.w;
        this.c = aVar.a.a();
        this.d = aVar.v;
        this.e = aVar.m;
        this.f = aVar.q;
        this.g = aVar.r;
        this.h = aVar.s;
        this.i = aVar.n;
        this.j = aVar.o;
        this.k = aVar.p;
        this.l = aVar.u;
    }

    a0 a(@Nullable Object... objArr) {
        k kVar = new k(this.e, this.c, this.f, this.g, this.h, this.i, this.j, this.k);
        i<?>[] iVarArr = this.l;
        int length = objArr != null ? objArr.length : 0;
        if (length == iVarArr.length) {
            for (int i = 0; i < length; i++) {
                iVarArr[i].a(kVar, objArr[i]);
            }
            return kVar.a();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + iVarArr.length + ")");
    }

    R a(d0 d0Var) {
        return this.d.a(d0Var);
    }

    static Set<String> a(String str) {
        Matcher matcher = m.matcher(str);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        return linkedHashSet;
    }

    static Class<?> a(Class<?> cls) {
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        return Short.TYPE == cls ? Short.class : cls;
    }

    /* JADX INFO: compiled from: ServiceMethod.java */
    static final class a<T, R> {
        final m a;
        final Method b;
        final Annotation[] c;
        final Annotation[][] d;
        final Type[] e;
        Type f;
        boolean g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        String m;
        boolean n;
        boolean o;
        boolean p;
        String q;
        s r;
        v s;
        Set<String> t;
        i<?>[] u;
        e<d0, T> v;
        c<T, R> w;

        a(m mVar, Method method) {
            this.a = mVar;
            this.b = method;
            this.c = method.getAnnotations();
            this.e = method.getGenericParameterTypes();
            this.d = method.getParameterAnnotations();
        }

        private c<T, R> b() {
            Type genericReturnType = this.b.getGenericReturnType();
            if (o.d(genericReturnType)) {
                throw a("Method return type must not include a type variable or wildcard: %s", genericReturnType);
            }
            if (genericReturnType == Void.TYPE) {
                throw a("Service methods cannot return void.", new Object[0]);
            }
            try {
                return (c<T, R>) this.a.a(genericReturnType, this.b.getAnnotations());
            } catch (RuntimeException e) {
                throw a(e, "Unable to create call adapter for %s", genericReturnType);
            }
        }

        private e<d0, T> c() {
            try {
                return this.a.b(this.f, this.b.getAnnotations());
            } catch (RuntimeException e) {
                throw a(e, "Unable to create converter for %s", this.f);
            }
        }

        public n a() {
            c<T, R> cVarB = b();
            this.w = cVarB;
            Type typeA = cVarB.a();
            this.f = typeA;
            if (typeA == l.class || typeA == c0.class) {
                throw a("'" + o.c(this.f).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
            }
            this.v = c();
            for (Annotation annotation : this.c) {
                a(annotation);
            }
            if (this.m == null) {
                throw a("HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.n) {
                if (this.p) {
                    throw a("Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.o) {
                    throw a("FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.d.length;
            this.u = new i[length];
            for (int i = 0; i < length; i++) {
                Type type = this.e[i];
                if (o.d(type)) {
                    throw a(i, "Parameter type must not include a type variable or wildcard: %s", type);
                }
                Annotation[] annotationArr = this.d[i];
                if (annotationArr == null) {
                    throw a(i, "No Retrofit annotation found.", new Object[0]);
                }
                this.u[i] = a(i, type, annotationArr);
            }
            if (this.q == null && !this.l) {
                throw a("Missing either @%s URL or @Url parameter.", this.m);
            }
            boolean z = this.o;
            if (!z && !this.p && !this.n && this.i) {
                throw a("Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z && !this.g) {
                throw a("Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.p || this.h) {
                return new n(this);
            }
            throw a("Multipart method must contain at least one @Part.", new Object[0]);
        }

        private void a(Annotation annotation) {
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.b) {
                a("DELETE", ((com.finogeeks.lib.applet.f.e.q.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.e) {
                a("GET", ((com.finogeeks.lib.applet.f.e.q.e) annotation).value(), false);
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.f) {
                a("HEAD", ((com.finogeeks.lib.applet.f.e.q.f) annotation).value(), false);
                if (!Void.class.equals(this.f)) {
                    throw a("HEAD method must use Void as response type.", new Object[0]);
                }
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.l) {
                a("PATCH", ((com.finogeeks.lib.applet.f.e.q.l) annotation).value(), true);
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.m) {
                a("POST", ((com.finogeeks.lib.applet.f.e.q.m) annotation).value(), true);
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.n) {
                a("PUT", ((com.finogeeks.lib.applet.f.e.q.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.k) {
                a("OPTIONS", ((com.finogeeks.lib.applet.f.e.q.k) annotation).value(), false);
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.g) {
                com.finogeeks.lib.applet.f.e.q.g gVar = (com.finogeeks.lib.applet.f.e.q.g) annotation;
                a(gVar.method(), gVar.path(), gVar.hasBody());
                return;
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.i) {
                String[] strArrValue = ((com.finogeeks.lib.applet.f.e.q.i) annotation).value();
                if (strArrValue.length != 0) {
                    this.r = a(strArrValue);
                    return;
                }
                throw a("@Headers annotation is empty.", new Object[0]);
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.j) {
                if (!this.o) {
                    this.p = true;
                    return;
                }
                throw a("Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        private void a(String str, String str2, boolean z) {
            String str3 = this.m;
            if (str3 != null) {
                throw a("Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.m = str;
            this.n = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (n.m.matcher(strSubstring).find()) {
                    throw a("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.q = str2;
            this.t = n.a(str2);
        }

        private s a(String[] strArr) {
            s.a aVar = new s.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw a("@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if (x0.KEY_CONTENT_TYPE.equalsIgnoreCase(strSubstring)) {
                    v vVarB = v.b(strTrim);
                    if (vVarB == null) {
                        throw a("Malformed content type: %s", strTrim);
                    }
                    this.s = vVarB;
                } else {
                    aVar.a(strSubstring, strTrim);
                }
            }
            return aVar.a();
        }

        private i<?> a(int i, Type type, Annotation[] annotationArr) {
            i<?> iVar = null;
            for (Annotation annotation : annotationArr) {
                i<?> iVarA = a(i, type, annotationArr, annotation);
                if (iVarA != null) {
                    if (iVar != null) {
                        throw a(i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                    }
                    iVar = iVarA;
                }
            }
            if (iVar != null) {
                return iVar;
            }
            throw a(i, "No Retrofit annotation found.", new Object[0]);
        }

        private i<?> a(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof q) {
                if (!this.k) {
                    if (!this.l) {
                        if (this.q == null) {
                            throw a(i, "@Path can only be used with relative url on @%s", this.m);
                        }
                        this.j = true;
                        q qVar = (q) annotation;
                        String strValue = qVar.value();
                        a(i, strValue);
                        return new i.C0083i(strValue, this.a.c(type, annotationArr), qVar.encoded());
                    }
                    throw a(i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw a(i, "A @Path parameter must not come after a @Query.", new Object[0]);
            }
            if (annotation instanceof r) {
                r rVar = (r) annotation;
                String strValue2 = rVar.value();
                boolean zEncoded = rVar.encoded();
                Class<?> clsC = o.c(type);
                this.k = true;
                if (Iterable.class.isAssignableFrom(clsC)) {
                    if (type instanceof ParameterizedType) {
                        return new i.j(strValue2, this.a.c(o.a(0, (ParameterizedType) type), annotationArr), zEncoded).b();
                    }
                    throw a(i, clsC.getSimpleName() + " must include generic type (e.g., " + clsC.getSimpleName() + "<String>)", new Object[0]);
                }
                if (clsC.isArray()) {
                    return new i.j(strValue2, this.a.c(n.a(clsC.getComponentType()), annotationArr), zEncoded).a();
                }
                return new i.j(strValue2, this.a.c(type, annotationArr), zEncoded);
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.t) {
                boolean zEncoded2 = ((com.finogeeks.lib.applet.f.e.q.t) annotation).encoded();
                Class<?> clsC2 = o.c(type);
                this.k = true;
                if (Iterable.class.isAssignableFrom(clsC2)) {
                    if (type instanceof ParameterizedType) {
                        return new i.l(this.a.c(o.a(0, (ParameterizedType) type), annotationArr), zEncoded2).b();
                    }
                    throw a(i, clsC2.getSimpleName() + " must include generic type (e.g., " + clsC2.getSimpleName() + "<String>)", new Object[0]);
                }
                if (clsC2.isArray()) {
                    return new i.l(this.a.c(n.a(clsC2.getComponentType()), annotationArr), zEncoded2).a();
                }
                return new i.l(this.a.c(type, annotationArr), zEncoded2);
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.s) {
                Class<?> clsC3 = o.c(type);
                if (Map.class.isAssignableFrom(clsC3)) {
                    Type typeB = o.b(type, clsC3, Map.class);
                    if (typeB instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) typeB;
                        Type typeA = o.a(0, parameterizedType);
                        if (String.class == typeA) {
                            return new i.k(this.a.c(o.a(1, parameterizedType), annotationArr), ((com.finogeeks.lib.applet.f.e.q.s) annotation).encoded());
                        }
                        throw a(i, "@QueryMap keys must be of type String: " + typeA, new Object[0]);
                    }
                    throw a(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw a(i, "@QueryMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.h) {
                String strValue3 = ((com.finogeeks.lib.applet.f.e.q.h) annotation).value();
                Class<?> clsC4 = o.c(type);
                if (Iterable.class.isAssignableFrom(clsC4)) {
                    if (type instanceof ParameterizedType) {
                        return new i.f(strValue3, this.a.c(o.a(0, (ParameterizedType) type), annotationArr)).b();
                    }
                    throw a(i, clsC4.getSimpleName() + " must include generic type (e.g., " + clsC4.getSimpleName() + "<String>)", new Object[0]);
                }
                if (clsC4.isArray()) {
                    return new i.f(strValue3, this.a.c(n.a(clsC4.getComponentType()), annotationArr)).a();
                }
                return new i.f(strValue3, this.a.c(type, annotationArr));
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.c) {
                if (this.o) {
                    com.finogeeks.lib.applet.f.e.q.c cVar = (com.finogeeks.lib.applet.f.e.q.c) annotation;
                    String strValue4 = cVar.value();
                    boolean zEncoded3 = cVar.encoded();
                    this.g = true;
                    Class<?> clsC5 = o.c(type);
                    if (Iterable.class.isAssignableFrom(clsC5)) {
                        if (type instanceof ParameterizedType) {
                            return new i.d(strValue4, this.a.c(o.a(0, (ParameterizedType) type), annotationArr), zEncoded3).b();
                        }
                        throw a(i, clsC5.getSimpleName() + " must include generic type (e.g., " + clsC5.getSimpleName() + "<String>)", new Object[0]);
                    }
                    if (clsC5.isArray()) {
                        return new i.d(strValue4, this.a.c(n.a(clsC5.getComponentType()), annotationArr), zEncoded3).a();
                    }
                    return new i.d(strValue4, this.a.c(type, annotationArr), zEncoded3);
                }
                throw a(i, "@Field parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.d) {
                if (this.o) {
                    Class<?> clsC6 = o.c(type);
                    if (Map.class.isAssignableFrom(clsC6)) {
                        Type typeB2 = o.b(type, clsC6, Map.class);
                        if (typeB2 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType2 = (ParameterizedType) typeB2;
                            Type typeA2 = o.a(0, parameterizedType2);
                            if (String.class == typeA2) {
                                e<T, String> eVarC = this.a.c(o.a(1, parameterizedType2), annotationArr);
                                this.g = true;
                                return new i.e(eVarC, ((com.finogeeks.lib.applet.f.e.q.d) annotation).encoded());
                            }
                            throw a(i, "@FieldMap keys must be of type String: " + typeA2, new Object[0]);
                        }
                        throw a(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw a(i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw a(i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof com.finogeeks.lib.applet.f.e.q.o) {
                if (this.p) {
                    com.finogeeks.lib.applet.f.e.q.o oVar = (com.finogeeks.lib.applet.f.e.q.o) annotation;
                    this.h = true;
                    String strValue5 = oVar.value();
                    Class<?> clsC7 = o.c(type);
                    if (strValue5.isEmpty()) {
                        if (Iterable.class.isAssignableFrom(clsC7)) {
                            if (type instanceof ParameterizedType) {
                                if (w.b.class.isAssignableFrom(o.c(o.a(0, (ParameterizedType) type)))) {
                                    return i.m.a.b();
                                }
                                throw a(i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            throw a(i, clsC7.getSimpleName() + " must include generic type (e.g., " + clsC7.getSimpleName() + "<String>)", new Object[0]);
                        }
                        if (clsC7.isArray()) {
                            if (w.b.class.isAssignableFrom(clsC7.getComponentType())) {
                                return i.m.a.a();
                            }
                            throw a(i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (w.b.class.isAssignableFrom(clsC7)) {
                            return i.m.a;
                        }
                        throw a(i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    s sVarA = s.a("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", oVar.encoding());
                    if (Iterable.class.isAssignableFrom(clsC7)) {
                        if (type instanceof ParameterizedType) {
                            Type typeA3 = o.a(0, (ParameterizedType) type);
                            if (!w.b.class.isAssignableFrom(o.c(typeA3))) {
                                return new i.g(sVarA, this.a.a(typeA3, annotationArr, this.c)).b();
                            }
                            throw a(i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        throw a(i, clsC7.getSimpleName() + " must include generic type (e.g., " + clsC7.getSimpleName() + "<String>)", new Object[0]);
                    }
                    if (clsC7.isArray()) {
                        Class<?> clsA = n.a(clsC7.getComponentType());
                        if (!w.b.class.isAssignableFrom(clsA)) {
                            return new i.g(sVarA, this.a.a(clsA, annotationArr, this.c)).a();
                        }
                        throw a(i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    if (!w.b.class.isAssignableFrom(clsC7)) {
                        return new i.g(sVarA, this.a.a(type, annotationArr, this.c));
                    }
                    throw a(i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                throw a(i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof p) {
                if (this.p) {
                    this.h = true;
                    Class<?> clsC8 = o.c(type);
                    if (Map.class.isAssignableFrom(clsC8)) {
                        Type typeB3 = o.b(type, clsC8, Map.class);
                        if (typeB3 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) typeB3;
                            Type typeA4 = o.a(0, parameterizedType3);
                            if (String.class == typeA4) {
                                Type typeA5 = o.a(1, parameterizedType3);
                                if (!w.b.class.isAssignableFrom(o.c(typeA5))) {
                                    return new i.h(this.a.a(typeA5, annotationArr, this.c), ((p) annotation).encoding());
                                }
                                throw a(i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            throw a(i, "@PartMap keys must be of type String: " + typeA4, new Object[0]);
                        }
                        throw a(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw a(i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw a(i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (!(annotation instanceof com.finogeeks.lib.applet.f.e.q.a)) {
                return null;
            }
            if (!this.o && !this.p) {
                if (!this.i) {
                    try {
                        e<T, b0> eVarA = this.a.a(type, annotationArr, this.c);
                        this.i = true;
                        return new i.c(eVarA);
                    } catch (RuntimeException e) {
                        throw a(e, i, "Unable to create @Body converter for %s", type);
                    }
                }
                throw a(i, "Multiple @Body method annotations found.", new Object[0]);
            }
            throw a(i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
        }

        private void a(int i, String str) {
            if (n.n.matcher(str).matches()) {
                if (!this.t.contains(str)) {
                    throw a(i, "URL \"%s\" does not contain \"{%s}\".", this.q, str);
                }
                return;
            }
            throw a(i, "@Path parameter name must match %s. Found: %s", n.m.pattern(), str);
        }

        private RuntimeException a(String str, Object... objArr) {
            return a((Throwable) null, str, objArr);
        }

        private RuntimeException a(Throwable th, String str, Object... objArr) {
            return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + this.b.getDeclaringClass().getSimpleName() + "." + this.b.getName(), th);
        }

        private RuntimeException a(Throwable th, int i, String str, Object... objArr) {
            return a(th, str + " (parameter #" + (i + 1) + ")", objArr);
        }

        private RuntimeException a(int i, String str, Object... objArr) {
            return a(str + " (parameter #" + (i + 1) + ")", objArr);
        }
    }
}
