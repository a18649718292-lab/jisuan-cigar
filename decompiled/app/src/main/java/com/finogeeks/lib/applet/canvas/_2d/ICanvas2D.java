package com.finogeeks.lib.applet.canvas._2d;

import android.content.Context;
import android.graphics.Canvas;
import com.finogeeks.lib.applet.utils.a1;
import com.finogeeks.lib.applet.utils.z0;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ICanvas2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u00017J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010)R\u0014\u00100\u001a\u00020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0011¨\u00068"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "", "", "render", "()V", "", "logicWidth", "logicHeight", "setLogicSize", "(FF)V", "", "physicalWidth", "physicalHeight", "setPhysicalSize", "(II)V", "", "getCanvasId", "()Ljava/lang/String;", "canvasId", "getScreenType", "()I", "screenType", "Landroid/graphics/Canvas;", "getAndroidCanvas", "()Landroid/graphics/Canvas;", "androidCanvas", "getDensityX", "()F", "densityX", "getDensityY", "densityY", "Landroid/content/Context;", "getAndroidContext", "()Landroid/content/Context;", "androidContext", "Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "getCanvasContext", "()Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "canvasContext", "", "isAlive", "()Z", "isLogicSizeFollowPhysicalSize", "isOffScreen", "isOnScreen", "Lcom/finogeeks/lib/applet/utils/SizeF;", "getLogicSize", "()Lcom/finogeeks/lib/applet/utils/SizeF;", "logicSize", "Lcom/finogeeks/lib/applet/utils/Size;", "getPhysicalSize", "()Lcom/finogeeks/lib/applet/utils/Size;", "physicalSize", "getType", "type", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface ICanvas2D {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.a$a */
    /* JADX INFO: compiled from: ICanvas2D.kt */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.a$b */
    /* JADX INFO: compiled from: ICanvas2D.kt */
    public static final class b {
        public static float a(ICanvas2D iCanvas2D) {
            return iCanvas2D.getPhysicalSize().c().intValue() / iCanvas2D.getLogicSize().c().floatValue();
        }

        public static float b(ICanvas2D iCanvas2D) {
            return iCanvas2D.getPhysicalSize().b().intValue() / iCanvas2D.getLogicSize().b().floatValue();
        }
    }

    static {
        a aVar = a.a;
    }

    void a(float f, float f2);

    boolean a();

    void b();

    Canvas getAndroidCanvas();

    Context getAndroidContext();

    com.finogeeks.lib.applet.canvas.context.a getCanvasContext();

    String getCanvasId();

    float getDensityX();

    float getDensityY();

    a1 getLogicSize();

    z0 getPhysicalSize();

    int getScreenType();
}
