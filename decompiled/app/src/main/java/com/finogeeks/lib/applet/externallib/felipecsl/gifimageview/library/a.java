package com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: compiled from: GifAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {
    private com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.b b;
    private Bitmap c;
    private volatile boolean e;
    private boolean f;
    private boolean g;
    private Thread h;
    private final Handler d = new Handler(Looper.getMainLooper());
    private e i = null;
    private long j = -1;
    private d k = null;
    private c l = null;
    private f m = null;
    private final Runnable n = new RunnableC0067a();
    private final Runnable o = new b();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifAdapter.java */
    class RunnableC0067a implements Runnable {
        RunnableC0067a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.c == null || a.this.c.isRecycled()) {
                return;
            }
            a.this.m.a(a.this.c);
        }
    }

    /* JADX INFO: compiled from: GifAdapter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.c = null;
            a.this.b = null;
            a.this.h = null;
            a.this.g = false;
        }
    }

    /* JADX INFO: compiled from: GifAdapter.java */
    public interface c {
        void a();
    }

    /* JADX INFO: compiled from: GifAdapter.java */
    public interface d {
        void a();
    }

    /* JADX INFO: compiled from: GifAdapter.java */
    public interface e {
        Bitmap a(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: GifAdapter.java */
    public interface f {
        void a(Bitmap bitmap);
    }

    private boolean g() {
        return (this.e || this.f) && this.b != null && this.h == null;
    }

    private void h() {
        if (g()) {
            Thread thread = new Thread(this);
            this.h = thread;
            thread.start();
        }
    }

    public int c() {
        return this.b.g();
    }

    public void d() {
        a();
    }

    public void e() {
        this.e = true;
        h();
    }

    public void f() {
        this.e = false;
        Thread thread = this.h;
        if (thread != null) {
            thread.interrupt();
            this.h = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        long jNanoTime;
        c cVar = this.l;
        if (cVar != null) {
            cVar.a();
        }
        do {
            if (!this.e && !this.f) {
                break;
            }
            boolean zA = this.b.a();
            try {
                long jNanoTime2 = System.nanoTime();
                Bitmap bitmapF = this.b.f();
                this.c = bitmapF;
                e eVar = this.i;
                if (eVar != null) {
                    this.c = eVar.a(bitmapF);
                }
                jNanoTime = (System.nanoTime() - jNanoTime2) / 1000000;
                try {
                    this.d.post(this.n);
                } catch (ArrayIndexOutOfBoundsException e2) {
                    e = e2;
                    Log.w("GifAdapter", e);
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    Log.w("GifAdapter", e);
                }
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e4) {
                e = e4;
                jNanoTime = 0;
            }
            this.f = false;
            if (!this.e || !zA) {
                this.e = false;
                break;
            }
            try {
                int iE = (int) (((long) this.b.e()) - jNanoTime);
                if (iE > 0) {
                    long j = this.j;
                    if (j <= 0) {
                        j = iE;
                    }
                    Thread.sleep(j);
                }
            } catch (InterruptedException unused) {
            }
        } while (this.e);
        if (this.g) {
            this.d.post(this.o);
        }
        this.h = null;
        d dVar = this.k;
        if (dVar != null) {
            dVar.a();
        }
    }

    public int b() {
        return this.b.d();
    }

    public void a(byte[] bArr) {
        com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.b bVar = new com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.b();
        this.b = bVar;
        try {
            bVar.a(bArr);
            if (this.e) {
                h();
            } else {
                a(0);
            }
        } catch (Exception e2) {
            this.b = null;
            Log.e("GifAdapter", e2.getMessage(), e2);
        }
    }

    public void a(int i) {
        if (this.b.b() == i || !this.b.b(i - 1) || this.e) {
            return;
        }
        this.f = true;
        h();
    }

    public void a() {
        this.e = false;
        this.f = false;
        this.g = true;
        f();
        this.d.post(this.o);
    }

    public void a(f fVar) {
        this.m = fVar;
    }
}
