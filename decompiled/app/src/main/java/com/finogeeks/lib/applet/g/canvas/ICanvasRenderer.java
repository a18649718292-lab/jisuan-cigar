package com.finogeeks.lib.applet.g.canvas;

import android.graphics.Bitmap;
import android.view.SurfaceHolder;
import com.finogeeks.lib.applet.g.canvas.executor.RenderExecutor;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ICanvasRenderer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001\u0015J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/game/canvas/ICanvasRenderer;", "", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "", "onRequestRender", "()V", "Landroid/view/SurfaceHolder;", "holder", "", "format", "width", "height", "Lcom/finogeeks/lib/applet/game/canvas/executor/RenderExecutor;", "executor", "onSurfaceChanged", "(Landroid/view/SurfaceHolder;IIILcom/finogeeks/lib/applet/game/canvas/executor/RenderExecutor;)V", "onSurfaceCreated", "(Landroid/view/SurfaceHolder;Lcom/finogeeks/lib/applet/game/canvas/executor/RenderExecutor;)V", "onSurfaceDestroyed", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface ICanvasRenderer {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.c$a */
    /* JADX INFO: compiled from: ICanvasRenderer.kt */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }
    }

    static {
        a aVar = a.a;
    }

    void a();

    void a(SurfaceHolder surfaceHolder, int i, int i2, int i3, RenderExecutor renderExecutor);

    void a(SurfaceHolder surfaceHolder, RenderExecutor renderExecutor);

    void b(SurfaceHolder surfaceHolder, RenderExecutor renderExecutor);

    Bitmap getBitmap();
}
