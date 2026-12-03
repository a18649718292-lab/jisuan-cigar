package com.finogeeks.lib.applet.f.e;

import android.os.Handler;
import android.os.Looper;
import com.dothantech.b.f$$ExternalSyntheticApiModelOutline0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes.dex */
class j {
    private static final j a = b();

    /* JADX INFO: compiled from: Platform.java */
    static class a extends j {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.e.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Platform.java */
        static class ExecutorC0084a implements Executor {
            private final Handler a = new Handler(Looper.getMainLooper());

            ExecutorC0084a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.a.post(runnable);
            }
        }

        a() {
        }

        @Override // com.finogeeks.lib.applet.f.e.j
        public Executor a() {
            return new ExecutorC0084a();
        }

        @Override // com.finogeeks.lib.applet.f.e.j
        c.a a(@Nullable Executor executor) {
            if (executor != null) {
                return new g(executor);
            }
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    static class b extends j {
        b() {
        }

        @Override // com.finogeeks.lib.applet.f.e.j
        boolean a(Method method) {
            return method.isDefault();
        }

        @Override // com.finogeeks.lib.applet.f.e.j
        Object a(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) throws NoSuchMethodException {
            Constructor declaredConstructor = f$$ExternalSyntheticApiModelOutline0.m190m().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return f$$ExternalSyntheticApiModelOutline0.m(declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }
    }

    j() {
    }

    private static j b() {
        try {
            Class.forName("android.os.Build");
            return new a();
        } catch (ClassNotFoundException unused) {
            try {
                Class.forName("java.util.Optional");
                return new b();
            } catch (ClassNotFoundException unused2) {
                return new j();
            }
        }
    }

    static j c() {
        return a;
    }

    c.a a(@Nullable Executor executor) {
        return executor != null ? new g(executor) : f.a;
    }

    @Nullable
    Executor a() {
        return null;
    }

    boolean a(Method method) {
        return false;
    }

    @Nullable
    Object a(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) {
        throw new UnsupportedOperationException();
    }
}
