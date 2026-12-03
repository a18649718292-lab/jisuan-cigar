package com.finogeeks.lib.applet.f.f.h;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: AsyncZipTask.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<T> {
    private com.finogeeks.lib.applet.f.f.g.a a;
    private boolean b;
    private ExecutorService c;

    /* JADX INFO: compiled from: AsyncZipTask.java */
    class a implements Runnable {
        final /* synthetic */ Object b;

        a(Object obj) {
            this.b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = f.this;
                fVar.b(this.b, fVar.a);
            } catch (com.finogeeks.lib.applet.f.f.c.a unused) {
            } finally {
                f.this.c.shutdown();
            }
        }
    }

    /* JADX INFO: compiled from: AsyncZipTask.java */
    public static class b {
        private com.finogeeks.lib.applet.f.f.g.a a;
        private boolean b;
        private ExecutorService c;

        public b(ExecutorService executorService, boolean z, com.finogeeks.lib.applet.f.f.g.a aVar) {
            this.c = executorService;
            this.b = z;
            this.a = aVar;
        }
    }

    public f(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
    }

    protected abstract long a(T t);

    protected abstract com.finogeeks.lib.applet.f.f.g.a.c a();

    protected abstract void a(T t, com.finogeeks.lib.applet.f.f.g.a aVar);

    public void b(T t) throws com.finogeeks.lib.applet.f.f.c.a {
        this.a.b();
        this.a.a(com.finogeeks.lib.applet.f.f.g.a.b.BUSY);
        this.a.a(a());
        if (!this.b) {
            b(t, this.a);
            return;
        }
        this.a.a(a(t));
        this.c.execute(new a(t));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(T t, com.finogeeks.lib.applet.f.f.g.a aVar) throws com.finogeeks.lib.applet.f.f.c.a {
        try {
            a(t, aVar);
            aVar.a();
        } catch (com.finogeeks.lib.applet.f.f.c.a e) {
            aVar.a(e);
            throw e;
        } catch (Exception e2) {
            aVar.a(e2);
            throw new com.finogeeks.lib.applet.f.f.c.a(e2);
        }
    }

    protected void b() throws com.finogeeks.lib.applet.f.f.c.a {
        if (this.a.d()) {
            this.a.a(com.finogeeks.lib.applet.f.f.g.a.EnumC0086a.CANCELLED);
            this.a.a(com.finogeeks.lib.applet.f.f.g.a.b.READY);
            throw new com.finogeeks.lib.applet.f.f.c.a("Task cancelled", com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.TASK_CANCELLED_EXCEPTION);
        }
    }
}
