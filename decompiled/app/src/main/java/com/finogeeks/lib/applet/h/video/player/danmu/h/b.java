package com.finogeeks.lib.applet.h.video.player.danmu.h;

import android.graphics.Canvas;

/* JADX INFO: compiled from: DrawThread.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Thread {
    private volatile boolean b = false;
    private volatile boolean c = false;
    private int d = 10;
    private a e;
    private InterfaceC0089b f;
    private final c g;

    /* JADX INFO: compiled from: DrawThread.java */
    public interface a {
        void onDraw(Canvas canvas);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.h.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawThread.java */
    public interface InterfaceC0089b {
        void a(long j);
    }

    public b(c cVar) {
        this.g = cVar;
    }

    private void c() {
        Canvas canvasA;
        if (!this.c || this.g == null) {
            try {
                Thread.sleep(this.d);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            InterfaceC0089b interfaceC0089b = this.f;
            if (interfaceC0089b != null) {
                interfaceC0089b.a(1000L);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            canvasA = this.g.a();
        } catch (Exception e2) {
            e2.printStackTrace();
            canvasA = null;
        }
        if (canvasA == null) {
            return;
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        this.e.onDraw(canvasA);
                        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                        int i = this.d;
                        if (iCurrentTimeMillis < i) {
                            try {
                                Thread.sleep(i - iCurrentTimeMillis);
                            } catch (InterruptedException e3) {
                                e3.printStackTrace();
                            }
                        }
                        InterfaceC0089b interfaceC0089b2 = this.f;
                        if (interfaceC0089b2 != null) {
                            interfaceC0089b2.a(System.currentTimeMillis() - jCurrentTimeMillis);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (canvasA != null) {
                    this.g.a(canvasA);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                if (canvasA == null) {
                }
            }
        } catch (Throwable th2) {
            if (canvasA != null) {
                this.g.a(canvasA);
            }
            throw th2;
        }
    }

    public void a(a aVar) {
        this.e = aVar;
    }

    public void b(boolean z) {
        this.b = z;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (this.b) {
            c();
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.b = true;
        this.c = true;
        super.start();
    }

    public void a(boolean z) {
        this.c = z;
    }

    public boolean b() {
        return this.b;
    }

    public boolean a() {
        return this.c;
    }
}
