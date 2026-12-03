package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.t;
import com.finogeeks.lib.applet.f.c.x;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Retrofit.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    private final Map<Method, n<?, ?>> a = new ConcurrentHashMap();
    final com.finogeeks.lib.applet.f.c.e.a b;
    final t c;
    final List<e.a> d;
    final List<c.a> e;
    final boolean f;

    /* JADX INFO: compiled from: Retrofit.java */
    class a implements InvocationHandler {
        private final j a = j.c();
        final /* synthetic */ Class b;

        a(Class cls) {
            this.b = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (this.a.a(method)) {
                return this.a.a(method, this.b, obj, objArr);
            }
            n<?, ?> nVarA = m.this.a(method);
            return nVarA.b.a2(new h(nVarA, objArr));
        }
    }

    /* JADX INFO: compiled from: Retrofit.java */
    public static final class b {
        private final j a;

        @Nullable
        private com.finogeeks.lib.applet.f.c.e.a b;
        private t c;
        private final List<e.a> d;
        private final List<c.a> e;

        @Nullable
        private Executor f;
        private boolean g;

        b(j jVar) {
            ArrayList arrayList = new ArrayList();
            this.d = arrayList;
            this.e = new ArrayList();
            this.a = jVar;
            arrayList.add(new com.finogeeks.lib.applet.f.e.a());
        }

        public b a(x xVar) {
            return a((com.finogeeks.lib.applet.f.c.e.a) o.a(xVar, "client == null"));
        }

        public b a(com.finogeeks.lib.applet.f.c.e.a aVar) {
            this.b = (com.finogeeks.lib.applet.f.c.e.a) o.a(aVar, "factory == null");
            return this;
        }

        public b a(String str) {
            o.a(str, "baseUrl == null");
            t tVarE = t.e(str);
            if (tVarE != null) {
                return a(tVarE);
            }
            throw new IllegalArgumentException("Illegal URL: " + str);
        }

        public b a(t tVar) {
            o.a(tVar, "baseUrl == null");
            List<String> listJ = tVar.j();
            if ("".equals(listJ.get(listJ.size() - 1))) {
                this.c = tVar;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + tVar);
        }

        public b() {
            this(j.c());
        }

        public b a(e.a aVar) {
            this.d.add((e.a) o.a(aVar, "factory == null"));
            return this;
        }

        public m a() {
            if (this.c != null) {
                com.finogeeks.lib.applet.f.c.e.a xVar = this.b;
                if (xVar == null) {
                    xVar = new x();
                }
                com.finogeeks.lib.applet.f.c.e.a aVar = xVar;
                Executor executorA = this.f;
                if (executorA == null) {
                    executorA = this.a.a();
                }
                Executor executor = executorA;
                ArrayList arrayList = new ArrayList(this.e);
                arrayList.add(this.a.a(executor));
                return new m(aVar, this.c, new ArrayList(this.d), arrayList, executor, this.g);
            }
            throw new IllegalStateException("Base URL required.");
        }
    }

    m(com.finogeeks.lib.applet.f.c.e.a aVar, t tVar, List<e.a> list, List<c.a> list2, @Nullable Executor executor, boolean z) {
        this.b = aVar;
        this.c = tVar;
        this.d = Collections.unmodifiableList(list);
        this.e = Collections.unmodifiableList(list2);
        this.f = z;
    }

    private void b(Class<?> cls) {
        j jVarC = j.c();
        for (Method method : cls.getDeclaredMethods()) {
            if (!jVarC.a(method)) {
                a(method);
            }
        }
    }

    public <T> T a(Class<T> cls) {
        o.a((Class) cls);
        if (this.f) {
            b(cls);
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    public <T> e<T, String> c(Type type, Annotation[] annotationArr) {
        o.a(type, "type == null");
        o.a(annotationArr, "annotations == null");
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            e<T, String> eVar = (e<T, String>) this.d.get(i).b(type, annotationArr, this);
            if (eVar != null) {
                return eVar;
            }
        }
        return com.finogeeks.lib.applet.f.e.a.d.a;
    }

    public com.finogeeks.lib.applet.f.c.e.a b() {
        return this.b;
    }

    n<?, ?> a(Method method) {
        n nVarA;
        n<?, ?> nVar = this.a.get(method);
        if (nVar != null) {
            return nVar;
        }
        synchronized (this.a) {
            nVarA = this.a.get(method);
            if (nVarA == null) {
                nVarA = new n.a(this, method).a();
                this.a.put(method, nVarA);
            }
        }
        return nVarA;
    }

    public <T> e<d0, T> b(Type type, Annotation[] annotationArr) {
        return a((e.a) null, type, annotationArr);
    }

    public t a() {
        return this.c;
    }

    public c<?, ?> a(Type type, Annotation[] annotationArr) {
        return a((c.a) null, type, annotationArr);
    }

    public c<?, ?> a(@Nullable c.a aVar, Type type, Annotation[] annotationArr) {
        o.a(type, "returnType == null");
        o.a(annotationArr, "annotations == null");
        int iIndexOf = this.e.indexOf(aVar) + 1;
        int size = this.e.size();
        for (int i = iIndexOf; i < size; i++) {
            c<?, ?> cVarA = this.e.get(i).a(type, annotationArr, this);
            if (cVarA != null) {
                return cVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.e.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.e.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> e<T, b0> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return a(null, type, annotationArr, annotationArr2);
    }

    public <T> e<T, b0> a(@Nullable e.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        o.a(type, "type == null");
        o.a(annotationArr, "parameterAnnotations == null");
        o.a(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.d.indexOf(aVar) + 1;
        int size = this.d.size();
        for (int i = iIndexOf; i < size; i++) {
            e<T, b0> eVar = (e<T, b0>) this.d.get(i).a(type, annotationArr, annotationArr2, this);
            if (eVar != null) {
                return eVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> e<d0, T> a(@Nullable e.a aVar, Type type, Annotation[] annotationArr) {
        o.a(type, "type == null");
        o.a(annotationArr, "annotations == null");
        int iIndexOf = this.d.indexOf(aVar) + 1;
        int size = this.d.size();
        for (int i = iIndexOf; i < size; i++) {
            e<d0, T> eVar = (e<d0, T>) this.d.get(i).a(type, annotationArr, this);
            if (eVar != null) {
                return eVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }
}
