package com.finogeeks.lib.applet.i.n;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FinSwipeBackLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout {
    private static final int[] v = {1, 2, 8, 11};
    private int b;
    private float c;
    private boolean d;
    private View e;
    private com.finogeeks.lib.applet.i.n.d f;
    private e g;
    private float h;
    private int i;
    private int j;
    private List<d> k;
    private Drawable l;
    private Drawable m;
    private Drawable n;
    private float o;
    private int p;
    private boolean q;
    private Rect r;
    private int s;
    private boolean t;
    private b u;

    /* JADX INFO: compiled from: FinSwipeBackLayout.java */
    public interface b {
        void a();

        boolean b();
    }

    /* JADX INFO: compiled from: FinSwipeBackLayout.java */
    public interface c extends d {
        void onContentViewSwipedBack();
    }

    /* JADX INFO: compiled from: FinSwipeBackLayout.java */
    public interface d {
        void onEdgeTouch(int i);

        void onScrollOverThreshold();

        void onScrollStateChange(int i, float f);
    }

    /* JADX INFO: compiled from: FinSwipeBackLayout.java */
    private class e extends com.finogeeks.lib.applet.i.n.d.c {
        private boolean a;
        private boolean b;

        private e() {
            this.b = false;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:46:0x00de  */
        @Override // com.finogeeks.lib.applet.i.n.d.c
        public boolean b(View view, int i) {
            boolean zA;
            boolean z;
            boolean z2;
            boolean z3;
            boolean zD = a.this.f.d(a.this.b, i);
            if (zD) {
                if (a.this.f.d(1, i)) {
                    a.this.s = 1;
                } else if (a.this.f.d(2, i)) {
                    a.this.s = 2;
                } else if (a.this.f.d(8, i)) {
                    a.this.s = 8;
                }
                if (a.this.k != null && !a.this.k.isEmpty()) {
                    Iterator it = a.this.k.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).onEdgeTouch(a.this.s);
                    }
                }
                this.a = true;
            }
            if (a.this.b != 1 && a.this.b != 2) {
                if (a.this.b == 8) {
                    zA = a.this.f.a(1, i);
                } else {
                    z = a.this.b == 11;
                }
                if (zD || !z) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    if (a.this.u == null && a.this.u.b()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.b = z3;
                }
                return (z2 || this.b) ? false : true;
            }
            zA = a.this.f.a(2, i);
            z = !zA;
            if (zD) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z2) {
                if (a.this.u == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                this.b = z3;
            }
            if (z2) {
            }
        }

        @Override // com.finogeeks.lib.applet.i.n.d.c
        public void c(int i) {
            super.c(i);
            if (a.this.k == null || a.this.k.isEmpty()) {
                return;
            }
            Iterator it = a.this.k.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onScrollStateChange(i, a.this.h);
            }
        }

        @Override // com.finogeeks.lib.applet.i.n.d.c
        public int a(View view) {
            return a.this.b & 3;
        }

        @Override // com.finogeeks.lib.applet.i.n.d.c
        public void a(View view, int i, int i2, int i3, int i4) {
            super.a(view, i, i2, i3, i4);
            if ((a.this.s & 1) == 0) {
                if ((a.this.s & 2) == 0) {
                    if ((a.this.s & 8) != 0) {
                        a aVar = a.this;
                        aVar.h = Math.abs(i2 / (aVar.e.getHeight() + a.this.n.getIntrinsicHeight()));
                    }
                } else {
                    a aVar2 = a.this;
                    aVar2.h = Math.abs(i / (aVar2.e.getWidth() + a.this.m.getIntrinsicWidth()));
                }
            } else {
                a aVar3 = a.this;
                aVar3.h = Math.abs(i / (aVar3.e.getWidth() + a.this.l.getIntrinsicWidth()));
            }
            a.this.i = i;
            a.this.j = i2;
            a.this.invalidate();
            if (a.this.h < a.this.c && !this.a) {
                this.a = true;
            }
            if (a.this.k != null && !a.this.k.isEmpty()) {
                Iterator it = a.this.k.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).onScrollStateChange(a.this.f.b(), a.this.h);
                }
            }
            if (a.this.k != null && !a.this.k.isEmpty() && a.this.f.b() == 1 && a.this.h >= a.this.c && this.a) {
                this.a = false;
                Iterator it2 = a.this.k.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).onScrollOverThreshold();
                }
            }
            if (a.this.h < 1.0f || a.this.t) {
                return;
            }
            a.this.t = true;
            if (a.this.k != null && !a.this.k.isEmpty()) {
                for (d dVar : a.this.k) {
                    if (dVar instanceof c) {
                        ((c) dVar).onContentViewSwipedBack();
                    }
                }
            }
            if (a.this.b()) {
                a.this.c();
            }
        }

        @Override // com.finogeeks.lib.applet.i.n.d.c
        public int b(View view) {
            return a.this.b & 8;
        }

        @Override // com.finogeeks.lib.applet.i.n.d.c
        public int b(View view, int i, int i2) {
            if ((a.this.s & 8) != 0) {
                return Math.min(0, Math.max(i, -view.getHeight()));
            }
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x005b  */
        @Override // com.finogeeks.lib.applet.i.n.d.c
        public void a(View view, float f, float f2) {
            int intrinsicWidth;
            int i;
            int width = view.getWidth();
            int height = view.getHeight();
            int i2 = 0;
            if ((a.this.s & 1) != 0) {
                if (f > 0.0f || (f == 0.0f && a.this.h > a.this.c)) {
                    intrinsicWidth = width + a.this.l.getIntrinsicWidth() + 10;
                } else {
                    intrinsicWidth = 0;
                }
                i2 = intrinsicWidth;
            } else if ((a.this.s & 2) != 0) {
                if (f < 0.0f || (f == 0.0f && a.this.h > a.this.c)) {
                    intrinsicWidth = -(width + a.this.l.getIntrinsicWidth() + 10);
                } else {
                    intrinsicWidth = 0;
                }
                i2 = intrinsicWidth;
            } else {
                i = ((a.this.s & 8) == 0 || (f2 >= 0.0f && (f2 != 0.0f || a.this.h <= a.this.c))) ? 0 : -(height + a.this.n.getIntrinsicHeight() + 10);
            }
            a.this.f.e(i2, i);
            a.this.invalidate();
        }

        @Override // com.finogeeks.lib.applet.i.n.d.c
        public int a(View view, int i, int i2) {
            if ((a.this.s & 1) == 0) {
                if ((a.this.s & 2) != 0) {
                    return Math.min(0, Math.max(i, -view.getWidth()));
                }
                return 0;
            }
            return Math.min(view.getWidth(), Math.max(i, 0));
        }
    }

    public a(Context context) {
        this(context, null);
    }

    public boolean b() {
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.o = 1.0f - this.h;
        if (this.f.a(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = view == this.e;
        boolean zDrawChild = super.drawChild(canvas, view, j);
        if (this.o > 0.0f && z && this.f.b() != 0) {
            try {
                b(canvas, view);
                a(canvas, view);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!a()) {
            return false;
        }
        if (!this.g.b || motionEvent.getAction() != 1) {
            try {
                return this.f.b(motionEvent);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return false;
            }
        }
        this.u.a();
        this.g.b = false;
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.q = true;
        View view = this.e;
        if (view != null) {
            int i5 = this.i;
            view.layout(i5, this.j, view.getMeasuredWidth() + i5, this.j + this.e.getMeasuredHeight());
        }
        this.q = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!a()) {
            return false;
        }
        if (this.g.b && motionEvent.getAction() == 1) {
            this.u.a();
            this.g.b = false;
            return true;
        }
        try {
            this.f.a(motionEvent);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.q) {
            return;
        }
        super.requestLayout();
    }

    public void setContentView(View view) {
        this.e = view;
    }

    public void setEdgeSize(int i) {
        this.f.c(i);
    }

    public void setEdgeTrackingEnabled(int i) {
        this.b = i;
        this.f.d(i);
    }

    public void setEnableGesture(boolean z) {
        this.d = z;
    }

    public void setScrimColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setScrollThresHold(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.c = f;
    }

    public void setSwipeBackInterceptCallback(b bVar) {
        this.u = bVar;
    }

    @Deprecated
    public void setSwipeListener(d dVar) {
        a(dVar);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.FinSwipeBackLayoutStyle);
    }

    public void d() {
        View view = this.e;
        if (view == null) {
            return;
        }
        this.t = false;
        int left = view.getLeft();
        int top = this.e.getTop();
        FLog.d("SwipeBackLayout", "checkContentViewPosition left : " + left + " & top : " + top);
        if (left > 0 || top > 0) {
            c();
        }
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.c = 0.3f;
        this.d = true;
        this.g = new e();
        this.p = -1728053248;
        this.r = new Rect();
        this.f = com.finogeeks.lib.applet.i.n.d.a(this, this.g);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FinSwipeBackLayout, i, R.style.FinAppletTheme_FinSwipeBackLayout);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinSwipeBackLayout_fin_applet_edge_size, -1);
        if (dimensionPixelSize > 0) {
            setEdgeSize(dimensionPixelSize);
        }
        setEdgeTrackingEnabled(v[typedArrayObtainStyledAttributes.getInt(R.styleable.FinSwipeBackLayout_fin_applet_edge_flag, 0)]);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FinSwipeBackLayout_fin_applet_shadow_left, R.drawable.fin_applet_shadow_left);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FinSwipeBackLayout_fin_applet_shadow_right, R.drawable.fin_applet_shadow_right);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FinSwipeBackLayout_fin_applet_shadow_bottom, R.drawable.fin_applet_shadow_bottom);
        a(resourceId, 1);
        a(resourceId2, 2);
        a(resourceId3, 8);
        typedArrayObtainStyledAttributes.recycle();
        float f = getResources().getDisplayMetrics().density * 400.0f;
        this.f.b(f);
        this.f.a(f * 2.0f);
    }

    public void b(d dVar) {
        List<d> list = this.k;
        if (list == null) {
            return;
        }
        list.remove(dVar);
    }

    public void c() {
        View view = this.e;
        if (view == null) {
            return;
        }
        this.i = 0;
        this.j = 0;
        view.setLeft(0);
        this.e.setTop(0);
        this.f.b(this.e, 0, 0);
        FLog.d("SwipeBackLayout", "resetContentViewToInitialPosition");
    }

    public boolean a() {
        return this.d;
    }

    public void a(d dVar) {
        if (this.k == null) {
            this.k = new ArrayList();
        }
        this.k.add(dVar);
    }

    private void b(Canvas canvas, View view) {
        Rect rect = this.r;
        view.getHitRect(rect);
        if ((this.b & 1) != 0) {
            Drawable drawable = this.l;
            drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            this.l.setAlpha((int) (this.o * 255.0f));
            this.l.draw(canvas);
        }
        if ((this.b & 2) != 0) {
            Drawable drawable2 = this.m;
            int i = rect.right;
            drawable2.setBounds(i, rect.top, drawable2.getIntrinsicWidth() + i, rect.bottom);
            this.m.setAlpha((int) (this.o * 255.0f));
            this.m.draw(canvas);
        }
        if ((this.b & 8) != 0) {
            Drawable drawable3 = this.n;
            int i2 = rect.left;
            int i3 = rect.bottom;
            drawable3.setBounds(i2, i3, rect.right, drawable3.getIntrinsicHeight() + i3);
            this.n.setAlpha((int) (this.o * 255.0f));
            this.n.draw(canvas);
        }
    }

    public void a(Drawable drawable, int i) {
        if ((i & 1) != 0) {
            this.l = drawable;
        } else if ((i & 2) != 0) {
            this.m = drawable;
        } else if ((i & 8) != 0) {
            this.n = drawable;
        }
        invalidate();
    }

    public void a(int i, int i2) {
        a(getResources().getDrawable(i), i2);
    }

    private void a(Canvas canvas, View view) {
        int i = this.p;
        int i2 = (i & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & i) >>> 24) * this.o)) << 24);
        int i3 = this.s;
        if ((i3 & 1) != 0) {
            canvas.clipRect(0, 0, view.getLeft(), getHeight());
        } else if ((i3 & 2) != 0) {
            canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
        } else if ((i3 & 8) != 0) {
            canvas.clipRect(view.getLeft(), view.getBottom(), getRight(), getHeight());
        }
        canvas.drawColor(i2);
    }
}
