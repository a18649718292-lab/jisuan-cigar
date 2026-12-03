package com.finogeeks.lib.applet.p004e;

import android.app.Application;
import android.content.Context;
import com.finogeeks.lib.applet.debugger.inspector.protocol.module.Console;
import com.finogeeks.lib.applet.debugger.inspector.protocol.module.Network;
import com.finogeeks.lib.applet.p004e.j.e;
import com.finogeeks.lib.applet.p004e.j.f;
import com.finogeeks.lib.applet.p004e.j.h;
import com.finogeeks.lib.applet.p004e.j.i;
import com.finogeeks.lib.applet.p004e.j.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Stetho.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Stetho.java */
    static class C0055a extends c {
        final /* synthetic */ Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0055a(Context context, e.a aVar, Context context2) {
            super(context, aVar);
            this.c = context2;
        }

        @Override // com.finogeeks.lib.applet.e.a.c
        protected Iterable<com.finogeeks.lib.applet.p004e.f.k.a> a() {
            return new b(this.c).a();
        }
    }

    /* JADX INFO: compiled from: Stetho.java */
    public static final class b {
        private final Application a;
        private final d<com.finogeeks.lib.applet.p004e.f.k.a> b = new d<>(null);

        public b(Context context) {
            this.a = (Application) context.getApplicationContext();
        }

        private b a(com.finogeeks.lib.applet.p004e.f.k.a aVar) {
            this.b.a(aVar.getClass().getName(), aVar);
            return this;
        }

        public Iterable<com.finogeeks.lib.applet.p004e.f.k.a> a() {
            a(new Console());
            a(new Network(this.a));
            return this.b.a();
        }
    }

    /* JADX INFO: compiled from: Stetho.java */
    public static abstract class c {
        private final Context a;
        private final e.a b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Stetho.java */
        private class C0056a implements j {
            private C0056a() {
            }

            @Override // com.finogeeks.lib.applet.p004e.j.j
            public i a() {
                f fVar = new f(c.this.a);
                Iterable<com.finogeeks.lib.applet.p004e.f.k.a> iterableA = c.this.a();
                if (iterableA != null) {
                    fVar.a(new f.b(), new com.finogeeks.lib.applet.p004e.f.c(c.this.a, iterableA));
                }
                return fVar;
            }

            /* synthetic */ C0056a(c cVar, C0055a c0055a) {
                this();
            }
        }

        protected c(Context context, e.a aVar) {
            this.a = context.getApplicationContext();
            this.b = aVar;
        }

        @Nullable
        protected abstract Iterable<com.finogeeks.lib.applet.p004e.f.k.a> a();

        final void b() {
            new h(new e("main", com.finogeeks.lib.applet.p004e.j.a.a("_ide_remote"), new com.finogeeks.lib.applet.p004e.j.c(new C0056a(this, null)), this.b)).a();
        }
    }

    public static void a(Context context, e.a aVar) {
        a(new C0055a(context, aVar, context));
    }

    public static void a(c cVar) {
        cVar.b();
    }

    /* JADX INFO: compiled from: Stetho.java */
    private static class d<T> {
        private final Set<String> a;
        private final Set<String> b;
        private final ArrayList<T> c;
        private boolean d;

        private d() {
            this.a = new HashSet();
            this.b = new HashSet();
            this.c = new ArrayList<>();
        }

        private void b() {
            if (this.d) {
                throw new IllegalStateException("Must not continue to build after finish()");
            }
        }

        public void a(String str, T t) {
            b();
            if (this.b.contains(str) || !this.a.add(str)) {
                return;
            }
            this.c.add(t);
        }

        public Iterable<T> a() {
            this.d = true;
            return this.c;
        }

        /* synthetic */ d(C0055a c0055a) {
            this();
        }
    }
}
