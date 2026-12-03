package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.w;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: ParameterHandler.java */
/* JADX INFO: loaded from: classes.dex */
abstract class i<T> {

    /* JADX INFO: compiled from: ParameterHandler.java */
    class a extends i<Iterable<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.finogeeks.lib.applet.f.e.i
        public void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                i.this.a(kVar, it.next());
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    class b extends i<Object> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                i.this.a(kVar, Array.get(obj, i));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class c<T> extends i<T> {
        private final com.finogeeks.lib.applet.f.e.e<T, b0> a;

        c(com.finogeeks.lib.applet.f.e.e<T, b0> eVar) {
            this.a = eVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t) {
            if (t == null) {
                throw new IllegalArgumentException("Body parameter value must not be null.");
            }
            try {
                kVar.a(this.a.a(t));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class d<T> extends i<T> {
        private final String a;
        private final com.finogeeks.lib.applet.f.e.e<T, String> b;
        private final boolean c;

        d(String str, com.finogeeks.lib.applet.f.e.e<T, String> eVar, boolean z) {
            this.a = (String) o.a(str, "name == null");
            this.b = eVar;
            this.c = z;
        }

        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t) {
            String strA;
            if (t == null || (strA = this.b.a(t)) == null) {
                return;
            }
            kVar.a(this.a, strA, this.c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class e<T> extends i<Map<String, T>> {
        private final com.finogeeks.lib.applet.f.e.e<T, String> a;
        private final boolean b;

        e(com.finogeeks.lib.applet.f.e.e<T, String> eVar, boolean z) {
            this.a = eVar;
            this.b = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.finogeeks.lib.applet.f.e.i
        public void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable Map<String, T> map) {
            if (map == null) {
                throw new IllegalArgumentException("Field map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Field map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Field map contained null value for key '" + key + "'.");
                }
                String strA = this.a.a(value);
                if (strA == null) {
                    throw new IllegalArgumentException("Field map value '" + value + "' converted to null by " + this.a.getClass().getName() + " for key '" + key + "'.");
                }
                kVar.a(key, strA, this.b);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class f<T> extends i<T> {
        private final String a;
        private final com.finogeeks.lib.applet.f.e.e<T, String> b;

        f(String str, com.finogeeks.lib.applet.f.e.e<T, String> eVar) {
            this.a = (String) o.a(str, "name == null");
            this.b = eVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t) {
            String strA;
            if (t == null || (strA = this.b.a(t)) == null) {
                return;
            }
            kVar.a(this.a, strA);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class g<T> extends i<T> {
        private final s a;
        private final com.finogeeks.lib.applet.f.e.e<T, b0> b;

        g(s sVar, com.finogeeks.lib.applet.f.e.e<T, b0> eVar) {
            this.a = sVar;
            this.b = eVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t) {
            if (t == null) {
                return;
            }
            try {
                kVar.a(this.a, this.b.a(t));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class h<T> extends i<Map<String, T>> {
        private final com.finogeeks.lib.applet.f.e.e<T, b0> a;
        private final String b;

        h(com.finogeeks.lib.applet.f.e.e<T, b0> eVar, String str) {
            this.a = eVar;
            this.b = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.finogeeks.lib.applet.f.e.i
        public void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable Map<String, T> map) {
            if (map == null) {
                throw new IllegalArgumentException("Part map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Part map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Part map contained null value for key '" + key + "'.");
                }
                kVar.a(s.a("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.b), this.a.a(value));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.e.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class C0083i<T> extends i<T> {
        private final String a;
        private final com.finogeeks.lib.applet.f.e.e<T, String> b;
        private final boolean c;

        C0083i(String str, com.finogeeks.lib.applet.f.e.e<T, String> eVar, boolean z) {
            this.a = (String) o.a(str, "name == null");
            this.b = eVar;
            this.c = z;
        }

        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t) {
            if (t != null) {
                kVar.b(this.a, this.b.a(t), this.c);
                return;
            }
            throw new IllegalArgumentException("Path parameter \"" + this.a + "\" value must not be null.");
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class j<T> extends i<T> {
        private final String a;
        private final com.finogeeks.lib.applet.f.e.e<T, String> b;
        private final boolean c;

        j(String str, com.finogeeks.lib.applet.f.e.e<T, String> eVar, boolean z) {
            this.a = (String) o.a(str, "name == null");
            this.b = eVar;
            this.c = z;
        }

        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t) {
            String strA;
            if (t == null || (strA = this.b.a(t)) == null) {
                return;
            }
            kVar.c(this.a, strA, this.c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class k<T> extends i<Map<String, T>> {
        private final com.finogeeks.lib.applet.f.e.e<T, String> a;
        private final boolean b;

        k(com.finogeeks.lib.applet.f.e.e<T, String> eVar, boolean z) {
            this.a = eVar;
            this.b = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.finogeeks.lib.applet.f.e.i
        public void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable Map<String, T> map) {
            if (map == null) {
                throw new IllegalArgumentException("Query map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Query map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Query map contained null value for key '" + key + "'.");
                }
                String strA = this.a.a(value);
                if (strA == null) {
                    throw new IllegalArgumentException("Query map value '" + value + "' converted to null by " + this.a.getClass().getName() + " for key '" + key + "'.");
                }
                kVar.c(key, strA, this.b);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class l<T> extends i<T> {
        private final com.finogeeks.lib.applet.f.e.e<T, String> a;
        private final boolean b;

        l(com.finogeeks.lib.applet.f.e.e<T, String> eVar, boolean z) {
            this.a = eVar;
            this.b = z;
        }

        @Override // com.finogeeks.lib.applet.f.e.i
        void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t) {
            if (t == null) {
                return;
            }
            kVar.c(this.a.a(t), null, this.b);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class m extends i<w.b> {
        static final m a = new m();

        private m() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.finogeeks.lib.applet.f.e.i
        public void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable w.b bVar) {
            if (bVar != null) {
                kVar.a(bVar);
            }
        }
    }

    i() {
    }

    final i<Object> a() {
        return new b();
    }

    abstract void a(com.finogeeks.lib.applet.f.e.k kVar, @Nullable T t);

    final i<Iterable<T>> b() {
        return new a();
    }
}
