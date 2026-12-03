package com.finogeeks.lib.applet.modules.barcode;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.view.PointerIconCompat;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CameraPreview.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends ViewGroup {
    private final f A;
    private com.finogeeks.lib.applet.modules.barcode.t.c b;
    private WindowManager c;
    private Handler d;
    private boolean e;
    private SurfaceView f;
    private TextureView g;
    private boolean h;
    private o i;
    private int j;
    private List<f> k;
    private com.finogeeks.lib.applet.modules.barcode.t.j l;
    private com.finogeeks.lib.applet.modules.barcode.t.f m;
    private q n;
    private q o;
    private Rect p;
    private q q;
    private Rect r;
    private Rect s;
    private q t;
    private double u;
    private com.finogeeks.lib.applet.modules.barcode.t.l v;
    private boolean w;
    private final SurfaceHolder.Callback x;
    private final Handler.Callback y;
    private n z;

    /* JADX INFO: compiled from: CameraPreview.java */
    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            c.this.q = new q(i, i2);
            c.this.n();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX INFO: compiled from: CameraPreview.java */
    class b implements SurfaceHolder.Callback {
        b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (surfaceHolder == null) {
                FLog.e("CameraPreview", "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            c.this.q = new q(i2, i3);
            c.this.n();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            c.this.q = null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.barcode.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraPreview.java */
    class C0149c implements Handler.Callback {
        C0149c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1006) {
                c.this.b((q) message.obj);
                return true;
            }
            if (i != 1007) {
                if (i != 1008) {
                    return false;
                }
                c.this.A.d();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!c.this.b()) {
                return false;
            }
            c.this.e();
            c.this.A.a(exc);
            return false;
        }
    }

    /* JADX INFO: compiled from: CameraPreview.java */
    class d implements n {

        /* JADX INFO: compiled from: CameraPreview.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.l();
            }
        }

        d() {
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.n
        public void a(int i) {
            c.this.d.postDelayed(new a(), 250L);
        }
    }

    /* JADX INFO: compiled from: CameraPreview.java */
    public interface f {
        void a();

        void a(Exception exc);

        void b();

        void c();

        void d();
    }

    public c(Context context) {
        super(context);
        this.e = false;
        this.h = false;
        this.j = -1;
        this.k = new ArrayList();
        this.m = new com.finogeeks.lib.applet.modules.barcode.t.f();
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = 0.113d;
        this.v = null;
        this.w = false;
        this.x = new b();
        this.y = new C0149c();
        this.z = new d();
        this.A = new e();
        a(context, null, 0, 0);
    }

    private int getDisplayRotation() {
        return this.c.getDefaultDisplay().getRotation();
    }

    private void j() {
        q qVar;
        com.finogeeks.lib.applet.modules.barcode.t.j jVar;
        q qVar2 = this.n;
        if (qVar2 == null || (qVar = this.o) == null || (jVar = this.l) == null) {
            this.s = null;
            this.r = null;
            this.p = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
        int i = qVar.b;
        int i2 = qVar.c;
        int i3 = qVar2.b;
        int i4 = qVar2.c;
        Rect rectA = jVar.a(qVar);
        if (rectA.width() <= 0 || rectA.height() <= 0) {
            return;
        }
        this.p = rectA;
        this.r = a(new Rect(0, 0, i3, i4), this.p);
        Rect rect = new Rect(this.r);
        Rect rect2 = this.p;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i) / this.p.width(), (rect.top * i2) / this.p.height(), (rect.right * i) / this.p.width(), (rect.bottom * i2) / this.p.height());
        this.s = rect3;
        if (rect3.width() > 0 && this.s.height() > 0) {
            this.A.a();
            return;
        }
        this.s = null;
        this.r = null;
        FLog.w("CameraPreview", "Preview frame is too small");
    }

    private void k() {
        if (this.b != null) {
            FLog.w("CameraPreview", "initCamera called twice");
            return;
        }
        com.finogeeks.lib.applet.modules.barcode.t.c cVarA = a();
        this.b = cVarA;
        cVarA.a(this.d);
        this.b.e();
        this.j = getDisplayRotation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (!b() || getDisplayRotation() == this.j) {
            return;
        }
        e();
        h();
    }

    private void m() {
        if (this.e) {
            TextureView textureView = new TextureView(getContext());
            this.g = textureView;
            textureView.setSurfaceTextureListener(o());
            addView(this.g);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f = surfaceView;
        surfaceView.getHolder().addCallback(this.x);
        addView(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        Rect rect;
        q qVar = this.q;
        if (qVar == null || this.o == null || (rect = this.p) == null) {
            return;
        }
        if (this.f != null && qVar.equals(new q(rect.width(), this.p.height()))) {
            a(new com.finogeeks.lib.applet.modules.barcode.t.g(this.f.getHolder()));
            return;
        }
        TextureView textureView = this.g;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.o != null) {
            this.g.setTransform(a(new q(this.g.getWidth(), this.g.getHeight()), this.o));
        }
        a(new com.finogeeks.lib.applet.modules.barcode.t.g(this.g.getSurfaceTexture()));
    }

    private TextureView.SurfaceTextureListener o() {
        return new a();
    }

    public void f() {
        com.finogeeks.lib.applet.modules.barcode.t.c cameraInstance = getCameraInstance();
        e();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.d() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    protected void g() {
    }

    public com.finogeeks.lib.applet.modules.barcode.t.c getCameraInstance() {
        return this.b;
    }

    public com.finogeeks.lib.applet.modules.barcode.t.f getCameraSettings() {
        return this.m;
    }

    public Rect getFramingRect() {
        return this.r;
    }

    public q getFramingRectSize() {
        return this.t;
    }

    public double getMarginFraction() {
        return this.u;
    }

    public Rect getPreviewFramingRect() {
        return this.s;
    }

    public com.finogeeks.lib.applet.modules.barcode.t.l getPreviewScalingStrategy() {
        com.finogeeks.lib.applet.modules.barcode.t.l lVar = this.v;
        return lVar != null ? lVar : new com.finogeeks.lib.applet.modules.barcode.t.i();
    }

    public q getPreviewSize() {
        return this.o;
    }

    public void h() {
        s.a();
        k();
        if (this.q != null) {
            n();
        } else {
            SurfaceView surfaceView = this.f;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.x);
            } else {
                TextureView textureView = this.g;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        o().onSurfaceTextureAvailable(this.g.getSurfaceTexture(), this.g.getWidth(), this.g.getHeight());
                    } else {
                        this.g.setSurfaceTextureListener(o());
                    }
                }
            }
        }
        requestLayout();
        this.i.a(getContext(), this.z);
    }

    public void i() {
        com.finogeeks.lib.applet.modules.barcode.t.c cVar = this.b;
        if (cVar != null) {
            cVar.g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a(new q(i3 - i, i4 - i2));
        SurfaceView surfaceView = this.f;
        if (surfaceView == null) {
            TextureView textureView = this.g;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.p;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.w);
        return bundle;
    }

    public void setCameraSettings(com.finogeeks.lib.applet.modules.barcode.t.f fVar) {
        this.m = fVar;
    }

    public void setFramingRectSize(q qVar) {
        this.t = qVar;
    }

    public void setMarginFraction(double d2) {
        if (d2 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.u = d2;
    }

    public void setPreviewScalingStrategy(com.finogeeks.lib.applet.modules.barcode.t.l lVar) {
        this.v = lVar;
    }

    public void setTorch(boolean z) {
        this.w = z;
        com.finogeeks.lib.applet.modules.barcode.t.c cVar = this.b;
        if (cVar != null) {
            cVar.a(z);
        }
    }

    public void setUseTextureView(boolean z) {
        this.e = z;
    }

    /* JADX INFO: compiled from: CameraPreview.java */
    class e implements f {
        e() {
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void a() {
            Iterator it = c.this.k.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a();
            }
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void b() {
            Iterator it = c.this.k.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b();
            }
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void c() {
            Iterator it = c.this.k.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c();
            }
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void d() {
            Iterator it = c.this.k.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d();
            }
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.c.f
        public void a(Exception exc) {
            Iterator it = c.this.k.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(exc);
            }
        }
    }

    public boolean c() {
        com.finogeeks.lib.applet.modules.barcode.t.c cVar = this.b;
        return cVar == null || cVar.d();
    }

    public boolean d() {
        return this.h;
    }

    public void e() {
        TextureView textureView;
        SurfaceView surfaceView;
        s.a();
        this.j = -1;
        com.finogeeks.lib.applet.modules.barcode.t.c cVar = this.b;
        if (cVar != null) {
            cVar.a();
            this.b = null;
            this.h = false;
        } else {
            this.d.sendEmptyMessage(PointerIconCompat.TYPE_TEXT);
        }
        if (this.q == null && (surfaceView = this.f) != null) {
            surfaceView.getHolder().removeCallback(this.x);
        }
        if (this.q == null && (textureView = this.g) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.n = null;
        this.o = null;
        this.s = null;
        this.i.a();
        this.A.c();
    }

    private void a(Context context, AttributeSet attributeSet, int i, int i2) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        a(attributeSet);
        this.c = (WindowManager) context.getSystemService("window");
        this.d = new Handler(this.y);
        this.i = new o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q qVar) {
        this.o = qVar;
        if (this.n != null) {
            j();
            requestLayout();
            n();
        }
    }

    protected boolean b() {
        return this.b != null;
    }

    public void a(AttributeSet attributeSet) {
        this.e = false;
        this.v = new com.finogeeks.lib.applet.modules.barcode.t.i();
    }

    public void a(f fVar) {
        this.k.add(fVar);
    }

    public void a(double d2, boolean z) {
        com.finogeeks.lib.applet.modules.barcode.t.c cVar = this.b;
        if (cVar != null) {
            cVar.a(d2, z);
        }
    }

    private void a(q qVar) {
        this.n = qVar;
        com.finogeeks.lib.applet.modules.barcode.t.c cVar = this.b;
        if (cVar == null || cVar.c() != null) {
            return;
        }
        com.finogeeks.lib.applet.modules.barcode.t.j jVar = new com.finogeeks.lib.applet.modules.barcode.t.j(getDisplayRotation(), qVar);
        this.l = jVar;
        jVar.a(getPreviewScalingStrategy());
        this.b.a(this.l);
        this.b.b();
        boolean z = this.w;
        if (z) {
            this.b.a(z);
        }
    }

    protected Matrix a(q qVar, q qVar2) {
        float f2;
        float f3 = qVar.b / qVar.c;
        float f4 = qVar2.b / qVar2.c;
        float f5 = 1.0f;
        if (f3 < f4) {
            f5 = f4 / f3;
            f2 = 1.0f;
        } else {
            f2 = f3 / f4;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f5, f2);
        float f6 = qVar.b;
        float f7 = qVar.c;
        matrix.postTranslate((f6 - (f5 * f6)) / 2.0f, (f7 - (f2 * f7)) / 2.0f);
        return matrix;
    }

    protected com.finogeeks.lib.applet.modules.barcode.t.c a() {
        com.finogeeks.lib.applet.modules.barcode.t.c cVar = new com.finogeeks.lib.applet.modules.barcode.t.c(getContext());
        cVar.a(this.m);
        return cVar;
    }

    private void a(com.finogeeks.lib.applet.modules.barcode.t.g gVar) {
        com.finogeeks.lib.applet.modules.barcode.t.c cVar;
        if (this.h || (cVar = this.b) == null) {
            return;
        }
        cVar.a(gVar);
        this.b.f();
        this.h = true;
        g();
        this.A.b();
    }

    protected Rect a(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.t != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.t.b) / 2), Math.max(0, (rect3.height() - this.t.c) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.u, ((double) rect3.height()) * this.u);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = false;
        this.h = false;
        this.j = -1;
        this.k = new ArrayList();
        this.m = new com.finogeeks.lib.applet.modules.barcode.t.f();
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = 0.113d;
        this.v = null;
        this.w = false;
        this.x = new b();
        this.y = new C0149c();
        this.z = new d();
        this.A = new e();
        a(context, attributeSet, 0, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = false;
        this.h = false;
        this.j = -1;
        this.k = new ArrayList();
        this.m = new com.finogeeks.lib.applet.modules.barcode.t.f();
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = 0.113d;
        this.v = null;
        this.w = false;
        this.x = new b();
        this.y = new C0149c();
        this.z = new d();
        this.A = new e();
        a(context, attributeSet, i, 0);
    }
}
