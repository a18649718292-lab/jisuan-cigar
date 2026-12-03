package com.finogeeks.lib.applet.canvas._2d;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ICanvasOffscreen2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/ICanvasOffscreen2D;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "isRecycled", "", "recycle", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ICanvasOffscreen2D extends ICanvas2D {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.b$a */
    /* JADX INFO: compiled from: ICanvasOffscreen2D.kt */
    public static final class a {
        public static float a(ICanvasOffscreen2D iCanvasOffscreen2D) {
            return ICanvas2D.b.a(iCanvasOffscreen2D);
        }

        public static float b(ICanvasOffscreen2D iCanvasOffscreen2D) {
            return ICanvas2D.b.b(iCanvasOffscreen2D);
        }
    }

    Bitmap getBitmap();
}
