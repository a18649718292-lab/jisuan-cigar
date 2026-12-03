package com.finogeeks.lib.applet.page.n.embed;

import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.page.PageCore;
import com.huawei.hms.network.embedded.q2;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import com.tencent.smtt.sdk.QbSdk;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CommonEmbeddedWidgetClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010*\u001a\u00020+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010 J\b\u0010-\u001a\u0004\u0018\u00010.J\b\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020+2\u0006\u00102\u001a\u000203H&J\u001a\u00104\u001a\u0002002\u0006\u00105\u001a\u00020.2\b\u0010\u001f\u001a\u0004\u0018\u00010 H&J\u0012\u00106\u001a\u0002002\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u00107\u001a\u0002002\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u00108\u001a\u00020+2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u000e\u00109\u001a\u0002032\u0006\u00102\u001a\u000203J\u0010\u0010:\u001a\u0002002\b\u00105\u001a\u0004\u0018\u00010.R\u0014\u0010\n\u001a\u00020\u000bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010%\u001a\u00020&8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0013\u001a\u0004\b'\u0010(¨\u0006;"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/embed/CommonEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/page/components/embed/AbsEmbeddedWidgetClient;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "params", "", "", "widget", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", q2.b, "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "density", "", "getDensity", "()F", "density$delegate", "Lkotlin/Lazy;", "embeddedManager", "Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;", "getEmbeddedManager", "()Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "handlerDelegate", "Lkotlin/Lazy;", "surface", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "setSurface", "(Landroid/view/Surface;)V", "tbsVersion", "", "getTbsVersion", "()I", "tbsVersion$delegate", "drawClient", "", "toSurface", "lockCanvas", "Landroid/graphics/Canvas;", "onDestroy", "", "onDispatchTouchEvent", "event", "Landroid/view/MotionEvent;", "onDraw", "canvas", "onSurfaceCreated", "onSurfaceDestroyed", "onTouchEvent", "transformMotionEvent", "unlockCanvasAndPost", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class CommonEmbeddedWidgetClient extends AbsEmbeddedWidgetClient {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CommonEmbeddedWidgetClient.class), "density", "getDensity()F")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CommonEmbeddedWidgetClient.class), "tbsVersion", "getTbsVersion()I")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CommonEmbeddedWidgetClient.class), "handler", "getHandler()Landroid/os/Handler;"))};
    private final FragmentActivity d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy<Handler> g;
    private final Lazy h;
    private Surface i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.b$a */
    /* JADX INFO: compiled from: CommonEmbeddedWidgetClient.kt */
    static final class a extends Lambda implements Function0<Float> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            return Float.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final float invoke2() {
            return ContextKt.getDensity(CommonEmbeddedWidgetClient.this.getD());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.b$b */
    /* JADX INFO: compiled from: CommonEmbeddedWidgetClient.kt */
    static final class b extends Lambda implements Function0<Handler> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.b$c */
    /* JADX INFO: compiled from: CommonEmbeddedWidgetClient.kt */
    static final class c implements Runnable {
        final /* synthetic */ MotionEvent c;

        c(MotionEvent motionEvent) {
            this.c = motionEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CommonEmbeddedWidgetClient.this.a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.b$d */
    /* JADX INFO: compiled from: CommonEmbeddedWidgetClient.kt */
    static final class d extends Lambda implements Function0<Integer> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            return QbSdk.getTbsVersion(CommonEmbeddedWidgetClient.this.getD());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonEmbeddedWidgetClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.d = pageCore.getD0();
        this.e = LazyKt.lazy(new a());
        this.f = LazyKt.lazy(new d());
        Lazy<Handler> lazy = LazyKt.lazy(b.b);
        this.g = lazy;
        this.h = lazy;
    }

    public static /* synthetic */ boolean a(CommonEmbeddedWidgetClient commonEmbeddedWidgetClient, Surface surface, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawClient");
        }
        if ((i & 1) != 0) {
            surface = null;
        }
        return commonEmbeddedWidgetClient.a(surface);
    }

    public abstract void a(Canvas canvas, Surface surface);

    public abstract boolean a(MotionEvent motionEvent);

    public final MotionEvent b(MotionEvent event) {
        float x;
        float y;
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (i() >= 46600) {
            x = event.getX();
            y = event.getY();
        } else {
            x = event.getX() / f();
            y = event.getY() / f();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), x, y, event.getPressure(), event.getSize(), event.getMetaState(), event.getXPrecision(), event.getYPrecision(), event.getDeviceId(), event.getEdgeFlags());
        Intrinsics.checkExpressionValueIsNotNull(motionEventObtain, "MotionEvent.obtain(\n    …event.edgeFlags\n        )");
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    protected final FragmentActivity getD() {
        return this.d;
    }

    protected final float f() {
        Lazy lazy = this.e;
        KProperty kProperty = j[0];
        return ((Number) lazy.getValue()).floatValue();
    }

    public final EmbeddedManager g() {
        return getB().getE();
    }

    protected final Handler h() {
        Lazy lazy = this.h;
        KProperty kProperty = j[2];
        return (Handler) lazy.getValue();
    }

    protected final int i() {
        Lazy lazy = this.f;
        KProperty kProperty = j[1];
        return ((Number) lazy.getValue()).intValue();
    }

    public final Canvas j() {
        Surface surface = this.i;
        if (surface == null || !surface.isValid()) {
            return null;
        }
        try {
            return surface.lockCanvas(null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onDestroy() {
        super.onDestroy();
        if (this.g.isInitialized()) {
            h().removeCallbacksAndMessages(null);
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        this.i = surface;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceDestroyed(Surface surface) {
        super.onSurfaceDestroyed(surface);
        this.i = null;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public boolean onTouchEvent(MotionEvent event) {
        if (event != null) {
            h().post(new c(b(event)));
        }
        return false;
    }

    public final boolean a(Surface surface) {
        if (surface == null) {
            surface = this.i;
        }
        if (surface != null && surface.isValid()) {
            Canvas canvasLockCanvas = null;
            try {
                canvasLockCanvas = surface.lockCanvas(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (canvasLockCanvas != null) {
                a(canvasLockCanvas, surface);
                if (!surface.isValid()) {
                    return true;
                }
                try {
                    surface.unlockCanvasAndPost(canvasLockCanvas);
                    return true;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(Canvas canvas) {
        Surface surface;
        if (canvas == null || (surface = this.i) == null || !surface.isValid()) {
            return;
        }
        try {
            surface.unlockCanvasAndPost(canvas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
