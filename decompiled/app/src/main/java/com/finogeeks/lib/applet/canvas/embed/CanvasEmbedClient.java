package com.finogeeks.lib.applet.canvas.embed;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.Surface;
import com.finogeeks.lib.applet.canvas.FinCanvasManager;
import com.finogeeks.lib.applet.canvas._2d.ICanvas2D;
import com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.finogeeks.lib.applet.utils.a1;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.g0;
import com.finogeeks.lib.applet.utils.h0;
import com.finogeeks.lib.applet.utils.z0;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidgetClient;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CanvasEmbedClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002:\u0001dB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R#\u00106\u001a\n 1*\u0004\u0018\u00010\u00060\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b?\u00103\u001a\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00103\u001a\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR$\u0010M\u001a\u00020\u00142\u0006\u0010L\u001a\u00020\u00148\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bM\u0010KR\u001b\u0010S\u001a\u00020O8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bP\u00103\u001a\u0004\bQ\u0010RR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010TR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010UR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u00103\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\\\u00103\u001a\u0004\b]\u0010^R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010`R\u0014\u0010b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010c¨\u0006e"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/embed/CanvasEmbedClient;", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "Landroid/view/Surface;", "surface", "", "onSurfaceCreated", "(Landroid/view/Surface;)V", "p0", "onSurfaceDestroyed", "Landroid/view/MotionEvent;", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Rect;", "rect", "onRectChanged", "(Landroid/graphics/Rect;)V", "onVisibilityChanged", "(Z)V", "onDestroy", "()V", "onActive", "onDeactive", "onRequestRedraw", "render", "", "logicWidth", "logicHeight", "setLogicSize", "(FF)V", "", "physicalWidth", "physicalHeight", "setPhysicalSize", "(II)V", "Landroid/content/Context;", "getAndroidContext", "()Landroid/content/Context;", "androidContext", "kotlin.jvm.PlatformType", "canvasId$delegate", "Lkotlin/Lazy;", "getCanvasId", "()Ljava/lang/String;", "canvasId", "getScreenType", "()I", "screenType", "Landroid/graphics/Canvas;", "getAndroidCanvas", "()Landroid/graphics/Canvas;", "androidCanvas", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;", "canvasContext$delegate", "getCanvasContext", "()Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;", "canvasContext", "currentCanvas", "Landroid/graphics/Canvas;", "Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "finCanvasManager$delegate", "getFinCanvasManager", "()Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "finCanvasManager", "isAlive", "()Z", "<set-?>", "isLogicSizeFollowPhysicalSize", "Z", "Lcom/finogeeks/lib/applet/utils/SizeF;", "logicSize$delegate", "getLogicSize", "()Lcom/finogeeks/lib/applet/utils/SizeF;", "logicSize", "Lcom/finogeeks/lib/applet/page/PageCore;", "Ljava/util/Map;", "Lorg/json/JSONObject;", "paramsJson$delegate", "getParamsJson", "()Lorg/json/JSONObject;", "paramsJson", "Lcom/finogeeks/lib/applet/utils/Size;", "physicalSize$delegate", "getPhysicalSize", "()Lcom/finogeeks/lib/applet/utils/Size;", "physicalSize", "Landroid/view/Surface;", "getType", "type", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CanvasEmbedClient implements IEmbeddedWidgetClient, ICanvas2D {
    static final /* synthetic */ KProperty[] m = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasEmbedClient.class), "paramsJson", "getParamsJson()Lorg/json/JSONObject;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasEmbedClient.class), "finCanvasManager", "getFinCanvasManager()Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasEmbedClient.class), "logicSize", "getLogicSize()Lcom/finogeeks/lib/applet/utils/SizeF;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasEmbedClient.class), "physicalSize", "getPhysicalSize()Lcom/finogeeks/lib/applet/utils/Size;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasEmbedClient.class), "canvasId", "getCanvasId()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasEmbedClient.class), "canvasContext", "getCanvasContext()Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;"))};
    private final Lazy b;
    private boolean c;
    private final Lazy d;
    private Surface e;
    private final Lazy f;
    private final Lazy g;
    private Canvas h;
    private final Lazy i;
    private final Lazy j;
    private final PageCore k;
    private final Map<String, String> l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$a */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$b */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    static final class b extends Lambda implements Function0<WebCanvasContext2D> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final WebCanvasContext2D invoke() {
            return new WebCanvasContext2D(CanvasEmbedClient.this);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$c */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    static final class c extends Lambda implements Function0<String> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return CanvasEmbedClient.this.e().optString("canvasId");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$d */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    static final class d extends Lambda implements Function0<FinCanvasManager> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCanvasManager invoke() {
            return FinCanvasManager.f.a((Activity) com.finogeeks.lib.applet.modules.ext.c.a(CanvasEmbedClient.this.getF()));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$e */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    static final class e extends Lambda implements Function0<h0> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final h0 invoke() {
            JSONObject jSONObjectOptJSONObject = CanvasEmbedClient.this.e().optJSONObject("position");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            return new h0((float) jSONObjectOptJSONObject.optDouble("width", 0.0d), (float) jSONObjectOptJSONObject.optDouble("height", 0.0d));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$f */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PageCore pageCore = CanvasEmbedClient.this.k;
            EmbeddedManager.b bVar = EmbeddedManager.i;
            String canvasId = CanvasEmbedClient.this.getG();
            Intrinsics.checkExpressionValueIsNotNull(canvasId, "canvasId");
            PageCore.a(pageCore, bVar.b(canvasId), new JSONObject().put("errMsg", "insertCanvas:ok").toString(), null, null, 12, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$g */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    static final class g extends Lambda implements Function0<JSONObject> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final JSONObject invoke() {
            Object obj = CanvasEmbedClient.this.l.get("data");
            if (obj == null) {
                obj = "";
            }
            return new JSONObject((String) obj);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.d.a$h */
    /* JADX INFO: compiled from: CanvasEmbedClient.kt */
    static final class h extends Lambda implements Function0<g0> {
        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final g0 invoke() {
            return new g0(s.a(CanvasEmbedClient.this.getI().c(), CanvasEmbedClient.this.getF()), s.a(CanvasEmbedClient.this.getI().b(), CanvasEmbedClient.this.getF()));
        }
    }

    static {
        new a(null);
    }

    public CanvasEmbedClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.k = pageCore;
        this.l = params;
        this.b = LazyKt.lazy(new g());
        this.c = true;
        this.d = LazyKt.lazy(new d());
        this.f = LazyKt.lazy(new e());
        this.g = LazyKt.lazy(new h());
        this.i = LazyKt.lazy(new c());
        this.j = LazyKt.lazy(new b());
    }

    private final FinCanvasManager d() {
        Lazy lazy = this.d;
        KProperty kProperty = m[1];
        return (FinCanvasManager) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject e() {
        Lazy lazy = this.b;
        KProperty kProperty = m[0];
        return (JSONObject) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getAndroidCanvas */
    public Canvas getC() {
        Surface surface = this.e;
        if (surface == null) {
            throw new IllegalArgumentException("call androidCanvas before onSurfaceCreated or after onSurfaceDestroyed");
        }
        if (this.h == null) {
            if (surface == null) {
                Intrinsics.throwNpe();
            }
            Canvas canvasLockCanvas = surface.lockCanvas(null);
            this.h = canvasLockCanvas;
            if (canvasLockCanvas != null) {
                canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            }
            Canvas canvas = this.h;
            if (canvas != null) {
                canvas.scale(getDensityX(), getDensityY());
            }
        }
        Canvas canvas2 = this.h;
        if (canvas2 == null) {
            Intrinsics.throwNpe();
        }
        return canvas2;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getAndroidContext */
    public Context getF() {
        Context context = this.k.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "pageCore.context");
        return context;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getCanvasContext */
    public WebCanvasContext2D getD() {
        Lazy lazy = this.j;
        KProperty kProperty = m[5];
        return (WebCanvasContext2D) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getCanvasId */
    public String getG() {
        Lazy lazy = this.i;
        KProperty kProperty = m[4];
        return (String) lazy.getValue();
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
    public a1 getI() {
        Lazy lazy = this.f;
        KProperty kProperty = m[2];
        return (a1) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getPhysicalSize */
    public z0 getH() {
        Lazy lazy = this.g;
        KProperty kProperty = m[3];
        return (z0) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public int getScreenType() {
        return 0;
    }

    public void onActive() {
    }

    public void onDeactive() {
    }

    public void onDestroy() {
    }

    public void onRectChanged(Rect rect) {
        if (rect != null) {
            int iA = s.a(Integer.valueOf(rect.width()), getF());
            int iA2 = s.a(Integer.valueOf(rect.height()), getF());
            if (iA == getH().c().intValue() && iA2 == getH().b().intValue()) {
                return;
            }
            a(iA, iA2);
            getD().j();
        }
    }

    public void onRequestRedraw() {
    }

    public void onSurfaceCreated(Surface surface) {
        this.e = surface;
        d().a(this);
        f1.a().post(new f());
    }

    public void onSurfaceDestroyed(Surface p0) {
        d().b(this);
        this.e = null;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        return false;
    }

    public void onVisibilityChanged(boolean p0) {
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: a */
    public boolean getE() {
        Surface surface = this.e;
        return Intrinsics.areEqual((Object) (surface != null ? Boolean.valueOf(surface.isValid()) : null), (Object) true);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public void b() {
        Canvas canvas = this.h;
        if (canvas != null) {
            Surface surface = this.e;
            if (surface != null) {
                surface.unlockCanvasAndPost(canvas);
            }
            this.h = null;
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getC() {
        return this.c;
    }

    public void a(int i, int i2) {
        float densityX = getDensityX();
        float densityY = getDensityY();
        z0 h2 = getH();
        if (h2 != null) {
            ((g0) h2).a(i, i2);
            if (getC()) {
                a1 i3 = getI();
                if (i3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.utils.MutableSizeF");
                }
                ((h0) i3).a(i / densityX, i2 / densityY);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.utils.MutableSize");
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public void a(float f2, float f3) {
        a1 i = getI();
        if (i != null) {
            ((h0) i).a(f2, f3);
            this.c = false;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.utils.MutableSizeF");
    }
}
