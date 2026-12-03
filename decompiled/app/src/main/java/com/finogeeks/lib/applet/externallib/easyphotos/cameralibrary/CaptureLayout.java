package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.huawei.hms.network.embedded.m0;

/* JADX INFO: loaded from: classes.dex */
public class CaptureLayout extends FrameLayout {
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a b;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.g c;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b d;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b e;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.b f;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.d g;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.d h;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.c i;
    private ImageView j;
    private ImageView k;
    private TextView l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private com.finogeeks.lib.applet.f.a.p005a.b.a r;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CaptureLayout.this.h.setClickable(true);
            CaptureLayout.this.g.setClickable(true);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.c != null) {
                CaptureLayout.this.c.cancel();
            }
            CaptureLayout.this.l.setText(CaptureLayout.this.getTipText());
            CaptureLayout.this.l.setAlpha(1.0f);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.c != null) {
                CaptureLayout.this.c.confirm();
            }
            CaptureLayout.this.c();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.d != null) {
                CaptureLayout.this.d.a();
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.d != null) {
                CaptureLayout.this.d.a();
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.e != null) {
                CaptureLayout.this.e.a();
            }
        }
    }

    public CaptureLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTipText() {
        String str = this.r.a;
        str.hashCode();
        if (str.equals("IMAGE")) {
            return getContext().getString(R.string.fin_applet_tap_take_photo_easy_photos);
        }
        return !str.equals(m0.k) ? getContext().getString(R.string.fin_applet_long_press_camera_easy_photos) : getContext().getString(R.string.fin_applet_tap_take_photo_long_press_camera_easy_photos);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.m, this.n);
    }

    public void setButtonFeatures(int i) {
        this.f.setButtonFeatures(i);
    }

    public void setCaptureListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a aVar) {
        this.b = aVar;
    }

    public void setDuration(int i) {
        this.f.setDuration(i);
    }

    protected void setIconSize(int i) {
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setLeftClickListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b bVar) {
        this.d = bVar;
    }

    public void setReturnLisenter(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.f fVar) {
    }

    public void setRightClickListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b bVar) {
        this.e = bVar;
    }

    public void setTextWithAnimation(String str) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(2500L);
        objectAnimatorOfFloat.start();
        this.l.setText(str);
    }

    public void setTip(String str) {
        this.l.setText(str);
    }

    public void setTypeListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.g gVar) {
        this.c = gVar;
    }

    class b implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a {
        b() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void a() {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.a();
            }
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void b(long j) {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.b(j);
            }
            CaptureLayout.this.c();
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void c() {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.c();
            }
            CaptureLayout.this.c();
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void a(long j) {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.a(j);
            }
            CaptureLayout.this.c();
            CaptureLayout.this.d();
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void b() {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.b();
            }
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void a(float f) {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.a(f);
            }
        }
    }

    public CaptureLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void e() {
        setWillNotDraw(false);
        this.f = new com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.b(getContext(), this.o);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f.setLayoutParams(layoutParams);
        this.f.setCaptureListener(new b());
        this.h = new com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.d(getContext(), 1, this.o);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 16;
        layoutParams2.setMargins((this.m / 4) - (this.o / 2), 0, 0, 0);
        this.h.setLayoutParams(layoutParams2);
        this.h.setOnClickListener(new c());
        this.g = new com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.d(getContext(), 2, this.o);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 21;
        layoutParams3.setMargins(0, 0, (this.m / 4) - (this.o / 2), 0);
        this.g.setLayoutParams(layoutParams3);
        this.g.setOnClickListener(new d());
        this.i = new com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.c(getContext(), (int) (this.o / 2.5f));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        layoutParams4.setMargins(this.m / 6, 0, 0, 0);
        this.i.setLayoutParams(layoutParams4);
        this.i.setOnClickListener(new e());
        this.j = new ImageView(getContext());
        int i = (int) (this.o / 2.5f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(i, i);
        layoutParams5.gravity = 16;
        layoutParams5.setMargins(this.m / 6, 0, 0, 0);
        this.j.setLayoutParams(layoutParams5);
        this.j.setOnClickListener(new f());
        this.k = new ImageView(getContext());
        int i2 = (int) (this.o / 2.5f);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(i2, i2);
        layoutParams6.gravity = 21;
        layoutParams6.setMargins(0, 0, this.m / 6, 0);
        this.k.setLayoutParams(layoutParams6);
        this.k.setOnClickListener(new g());
        this.l = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams7.gravity = 1;
        layoutParams7.setMargins(0, 0, 0, 0);
        this.l.setText(getTipText());
        this.l.setTextColor(-1);
        this.l.setGravity(17);
        this.l.setLayoutParams(layoutParams7);
        addView(this.f);
        addView(this.h);
        addView(this.g);
        addView(this.i);
        addView(this.j);
        addView(this.k);
        addView(this.l);
    }

    public void a() {
        this.k.setVisibility(8);
        this.h.setVisibility(8);
        this.g.setVisibility(8);
    }

    public void b() {
        this.f.a();
        this.h.setVisibility(8);
        this.g.setVisibility(8);
        this.f.setVisibility(0);
        if (this.p != 0) {
            this.j.setVisibility(0);
        } else {
            this.i.setVisibility(0);
        }
        if (this.q != 0) {
            this.k.setVisibility(0);
        }
    }

    public void c() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.l, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
    }

    public void d() {
        if (this.p != 0) {
            this.j.setVisibility(8);
        } else {
            this.i.setVisibility(8);
        }
        if (this.q != 0) {
            this.k.setVisibility(8);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(0);
        this.g.setVisibility(0);
        this.h.setClickable(false);
        this.g.setClickable(false);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.h, "translationX", this.m / 4, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.g, "translationX", (-this.m) / 4, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new a());
        animatorSet.setDuration(200L);
        animatorSet.start();
    }

    public CaptureLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = 0;
        this.q = 0;
        this.r = com.finogeeks.lib.applet.f.a.p005a.b.a.d(context);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        if (getResources().getConfiguration().orientation == 1) {
            int i2 = displayMetrics.widthPixels;
            this.m = i2;
            this.o = (int) (i2 / 5.0f);
        } else {
            int i3 = displayMetrics.widthPixels;
            this.m = i3;
            this.o = (int) (i3 / 10.0f);
        }
        int i4 = this.o;
        this.n = i4 + ((i4 / 5) * 2) + 100;
        e();
        a();
    }

    public void a(boolean z) {
        this.l.setVisibility(z ? 0 : 4);
    }

    public void a(int i, int i2) {
        this.p = i;
        this.q = i2;
        if (i != 0) {
            this.j.setImageResource(i);
            this.j.setVisibility(0);
            this.i.setVisibility(8);
        } else {
            this.j.setVisibility(8);
            this.i.setVisibility(0);
        }
        if (this.q != 0) {
            this.k.setImageResource(i2);
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
    }
}
