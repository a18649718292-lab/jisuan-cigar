package com.finogeeks.lib.applet.p009page.components.canvas._2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.c;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvas;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Canvas2DView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00019B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0016J\b\u0010\u000e\u001a\u00020(H\u0016J\u001a\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00112\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\u0015H\u0016J\b\u0010.\u001a\u00020\u0015H\u0016J\u0012\u0010/\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u0018\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\nH\u0014J(\u00103\u001a\u00020#2\u0006\u00104\u001a\u00020\n2\u0006\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\n2\u0006\u00107\u001a\u00020\nH\u0014J\b\u00108\u001a\u00020#H\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DView;", "Landroid/view/View;", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "canvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "getCanvasContext", "()Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "canvasId", "", "getCanvasId", "()Ljava/lang/String;", "debugPadding", "", "debugPaint", "Landroid/graphics/Paint;", "debugRectF", "Landroid/graphics/RectF;", "textBC", "textLB", "textLC", "textLT", "textRB", "textRC", "textRT", "textTC", "drawDebugLines", "", "canvas", "Landroid/graphics/Canvas;", "getBitmap", "Landroid/graphics/Bitmap;", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext;", "getContext", "type", "options", "Lorg/json/JSONObject;", "getHeightDp", "getWidthDp", "onDraw", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", "w", bt.aE, "oldw", "oldh", "renderer", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class Canvas2DView extends View implements ICanvas {
    private static final String TAG = "Canvas2DView";
    private HashMap _$_findViewCache;
    private final Canvas2DContext canvasContext;
    private final float debugPadding;
    private final Paint debugPaint;
    private final RectF debugRectF;
    private String textBC;
    private String textLB;
    private String textLC;
    private String textLT;
    private String textRB;
    private String textRC;
    private String textRT;
    private String textTC;

    public Canvas2DView(Context context) {
        super(context);
        this.canvasContext = new Canvas2DContext(this);
        this.debugRectF = new RectF();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-3355444);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(ContextKt.dp2pixels(getContext(), 1));
        paint.setTextSize(ContextKt.dp2pixels(getContext(), 8));
        paint.setPathEffect(new DashPathEffect(new float[]{ContextKt.dp2pixels(getContext(), 4), ContextKt.dp2pixels(getContext(), 4)}, 0.0f));
        this.debugPaint = paint;
        this.debugPadding = ContextKt.dp2pixels(getContext(), 8);
        this.textLT = "";
        this.textRT = "";
        this.textRB = "";
        this.textLB = "";
        this.textLC = "";
        this.textTC = "";
        this.textRC = "";
        this.textBC = "";
        setLayerType(2, null);
    }

    private final void drawDebugLines(Canvas canvas) {
        this.debugPaint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(this.debugRectF, this.debugPaint);
        float fCenterX = this.debugRectF.centerX();
        RectF rectF = this.debugRectF;
        canvas.drawLine(fCenterX, rectF.top, rectF.centerX(), this.debugRectF.bottom, this.debugPaint);
        RectF rectF2 = this.debugRectF;
        float f = rectF2.left;
        float fCenterY = rectF2.centerY();
        RectF rectF3 = this.debugRectF;
        canvas.drawLine(f, fCenterY, rectF3.right, rectF3.centerY(), this.debugPaint);
        this.debugPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        String str = this.textLT;
        RectF rectF4 = this.debugRectF;
        canvas.drawText(str, rectF4.left + this.debugPadding, rectF4.top + this.debugPaint.getTextSize() + this.debugPadding, this.debugPaint);
        String str2 = this.textRT;
        canvas.drawText(str2, (this.debugRectF.right - this.debugPaint.measureText(str2)) - this.debugPadding, this.debugRectF.top + this.debugPaint.getTextSize() + this.debugPadding, this.debugPaint);
        String str3 = this.textLB;
        RectF rectF5 = this.debugRectF;
        float f2 = rectF5.left;
        float f3 = this.debugPadding;
        canvas.drawText(str3, f2 + f3, rectF5.bottom - f3, this.debugPaint);
        String str4 = this.textRB;
        float fMeasureText = this.debugRectF.right - this.debugPaint.measureText(str4);
        float f4 = this.debugPadding;
        canvas.drawText(str4, fMeasureText - f4, this.debugRectF.bottom - f4, this.debugPaint);
        String str5 = this.textLC;
        RectF rectF6 = this.debugRectF;
        canvas.drawText(str5, rectF6.left + this.debugPadding, rectF6.centerY() + this.debugPaint.getTextSize() + this.debugPadding, this.debugPaint);
        canvas.drawText(this.textTC, this.debugRectF.centerX() + this.debugPadding, this.debugRectF.top + this.debugPaint.getTextSize() + this.debugPadding, this.debugPaint);
        String str6 = this.textRC;
        canvas.drawText(str6, (this.debugRectF.right - this.debugPaint.measureText(str6)) - this.debugPadding, this.debugRectF.centerY() + this.debugPaint.getTextSize() + this.debugPadding, this.debugPaint);
        String str7 = this.textBC;
        float fCenterX2 = this.debugRectF.centerX();
        float f5 = this.debugPadding;
        canvas.drawText(str7, fCenterX2 + f5, this.debugRectF.bottom - f5, this.debugPaint);
        String canvasId = getCanvasId();
        int iMax = Math.max(getCanvasId().length() - 10, 0);
        if (canvasId == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = canvasId.substring(iMax);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        canvas.drawText(strSubstring, 0.0f, 20.0f, this.debugPaint);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public Bitmap getBitmap() {
        Bitmap canvasBmp = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(canvasBmp));
        Intrinsics.checkExpressionValueIsNotNull(canvasBmp, "canvasBmp");
        return canvasBmp;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public final Canvas2DContext getCanvasContext() {
        return this.canvasContext;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public String getCanvasId() {
        String string;
        Object tag = getTag();
        return (tag == null || (string = tag.toString()) == null) ? "default" : string;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public ICanvasContext getContext(String type, JSONObject options) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return this.canvasContext;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public float getHeightDp() {
        return getHeight() / ContextKt.getDensity(getContext());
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
        return getWidth() / ContextKt.getDensity(getContext());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas != null) {
            this.canvasContext.onDraw(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.canvasContext.onSizeChanged(w, h);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public void renderer() {
        if (c.a()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas.ICanvas
    public ICanvasContext getCanvasContext() {
        return this.canvasContext;
    }

    public Canvas2DView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.canvasContext = new Canvas2DContext(this);
        this.debugRectF = new RectF();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-3355444);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(ContextKt.dp2pixels(getContext(), 1));
        paint.setTextSize(ContextKt.dp2pixels(getContext(), 8));
        paint.setPathEffect(new DashPathEffect(new float[]{ContextKt.dp2pixels(getContext(), 4), ContextKt.dp2pixels(getContext(), 4)}, 0.0f));
        this.debugPaint = paint;
        this.debugPadding = ContextKt.dp2pixels(getContext(), 8);
        this.textLT = "";
        this.textRT = "";
        this.textRB = "";
        this.textLB = "";
        this.textLC = "";
        this.textTC = "";
        this.textRC = "";
        this.textBC = "";
        setLayerType(2, null);
    }

    public Canvas2DView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.canvasContext = new Canvas2DContext(this);
        this.debugRectF = new RectF();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-3355444);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(ContextKt.dp2pixels(getContext(), 1));
        paint.setTextSize(ContextKt.dp2pixels(getContext(), 8));
        paint.setPathEffect(new DashPathEffect(new float[]{ContextKt.dp2pixels(getContext(), 4), ContextKt.dp2pixels(getContext(), 4)}, 0.0f));
        this.debugPaint = paint;
        this.debugPadding = ContextKt.dp2pixels(getContext(), 8);
        this.textLT = "";
        this.textRT = "";
        this.textRB = "";
        this.textLB = "";
        this.textLC = "";
        this.textTC = "";
        this.textRC = "";
        this.textBC = "";
        setLayerType(2, null);
    }
}
