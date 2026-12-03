package com.finogeeks.lib.applet.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;

/* JADX INFO: compiled from: FinMouseView.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends FrameLayout {
    static int m = 15;
    static int n = 5;
    private int b;
    private int c;
    private ImageView d;
    private Bitmap e;
    private int f;
    private int g;
    private int h;
    private int i;
    private long j;
    private final Handler k;
    private final Runnable l;

    /* JADX INFO: compiled from: FinMouseView.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.d.setVisibility(8);
        }
    }

    public b(Context context) {
        super(context, null);
        this.f = 100;
        this.g = 100;
        this.h = m;
        this.i = 1;
        this.k = new Handler();
        this.l = new a();
        a();
    }

    private int b() {
        return getMeasuredWidth() - ((int) (((double) this.b) * 0.5d));
    }

    private int c() {
        return getMeasuredHeight() - ((int) (((double) this.c) * 0.5d));
    }

    private int d() {
        return -((int) (((double) this.b) * 0.5d));
    }

    private int e() {
        return -((int) (((double) this.c) * 0.5d));
    }

    private void f() {
        this.d.setVisibility(0);
        this.k.removeCallbacks(this.l);
        this.k.postDelayed(this.l, 6000L);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ImageView imageView = this.d;
        if (imageView != null) {
            int i5 = this.f;
            imageView.layout(i5, this.g, imageView.getMeasuredWidth() + i5, this.g + this.d.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Bitmap bitmap;
        super.onMeasure(i, i2);
        ImageView imageView = this.d;
        if (imageView == null || (bitmap = this.e) == null) {
            return;
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(bitmap.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.e.getHeight(), 1073741824));
    }

    private void a() {
        this.e = a(getResources().getDrawable(R.drawable.fin_little_withe_dot));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        imageView.setImageBitmap(this.e);
        addView(this.d, new FrameLayout.LayoutParams(-2, -2));
        this.b = this.e.getWidth();
        this.c = this.e.getHeight();
        f();
    }

    private Bitmap a(Drawable drawable) {
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        int iA = m.a((View) this, 30);
        return Bitmap.createScaledBitmap(bitmap, iA, iA, true);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x012b  */
    public boolean a(FinWebView finWebView, KeyEvent keyEvent) {
        boolean z = false;
        if (keyEvent.getAction() == 0) {
            if (keyEvent.getDownTime() - this.j < 400) {
                int i = this.i;
                if (i < n) {
                    this.i = i + 1;
                }
            } else {
                this.i = 1;
            }
            f();
            this.h = this.i * m;
            Log.d("FinMouseView", "ACTION_DOWN:" + this.h + "，time:" + (keyEvent.getDownTime() - this.j));
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                        if (this.g - this.h >= e()) {
                            this.g -= this.h;
                        } else {
                            this.g = e();
                            finWebView.getInnerView().scrollBy(0, -this.h);
                        }
                        a(finWebView, this.f + (this.b / 2), this.g + (this.c / 2), 7);
                        requestLayout();
                        break;
                    case 20:
                        if (this.g + this.h <= c()) {
                            this.g += this.h;
                        } else {
                            this.g = c();
                            finWebView.getInnerView().scrollBy(0, this.h);
                        }
                        a(finWebView, this.f + (this.b / 2), this.g + (this.c / 2), 7);
                        requestLayout();
                        break;
                    case 21:
                        if (this.f - this.h >= d()) {
                            this.f -= this.h;
                        } else {
                            this.f = d();
                        }
                        a(finWebView, this.f + (this.b / 2), this.g + (this.c / 2), 7);
                        requestLayout();
                        break;
                    case 22:
                        if (this.f + this.h <= b()) {
                            this.f += this.h;
                        } else {
                            this.f = b();
                        }
                        a(finWebView, this.f + (this.b / 2), this.g + (this.c / 2), 7);
                        requestLayout();
                        break;
                    case 23:
                        a(finWebView, this.f + (this.b / 2), this.g + (this.c / 2), keyEvent.getAction());
                        break;
                }
                z = true;
            } else {
                a(finWebView, this.f + (this.b / 2), this.g + (this.c / 2), keyEvent.getAction());
                z = true;
            }
            if (z) {
                this.j = keyEvent.getDownTime();
            }
        }
        if (keyEvent.getAction() == 1) {
            Log.d("FinMouseView", "ACTION_UP");
            if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 23) {
                a(finWebView, this.f + (this.b / 2), this.g + (this.c / 2), keyEvent.getAction());
                return true;
            }
        }
        return z;
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent == null) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            return true;
        }
        if (keyEvent.getAction() == 1) {
            return keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 23;
        }
        return false;
    }

    private void a(FinWebView finWebView, int i, int i2, int i3) {
        MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), i3, i, i2, 0);
        if (i3 == 7) {
            motionEventObtain.setSource(2);
            finWebView.dispatchGenericMotionEvent(motionEventObtain);
        } else {
            finWebView.dispatchTouchEvent(motionEventObtain);
        }
    }
}
