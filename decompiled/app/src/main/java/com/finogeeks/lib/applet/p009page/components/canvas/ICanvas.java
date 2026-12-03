package com.finogeeks.lib.applet.p009page.components.canvas;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.JavascriptInterface;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: ICanvas.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\u001a\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H'J\b\u0010\u0015\u001a\u00020\u0007H&J\b\u0010\u0016\u001a\u00020\u0007H&J\b\u0010\u0017\u001a\u00020\u0018H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "", "canvasId", "", "getCanvasId", "()Ljava/lang/String;", "pixelRatioX", "", "getPixelRatioX", "()F", "pixelRatioY", "getPixelRatioY", "getBitmap", "Landroid/graphics/Bitmap;", "getCanvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext;", "getContext", "Landroid/content/Context;", "type", "options", "Lorg/json/JSONObject;", "getHeightDp", "getWidthDp", "renderer", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ICanvas {

    /* JADX INFO: compiled from: ICanvas.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        public static float getPixelRatioX(ICanvas iCanvas) {
            return ContextKt.getDensity(iCanvas.getContext());
        }

        public static float getPixelRatioY(ICanvas iCanvas) {
            return ContextKt.getDensity(iCanvas.getContext());
        }
    }

    Bitmap getBitmap();

    ICanvasContext getCanvasContext();

    String getCanvasId();

    Context getContext();

    @JavascriptInterface
    ICanvasContext getContext(String type, JSONObject options);

    float getHeightDp();

    float getPixelRatioX();

    float getPixelRatioY();

    float getWidthDp();

    void renderer();
}
