package com.finogeeks.lib.applet.h.video.player;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.finogeeks.lib.applet.modules.ext.r;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: HandleTouchEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0002*+B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\"\u0010\u001e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0017R\u0016\u0010$\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0017R\u0014\u0010%\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0017R\u0016\u0010)\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0017¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent;", "", "Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent$GestureEvent;", "touchEvent", "<init>", "(Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent$GestureEvent;)V", "", "duration", "", "calculateSpeedFactor", "(J)F", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "event", "", "handleEvent", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "", "init", "()V", "", bt.aE, "I", "downX", "F", "downY", "gestureEvent", "Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent$GestureEvent;", "leftX", "level", "getLevel", "()F", "setLevel", "(F)V", "moveLen", "rightX", "speedrate", "tempDownTime", "J", "type", "w", "Companion", "GestureEvent", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class HandleTouchEvent {
    private final b a;
    private int b;
    private final float c;
    private float d;
    private float e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private float k;
    private long l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.b$a */
    /* JADX INFO: compiled from: HandleTouchEvent.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.b$b */
    /* JADX INFO: compiled from: HandleTouchEvent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\n¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent$GestureEvent;", "", "", "type", "", "onGestureBegin", "(I)V", "", "level", "onGestureChange", "(IF)V", "onGestureEnd", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
    public interface b {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.b$b$a */
        /* JADX INFO: compiled from: HandleTouchEvent.kt */
        public static final class a {
            static final /* synthetic */ a a = new a();

            private a() {
            }
        }

        static {
            a aVar = a.a;
        }

        void a(int i, float f);

        void b(int i);

        void b(int i, float f);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.b$c */
    /* JADX INFO: compiled from: HandleTouchEvent.kt */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HandleTouchEvent.this.a.b(HandleTouchEvent.this.j, HandleTouchEvent.this.getK());
        }
    }

    static {
        new a(null);
    }

    public HandleTouchEvent(b touchEvent) {
        Intrinsics.checkParameterIsNotNull(touchEvent, "touchEvent");
        this.a = touchEvent;
        this.c = 0.8f;
        this.j = -1;
    }

    private final void b() {
        this.e = 0.0f;
        this.d = 0.0f;
        this.i = 0;
        this.h = 0;
        this.f = 0;
        this.g = 0;
        this.j = -1;
        this.k = 0.0f;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getK() {
        return this.k;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0119  */
    /* JADX WARN: Code duplicated, block: B:51:0x011d  */
    public final boolean a(View view, MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(event, "event");
        FLog.i$default("HandleTouchEvent", "handleEvent - event: " + r.a(event) + ' ', null, 4, null);
        float x = event.getX();
        float y = event.getY();
        if (this.b == 0) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
            Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(view.context)");
            this.b = viewConfiguration.getScaledTouchSlop() + 30;
        }
        int action = event.getAction();
        if (action == 0) {
            b();
            this.d = x;
            this.e = y;
            this.f = view.getWidth();
            this.g = view.getHeight();
            double d = this.f;
            this.h = (int) (0.25d * d);
            this.i = (int) (d * 0.75d);
            this.j = 5;
            this.a.b(5);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.l;
            this.l = jCurrentTimeMillis;
            if (j < 300) {
                this.j = 4;
                this.a.b(4, 0.0f);
            }
            this.j = -1;
        } else if (action == 1) {
            if (this.e < this.b) {
                return false;
            }
            if (this.j > 0) {
                view.post(new c());
            }
        } else if (action == 2) {
            float f = this.e;
            if (f < this.b) {
                return false;
            }
            float f2 = x - this.d;
            float f3 = y - f;
            if (this.j < 0) {
                float fAbs = (float) Math.abs(f2);
                float fAbs2 = (float) Math.abs(f3);
                if (fAbs > this.b) {
                    this.j = 1;
                    this.d = x;
                    this.a.b(1);
                }
                if (fAbs2 > this.b && this.d <= this.h) {
                    this.j = 2;
                    this.e = y;
                    this.a.b(2);
                }
                if (fAbs2 > this.b && this.d > this.i) {
                    this.j = 3;
                    this.e = y;
                    this.a.b(3);
                }
            }
            int i = this.j;
            if (i == 1) {
                this.k = (f2 * 1.0f) / (this.f * this.c);
            } else if (i == 2 || i == 3) {
                this.k = ((-f3) * 1.0f) / (this.g * this.c);
            }
            if (i > 0) {
                if (this.k < -1) {
                    this.k = -1.0f;
                }
                if (this.k > 1) {
                    this.k = 1.0f;
                }
                this.a.a(i, this.k);
            }
        } else if (action == 3) {
            if (this.e < this.b) {
                return false;
            }
            if (this.j > 0) {
                view.post(new c());
            }
        }
        int i2 = this.j;
        return (i2 > 0) & (i2 != 4);
    }
}
