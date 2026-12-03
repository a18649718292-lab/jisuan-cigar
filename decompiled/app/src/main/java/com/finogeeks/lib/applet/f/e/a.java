package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.e.q.u;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: BuiltInConverters.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends com.finogeeks.lib.applet.f.e.e.a {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class C0080a implements com.finogeeks.lib.applet.f.e.e<d0, d0> {
        static final C0080a a = new C0080a();

        C0080a() {
        }

        @Override // com.finogeeks.lib.applet.f.e.e
        public d0 a(d0 d0Var) {
            try {
                return o.a(d0Var);
            } finally {
                d0Var.close();
            }
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class b implements com.finogeeks.lib.applet.f.e.e<b0, b0> {
        static final b a = new b();

        b() {
        }

        @Override // com.finogeeks.lib.applet.f.e.e
        public b0 a(b0 b0Var) {
            return b0Var;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class c implements com.finogeeks.lib.applet.f.e.e<d0, d0> {
        static final c a = new c();

        c() {
        }

        @Override // com.finogeeks.lib.applet.f.e.e
        public d0 a(d0 d0Var) {
            return d0Var;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class d implements com.finogeeks.lib.applet.f.e.e<Object, String> {
        static final d a = new d();

        d() {
        }

        @Override // com.finogeeks.lib.applet.f.e.e
        public String a(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class e implements com.finogeeks.lib.applet.f.e.e<d0, Void> {
        static final e a = new e();

        e() {
        }

        @Override // com.finogeeks.lib.applet.f.e.e
        public Void a(d0 d0Var) {
            d0Var.close();
            return null;
        }
    }

    a() {
    }

    @Override // com.finogeeks.lib.applet.f.e.e.a
    public com.finogeeks.lib.applet.f.e.e<d0, ?> a(Type type, Annotation[] annotationArr, m mVar) {
        if (type == d0.class) {
            return o.a(annotationArr, (Class<? extends Annotation>) u.class) ? c.a : C0080a.a;
        }
        if (type == Void.class) {
            return e.a;
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.f.e.e.a
    public com.finogeeks.lib.applet.f.e.e<?, b0> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, m mVar) {
        if (b0.class.isAssignableFrom(o.c(type))) {
            return b.a;
        }
        return null;
    }
}
