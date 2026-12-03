package com.finogeeks.lib.applet.f.e;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends c.a {
    static final c.a a = new f();

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    class a implements c<Object, b<?>> {
        final /* synthetic */ Type a;

        a(f fVar, Type type) {
            this.a = type;
        }

        @Override // com.finogeeks.lib.applet.f.e.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b<?> a2(b<Object> bVar) {
            return bVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.c
        public Type a() {
            return this.a;
        }
    }

    f() {
    }

    @Override // com.finogeeks.lib.applet.f.e.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, m mVar) {
        if (c.a.a(type) != b.class) {
            return null;
        }
        return new a(this, o.b(type));
    }
}
