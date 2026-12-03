package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.VideoView;
import com.finogeeks.lib.applet.R;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class JCameraView extends FrameLayout implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.e, SurfaceHolder.Callback, com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a {
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.c b;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.d c;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b d;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b e;
    private VideoView f;
    private ImageView g;
    private ImageView h;
    private CaptureLayout i;
    private FoucsView j;
    private MediaPlayer k;
    private int l;
    private float m;
    private Bitmap n;
    private String o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private boolean v;
    private float w;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.e x;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c y;

    class a implements Runnable {
        final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.JCameraView$a$a, reason: collision with other inner class name */
        class C0063a implements MediaPlayer.OnVideoSizeChangedListener {
            C0063a() {
            }

            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                JCameraView jCameraView = JCameraView.this;
                jCameraView.c(jCameraView.k.getVideoWidth(), JCameraView.this.k.getVideoHeight());
            }
        }

        class b implements MediaPlayer.OnPreparedListener {
            b() {
            }

            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                JCameraView.this.k.start();
            }
        }

        a(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (JCameraView.this.k == null) {
                    JCameraView.this.k = new MediaPlayer();
                } else {
                    JCameraView.this.k.reset();
                }
                JCameraView.this.k.setDataSource(this.b);
                Surface surface = JCameraView.this.f.getHolder().getSurface();
                if (surface.isValid()) {
                    JCameraView.this.k.setSurface(surface);
                }
                JCameraView.this.k.setVideoScalingMode(1);
                JCameraView.this.k.setAudioStreamType(3);
                JCameraView.this.k.setOnVideoSizeChangedListener(new C0063a());
                JCameraView.this.k.setOnPreparedListener(new b());
                JCameraView.this.k.setLooping(true);
                JCameraView.this.k.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JCameraView.this.b.b(JCameraView.this.f.getHolder(), JCameraView.this.m);
        }
    }

    class d implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.g {
        d() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.g
        public void cancel() {
            JCameraView.this.b.c(JCameraView.this.f.getHolder(), JCameraView.this.m);
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.g
        public void confirm() {
            JCameraView.this.b.confirm();
        }
    }

    class e implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b {
        e() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b
        public void a() {
            if (JCameraView.this.d != null) {
                JCameraView.this.d.a();
            }
        }
    }

    class f implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b {
        f() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b
        public void a() {
            if (JCameraView.this.e != null) {
                JCameraView.this.e.a();
            }
        }
    }

    class g implements View.OnTouchListener {
        g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action == 1) {
                    JCameraView.this.v = true;
                } else if (action == 2) {
                    if (motionEvent.getPointerCount() == 1) {
                        JCameraView.this.v = true;
                    }
                    if (motionEvent.getPointerCount() == 2) {
                        float fSqrt = (float) Math.sqrt(Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                        if (JCameraView.this.v) {
                            JCameraView.this.w = fSqrt;
                            JCameraView.this.v = false;
                        } else if (((int) (fSqrt - JCameraView.this.w)) / JCameraView.this.u != 0) {
                            int i = (int) ((fSqrt - JCameraView.this.w) / 12.0f);
                            if (com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.C) {
                                JCameraView.this.b.a(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().c() + i, 144);
                            } else {
                                JCameraView.this.b.a(i, 145);
                            }
                            JCameraView.this.v = true;
                        }
                    }
                }
            } else if (motionEvent.getPointerCount() == 1) {
                JCameraView.this.b(motionEvent.getX(), motionEvent.getY());
            }
            return true;
        }
    }

    class h implements Runnable {
        final /* synthetic */ ViewGroup.LayoutParams b;

        h(ViewGroup.LayoutParams layoutParams) {
            this.b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JCameraView.this.f != null) {
                JCameraView.this.f.setLayoutParams(this.b);
            }
        }
    }

    class i extends Thread {
        i() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(JCameraView.this.getContext(), JCameraView.this);
        }
    }

    class j implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.g {
        j() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.g
        public void a() {
            JCameraView.this.j.setVisibility(4);
        }
    }

    public JCameraView(Context context) {
        this(context, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        float measuredWidth = this.f.getMeasuredWidth();
        float measuredHeight = this.f.getMeasuredHeight();
        if (this.m == 0.0f) {
            this.m = measuredHeight / measuredWidth;
        }
    }

    public void setDuration(int i2) {
        this.i.setDuration(i2);
    }

    public void setErrorListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c cVar) {
        this.y = cVar;
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(cVar);
    }

    public void setFeatures(int i2) {
        this.i.setButtonFeatures(i2);
    }

    public void setJCameraListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.d dVar) {
        this.c = dVar;
    }

    public void setLeftClickListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b bVar) {
        this.d = bVar;
    }

    public void setMediaQuality(int i2) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(i2);
    }

    public void setPreViewListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.e eVar) {
        this.x = eVar;
    }

    public void setRightClickListener(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b bVar) {
        this.e = bVar;
    }

    public void setSaveVideoPath(String str) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(str);
    }

    public void setTip(String str) {
        this.i.setTip(str);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        new i().start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a();
    }

    class c implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a {

        class a implements Runnable {
            final /* synthetic */ long b;

            a(long j) {
                this.b = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                JCameraView.this.b.a(true, this.b);
            }
        }

        c() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void a() {
            JCameraView.this.h.setVisibility(4);
            JCameraView.this.b.a();
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void b(long j) {
            JCameraView.this.i.setTextWithAnimation(JCameraView.this.getContext().getString(R.string.fin_applet_recording_too_short_easy_photos));
            JCameraView.this.h.setVisibility(0);
            JCameraView.this.postDelayed(new a(j), 1500 - j);
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void c() {
            JCameraView.this.i.setTextWithAnimation("");
            JCameraView.this.h.setVisibility(4);
            JCameraView.this.b.a(JCameraView.this.f.getHolder().getSurface(), JCameraView.this.m);
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void a(long j) {
            JCameraView.this.i.setTextWithAnimation("");
            JCameraView.this.b.a(false, j);
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void b() {
            if (JCameraView.this.y != null) {
                JCameraView.this.y.a();
            }
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.a
        public void a(float f) {
            JCameraView.this.b.a(f, 144);
        }
    }

    public JCameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void e() {
        int iB = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.e.b(getContext());
        this.l = iB;
        this.u = (int) (iB / 16.0f);
        this.b = new com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.f.c(getContext(), this, this);
    }

    private void f() {
        setWillNotDraw(false);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_easy_camera_view, this);
        this.f = (VideoView) viewInflate.findViewById(R.id.video_preview);
        this.g = (ImageView) viewInflate.findViewById(R.id.image_photo);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.image_switch);
        this.h = imageView;
        imageView.setImageResource(this.q);
        CaptureLayout captureLayout = (CaptureLayout) viewInflate.findViewById(R.id.capture_layout);
        this.i = captureLayout;
        captureLayout.setDuration(this.t);
        this.i.a(this.r, this.s);
        this.i.setIconSize(this.p);
        this.j = (FoucsView) viewInflate.findViewById(R.id.fouce_view);
        this.f.getHolder().addCallback(this);
        this.h.setOnClickListener(new b());
        this.i.setCaptureListener(new c());
        this.i.setTypeListener(new d());
        this.i.setLeftClickListener(new e());
        this.i.setRightClickListener(new f());
        this.f.setOnTouchListener(new g());
    }

    private void g() {
        VideoView videoView;
        if (this.m > 1.8d) {
            float fD = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().d();
            if (fD == 0.0f || (videoView = this.f) == null) {
                return;
            }
            int measuredHeight = videoView.getMeasuredHeight();
            int measuredWidth = this.f.getMeasuredWidth();
            float f2 = measuredHeight / fD;
            ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams((int) f2, measuredHeight);
            }
            if (f2 > 800.0f && Math.abs(f2 - measuredWidth) > 0.1f * f2) {
                layoutParams.width = (int) f2;
            }
            this.f.post(new h(layoutParams));
        }
    }

    public void c() {
        a(4);
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(getContext());
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(this.h);
        this.b.a(this.f.getHolder(), this.m);
    }

    public void d() {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.k.stop();
        this.k.release();
        this.k = null;
    }

    public JCameraView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.m = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = true;
        this.w = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.JCameraView, i2, 0);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.JCameraView_easy_iconSize, (int) TypedValue.applyDimension(2, 35.0f, getResources().getDisplayMetrics()));
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.JCameraView_easy_iconMargin, (int) TypedValue.applyDimension(2, 15.0f, getResources().getDisplayMetrics()));
        this.q = typedArrayObtainStyledAttributes.getResourceId(R.styleable.JCameraView_easy_iconSrc, R.drawable.fin_applet_switch_camera);
        this.r = typedArrayObtainStyledAttributes.getResourceId(R.styleable.JCameraView_easy_iconLeft, 0);
        this.s = typedArrayObtainStyledAttributes.getResourceId(R.styleable.JCameraView_easy_iconRight, 0);
        this.t = typedArrayObtainStyledAttributes.getInteger(R.styleable.JCameraView_easy_duration_max, 15000);
        typedArrayObtainStyledAttributes.recycle();
        e();
        f();
    }

    public void b() {
        d();
        a(1);
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(false);
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().b(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(float f2, float f3) {
        if (f2 > f3) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) ((f3 / f2) * getWidth()));
            layoutParams.gravity = 17;
            this.f.setLayoutParams(layoutParams);
        }
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.e
    public void a() {
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a.f().a(this.f.getHolder(), this.m);
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(float f2, float f3) {
        this.b.a(f2, f3, new j());
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a
    public void a(int i2) {
        if (i2 == 1) {
            this.g.setVisibility(4);
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.e eVar = this.x;
            if (eVar != null) {
                eVar.a(1);
            }
        } else if (i2 == 2) {
            d();
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.d.a(this.o);
            this.f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.b.a(this.f.getHolder(), this.m);
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.e eVar2 = this.x;
            if (eVar2 != null) {
                eVar2.a(2);
            }
        } else if (i2 == 4) {
            this.f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        this.h.setVisibility(0);
        this.i.b();
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a
    public void b(int i2) {
        if (i2 == 1) {
            this.g.setVisibility(4);
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.d dVar = this.c;
            if (dVar != null) {
                dVar.a(this.n);
            }
        } else if (i2 == 2) {
            d();
            this.f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.b.a(this.f.getHolder(), this.m);
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.d dVar2 = this.c;
            if (dVar2 != null) {
                dVar2.a(this.o);
            }
        }
        this.i.b();
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a
    public void a(Bitmap bitmap, boolean z) {
        if (z) {
            this.g.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            this.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        this.n = bitmap;
        this.g.setImageBitmap(bitmap);
        this.g.setVisibility(0);
        this.i.c();
        this.i.d();
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.e eVar = this.x;
        if (eVar != null) {
            eVar.b(1);
        }
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a
    public void a(String str) {
        this.o = str;
        new Thread(new a(str)).start();
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.e eVar = this.x;
        if (eVar != null) {
            eVar.b(2);
        }
    }

    public void a(boolean z) {
        this.i.a(z);
    }

    @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.h.a
    public boolean a(float f2, float f3) {
        if (f3 > this.i.getTop()) {
            return false;
        }
        this.j.setVisibility(0);
        if (f2 < this.j.getWidth() / 2) {
            f2 = this.j.getWidth() / 2;
        }
        if (f2 > this.l - (this.j.getWidth() / 2)) {
            f2 = this.l - (this.j.getWidth() / 2);
        }
        if (f3 < this.j.getWidth() / 2) {
            f3 = this.j.getWidth() / 2;
        }
        if (f3 > this.i.getTop() - (this.j.getWidth() / 2)) {
            f3 = this.i.getTop() - (this.j.getWidth() / 2);
        }
        FoucsView foucsView = this.j;
        foucsView.setX(f2 - (foucsView.getWidth() / 2));
        FoucsView foucsView2 = this.j;
        foucsView2.setY(f3 - (foucsView2.getHeight() / 2));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.j, "scaleX", 1.0f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.j, "scaleY", 1.0f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.j, "alpha", 1.0f, 0.4f, 1.0f, 0.4f, 1.0f, 0.4f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).before(objectAnimatorOfFloat3);
        animatorSet.setDuration(400L);
        animatorSet.start();
        return true;
    }
}
