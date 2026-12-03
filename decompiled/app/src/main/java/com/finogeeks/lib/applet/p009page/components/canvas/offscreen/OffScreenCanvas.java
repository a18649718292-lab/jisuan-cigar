package com.finogeeks.lib.applet.p009page.components.canvas.offscreen;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvas;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext;
import com.finogeeks.lib.applet.p009page.components.canvas._2d._CanvasKt;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.f;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: OffScreenCanvas.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0002 !B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00060\u00060\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvas;", "Landroid/graphics/Canvas;", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "canvasId", "", f.X, "Landroid/content/Context;", "width", "", "height", "(Ljava/lang/String;Landroid/content/Context;II)V", "canvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasContext;", "getCanvasId", "()Ljava/lang/String;", "contextRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "drawingBitmap", "Landroid/graphics/Bitmap;", "getBitmap", "getCanvasContext", "getContext", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext;", "type", "options", "Lorg/json/JSONObject;", "getHeightDp", "", "getWidthDp", "renderer", "", "Companion", "OffScreenDebugger", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class OffScreenCanvas extends Canvas implements ICanvas {
    private static final String TAG = "OffScreenCanvas";
    private final OffScreenCanvasContext canvasContext;
    private final String canvasId;
    private final WeakReference<Context> contextRef;
    private final Bitmap drawingBitmap;

    /* JADX INFO: compiled from: OffScreenCanvas.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvas$OffScreenDebugger;", "", "()V", "DISPLAY_VIEW_TAG", "", "isActive", "", "()Z", "isDebuggable", "display", "", f.X, "Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasContext;", "getDisplayView", "Landroid/widget/ImageView;", q2.b, "Landroid/app/Activity;", "install", "isInstalled", "setDebuggable", "debuggable", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    private static final class OffScreenDebugger {
        private static final String DISPLAY_VIEW_TAG = "FIN_OFFSCREEN_CANVAS_DISPLAY_TAG";
        public static final OffScreenDebugger INSTANCE = new OffScreenDebugger();
        private static boolean isDebuggable;

        private OffScreenDebugger() {
        }

        private final ImageView getDisplayView(Activity activity) {
            Window window = activity.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            return (ImageView) window.getDecorView().findViewWithTag(DISPLAY_VIEW_TAG);
        }

        private final boolean isActive() {
            return false;
        }

        private final boolean isInstalled(Activity activity) {
            return getDisplayView(activity) != null;
        }

        public final void display(OffScreenCanvasContext context) {
            ImageView displayView;
            Intrinsics.checkParameterIsNotNull(context, "context");
            if (isActive()) {
                Context context2 = context.getContext();
                if (context2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                Activity activity = (Activity) context2;
                if (isInstalled(activity) && (displayView = getDisplayView(activity)) != null) {
                    ICanvas iCanvas = context.getICanvas();
                    if (iCanvas == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.components.canvas.offscreen.OffScreenCanvas");
                    }
                    displayView.setImageBitmap(((OffScreenCanvas) iCanvas).drawingBitmap);
                }
            }
        }

        public final void install(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            if (isActive() && !isInstalled(activity)) {
                ImageView imageView = new ImageView(activity);
                imageView.setTag(DISPLAY_VIEW_TAG);
                GradientDrawable gradientDrawable = new GradientDrawable();
                Context context = imageView.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                int iA = s.a((Number) 1, context);
                Context context2 = imageView.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                float fA = s.a((Number) 4, context2);
                Context context3 = imageView.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                gradientDrawable.setStroke(iA, -3355444, fA, s.a((Number) 2, context3));
                imageView.setBackground(gradientDrawable);
                Window window = activity.getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
                View decorView = window.getDecorView();
                if (decorView == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout");
                }
                ((FrameLayout) decorView).addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }

        public final void setDebuggable(boolean debuggable) {
            isDebuggable = debuggable;
        }
    }

    public OffScreenCanvas(String canvasId, Context context, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.canvasId = canvasId;
        this.contextRef = new WeakReference<>(context);
        this.canvasContext = new OffScreenCanvasContext(this);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.drawingBitmap = bitmapCreateBitmap;
        setBitmap(bitmapCreateBitmap);
        OffScreenDebugger.INSTANCE.setDebuggable(false);
        OffScreenDebugger.INSTANCE.install((Activity) context);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public Bitmap getBitmap() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.drawingBitmap);
        Intrinsics.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Bitmap.createBitmap(drawingBitmap)");
        return bitmapCreateBitmap;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public String getCanvasId() {
        return this.canvasId;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public Context getContext() {
        Context context = this.contextRef.get();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Do not use a destroyed Canvas");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getHeightDp() {
        float height = getHeight();
        Context context = this.contextRef.get();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "contextRef.get()!!");
        return height / ContextKt.getDensity(context);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getPixelRatioX() {
        return ICanvas.DefaultImpls.getPixelRatioX(this);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getPixelRatioY() {
        return ICanvas.DefaultImpls.getPixelRatioY(this);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getWidthDp() {
        float width = getWidth();
        Context context = this.contextRef.get();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "contextRef.get()!!");
        return width / ContextKt.getDensity(context);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public void renderer() {
        _CanvasKt.clear(this);
        this.canvasContext.onDraw(this);
        OffScreenDebugger.INSTANCE.display(getCanvasContext());
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public OffScreenCanvasContext getCanvasContext() {
        return this.canvasContext;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public ICanvasContext getContext(String type, JSONObject options) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return this.canvasContext;
    }
}
