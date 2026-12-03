package com.finogeeks.lib.applet.p009page.components.canvas.offscreen;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvas;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: OffScreenCanvasV8.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0001(B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u0010'\u001a\u00020!2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasV8;", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "canvasId", "", q2.b, "Landroid/app/Activity;", "(Ljava/lang/String;Landroid/app/Activity;)V", "canvas", "Landroid/graphics/Canvas;", "getCanvas$finapplet_release", "()Landroid/graphics/Canvas;", "getCanvasId", "()Ljava/lang/String;", "drawingBitmap", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "pixelRatioX", "", "getPixelRatioX", "()F", "pixelRatioY", "getPixelRatioY", "getBitmap", "getCanvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext;", "getContext", "Landroid/content/Context;", "type", "options", "Lorg/json/JSONObject;", "getHeightDp", "getWidthDp", "renderer", "", "resize", "width", "", "height", "setHeight", "setWidth", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class OffScreenCanvasV8 implements ICanvas {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "OffScreenCanvasV8";
    private final Activity activity;
    private final Canvas canvas;
    private final String canvasId;
    private Bitmap drawingBitmap;

    /* JADX INFO: compiled from: OffScreenCanvasV8.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasV8$Companion;", "", "()V", "TAG", "", "parseToInt", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        private final int parseToInt(Object obj) {
            String value;
            if (obj instanceof String) {
                MatchResult matchResultFind$default = Regex.find$default(new Regex("\\d+"), (CharSequence) obj, 0, 2, null);
                if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null) {
                    return 0;
                }
                return Integer.parseInt(value);
            }
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            throw new IllegalArgumentException("can not parseNumber, unsupported type " + obj.getClass().getName());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public OffScreenCanvasV8(String canvasId, Activity activity) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.canvasId = canvasId;
        this.activity = activity;
        Resources resources = activity.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
        int i = resources.getDisplayMetrics().widthPixels;
        Resources resources2 = activity.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources2, "activity.resources");
        this.drawingBitmap = Bitmap.createBitmap(i, resources2.getDisplayMetrics().heightPixels, Bitmap.Config.ARGB_8888);
        this.canvas = new Canvas(this.drawingBitmap);
    }

    private final void resize(int width, int height) {
        if (width == this.canvas.getWidth() && height == this.canvas.getHeight()) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.canvas.setBitmap(bitmapCreateBitmap);
        this.drawingBitmap.recycle();
        this.drawingBitmap = bitmapCreateBitmap;
    }

    private final void setHeight(int height) {
        if (height <= 0) {
            return;
        }
        resize(this.canvas.getWidth(), height);
    }

    private final void setWidth(int width) {
        if (width <= 0) {
            return;
        }
        resize(width, this.canvas.getHeight());
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public Bitmap getBitmap() {
        Bitmap drawingBitmap = this.drawingBitmap;
        Intrinsics.checkExpressionValueIsNotNull(drawingBitmap, "drawingBitmap");
        return drawingBitmap;
    }

    /* JADX INFO: renamed from: getCanvas$finapplet_release, reason: from getter */
    public final Canvas getCanvas() {
        return this.canvas;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public ICanvasContext getCanvasContext() {
        return new OffScreenCanvasContextV8(this);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public String getCanvasId() {
        return this.canvasId;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public Context getContext() {
        return this.activity;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getHeightDp() {
        throw new NotImplementedError("An operation is not implemented: Not supported yet");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getPixelRatioX() {
        throw new NotImplementedError("An operation is not implemented: Not supported yet");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getPixelRatioY() {
        throw new NotImplementedError("An operation is not implemented: Not supported yet");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getWidthDp() {
        throw new NotImplementedError("An operation is not implemented: Not supported yet");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public void renderer() {
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public ICanvasContext getContext(String type, JSONObject options) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return getCanvasContext();
    }
}
