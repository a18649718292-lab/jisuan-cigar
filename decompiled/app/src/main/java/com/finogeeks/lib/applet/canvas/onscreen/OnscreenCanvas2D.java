package com.finogeeks.lib.applet.canvas.onscreen;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.finogeeks.lib.applet.canvas.FinCanvasManager;
import com.finogeeks.lib.applet.canvas._2d.ICanvas2D;
import com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.utils.g0;
import com.finogeeks.lib.applet.utils.h0;
import com.umeng.analytics.pro.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OnscreenCanvas2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001GB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00148\u0016X\u0096D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b(\u0010\u001cR\u0016\u0010)\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001eR\u001a\u0010+\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R$\u0010;\u001a\u0002072\u0006\u0010:\u001a\u0002078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u00109R\u001b\u0010A\u001a\u00020=8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bC\u00101\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/onscreen/OnscreenCanvas2D;", "Landroid/view/SurfaceView;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Landroid/content/Context;", f.X, "", "canvasId", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindowByDestroy", "render", "", "logicWidth", "logicHeight", "setLogicSize", "(FF)V", "", "physicalWidth", "physicalHeight", "setPhysicalSize", "(II)V", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "screenType", "I", "getScreenType", "()I", "Landroid/graphics/Canvas;", "getAndroidCanvas", "()Landroid/graphics/Canvas;", "androidCanvas", "getAndroidContext", "()Landroid/content/Context;", "androidContext", "getCanvasId", "baseSaved", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;", "canvasContext", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;", "getCanvasContext", "()Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;", "Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "finCanvasManager$delegate", "Lkotlin/Lazy;", "getFinCanvasManager", "()Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "finCanvasManager", "innerCanvas", "Landroid/graphics/Canvas;", "", "isAlive", "()Z", "<set-?>", "isLogicSizeFollowPhysicalSize", "Z", "Lcom/finogeeks/lib/applet/utils/MutableSizeF;", "logicSize$delegate", "getLogicSize", "()Lcom/finogeeks/lib/applet/utils/MutableSizeF;", "logicSize", "Lcom/finogeeks/lib/applet/utils/MutableSize;", "physicalSize$delegate", "getPhysicalSize", "()Lcom/finogeeks/lib/applet/utils/MutableSize;", "physicalSize", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class OnscreenCanvas2D extends SurfaceView implements ICanvas2D, ViewAttachLifecycleListener {
    static final /* synthetic */ KProperty[] k = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OnscreenCanvas2D.class), "physicalSize", "getPhysicalSize()Lcom/finogeeks/lib/applet/utils/MutableSize;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OnscreenCanvas2D.class), "logicSize", "getLogicSize()Lcom/finogeeks/lib/applet/utils/MutableSizeF;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OnscreenCanvas2D.class), "finCanvasManager", "getFinCanvasManager()Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;"))};
    private final String b;
    private final int c;
    private Canvas d;
    private final WebCanvasContext2D e;
    private final Lazy f;
    private final Lazy g;
    private boolean h;
    private final Lazy i;
    private final String j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.g.a$a */
    /* JADX INFO: compiled from: OnscreenCanvas2D.kt */
    public static final class a implements SurfaceHolder.Callback {
        a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            OnscreenCanvas2D.this.getC();
            OnscreenCanvas2D.this.getE().a(true);
            OnscreenCanvas2D.this.getE().k();
            OnscreenCanvas2D onscreenCanvas2D = OnscreenCanvas2D.this;
            onscreenCanvas2D.a(onscreenCanvas2D.getMeasuredWidth(), OnscreenCanvas2D.this.getMeasuredHeight());
            OnscreenCanvas2D.this.getE().j();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.g.a$b */
    /* JADX INFO: compiled from: OnscreenCanvas2D.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.g.a$c */
    /* JADX INFO: compiled from: OnscreenCanvas2D.kt */
    static final class c extends Lambda implements Function0<FinCanvasManager> {
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(0);
            this.b = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCanvasManager invoke() {
            return FinCanvasManager.f.a((Activity) com.finogeeks.lib.applet.modules.ext.c.a(this.b));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.g.a$d */
    /* JADX INFO: compiled from: OnscreenCanvas2D.kt */
    static final class d extends Lambda implements Function0<h0> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final h0 invoke() {
            return new h0(s.c(Integer.valueOf(OnscreenCanvas2D.this.getMeasuredWidth()), OnscreenCanvas2D.this.getF()), s.c(Integer.valueOf(OnscreenCanvas2D.this.getMeasuredHeight()), OnscreenCanvas2D.this.getF()));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.g.a$e */
    /* JADX INFO: compiled from: OnscreenCanvas2D.kt */
    static final class e extends Lambda implements Function0<g0> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final g0 invoke() {
            return new g0(OnscreenCanvas2D.this.getWidth(), OnscreenCanvas2D.this.getHeight());
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnscreenCanvas2D(Context context, String canvasId) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        this.j = canvasId;
        this.b = "2d";
        this.e = new WebCanvasContext2D(this);
        this.f = LazyKt.lazy(new e());
        this.g = LazyKt.lazy(new d());
        this.h = true;
        this.i = LazyKt.lazy(new c(context));
        ViewAttachLifecycleListener.a.a(ViewAttachLifecycleListener.a, this, null, 1, null);
        getHolder().setFormat(1);
        getHolder().addCallback(new a());
    }

    private final FinCanvasManager getFinCanvasManager() {
        Lazy lazy = this.i;
        KProperty kProperty = k[2];
        return (FinCanvasManager) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: a */
    public boolean getE() {
        SurfaceHolder holder = getHolder();
        Intrinsics.checkExpressionValueIsNotNull(holder, "holder");
        Surface surface = holder.getSurface();
        Intrinsics.checkExpressionValueIsNotNull(surface, "holder.surface");
        return surface.isValid();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public void b() {
        Canvas canvas;
        SurfaceHolder holder = getHolder();
        Intrinsics.checkExpressionValueIsNotNull(holder, "holder");
        Surface surface = holder.getSurface();
        Intrinsics.checkExpressionValueIsNotNull(surface, "holder.surface");
        if (surface.isValid() && (canvas = this.d) != null) {
            if (canvas != null) {
                if (canvas == null) {
                    Intrinsics.throwNpe();
                }
                canvas.restoreToCount(canvas.getSaveCount());
            }
            SurfaceHolder holder2 = getHolder();
            Canvas canvas2 = this.d;
            if (canvas2 == null) {
                Intrinsics.throwNpe();
            }
            holder2.unlockCanvasAndPost(canvas2);
            this.d = null;
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getH() {
        return this.h;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getAndroidCanvas */
    public Canvas getC() {
        if (this.d == null) {
            Canvas canvasLockCanvas = getHolder().lockCanvas();
            this.d = canvasLockCanvas;
            if (canvasLockCanvas != null) {
                canvasLockCanvas.drawColor(-1);
            }
            Canvas canvas = this.d;
            if (canvas != null) {
                canvas.scale(getDensityX(), getDensityY());
            }
            Canvas canvas2 = this.d;
            if (canvas2 != null) {
                Integer numValueOf = canvas2 != null ? Integer.valueOf(canvas2.getWidth()) : null;
                if (numValueOf == null) {
                    Intrinsics.throwNpe();
                }
                float fIntValue = numValueOf.intValue();
                Canvas canvas3 = this.d;
                if (canvas3 == null) {
                    Intrinsics.throwNpe();
                }
                canvas2.saveLayer(0.0f, 0.0f, fIntValue, canvas3.getHeight(), new Paint(), 31);
            }
        }
        Canvas canvas4 = this.d;
        if (canvas4 == null) {
            Intrinsics.throwNpe();
        }
        return canvas4;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getAndroidContext */
    public Context getF() {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "this@OnscreenCanvas2D.context");
        return context;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getCanvasId, reason: from getter */
    public String getJ() {
        return this.j;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public float getDensityX() {
        return ICanvas2D.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public float getDensityY() {
        return ICanvas2D.b.b(this);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getLogicSize */
    public h0 getI() {
        Lazy lazy = this.g;
        KProperty kProperty = k[1];
        return (h0) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getPhysicalSize */
    public g0 getH() {
        Lazy lazy = this.f;
        KProperty kProperty = k[0];
        return (g0) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getScreenType, reason: from getter */
    public int getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: getType, reason: from getter */
    public String getB() {
        return this.b;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getFinCanvasManager().a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        getFinCanvasManager().b(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    public void a(int i, int i2) {
        float densityX = getDensityX();
        float densityY = getDensityY();
        getH().a(i, i2);
        if (getH()) {
            getI().a(i / densityX, i2 / densityY);
        }
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getCanvasContext, reason: from getter */
    public WebCanvasContext2D getE() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public void a(float f, float f2) {
        getI().a(f, f2);
        this.h = false;
    }
}
