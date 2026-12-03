package com.finogeeks.lib.applet.modules.barcode.t;

import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import androidx.core.view.PointerIconCompat;
import com.finogeeks.lib.applet.modules.barcode.q;
import com.finogeeks.lib.applet.modules.barcode.s;
import com.finogeeks.lib.applet.modules.log.FLog;

/* JADX INFO: compiled from: CameraInstance.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private com.finogeeks.lib.applet.modules.barcode.t.h a;
    private com.finogeeks.lib.applet.modules.barcode.t.g b;
    private final com.finogeeks.lib.applet.modules.barcode.t.d c;
    private Handler d;
    private j e;
    private Handler h;
    private boolean f = false;
    private boolean g = true;
    private com.finogeeks.lib.applet.modules.barcode.t.f i = new com.finogeeks.lib.applet.modules.barcode.t.f();
    private double j = 1.0d;
    private Runnable k = new g();
    private Runnable l = new h();
    private Runnable m = new i();
    private Runnable n = new a();

    /* JADX INFO: compiled from: CameraInstance.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.c.j();
                c.this.c.a();
            } catch (Exception e) {
                FLog.e("CameraInstance", "Failed to close camera", e);
            }
            c.this.g = true;
            c.this.d.sendEmptyMessage(PointerIconCompat.TYPE_TEXT);
            c.this.a.a();
        }
    }

    /* JADX INFO: compiled from: CameraInstance.java */
    class b implements Runnable {
        final /* synthetic */ boolean b;

        b(boolean z) {
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.c.a(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.barcode.t.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraInstance.java */
    class RunnableC0155c implements Runnable {
        final /* synthetic */ boolean b;
        final /* synthetic */ double c;

        RunnableC0155c(boolean z, double d) {
            this.b = z;
            this.c = d;
        }

        /*  JADX ERROR: NullPointerException in pass: BlockProcessor
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
            	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:159)
            	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:501)
            	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:382)
            	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:91)
            	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r8 = this;
                com.finogeeks.lib.applet.modules.barcode.t.c r0 = com.finogeeks.lib.applet.modules.barcode.t.c.this
                com.finogeeks.lib.applet.modules.barcode.t.d r0 = com.finogeeks.lib.applet.modules.barcode.t.c.a(r0)
                android.hardware.Camera r0 = r0.c()
                android.hardware.Camera$Parameters r0 = r0.getParameters()
                boolean r1 = r0.isZoomSupported()
                java.lang.String r2 = "CameraInstance"
                if (r1 == 0) goto L96
                int r1 = r0.getZoom()
                boolean r3 = r8.b
                if (r3 == 0) goto L27
                com.finogeeks.lib.applet.modules.barcode.t.c r3 = com.finogeeks.lib.applet.modules.barcode.t.c.this
                double r4 = com.finogeeks.lib.applet.modules.barcode.t.b.a(r0)
                com.finogeeks.lib.applet.modules.barcode.t.c.a(r3, r4)
            L27:
                double r3 = r8.c
                com.finogeeks.lib.applet.modules.barcode.t.c r5 = com.finogeeks.lib.applet.modules.barcode.t.c.this
                double r5 = com.finogeeks.lib.applet.modules.barcode.t.c.b(r5)
                double r3 = r3 * r5
                r5 = 4617315517961601024(0x4014000000000000, double:5.0)
                int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r7 <= 0) goto L38
                return
            L38:
                java.lang.Integer r0 = com.finogeeks.lib.applet.modules.barcode.t.b.a(r0, r3)
                if (r0 != 0) goto L3f
                return
            L3f:
                int r3 = r0.intValue()
                if (r1 != r3) goto L57
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "Zoom is already set to "
                r1.<init>(r3)
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                com.finogeeks.lib.applet.modules.log.FLog.i(r2, r0)
                goto L9b
            L57:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Setting zoom to "
                r3.<init>(r4)
                r3.append(r0)
                java.lang.String r3 = r3.toString()
                com.finogeeks.lib.applet.modules.log.FLog.i(r2, r3)
                int r2 = r0.intValue()
                r3 = 8
                if (r1 >= r2) goto L83
            L70:
                int r1 = r1 + 1
                int r2 = r0.intValue()
                if (r1 > r2) goto L9b
                com.finogeeks.lib.applet.modules.barcode.t.c r2 = com.finogeeks.lib.applet.modules.barcode.t.c.this
                com.finogeeks.lib.applet.modules.barcode.t.c.a(r2, r1)
                java.lang.Thread.sleep(r3)     // Catch: java.lang.InterruptedException -> L81
                goto L70
            L81:
                goto L70
            L83:
                int r1 = r1 + (-1)
            L85:
                int r2 = r0.intValue()
                if (r1 < r2) goto L9b
                com.finogeeks.lib.applet.modules.barcode.t.c r2 = com.finogeeks.lib.applet.modules.barcode.t.c.this
                com.finogeeks.lib.applet.modules.barcode.t.c.a(r2, r1)
                java.lang.Thread.sleep(r3)     // Catch: java.lang.InterruptedException -> L93
            L93:
                int r1 = r1 + (-1)
                goto L85
            L96:
                java.lang.String r0 = "Zoom is not supported"
                com.finogeeks.lib.applet.modules.log.FLog.i(r2, r0)
            L9b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.modules.barcode.t.c.RunnableC0155c.run():void");
        }
    }

    /* JADX INFO: compiled from: CameraInstance.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Camera.Parameters parameters = c.this.c.c().getParameters();
            if (parameters.isZoomSupported()) {
                int zoom = parameters.getZoom();
                if (zoom != 0) {
                    c.this.a(0);
                    return;
                }
                Integer numA = com.finogeeks.lib.applet.modules.barcode.t.b.a(parameters, 5.0d);
                if (numA == null || zoom == numA.intValue()) {
                    return;
                }
                c.this.a(numA.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: CameraInstance.java */
    class e implements com.finogeeks.lib.applet.modules.barcode.t.e {
        final /* synthetic */ int a;

        e(c cVar, int i) {
            this.a = i;
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.t.e
        public Camera.Parameters a(Camera.Parameters parameters) {
            parameters.setZoom(this.a);
            return parameters;
        }
    }

    /* JADX INFO: compiled from: CameraInstance.java */
    class f implements Runnable {
        final /* synthetic */ k b;

        /* JADX INFO: compiled from: CameraInstance.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.c.a(f.this.b);
            }
        }

        f(k kVar) {
            this.b = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f) {
                c.this.a.a(new a());
            } else {
                FLog.d("CameraInstance", "Camera is closed, not requesting preview");
            }
        }
    }

    /* JADX INFO: compiled from: CameraInstance.java */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.c.h();
            } catch (Exception e) {
                c.this.a(e);
                FLog.e("CameraInstance", "Failed to open camera", e);
            }
        }
    }

    /* JADX INFO: compiled from: CameraInstance.java */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.c.b();
                if (c.this.d != null) {
                    c.this.d.obtainMessage(1006, c.this.h()).sendToTarget();
                }
            } catch (Exception e) {
                c.this.a(e);
                FLog.e("CameraInstance", "Failed to configure camera", e);
            }
        }
    }

    /* JADX INFO: compiled from: CameraInstance.java */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.c.a(c.this.b);
                c.this.c.i();
            } catch (Exception e) {
                c.this.a(e);
                FLog.e("CameraInstance", "Failed to start preview", e);
            }
        }
    }

    public c(Context context) {
        s.a();
        this.a = com.finogeeks.lib.applet.modules.barcode.t.h.c();
        com.finogeeks.lib.applet.modules.barcode.t.d dVar = new com.finogeeks.lib.applet.modules.barcode.t.d(context);
        this.c = dVar;
        dVar.a(this.i);
        this.h = new Handler();
    }

    static /* synthetic */ com.finogeeks.lib.applet.modules.barcode.t.d a(c cVar) {
        return cVar.c;
    }

    static /* synthetic */ double b(c cVar) {
        return cVar.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q h() {
        return this.c.e();
    }

    private void i() {
        if (!this.f) {
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    static /* synthetic */ double a(c cVar, double d2) {
        cVar.j = d2;
        return d2;
    }

    public void b() {
        s.a();
        i();
        this.a.a(this.l);
    }

    public j c() {
        return this.e;
    }

    public boolean d() {
        return this.g;
    }

    public void e() {
        s.a();
        this.f = true;
        this.g = false;
        this.a.b(this.k);
    }

    public void f() {
        s.a();
        i();
        this.a.a(this.m);
    }

    public void g() {
        s.a();
        if (this.f) {
            this.a.a(new d());
        }
    }

    static /* synthetic */ void a(c cVar, int i2) {
        cVar.a(i2);
    }

    public void a(j jVar) {
        this.e = jVar;
        this.c.a(jVar);
    }

    public void a(Handler handler) {
        this.d = handler;
    }

    public void a(com.finogeeks.lib.applet.modules.barcode.t.g gVar) {
        this.b = gVar;
    }

    public void a(com.finogeeks.lib.applet.modules.barcode.t.f fVar) {
        if (this.f) {
            return;
        }
        this.i = fVar;
        this.c.a(fVar);
    }

    public void a(boolean z) {
        s.a();
        if (this.f) {
            this.a.a(new b(z));
        }
    }

    public void a(double d2, boolean z) {
        s.a();
        if (this.f) {
            this.a.a(new RunnableC0155c(z, d2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        this.c.a(new e(this, i2));
    }

    public void a() {
        s.a();
        if (this.f) {
            this.a.a(this.n);
        } else {
            this.g = true;
        }
        this.f = false;
    }

    public void a(k kVar) {
        this.h.post(new f(kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Exception exc) {
        Handler handler = this.d;
        if (handler != null) {
            handler.obtainMessage(1007, exc).sendToTarget();
        }
    }
}
