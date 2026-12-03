package com.finogeeks.lib.applet.canvas.offscreen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.finogeeks.lib.applet.canvas._2d.ICanvas2D;
import com.finogeeks.lib.applet.canvas._2d.ICanvasOffscreen2D;
import com.finogeeks.lib.applet.canvas.context.WebCanvasContextOffscreen2D;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.utils.a1;
import com.finogeeks.lib.applet.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.f.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OffscreenCanvas2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001DB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0004\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\"\u001a\n !*\u0004\u0018\u00010 0 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010*\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u00103R\u001a\u00105\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u00109\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010\u0011R\u001a\u0010;\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b;\u0010:\u001a\u0004\b;\u0010\u0011R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u00103¨\u0006E"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/offscreen/OffscreenCanvas2D;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvasOffscreen2D;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "canvas", "<init>", "(Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;)V", "Landroid/content/Context;", "androidContext", "", "canvasId", "Lcom/finogeeks/lib/applet/utils/Size;", "physicalSize", "Lcom/finogeeks/lib/applet/utils/SizeF;", "logicSize", "(Landroid/content/Context;Ljava/lang/String;Lcom/finogeeks/lib/applet/utils/Size;Lcom/finogeeks/lib/applet/utils/SizeF;)V", "", "isRecycled", "()Z", "", "recycle", "()V", "render", "", "logicWidth", "logicHeight", "setLogicSize", "(FF)V", "", "physicalWidth", "physicalHeight", "setPhysicalSize", "(II)V", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "getScreenType", "()I", "screenType", "Landroid/graphics/Canvas;", "androidCanvas", "Landroid/graphics/Canvas;", "getAndroidCanvas", "()Landroid/graphics/Canvas;", "Landroid/content/Context;", "getAndroidContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getCanvasId", "()Ljava/lang/String;", "Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "canvasContext", "Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "getCanvasContext", "()Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "isAlive", "Z", "isLogicSizeFollowPhysicalSize", "Lcom/finogeeks/lib/applet/utils/SizeF;", "getLogicSize", "()Lcom/finogeeks/lib/applet/utils/SizeF;", "Lcom/finogeeks/lib/applet/utils/Size;", "getPhysicalSize", "()Lcom/finogeeks/lib/applet/utils/Size;", "getType", "type", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class OffscreenCanvas2D implements ICanvasOffscreen2D {
    private final Bitmap b;
    private final Canvas c;
    private final com.finogeeks.lib.applet.canvas.context.a d;
    private final boolean e;
    private final Context f;
    private final String g;
    private final z0 h;
    private final a1 i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.f.a$a */
    /* JADX INFO: compiled from: OffscreenCanvas2D.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public OffscreenCanvas2D(Context androidContext, String canvasId, z0 physicalSize, a1 logicSize) {
        Intrinsics.checkParameterIsNotNull(androidContext, "androidContext");
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        Intrinsics.checkParameterIsNotNull(physicalSize, "physicalSize");
        Intrinsics.checkParameterIsNotNull(logicSize, "logicSize");
        this.f = androidContext;
        this.g = canvasId;
        this.h = physicalSize;
        this.i = logicSize;
        this.b = Bitmap.createBitmap(getH().c().intValue(), getH().b().intValue(), Bitmap.Config.ARGB_8888);
        this.c = new Canvas(getB());
        this.d = new WebCanvasContextOffscreen2D(this);
        this.e = true;
        getC().scale(getDensityX(), getDensityY());
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public void a(float f, float f2) {
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getE() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public void b() {
    }

    public void c() {
        getB().recycle();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getAndroidCanvas, reason: from getter */
    public Canvas getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getAndroidContext, reason: from getter */
    public Context getF() {
        return this.f;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvasOffscreen2D
    /* JADX INFO: renamed from: getBitmap, reason: from getter */
    public Bitmap getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getCanvasContext, reason: from getter */
    public com.finogeeks.lib.applet.canvas.context.a getD() {
        return this.d;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getCanvasId, reason: from getter */
    public String getG() {
        return this.g;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public float getDensityX() {
        return ICanvasOffscreen2D.a.a(this);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public float getDensityY() {
        return ICanvasOffscreen2D.a.b(this);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getLogicSize, reason: from getter */
    public a1 getI() {
        return this.i;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    /* JADX INFO: renamed from: getPhysicalSize, reason: from getter */
    public z0 getH() {
        return this.h;
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.ICanvas2D
    public int getScreenType() {
        return 1;
    }

    public /* synthetic */ OffscreenCanvas2D(Context context, String str, z0 z0Var, a1 a1Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, z0Var, (i & 8) != 0 ? new a1(s.c(z0Var.c(), context), s.c(z0Var.b(), context)) : a1Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OffscreenCanvas2D(ICanvas2D canvas) {
        this(canvas.getF(), canvas.getG() + "-offscreen", canvas.getH(), canvas.getI());
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
    }
}
