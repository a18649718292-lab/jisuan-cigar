package com.finogeeks.lib.applet.externallib.subscaleview;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.internal.view.SupportMenu;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.subscaleview.decoder.SkiaImageDecoder;
import com.finogeeks.lib.applet.externallib.subscaleview.decoder.SkiaImageRegionDecoder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: SubsamplingScaleImageView.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends View {
    private static Bitmap.Config C0;
    private PointF A;
    private PointF B;
    private PointF C;
    private Float D;
    private PointF E;
    private PointF F;
    private int G;
    private int H;
    private int I;
    private Rect J;
    private Rect K;
    private boolean L;
    private boolean M;
    private boolean N;
    private int O;
    private GestureDetector P;
    private GestureDetector Q;
    private com.finogeeks.lib.applet.externallib.subscaleview.decoder.d R;
    private final ReadWriteLock S;
    private com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.c> T;
    private com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.d> U;
    private PointF V;
    private float W;
    private final float a0;
    private Bitmap b;
    private float b0;
    private boolean c;
    private boolean c0;
    private boolean d;
    private PointF d0;
    private Uri e;
    private PointF e0;
    private int f;
    private PointF f0;
    private Map<Integer, List<k>> g;
    private d g0;
    private boolean h;
    private boolean h0;
    private int i;
    private boolean i0;
    private float j;
    private h j0;
    private float k;
    private i k0;
    private int l;
    private View.OnLongClickListener l0;
    private int m;
    private final Handler m0;
    private int n;
    private Paint n0;
    private int o;
    private Paint o0;
    private int p;
    private Paint p0;
    private Executor q;
    private Paint q0;
    private boolean r;
    private j r0;
    private boolean s;
    private Matrix s0;
    private boolean t;
    private RectF t0;
    private boolean u;
    private final float[] u0;
    private float v;
    private final float[] v0;
    private int w;
    private final float w0;
    private int x;
    private float y;
    private float z;
    private static final List<Integer> x0 = Arrays.asList(0, 90, 180, 270, -1);
    private static final List<Integer> y0 = Arrays.asList(1, 2, 3);
    private static final List<Integer> z0 = Arrays.asList(2, 1);
    private static final List<Integer> A0 = Arrays.asList(1, 2, 3);
    private static final List<Integer> B0 = Arrays.asList(2, 1, 3, 4);

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1 && c.this.l0 != null) {
                c.this.O = 0;
                c cVar = c.this;
                c.super.setOnLongClickListener(cVar.l0);
                c.this.performLongClick();
                c.super.setOnLongClickListener(null);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    class b extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ Context b;

        b(Context context) {
            this.b = context;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (!c.this.t || !c.this.h0 || c.this.A == null) {
                return super.onDoubleTapEvent(motionEvent);
            }
            c.this.setGestureDetector(this.b);
            if (!c.this.u) {
                c cVar = c.this;
                cVar.a(cVar.b(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
            c.this.V = new PointF(motionEvent.getX(), motionEvent.getY());
            c cVar2 = c.this;
            cVar2.B = new PointF(cVar2.A.x, c.this.A.y);
            c cVar3 = c.this;
            cVar3.z = cVar3.y;
            c.this.N = true;
            c.this.L = true;
            c.this.b0 = -1.0f;
            c cVar4 = c.this;
            cVar4.e0 = cVar4.b(cVar4.V);
            c.this.f0 = new PointF(motionEvent.getX(), motionEvent.getY());
            c cVar5 = c.this;
            cVar5.d0 = new PointF(cVar5.e0.x, c.this.e0.y);
            c.this.c0 = false;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (!c.this.s || !c.this.h0 || c.this.A == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f) <= 500.0f && Math.abs(f2) <= 500.0f) || c.this.L))) {
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }
            PointF pointF = new PointF(c.this.A.x + (f * 0.25f), c.this.A.y + (f2 * 0.25f));
            new e(c.this, new PointF(((c.this.getWidth() / 2) - pointF.x) / c.this.y, ((c.this.getHeight() / 2) - pointF.y) / c.this.y), (a) null).a(1).b(false).b(3).a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            c.this.performClick();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.subscaleview.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    class C0069c extends GestureDetector.SimpleOnGestureListener {
        C0069c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            c.this.performClick();
            return true;
        }
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    private static class d {
        private float a;
        private float b;
        private PointF c;
        private PointF d;
        private PointF e;
        private PointF f;
        private PointF g;
        private long h;
        private boolean i;
        private int j;
        private int k;
        private long l;
        private g m;

        private d() {
            this.h = 500L;
            this.i = true;
            this.j = 2;
            this.k = 1;
            this.l = System.currentTimeMillis();
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    public final class e {
        private final float a;
        private final PointF b;
        private final PointF c;
        private long d;
        private int e;
        private int f;
        private boolean g;
        private boolean h;
        private g i;

        /* synthetic */ e(c cVar, float f, PointF pointF, PointF pointF2, a aVar) {
            this(f, pointF, pointF2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e b(boolean z) {
            this.h = z;
            return this;
        }

        /* synthetic */ e(c cVar, float f, PointF pointF, a aVar) {
            this(f, pointF);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e b(int i) {
            this.f = i;
            return this;
        }

        /* synthetic */ e(c cVar, PointF pointF, a aVar) {
            this(pointF);
        }

        public e a(long j) {
            this.d = j;
            return this;
        }

        private e(PointF pointF) {
            this.d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.a = c.this.y;
            this.b = pointF;
            this.c = null;
        }

        public e a(boolean z) {
            this.g = z;
            return this;
        }

        public e a(int i) {
            if (c.z0.contains(Integer.valueOf(i))) {
                this.e = i;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + i);
        }

        public void a() {
            PointF pointFA;
            if (c.this.g0 != null && c.this.g0.m != null) {
                try {
                    c.this.g0.m.c();
                } catch (Exception e) {
                    Log.w("SubsamplingScaleIV", "Error thrown by animation listener", e);
                }
            }
            int paddingLeft = c.this.getPaddingLeft() + (((c.this.getWidth() - c.this.getPaddingRight()) - c.this.getPaddingLeft()) / 2);
            int paddingTop = c.this.getPaddingTop() + (((c.this.getHeight() - c.this.getPaddingBottom()) - c.this.getPaddingTop()) / 2);
            float fB = c.this.b(this.a);
            if (this.h) {
                c cVar = c.this;
                PointF pointF = this.b;
                pointFA = cVar.a(pointF.x, pointF.y, fB, new PointF());
            } else {
                pointFA = this.b;
            }
            a aVar = null;
            c.this.g0 = new d(aVar);
            c.this.g0.a = c.this.y;
            c.this.g0.b = fB;
            c.this.g0.l = System.currentTimeMillis();
            c.this.g0.e = pointFA;
            c.this.g0.c = c.this.getCenter();
            c.this.g0.d = pointFA;
            c.this.g0.f = c.this.a(pointFA);
            c.this.g0.g = new PointF(paddingLeft, paddingTop);
            c.this.g0.h = this.d;
            c.this.g0.i = this.g;
            c.this.g0.j = this.e;
            c.this.g0.k = this.f;
            c.this.g0.l = System.currentTimeMillis();
            c.this.g0.m = this.i;
            PointF pointF2 = this.c;
            if (pointF2 != null) {
                float f = pointF2.x - (c.this.g0.c.x * fB);
                float f2 = this.c.y - (c.this.g0.c.y * fB);
                j jVar = new j(fB, new PointF(f, f2), aVar);
                c.this.a(true, jVar);
                c.this.g0.g = new PointF(this.c.x + (jVar.b.x - f), this.c.y + (jVar.b.y - f2));
            }
            c.this.invalidate();
        }

        private e(float f, PointF pointF) {
            this.d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.a = f;
            this.b = pointF;
            this.c = null;
        }

        private e(float f, PointF pointF, PointF pointF2) {
            this.d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.a = f;
            this.b = pointF;
            this.c = pointF2;
        }
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    public interface g {
        void a();

        void b();

        void c();
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    public interface h {
        void a();

        void a(Exception exc);

        void b();

        void b(Exception exc);

        void c();

        void c(Exception exc);
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    public interface i {
        void a(float f, int i);

        void a(PointF pointF, int i);
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    private static class j {
        private float a;
        private final PointF b;

        /* synthetic */ j(float f, PointF pointF, a aVar) {
            this(f, pointF);
        }

        private j(float f, PointF pointF) {
            this.a = f;
            this.b = pointF;
        }
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    private static class k {
        private Rect a;
        private int b;
        private Bitmap c;
        private boolean d;
        private boolean e;
        private Rect f;
        private Rect g;

        private k() {
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        int resourceId;
        String string;
        super(context, attributeSet);
        this.i = 0;
        this.j = 2.0f;
        this.k = i();
        this.l = -1;
        this.m = 1;
        this.n = 1;
        this.o = Integer.MAX_VALUE;
        this.p = Integer.MAX_VALUE;
        this.q = AsyncTask.THREAD_POOL_EXECUTOR;
        this.r = true;
        this.s = true;
        this.t = true;
        this.u = true;
        this.v = 1.0f;
        this.w = 1;
        this.x = 500;
        this.S = new ReentrantReadWriteLock(true);
        this.T = new com.finogeeks.lib.applet.externallib.subscaleview.decoder.a(SkiaImageDecoder.class);
        this.U = new com.finogeeks.lib.applet.externallib.subscaleview.decoder.a(SkiaImageRegionDecoder.class);
        this.u0 = new float[8];
        this.v0 = new float[8];
        this.w0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.m0 = new Handler(new a());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.SubsamplingScaleImageView);
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_fin_applet_assetName) && (string = typedArrayObtainStyledAttributes.getString(R.styleable.SubsamplingScaleImageView_fin_applet_assetName)) != null && string.length() > 0) {
                setImage(com.finogeeks.lib.applet.externallib.subscaleview.a.a(string).j());
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_fin_applet_src) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SubsamplingScaleImageView_fin_applet_src, 0)) > 0) {
                setImage(com.finogeeks.lib.applet.externallib.subscaleview.a.a(resourceId).j());
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_fin_applet_panEnabled)) {
                setPanEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.SubsamplingScaleImageView_fin_applet_panEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_fin_applet_zoomEnabled)) {
                setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.SubsamplingScaleImageView_fin_applet_zoomEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_fin_applet_quickScaleEnabled)) {
                setQuickScaleEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.SubsamplingScaleImageView_fin_applet_quickScaleEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_fin_applet_tileBackgroundColor)) {
                setTileBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.SubsamplingScaleImageView_fin_applet_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.a0 = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    private float a(long j2, float f2, float f3, long j3) {
        float f4;
        float f5 = j2 / (j3 / 2.0f);
        if (f5 < 1.0f) {
            f4 = (f3 / 2.0f) * f5;
        } else {
            float f6 = f5 - 1.0f;
            f4 = (-f3) / 2.0f;
            f5 = (f6 * (f6 - 2.0f)) - 1.0f;
        }
        return (f4 * f5) + f2;
    }

    private float b(long j2, float f2, float f3, long j3) {
        float f4 = j2 / j3;
        return ((-f3) * f4 * (f4 - 2.0f)) + f2;
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return C0;
    }

    private int getRequiredRotation() {
        int i2 = this.i;
        return i2 == -1 ? this.I : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(Context context) {
        this.P = new GestureDetector(context, new b(context));
        this.Q = new GestureDetector(context, new C0069c());
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        C0 = config;
    }

    protected void b() {
    }

    protected void c() {
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    public final PointF getCenter() {
        return a(getWidth() / 2, getHeight() / 2);
    }

    public float getMaxScale() {
        return this.j;
    }

    public final float getMinScale() {
        return i();
    }

    public final int getOrientation() {
        return this.i;
    }

    public final int getSHeight() {
        return this.H;
    }

    public final int getSWidth() {
        return this.G;
    }

    public final float getScale() {
        return this.y;
    }

    public final com.finogeeks.lib.applet.externallib.subscaleview.b getState() {
        if (this.A == null || this.G <= 0 || this.H <= 0) {
            return null;
        }
        return new com.finogeeks.lib.applet.externallib.subscaleview.b(getScale(), getCenter(), getOrientation());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i2;
        int i3;
        float f2;
        super.onDraw(canvas);
        g();
        if (this.G == 0 || this.H == 0 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.g == null && this.R != null) {
            a(a(canvas));
        }
        if (f()) {
            k();
            d dVar = this.g0;
            if (dVar != null && dVar.f != null) {
                float f3 = this.y;
                if (this.C == null) {
                    this.C = new PointF(0.0f, 0.0f);
                }
                this.C.set(this.A);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.g0.l;
                boolean z = jCurrentTimeMillis > this.g0.h;
                long jMin = Math.min(jCurrentTimeMillis, this.g0.h);
                this.y = a(this.g0.j, jMin, this.g0.a, this.g0.b - this.g0.a, this.g0.h);
                float fA = a(this.g0.j, jMin, this.g0.f.x, this.g0.g.x - this.g0.f.x, this.g0.h);
                float fA2 = a(this.g0.j, jMin, this.g0.f.y, this.g0.g.y - this.g0.f.y, this.g0.h);
                this.A.x -= c(this.g0.d.x) - fA;
                this.A.y -= d(this.g0.d.y) - fA2;
                a(z || this.g0.a == this.g0.b);
                a(f3, this.C, this.g0.k);
                b(z);
                if (z) {
                    if (this.g0.m != null) {
                        try {
                            this.g0.m.a();
                        } catch (Exception e2) {
                            Log.w("SubsamplingScaleIV", "Error thrown by animation listener", e2);
                        }
                    }
                    this.g0 = null;
                }
                invalidate();
            }
            if (this.g == null || !h()) {
                i2 = 35;
                i3 = 15;
                Bitmap bitmap = this.b;
                if (bitmap != null) {
                    float height = this.y;
                    if (this.c) {
                        float width = height * (this.G / bitmap.getWidth());
                        height = this.y * (this.H / this.b.getHeight());
                        f2 = width;
                    } else {
                        f2 = height;
                    }
                    if (this.s0 == null) {
                        this.s0 = new Matrix();
                    }
                    this.s0.reset();
                    this.s0.postScale(f2, height);
                    this.s0.postRotate(getRequiredRotation());
                    Matrix matrix = this.s0;
                    PointF pointF = this.A;
                    matrix.postTranslate(pointF.x, pointF.y);
                    if (getRequiredRotation() == 180) {
                        Matrix matrix2 = this.s0;
                        float f4 = this.y;
                        matrix2.postTranslate(this.G * f4, f4 * this.H);
                    } else if (getRequiredRotation() == 90) {
                        this.s0.postTranslate(this.y * this.H, 0.0f);
                    } else if (getRequiredRotation() == 270) {
                        this.s0.postTranslate(0.0f, this.y * this.G);
                    }
                    if (this.q0 != null) {
                        if (this.t0 == null) {
                            this.t0 = new RectF();
                        }
                        this.t0.set(0.0f, 0.0f, this.c ? this.b.getWidth() : this.G, this.c ? this.b.getHeight() : this.H);
                        this.s0.mapRect(this.t0);
                        canvas.drawRect(this.t0, this.q0);
                    }
                    canvas.drawBitmap(this.b, this.s0, this.n0);
                }
            } else {
                int iMin = Math.min(this.f, a(this.y));
                boolean z2 = false;
                for (Map.Entry<Integer, List<k>> entry : this.g.entrySet()) {
                    if (entry.getKey().intValue() == iMin) {
                        for (k kVar : entry.getValue()) {
                            if (kVar.e && (kVar.d || kVar.c == null)) {
                                z2 = true;
                            }
                        }
                    }
                }
                for (Map.Entry<Integer, List<k>> entry2 : this.g.entrySet()) {
                    if (entry2.getKey().intValue() == iMin || z2) {
                        for (k kVar2 : entry2.getValue()) {
                            b(kVar2.a, kVar2.f);
                            if (kVar2.d || kVar2.c == null) {
                                if (kVar2.d && this.h) {
                                    canvas.drawText("LOADING", kVar2.f.left + a(5), kVar2.f.top + a(35), this.o0);
                                }
                                if (!kVar2.e && this.h) {
                                    canvas.drawText("ISS " + kVar2.b + " RECT " + kVar2.a.top + "," + kVar2.a.left + "," + kVar2.a.bottom + "," + kVar2.a.right, kVar2.f.left + a(5), kVar2.f.top + a(15), this.o0);
                                }
                            } else {
                                if (this.q0 != null) {
                                    canvas.drawRect(kVar2.f, this.q0);
                                }
                                if (this.s0 == null) {
                                    this.s0 = new Matrix();
                                }
                                this.s0.reset();
                                a(this.u0, 0.0f, 0.0f, kVar2.c.getWidth(), 0.0f, kVar2.c.getWidth(), kVar2.c.getHeight(), 0.0f, kVar2.c.getHeight());
                                if (getRequiredRotation() == 0) {
                                    a(this.v0, kVar2.f.left, kVar2.f.top, kVar2.f.right, kVar2.f.top, kVar2.f.right, kVar2.f.bottom, kVar2.f.left, kVar2.f.bottom);
                                } else if (getRequiredRotation() == 90) {
                                    a(this.v0, kVar2.f.right, kVar2.f.top, kVar2.f.right, kVar2.f.bottom, kVar2.f.left, kVar2.f.bottom, kVar2.f.left, kVar2.f.top);
                                } else if (getRequiredRotation() == 180) {
                                    a(this.v0, kVar2.f.right, kVar2.f.bottom, kVar2.f.left, kVar2.f.bottom, kVar2.f.left, kVar2.f.top, kVar2.f.right, kVar2.f.top);
                                } else if (getRequiredRotation() == 270) {
                                    a(this.v0, kVar2.f.left, kVar2.f.bottom, kVar2.f.left, kVar2.f.top, kVar2.f.right, kVar2.f.top, kVar2.f.right, kVar2.f.bottom);
                                }
                                this.s0.setPolyToPoly(this.u0, 0, this.v0, 0, 4);
                                canvas.drawBitmap(kVar2.c, this.s0, this.n0);
                                if (this.h) {
                                    canvas.drawRect(kVar2.f, this.p0);
                                }
                            }
                            if (!kVar2.e) {
                            }
                        }
                    }
                }
                i2 = 35;
                i3 = 15;
            }
            if (this.h) {
                canvas.drawText("Scale: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.y)) + " (" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(i())) + " - " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.j)) + ")", a(5), a(i3), this.o0);
                StringBuilder sb = new StringBuilder("Translate: ");
                sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.A.x)));
                sb.append(":");
                sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.A.y)));
                canvas.drawText(sb.toString(), (float) a(5), (float) a(30), this.o0);
                PointF center = getCenter();
                canvas.drawText("Source center: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.x)) + ":" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.y)), a(5), a(45), this.o0);
                d dVar2 = this.g0;
                if (dVar2 != null) {
                    PointF pointFA = a(dVar2.c);
                    PointF pointFA2 = a(this.g0.e);
                    PointF pointFA3 = a(this.g0.d);
                    canvas.drawCircle(pointFA.x, pointFA.y, a(10), this.p0);
                    this.p0.setColor(SupportMenu.CATEGORY_MASK);
                    canvas.drawCircle(pointFA2.x, pointFA2.y, a(20), this.p0);
                    this.p0.setColor(-16776961);
                    canvas.drawCircle(pointFA3.x, pointFA3.y, a(25), this.p0);
                    this.p0.setColor(-16711681);
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, a(30), this.p0);
                }
                if (this.V != null) {
                    this.p0.setColor(SupportMenu.CATEGORY_MASK);
                    PointF pointF2 = this.V;
                    canvas.drawCircle(pointF2.x, pointF2.y, a(20), this.p0);
                }
                if (this.e0 != null) {
                    this.p0.setColor(-16776961);
                    canvas.drawCircle(c(this.e0.x), d(this.e0.y), a(i2), this.p0);
                }
                if (this.f0 != null && this.N) {
                    this.p0.setColor(-16711681);
                    PointF pointF3 = this.f0;
                    canvas.drawCircle(pointF3.x, pointF3.y, a(30), this.p0);
                }
                this.p0.setColor(-65281);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        if (this.G > 0 && this.H > 0) {
            if (z && z2) {
                size = m();
                size2 = l();
            } else if (z2) {
                size2 = (int) ((((double) l()) / ((double) m())) * ((double) size));
            } else if (z) {
                size = (int) ((((double) m()) / ((double) l())) * ((double) size2));
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        a("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i2), Integer.valueOf(i3));
        PointF center = getCenter();
        if (!this.h0 || center == null) {
            return;
        }
        this.g0 = null;
        this.D = Float.valueOf(this.y);
        this.E = center;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        d dVar = this.g0;
        if (dVar != null && !dVar.i) {
            c(true);
            return true;
        }
        d dVar2 = this.g0;
        if (dVar2 != null && dVar2.m != null) {
            try {
                this.g0.m.b();
            } catch (Exception e2) {
                Log.w("SubsamplingScaleIV", "Error thrown by animation listener", e2);
            }
        }
        this.g0 = null;
        if (this.A == null) {
            GestureDetector gestureDetector2 = this.Q;
            if (gestureDetector2 != null) {
                gestureDetector2.onTouchEvent(motionEvent);
            }
            return true;
        }
        if (!this.N && ((gestureDetector = this.P) == null || gestureDetector.onTouchEvent(motionEvent))) {
            this.L = false;
            this.M = false;
            this.O = 0;
            return true;
        }
        if (this.B == null) {
            this.B = new PointF(0.0f, 0.0f);
        }
        if (this.C == null) {
            this.C = new PointF(0.0f, 0.0f);
        }
        if (this.V == null) {
            this.V = new PointF(0.0f, 0.0f);
        }
        float f2 = this.y;
        this.C.set(this.A);
        boolean zA = a(motionEvent);
        a(f2, this.C, 2);
        return zA || super.onTouchEvent(motionEvent);
    }

    public final void setBitmapDecoderClass(Class<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.c> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.T = new com.finogeeks.lib.applet.externallib.subscaleview.decoder.a(cls);
    }

    public final void setBitmapDecoderFactory(com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.c> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.T = bVar;
    }

    public final void setDebug(boolean z) {
        this.h = z;
    }

    public final void setDoubleTapZoomDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setDoubleTapZoomDuration(int i2) {
        this.x = Math.max(0, i2);
    }

    public final void setDoubleTapZoomScale(float f2) {
        this.v = f2;
    }

    public final void setDoubleTapZoomStyle(int i2) {
        if (y0.contains(Integer.valueOf(i2))) {
            this.w = i2;
        } else {
            throw new IllegalArgumentException("Invalid zoom style: " + i2);
        }
    }

    public void setEagerLoadingEnabled(boolean z) {
        this.r = z;
    }

    public void setExecutor(Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor must not be null");
        }
        this.q = executor;
    }

    public final void setImage(com.finogeeks.lib.applet.externallib.subscaleview.a aVar) {
        a(aVar, (com.finogeeks.lib.applet.externallib.subscaleview.a) null, (com.finogeeks.lib.applet.externallib.subscaleview.b) null);
    }

    public final void setMaxScale(float f2) {
        this.j = f2;
    }

    public void setMaxTileSize(int i2) {
        this.o = i2;
        this.p = i2;
    }

    public final void setMaximumDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setMinScale(float f2) {
        this.k = f2;
    }

    public final void setMinimumDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setMinimumScaleType(int i2) {
        if (!B0.contains(Integer.valueOf(i2))) {
            throw new IllegalArgumentException("Invalid scale type: " + i2);
        }
        this.n = i2;
        if (a()) {
            a(true);
            invalidate();
        }
    }

    public void setMinimumTileDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.l = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i2);
        if (a()) {
            d(false);
            invalidate();
        }
    }

    public void setOnImageEventListener(h hVar) {
        this.j0 = hVar;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.l0 = onLongClickListener;
    }

    public void setOnStateChangedListener(i iVar) {
        this.k0 = iVar;
    }

    public final void setOrientation(int i2) {
        if (!x0.contains(Integer.valueOf(i2))) {
            throw new IllegalArgumentException("Invalid orientation: " + i2);
        }
        this.i = i2;
        d(false);
        invalidate();
        requestLayout();
    }

    public final void setPanEnabled(boolean z) {
        PointF pointF;
        this.s = z;
        if (z || (pointF = this.A) == null) {
            return;
        }
        pointF.x = (getWidth() / 2) - (this.y * (m() / 2));
        this.A.y = (getHeight() / 2) - (this.y * (l() / 2));
        if (a()) {
            b(true);
            invalidate();
        }
    }

    public final void setPanLimit(int i2) {
        if (!A0.contains(Integer.valueOf(i2))) {
            throw new IllegalArgumentException("Invalid pan limit: " + i2);
        }
        this.m = i2;
        if (a()) {
            a(true);
            invalidate();
        }
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.u = z;
    }

    public final void setRegionDecoderClass(Class<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.d> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.U = new com.finogeeks.lib.applet.externallib.subscaleview.decoder.a(cls);
    }

    public final void setRegionDecoderFactory(com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.d> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.U = bVar;
    }

    public final void setTileBackgroundColor(int i2) {
        if (Color.alpha(i2) == 0) {
            this.q0 = null;
        } else {
            Paint paint = new Paint();
            this.q0 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.q0.setColor(i2);
        }
        invalidate();
    }

    public final void setZoomEnabled(boolean z) {
        this.t = z;
    }

    private boolean f() {
        boolean z = getWidth() > 0 && getHeight() > 0 && this.G > 0 && this.H > 0 && (this.b != null || h());
        if (!this.h0 && z) {
            k();
            this.h0 = true;
            c();
            h hVar = this.j0;
            if (hVar != null) {
                hVar.a();
            }
        }
        return z;
    }

    private void g() {
        if (this.n0 == null) {
            Paint paint = new Paint();
            this.n0 = paint;
            paint.setAntiAlias(true);
            this.n0.setFilterBitmap(true);
            this.n0.setDither(true);
        }
        if ((this.o0 == null || this.p0 == null) && this.h) {
            Paint paint2 = new Paint();
            this.o0 = paint2;
            paint2.setTextSize(a(12));
            this.o0.setColor(-65281);
            this.o0.setStyle(Paint.Style.FILL);
            Paint paint3 = new Paint();
            this.p0 = paint3;
            paint3.setColor(-65281);
            this.p0.setStyle(Paint.Style.STROKE);
            this.p0.setStrokeWidth(a(1));
        }
    }

    private boolean h() {
        boolean z = true;
        if (this.b != null && !this.c) {
            return true;
        }
        Map<Integer, List<k>> map = this.g;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<k>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.f) {
                for (k kVar : entry.getValue()) {
                    if (kVar.d || kVar.c == null) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    private float i() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i2 = this.n;
        if (i2 == 2 || i2 == 4) {
            return Math.max((getWidth() - paddingLeft) / m(), (getHeight() - paddingBottom) / l());
        }
        if (i2 == 3) {
            float f2 = this.k;
            if (f2 > 0.0f) {
                return f2;
            }
        }
        return Math.min((getWidth() - paddingLeft) / m(), (getHeight() - paddingBottom) / l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j() {
        Bitmap bitmap;
        a("onTileLoaded", new Object[0]);
        f();
        e();
        if (h() && (bitmap = this.b) != null) {
            if (!this.d) {
                bitmap.recycle();
            }
            this.b = null;
            h hVar = this.j0;
            if (hVar != null && this.d) {
                hVar.b();
            }
            this.c = false;
            this.d = false;
        }
        invalidate();
    }

    private void k() {
        Float f2;
        if (getWidth() == 0 || getHeight() == 0 || this.G <= 0 || this.H <= 0) {
            return;
        }
        if (this.E != null && (f2 = this.D) != null) {
            this.y = f2.floatValue();
            if (this.A == null) {
                this.A = new PointF();
            }
            this.A.x = (getWidth() / 2) - (this.y * this.E.x);
            this.A.y = (getHeight() / 2) - (this.y * this.E.y);
            this.E = null;
            this.D = null;
            a(true);
            b(true);
        }
        a(false);
    }

    private int l() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.G : this.H;
    }

    private int m() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.H : this.G;
    }

    private boolean e() {
        boolean zH = h();
        if (!this.i0 && zH) {
            k();
            this.i0 = true;
            b();
            h hVar = this.j0;
            if (hVar != null) {
                hVar.c();
            }
        }
        return zH;
    }

    private void d(boolean z) {
        h hVar;
        a("reset newImage=" + z, new Object[0]);
        this.y = 0.0f;
        this.z = 0.0f;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = Float.valueOf(0.0f);
        this.E = null;
        this.F = null;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = 0;
        this.f = 0;
        this.V = null;
        this.W = 0.0f;
        this.b0 = 0.0f;
        this.c0 = false;
        this.e0 = null;
        this.d0 = null;
        this.f0 = null;
        this.g0 = null;
        this.r0 = null;
        this.s0 = null;
        this.t0 = null;
        if (z) {
            this.e = null;
            this.S.writeLock().lock();
            try {
                com.finogeeks.lib.applet.externallib.subscaleview.decoder.d dVar = this.R;
                if (dVar != null) {
                    dVar.b();
                    this.R = null;
                }
                this.S.writeLock().unlock();
                Bitmap bitmap = this.b;
                if (bitmap != null && !this.d) {
                    bitmap.recycle();
                }
                if (this.b != null && this.d && (hVar = this.j0) != null) {
                    hVar.b();
                }
                this.G = 0;
                this.H = 0;
                this.I = 0;
                this.J = null;
                this.K = null;
                this.h0 = false;
                this.i0 = false;
                this.b = null;
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                this.S.writeLock().unlock();
                throw th;
            }
        }
        Map<Integer, List<k>> map = this.g;
        if (map != null) {
            Iterator<Map.Entry<Integer, List<k>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                for (k kVar : it.next().getValue()) {
                    kVar.e = false;
                    if (kVar.c != null) {
                        kVar.c.recycle();
                        kVar.c = null;
                    }
                }
            }
            this.g = null;
        }
        setGestureDetector(getContext());
    }

    private void c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private void b(boolean z) {
        if (this.R == null || this.g == null) {
            return;
        }
        int iMin = Math.min(this.f, a(this.y));
        Iterator<Map.Entry<Integer, List<k>>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            for (k kVar : it.next().getValue()) {
                if (kVar.b < iMin || (kVar.b > iMin && kVar.b != this.f)) {
                    kVar.e = false;
                    if (kVar.c != null) {
                        kVar.c.recycle();
                        kVar.c = null;
                    }
                }
                if (kVar.b != iMin) {
                    if (kVar.b == this.f) {
                        kVar.e = true;
                    }
                } else if (!a(kVar)) {
                    if (kVar.b != this.f) {
                        kVar.e = false;
                        if (kVar.c != null) {
                            kVar.c.recycle();
                            kVar.c = null;
                        }
                    }
                } else {
                    kVar.e = true;
                    if (!kVar.d && kVar.c == null && z) {
                        a(new l(this, this.R, kVar));
                    }
                }
            }
        }
    }

    private float c(float f2) {
        PointF pointF = this.A;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 * this.y) + pointF.x;
    }

    private float f(float f2) {
        PointF pointF = this.A;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 - pointF.y) / this.y;
    }

    private float e(float f2) {
        PointF pointF = this.A;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 - pointF.x) / this.y;
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    private static class f extends AsyncTask<Void, Void, Integer> {
        private final WeakReference<c> a;
        private final WeakReference<Context> b;
        private final WeakReference<com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.c>> c;
        private final Uri d;
        private final boolean e;
        private Bitmap f;
        private Exception g;

        f(c cVar, Context context, com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.c> bVar, Uri uri, boolean z) {
            this.a = new WeakReference<>(cVar);
            this.b = new WeakReference<>(context);
            this.c = new WeakReference<>(bVar);
            this.d = uri;
            this.e = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Void... voidArr) {
            try {
                String string = this.d.toString();
                Context context = this.b.get();
                com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.c> bVar = this.c.get();
                c cVar = this.a.get();
                if (context == null || bVar == null || cVar == null) {
                    return null;
                }
                cVar.a("BitmapLoadTask.doInBackground", new Object[0]);
                this.f = bVar.a().a(context, this.d);
                return Integer.valueOf(cVar.a(context, string));
            } catch (Exception e) {
                Log.e("SubsamplingScaleIV", "Failed to load bitmap", e);
                this.g = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e("SubsamplingScaleIV", "Failed to load bitmap - OutOfMemoryError", e2);
                this.g = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            c cVar = this.a.get();
            if (cVar != null) {
                Bitmap bitmap = this.f;
                if (bitmap != null && num != null) {
                    if (this.e) {
                        cVar.a(bitmap);
                        return;
                    } else {
                        cVar.a(bitmap, num.intValue(), false);
                        return;
                    }
                }
                if (this.g == null || cVar.j0 == null) {
                    return;
                }
                if (this.e) {
                    cVar.j0.a(this.g);
                } else {
                    cVar.j0.c(this.g);
                }
            }
        }
    }

    public final void a(com.finogeeks.lib.applet.externallib.subscaleview.a aVar, com.finogeeks.lib.applet.externallib.subscaleview.b bVar) {
        a(aVar, (com.finogeeks.lib.applet.externallib.subscaleview.a) null, bVar);
    }

    public final void a(com.finogeeks.lib.applet.externallib.subscaleview.a aVar, com.finogeeks.lib.applet.externallib.subscaleview.a aVar2, com.finogeeks.lib.applet.externallib.subscaleview.b bVar) {
        if (aVar != null) {
            d(true);
            if (bVar != null) {
                a(bVar);
            }
            if (aVar2 != null) {
                if (aVar.a() == null) {
                    if (aVar.e() > 0 && aVar.c() > 0) {
                        this.G = aVar.e();
                        this.H = aVar.c();
                        this.K = aVar2.d();
                        if (aVar2.a() != null) {
                            this.d = aVar2.h();
                            a(aVar2.a());
                        } else {
                            Uri uriG = aVar2.g();
                            if (uriG == null && aVar2.b() != null) {
                                uriG = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar2.b());
                            }
                            a(new f(this, getContext(), this.T, uriG, true));
                        }
                    } else {
                        throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
                    }
                } else {
                    throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
                }
            }
            if (aVar.a() != null && aVar.d() != null) {
                a(Bitmap.createBitmap(aVar.a(), aVar.d().left, aVar.d().top, aVar.d().width(), aVar.d().height()), 0, false);
                return;
            }
            if (aVar.a() != null) {
                a(aVar.a(), 0, aVar.h());
                return;
            }
            this.J = aVar.d();
            Uri uriG2 = aVar.g();
            this.e = uriG2;
            if (uriG2 == null && aVar.b() != null) {
                this.e = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar.b());
            }
            if (!aVar.f() && this.J == null) {
                a(new f(this, getContext(), this.T, this.e, false));
                return;
            } else {
                a(new m(this, getContext(), this.U, this.e));
                return;
            }
        }
        throw new NullPointerException("imageSource must not be null");
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    private static class m extends AsyncTask<Void, Void, int[]> {
        private final WeakReference<c> a;
        private final WeakReference<Context> b;
        private final WeakReference<com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.d>> c;
        private final Uri d;
        private com.finogeeks.lib.applet.externallib.subscaleview.decoder.d e;
        private Exception f;

        m(c cVar, Context context, com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.d> bVar, Uri uri) {
            this.a = new WeakReference<>(cVar);
            this.b = new WeakReference<>(context);
            this.c = new WeakReference<>(bVar);
            this.d = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int[] doInBackground(Void... voidArr) {
            try {
                String string = this.d.toString();
                Context context = this.b.get();
                com.finogeeks.lib.applet.externallib.subscaleview.decoder.b<? extends com.finogeeks.lib.applet.externallib.subscaleview.decoder.d> bVar = this.c.get();
                c cVar = this.a.get();
                if (context == null || bVar == null || cVar == null) {
                    return null;
                }
                cVar.a("TilesInitTask.doInBackground", new Object[0]);
                com.finogeeks.lib.applet.externallib.subscaleview.decoder.d dVarA = bVar.a();
                this.e = dVarA;
                Point pointA = dVarA.a(context, this.d);
                int iWidth = pointA.x;
                int iHeight = pointA.y;
                int iA = cVar.a(context, string);
                if (cVar.J != null) {
                    cVar.J.left = Math.max(0, cVar.J.left);
                    cVar.J.top = Math.max(0, cVar.J.top);
                    cVar.J.right = Math.min(iWidth, cVar.J.right);
                    cVar.J.bottom = Math.min(iHeight, cVar.J.bottom);
                    iWidth = cVar.J.width();
                    iHeight = cVar.J.height();
                }
                return new int[]{iWidth, iHeight, iA};
            } catch (Exception e) {
                Log.e("SubsamplingScaleIV", "Failed to initialise bitmap decoder", e);
                this.f = e;
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(int[] iArr) {
            c cVar = this.a.get();
            if (cVar != null) {
                com.finogeeks.lib.applet.externallib.subscaleview.decoder.d dVar = this.e;
                if (dVar != null && iArr != null && iArr.length == 3) {
                    cVar.a(dVar, iArr[0], iArr[1], iArr[2]);
                } else {
                    if (this.f == null || cVar.j0 == null) {
                        return;
                    }
                    cVar.j0.c(this.f);
                }
            }
        }
    }

    /* JADX INFO: compiled from: SubsamplingScaleImageView.java */
    private static class l extends AsyncTask<Void, Void, Bitmap> {
        private final WeakReference<c> a;
        private final WeakReference<com.finogeeks.lib.applet.externallib.subscaleview.decoder.d> b;
        private final WeakReference<k> c;
        private Exception d;

        l(c cVar, com.finogeeks.lib.applet.externallib.subscaleview.decoder.d dVar, k kVar) {
            this.a = new WeakReference<>(cVar);
            this.b = new WeakReference<>(dVar);
            this.c = new WeakReference<>(kVar);
            kVar.d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            try {
                c cVar = this.a.get();
                com.finogeeks.lib.applet.externallib.subscaleview.decoder.d dVar = this.b.get();
                k kVar = this.c.get();
                if (dVar == null || kVar == null || cVar == null || !dVar.a() || !kVar.e) {
                    if (kVar == null) {
                        return null;
                    }
                    kVar.d = false;
                    return null;
                }
                cVar.a("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", kVar.a, Integer.valueOf(kVar.b));
                cVar.S.readLock().lock();
                try {
                    if (!dVar.a()) {
                        kVar.d = false;
                        return null;
                    }
                    cVar.a(kVar.a, kVar.g);
                    if (cVar.J != null) {
                        kVar.g.offset(cVar.J.left, cVar.J.top);
                    }
                    return dVar.a(kVar.g, kVar.b);
                } finally {
                    cVar.S.readLock().unlock();
                }
            } catch (Exception e) {
                Log.e("SubsamplingScaleIV", "Failed to decode tile", e);
                this.d = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e("SubsamplingScaleIV", "Failed to decode tile - OutOfMemoryError", e2);
                this.d = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            c cVar = this.a.get();
            k kVar = this.c.get();
            if (cVar == null || kVar == null) {
                return;
            }
            if (bitmap != null) {
                kVar.c = bitmap;
                kVar.d = false;
                cVar.j();
            } else {
                if (this.d == null || cVar.j0 == null) {
                    return;
                }
                cVar.j0.b(this.d);
            }
        }
    }

    private void b(Point point) {
        int i2 = 1;
        a("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.g = new LinkedHashMap();
        int i3 = this.f;
        int i4 = 1;
        int i5 = 1;
        while (true) {
            int iM = m() / i4;
            int iL = l() / i5;
            int i6 = iM / i3;
            int i7 = iL / i3;
            while (true) {
                if (i6 + i4 + i2 <= point.x && (i6 <= ((double) getWidth()) * 1.25d || i3 >= this.f)) {
                    break;
                }
                i4++;
                iM = m() / i4;
                i6 = iM / i3;
            }
            while (true) {
                if (i7 + i5 + i2 <= point.y && (i7 <= ((double) getHeight()) * 1.25d || i3 >= this.f)) {
                    break;
                }
                i5++;
                iL = l() / i5;
                i7 = iL / i3;
            }
            ArrayList arrayList = new ArrayList(i4 * i5);
            int i8 = 0;
            while (i8 < i4) {
                int i9 = 0;
                while (i9 < i5) {
                    k kVar = new k(null);
                    kVar.b = i3;
                    kVar.e = i3 == this.f;
                    kVar.a = new Rect(i8 * iM, i9 * iL, i8 == i4 + (-1) ? m() : (i8 + 1) * iM, i9 == i5 + (-1) ? l() : (i9 + 1) * iL);
                    kVar.f = new Rect(0, 0, 0, 0);
                    kVar.g = new Rect(kVar.a);
                    arrayList.add(kVar);
                    i9++;
                }
                i8++;
            }
            this.g.put(Integer.valueOf(i3), arrayList);
            i2 = 1;
            if (i3 == 1) {
                return;
            } else {
                i3 /= 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r1 != 262) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 1199
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.externallib.subscaleview.c.a(android.view.MotionEvent):boolean");
    }

    private float d(float f2) {
        PointF pointF = this.A;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 * this.y) + pointF.y;
    }

    public final PointF b(PointF pointF) {
        return b(pointF.x, pointF.y, new PointF());
    }

    public final PointF b(float f2, float f3, PointF pointF) {
        if (this.A == null) {
            return null;
        }
        pointF.set(e(f2), f(f3));
        return pointF;
    }

    private void b(Rect rect, Rect rect2) {
        rect2.set((int) c(rect.left), (int) d(rect.top), (int) c(rect.right), (int) d(rect.bottom));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float b(float f2) {
        return Math.min(this.j, Math.max(i(), f2));
    }

    public c(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(PointF pointF, PointF pointF2) {
        if (!this.s) {
            PointF pointF3 = this.F;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
            } else {
                pointF.x = m() / 2;
                pointF.y = l() / 2;
            }
        }
        float fMin = Math.min(this.j, this.v);
        float f2 = this.y;
        boolean z = ((double) f2) <= ((double) fMin) * 0.9d || f2 == this.k;
        if (!z) {
            fMin = i();
        }
        float f3 = fMin;
        int i2 = this.w;
        if (i2 == 3) {
            a(f3, pointF);
        } else if (i2 == 2 || !z || !this.s) {
            new e(this, f3, pointF, (a) null).a(false).a(this.x).b(4).a();
        } else if (i2 == 1) {
            new e(this, f3, pointF, pointF2, null).a(false).a(this.x).b(4).a();
        }
        invalidate();
    }

    private void a(float[] fArr, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
    }

    private synchronized void a(Point point) {
        a("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        j jVar = new j(0.0f, new PointF(0.0f, 0.0f), null);
        this.r0 = jVar;
        a(true, jVar);
        int iA = a(this.r0.a);
        this.f = iA;
        if (iA > 1) {
            this.f = iA / 2;
        }
        if (this.f == 1 && this.J == null && m() < point.x && l() < point.y) {
            this.R.b();
            this.R = null;
            a(new f(this, getContext(), this.T, this.e, false));
        } else {
            b(point);
            Iterator<k> it = this.g.get(Integer.valueOf(this.f)).iterator();
            while (it.hasNext()) {
                a(new l(this, this.R, it.next()));
            }
            b(true);
        }
    }

    private boolean a(k kVar) {
        return e(0.0f) <= ((float) kVar.a.right) && ((float) kVar.a.left) <= e((float) getWidth()) && f(0.0f) <= ((float) kVar.a.bottom) && ((float) kVar.a.top) <= f((float) getHeight());
    }

    private int a(float f2) {
        int iRound;
        if (this.l > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f2 *= this.l / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int iM = (int) (m() * f2);
        int iL = (int) (l() * f2);
        if (iM == 0 || iL == 0) {
            return 32;
        }
        int i2 = 1;
        if (l() > iL || m() > iM) {
            iRound = Math.round(l() / iL);
            int iRound2 = Math.round(m() / iM);
            if (iRound >= iRound2) {
                iRound = iRound2;
            }
        } else {
            iRound = 1;
        }
        while (true) {
            int i3 = i2 * 2;
            if (i3 >= iRound) {
                return i2;
            }
            i2 = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, j jVar) {
        float fMax;
        int iMax;
        float fMax2;
        if (this.m == 2 && a()) {
            z = false;
        }
        PointF pointF = jVar.b;
        float fB = b(jVar.a);
        float fM = m() * fB;
        float fL = l() * fB;
        if (this.m == 3 && a()) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - fM);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - fL);
        } else if (z) {
            pointF.x = Math.max(pointF.x, getWidth() - fM);
            pointF.y = Math.max(pointF.y, getHeight() - fL);
        } else {
            pointF.x = Math.max(pointF.x, -fM);
            pointF.y = Math.max(pointF.y, -fL);
        }
        float paddingLeft = (getPaddingLeft() > 0 || getPaddingRight() > 0) ? getPaddingLeft() / (getPaddingLeft() + getPaddingRight()) : 0.5f;
        float paddingTop = (getPaddingTop() > 0 || getPaddingBottom() > 0) ? getPaddingTop() / (getPaddingTop() + getPaddingBottom()) : 0.5f;
        if (this.m == 3 && a()) {
            fMax = Math.max(0, getWidth() / 2);
            iMax = Math.max(0, getHeight() / 2);
        } else {
            if (z) {
                fMax = Math.max(0.0f, (getWidth() - fM) * paddingLeft);
                fMax2 = Math.max(0.0f, (getHeight() - fL) * paddingTop);
            } else {
                fMax = Math.max(0, getWidth());
                iMax = Math.max(0, getHeight());
            }
            pointF.x = Math.min(pointF.x, fMax);
            pointF.y = Math.min(pointF.y, fMax2);
            jVar.a = fB;
        }
        fMax2 = iMax;
        pointF.x = Math.min(pointF.x, fMax);
        pointF.y = Math.min(pointF.y, fMax2);
        jVar.a = fB;
    }

    private void a(boolean z) {
        boolean z2;
        float f2 = 0.0f;
        if (this.A == null) {
            this.A = new PointF(0.0f, 0.0f);
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.r0 == null) {
            this.r0 = new j(f2, new PointF(0.0f, 0.0f), null);
        }
        this.r0.a = this.y;
        this.r0.b.set(this.A);
        a(z, this.r0);
        this.y = this.r0.a;
        this.A.set(this.r0.b);
        if (!z2 || this.n == 4) {
            return;
        }
        this.A.set(a(m() / 2, l() / 2, this.y));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(com.finogeeks.lib.applet.externallib.subscaleview.decoder.d dVar, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        a("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(this.i));
        int i8 = this.G;
        if (i8 > 0 && (i7 = this.H) > 0 && (i8 != i2 || i7 != i3)) {
            d(false);
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                if (!this.d) {
                    bitmap.recycle();
                }
                this.b = null;
                h hVar = this.j0;
                if (hVar != null && this.d) {
                    hVar.b();
                }
                this.c = false;
                this.d = false;
            }
        }
        this.R = dVar;
        this.G = i2;
        this.H = i3;
        this.I = i4;
        f();
        if (!e() && (i5 = this.o) > 0 && i5 != Integer.MAX_VALUE && (i6 = this.p) > 0 && i6 != Integer.MAX_VALUE && getWidth() > 0 && getHeight() > 0) {
            a(new Point(this.o, this.p));
        }
        invalidate();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Bitmap bitmap) {
        a("onPreviewLoaded", new Object[0]);
        if (this.b == null && !this.i0) {
            Rect rect = this.K;
            if (rect != null) {
                this.b = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), this.K.height());
            } else {
                this.b = bitmap;
            }
            this.c = true;
            if (f()) {
                invalidate();
                requestLayout();
            }
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Bitmap bitmap, int i2, boolean z) {
        h hVar;
        a("onImageLoaded", new Object[0]);
        int i3 = this.G;
        if (i3 > 0 && this.H > 0 && (i3 != bitmap.getWidth() || this.H != bitmap.getHeight())) {
            d(false);
        }
        Bitmap bitmap2 = this.b;
        if (bitmap2 != null && !this.d) {
            bitmap2.recycle();
        }
        if (this.b != null && this.d && (hVar = this.j0) != null) {
            hVar.b();
        }
        this.c = false;
        this.d = z;
        this.b = bitmap;
        this.G = bitmap.getWidth();
        this.H = bitmap.getHeight();
        this.I = i2;
        boolean zF = f();
        boolean zE = e();
        if (zF || zE) {
            invalidate();
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(Context context, String str) {
        int i2 = 0;
        if (str.startsWith("content")) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"orientation"}, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int i3 = cursorQuery.getInt(0);
                        if (!x0.contains(Integer.valueOf(i3)) || i3 == -1) {
                            Log.w("SubsamplingScaleIV", "Unsupported orientation: " + i3);
                        } else {
                            i2 = i3;
                        }
                    }
                } catch (Exception unused) {
                    Log.w("SubsamplingScaleIV", "Could not get orientation of image from media store");
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        if (!str.startsWith("file:///") || str.startsWith("file:///android_asset/")) {
            return 0;
        }
        try {
            int iA = new com.finogeeks.lib.applet.externallib.subscaleview.d.a(str.substring(7)).a("Orientation", 1);
            if (iA != 1 && iA != 0) {
                if (iA == 6) {
                    return 90;
                }
                if (iA == 3) {
                    return 180;
                }
                if (iA == 8) {
                    return 270;
                }
                Log.w("SubsamplingScaleIV", "Unsupported EXIF orientation: " + iA);
                return 0;
            }
            return 0;
        } catch (Exception unused2) {
            Log.w("SubsamplingScaleIV", "Could not get EXIF orientation of image");
            return 0;
        }
    }

    private void a(AsyncTask<Void, Void, ?> asyncTask) {
        asyncTask.executeOnExecutor(this.q, new Void[0]);
    }

    private void a(com.finogeeks.lib.applet.externallib.subscaleview.b bVar) {
        if (bVar == null || !x0.contains(Integer.valueOf(bVar.b()))) {
            return;
        }
        this.i = bVar.b();
        this.D = Float.valueOf(bVar.c());
        this.E = bVar.a();
        invalidate();
    }

    private Point a(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), this.o), Math.min(canvas.getMaximumBitmapHeight(), this.p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
            return;
        }
        if (getRequiredRotation() == 90) {
            int i2 = rect.top;
            int i3 = this.H;
            rect2.set(i2, i3 - rect.right, rect.bottom, i3 - rect.left);
        } else {
            if (getRequiredRotation() == 180) {
                int i4 = this.G;
                int i5 = i4 - rect.right;
                int i6 = this.H;
                rect2.set(i5, i6 - rect.bottom, i4 - rect.left, i6 - rect.top);
                return;
            }
            int i7 = this.G;
            rect2.set(i7 - rect.bottom, rect.left, i7 - rect.top, rect.right);
        }
    }

    private float a(float f2, float f3, float f4, float f5) {
        float f6 = f2 - f3;
        float f7 = f4 - f5;
        return (float) Math.sqrt((f6 * f6) + (f7 * f7));
    }

    public final PointF a(float f2, float f3) {
        return b(f2, f3, new PointF());
    }

    public final PointF a(PointF pointF) {
        return a(pointF.x, pointF.y, new PointF());
    }

    public final PointF a(float f2, float f3, PointF pointF) {
        if (this.A == null) {
            return null;
        }
        pointF.set(c(f2), d(f3));
        return pointF;
    }

    private PointF a(float f2, float f3, float f4) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.r0 == null) {
            this.r0 = new j(0.0f, new PointF(0.0f, 0.0f), null);
        }
        this.r0.a = f4;
        this.r0.b.set(paddingLeft - (f2 * f4), paddingTop - (f3 * f4));
        a(true, this.r0);
        return this.r0.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF a(float f2, float f3, float f4, PointF pointF) {
        PointF pointFA = a(f2, f3, f4);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - pointFA.x) / f4, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - pointFA.y) / f4);
        return pointF;
    }

    private float a(int i2, long j2, float f2, float f3, long j3) {
        if (i2 == 1) {
            return b(j2, f2, f3, j3);
        }
        if (i2 == 2) {
            return a(j2, f2, f3, j3);
        }
        throw new IllegalStateException("Unexpected easing type: " + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Object... objArr) {
        if (this.h) {
            Log.d("SubsamplingScaleIV", String.format(str, objArr));
        }
    }

    private int a(int i2) {
        return (int) (this.w0 * i2);
    }

    public final void a(float f2, PointF pointF) {
        this.g0 = null;
        this.D = Float.valueOf(f2);
        this.E = pointF;
        this.F = pointF;
        invalidate();
    }

    public final boolean a() {
        return this.h0;
    }

    private void a(float f2, PointF pointF, int i2) {
        i iVar = this.k0;
        if (iVar != null) {
            float f3 = this.y;
            if (f3 != f2) {
                iVar.a(f3, i2);
            }
        }
        if (this.k0 == null || this.A.equals(pointF)) {
            return;
        }
        this.k0.a(getCenter(), i2);
    }
}
