package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.a0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExecutorCallAdapterFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends c.a {
    final Executor a;

    /* JADX INFO: compiled from: ExecutorCallAdapterFactory.java */
    class a implements c<Object, com.finogeeks.lib.applet.f.e.b<?>> {
        final /* synthetic */ Type a;

        a(Type type) {
            this.a = type;
        }

        @Override // com.finogeeks.lib.applet.f.e.c
        public Type a() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.f.e.c
        /* JADX INFO: renamed from: a */
        public com.finogeeks.lib.applet.f.e.b<?> a2(com.finogeeks.lib.applet.f.e.b<Object> bVar) {
            return new b(g.this.a, bVar);
        }
    }

    /* JADX INFO: compiled from: ExecutorCallAdapterFactory.java */
    static final class b<T> implements com.finogeeks.lib.applet.f.e.b<T> {
        final Executor b;
        final com.finogeeks.lib.applet.f.e.b<T> c;

        /* JADX INFO: compiled from: ExecutorCallAdapterFactory.java */
        class a implements d<T> {
            final /* synthetic */ d a;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.e.g$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExecutorCallAdapterFactory.java */
            class RunnableC0081a implements Runnable {
                final /* synthetic */ l b;

                RunnableC0081a(l lVar) {
                    this.b = lVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.c.b()) {
                        a aVar = a.this;
                        aVar.a.onFailure(b.this, new IOException("Canceled"));
                    } else {
                        a aVar2 = a.this;
                        aVar2.a.onResponse(b.this, this.b);
                    }
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.e.g$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExecutorCallAdapterFactory.java */
            class RunnableC0082b implements Runnable {
                final /* synthetic */ Throwable b;

                RunnableC0082b(Throwable th) {
                    this.b = th;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a aVar = a.this;
                    aVar.a.onFailure(b.this, this.b);
                }
            }

            a(d dVar) {
                this.a = dVar;
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<T> bVar, Throwable th) {
                b.this.b.execute(new RunnableC0082b(th));
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<T> bVar, l<T> lVar) {
                b.this.b.execute(new RunnableC0081a(lVar));
            }
        }

        b(Executor executor, com.finogeeks.lib.applet.f.e.b<T> bVar) {
            this.b = executor;
            this.c = bVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.b
        public void a(d<T> dVar) {
            o.a(dVar, "callback == null");
            this.c.a(new a(dVar));
        }

        @Override // com.finogeeks.lib.applet.f.e.b
        public boolean b() {
            return this.c.b();
        }

        @Override // com.finogeeks.lib.applet.f.e.b
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public com.finogeeks.lib.applet.f.e.b<T> m209clone() {
            return new b(this.b, this.c.m209clone());
        }

        @Override // com.finogeeks.lib.applet.f.e.b
        public a0 a() {
            return this.c.a();
        }
    }

    g(Executor executor) {
        this.a = executor;
    }

    @Override // com.finogeeks.lib.applet.f.e.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, m mVar) {
        if (c.a.a(type) != com.finogeeks.lib.applet.f.e.b.class) {
            return null;
        }
        return new a(o.b(type));
    }
}
