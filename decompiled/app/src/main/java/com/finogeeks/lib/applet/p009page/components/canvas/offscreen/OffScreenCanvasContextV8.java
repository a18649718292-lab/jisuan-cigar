package com.finogeeks.lib.applet.p009page.components.canvas.offscreen;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Object;
import com.finogeeks.lib.applet.g.webgl.b;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffScreenCanvasContextV8.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\u00020\u0001:\u0001<B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!H\u0007J\u0010\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020&H\u0002J+\u0010'\u001a\u00020\u001f2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u001f0)H\u0002J(\u0010,\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!H\u0007J!\u0010-\u001a\u00020\u001f2\u0012\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u0002000/\"\u000200H\u0007¢\u0006\u0002\u00101J\b\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0006H\u0007J+\u0010:\u001a\u00020\u001f2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u001f0)H\u0002J!\u0010;\u001a\u00020\u001f2\u0012\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u0002000/\"\u000200H\u0007¢\u0006\u0002\u00101R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\u00020\u0010*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u00020\u0010*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006="}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasContextV8;", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext;", "iCanvas", "Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasV8;", "(Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasV8;)V", "baseline", "", "canvasType", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext$Type;", "getCanvasType", "()Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext$Type;", f.X, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "fillStyle", "", "getICanvas", "()Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasV8;", "paint", "Landroid/graphics/Paint;", "strokeStyle", "v8", "Lcom/eclipsesource/v8/V8;", "pixelsX", "", "getPixelsX", "(Ljava/lang/Number;)I", "pixelsY", "getPixelsY", "clearRect", "", "x", "", "y", "width", "height", "computeRealY", "", "fill", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "fillRect", "fillText", "args", "", "", "([Ljava/lang/Object;)V", "getContextAttributes", "Lcom/finogeeks/lib/applet/game/webgl/WebGLContextAttributes;", "initV8Runtime", "isContextLost", "", "measureText", "Lcom/eclipsesource/v8/V8Object;", "text", "stroke", "strokeText", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class OffScreenCanvasContextV8 implements ICanvasContext {
    private static final String TAG = "OffScreenCanvasContextV8";
    private String baseline;
    private int fillStyle;
    private final OffScreenCanvasV8 iCanvas;
    private final Paint paint;
    private int strokeStyle;
    private V8 v8;

    public OffScreenCanvasContextV8(OffScreenCanvasV8 iCanvas) {
        Intrinsics.checkParameterIsNotNull(iCanvas, "iCanvas");
        this.iCanvas = iCanvas;
        Paint paint = new Paint();
        paint.setTypeface(Typeface.SANS_SERIF);
        paint.setTextSize(10 * ContextKt.getDensity(getContext()));
        this.paint = paint;
        this.fillStyle = paint.getColor();
        this.strokeStyle = paint.getColor();
        this.baseline = "alphabetic";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    public final float computeRealY(float y) {
        float f;
        switch (this.baseline) {
            case "bottom":
                f = this.paint.getFontMetrics().descent;
                break;
            case "middle":
                f = (this.paint.getFontMetrics().ascent + this.paint.getFontMetrics().descent) / 2;
                break;
            case "top":
                f = this.paint.getFontMetrics().ascent;
                break;
            case "ideographic":
                f = this.paint.getFontMetrics().bottom;
                break;
            case "hanging":
                f = this.paint.getFontMetrics().top;
                break;
            default:
                f = 0.0f;
                break;
        }
        return y - f;
    }

    private final void fill(Function1<? super Paint, Unit> block) {
        this.paint.setColor(this.fillStyle);
        this.paint.setStyle(Paint.Style.FILL);
        block.invoke(this.paint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPixelsX(Number number) {
        return (int) (getICanvas().getPixelRatioX() * number.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPixelsY(Number number) {
        return (int) (getICanvas().getPixelRatioY() * number.floatValue());
    }

    private final void stroke(Function1<? super Paint, Unit> block) {
        this.paint.setColor(this.strokeStyle);
        this.paint.setStyle(Paint.Style.STROKE);
        block.invoke(this.paint);
    }

    public final void clearRect(double x, double y, double width, double height) {
        Canvas canvas$finapplet_release = getICanvas().getCanvas();
        canvas$finapplet_release.save();
        canvas$finapplet_release.clipRect(getPixelsX(Double.valueOf(x)), getPixelsY(Double.valueOf(y)), getPixelsX(Double.valueOf(width)), getPixelsY(Double.valueOf(height)));
        canvas$finapplet_release.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas$finapplet_release.restore();
    }

    public final void fillRect(final double x, final double y, final double width, final double height) {
        fill(new Function1<Paint, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas.offscreen.OffScreenCanvasContextV8.fillRect.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Paint paint) {
                invoke2(paint);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Paint it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                OffScreenCanvasContextV8.this.getICanvas().getCanvas().drawRect(OffScreenCanvasContextV8.this.getPixelsX(Double.valueOf(x)), OffScreenCanvasContextV8.this.getPixelsY(Double.valueOf(y)), OffScreenCanvasContextV8.this.getPixelsX(Double.valueOf(x + width)), OffScreenCanvasContextV8.this.getPixelsY(Double.valueOf(y + height)), it);
            }
        });
    }

    public final void fillText(Object... args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        final String string = args[0].toString();
        final int pixelsX = getPixelsX(Float.valueOf(Float.parseFloat(args[1].toString())));
        final int pixelsY = getPixelsY(Float.valueOf(Float.parseFloat(args[2].toString())));
        fill(new Function1<Paint, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas.offscreen.OffScreenCanvasContextV8.fillText.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Paint paint) {
                invoke2(paint);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Paint it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                OffScreenCanvasContextV8.this.getICanvas().getCanvas().drawText(string, pixelsX, OffScreenCanvasContextV8.this.computeRealY(pixelsY), it);
            }
        });
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext
    public ICanvasContext.Type getCanvasType() {
        return ICanvasContext.Type.TWO_D;
    }

    public final Context getContext() {
        return getICanvas().getContext();
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext
    public void initV8Runtime(V8 v8) {
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        this.v8 = v8;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext
    public boolean isContextLost() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext
    public boolean isV8RuntimeInitialized() {
        return ICanvasContext.DefaultImpls.isV8RuntimeInitialized(this);
    }

    public final V8Object measureText(String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        float fMeasureText = this.paint.measureText(text) / getICanvas().getPixelRatioX();
        V8 v8 = this.v8;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        V8Object v8Object = new V8Object(v8);
        v8Object.add("width", fMeasureText);
        v8Object.add("fontBoundingBoxAscent", ((double) Math.abs(this.paint.getFontMetrics().top)) / ((double) getICanvas().getPixelRatioX()));
        v8Object.add("fontBoundingBoxDescent", ((double) Math.abs(this.paint.getFontMetrics().bottom)) / ((double) getICanvas().getPixelRatioX()));
        v8Object.add("actualBoundingBoxAscent", ((double) Math.abs(this.paint.getFontMetrics().ascent)) / ((double) getICanvas().getPixelRatioX()));
        v8Object.add("actualBoundingBoxDescent", ((double) Math.abs(this.paint.getFontMetrics().descent)) / ((double) getICanvas().getPixelRatioX()));
        return v8Object;
    }

    public final void strokeText(Object... args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        final String string = args[0].toString();
        final int pixelsX = getPixelsX(Float.valueOf(Float.parseFloat(args[1].toString())));
        final int pixelsY = getPixelsY(Float.valueOf(Float.parseFloat(args[2].toString())));
        stroke(new Function1<Paint, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas.offscreen.OffScreenCanvasContextV8.strokeText.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Paint paint) {
                invoke2(paint);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Paint it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                OffScreenCanvasContextV8.this.getICanvas().getCanvas().drawText(string, pixelsX, OffScreenCanvasContextV8.this.computeRealY(pixelsY), it);
            }
        });
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext
    public b getContextAttributes() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext
    public OffScreenCanvasV8 getICanvas() {
        return this.iCanvas;
    }
}
