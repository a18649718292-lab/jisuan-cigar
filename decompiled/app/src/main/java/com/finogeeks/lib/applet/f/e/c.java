package com.finogeeks.lib.applet.f.e;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: CallAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public interface c<R, T> {

    /* JADX INFO: compiled from: CallAdapter.java */
    public static abstract class a {
        protected static Class<?> a(Type type) {
            return o.c(type);
        }

        @Nullable
        public abstract c<?, ?> a(Type type, Annotation[] annotationArr, m mVar);
    }

    T a(b<R> bVar);

    Type a();
}
