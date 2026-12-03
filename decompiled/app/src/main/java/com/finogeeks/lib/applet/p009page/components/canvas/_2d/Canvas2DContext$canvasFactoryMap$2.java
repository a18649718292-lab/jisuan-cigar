package com.finogeeks.lib.applet.p009page.components.canvas._2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.step.ImageDrawAction;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawActionFactory;
import com.huawei.hms.network.embedded.g4;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: Canvas2DContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/OnDrawActionFactory;", "invoke"}, k = 3, mv = {1, 1, 16})
final class Canvas2DContext$canvasFactoryMap$2 extends Lambda implements Function0<Map<String, ? extends OnDrawActionFactory>> {
    final /* synthetic */ Canvas2DContext this$0;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2$12, reason: invalid class name */
    /* JADX INFO: compiled from: Canvas2DContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/DrawStep;", "method", "", "data", "Lorg/json/JSONArray;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class AnonymousClass12 extends Lambda implements Function2<String, JSONArray, DrawStep> {
        AnonymousClass12() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final DrawStep invoke(final String method, final JSONArray data) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            Intrinsics.checkParameterIsNotNull(data, "data");
            final Context context = Canvas2DContext$canvasFactoryMap$2.this.this$0.getContext();
            ImageDrawAction imageDrawAction = new ImageDrawAction(context, data) { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2$12$imageStep$1
                @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.ImageDrawAction
                public void onDrawImage(Canvas canvas, Bitmap result, Rect srcRect, RectF dstRectF, MyPaint paint) {
                    Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                    Intrinsics.checkParameterIsNotNull(result, "result");
                    Intrinsics.checkParameterIsNotNull(srcRect, "srcRect");
                    Intrinsics.checkParameterIsNotNull(dstRectF, "dstRectF");
                    Intrinsics.checkParameterIsNotNull(paint, "paint");
                    FLog.d$default("Canvas2DContext", "onDrawImage(" + Canvas2DContext$canvasFactoryMap$2.this.this$0.getICanvas().getCanvasId() + " - " + method + g4.l, null, 4, null);
                    canvas.drawBitmap(result, srcRect, dstRectF, paint.toImagePaint());
                }
            };
            imageDrawAction.execute(Canvas2DContext$canvasFactoryMap$2.this.this$0.getContext(), new Function1<Bitmap, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.12.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                    invoke2(bitmap);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Bitmap it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    FLog.d$default("Canvas2DContext", "execute(" + Canvas2DContext$canvasFactoryMap$2.this.this$0.getICanvas().getCanvasId() + " - " + method + g4.l, null, 4, null);
                    Canvas2DContext$canvasFactoryMap$2.this.this$0.invalidate();
                }
            });
            return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(imageDrawAction);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Canvas2DContext$canvasFactoryMap$2(Canvas2DContext canvas2DContext) {
        super(0);
        this.this$0 = canvas2DContext;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<String, ? extends OnDrawActionFactory> invoke() {
        return MapsKt.mapOf(TuplesKt.to("setSize", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(new Canvas2DContext.SizeChangeAction() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.1.1
                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.SizeChangeAction
                    public void onDraw(Canvas canvas, MyPaint paint, Canvas2DContext.SizeF size) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(size, "size");
                        if (size.getWidth() == 0.0f || size.getHeight() == 0.0f) {
                            return;
                        }
                        _CanvasKt.clear(canvas);
                        float f = 1;
                        canvas.scale(f / Canvas2DContext$canvasFactoryMap$2.this.this$0.xScale, f / Canvas2DContext$canvasFactoryMap$2.this.this$0.yScale);
                        Canvas2DContext$canvasFactoryMap$2.this.this$0.xScale = canvas.getWidth() / size.getWidth();
                        Canvas2DContext$canvasFactoryMap$2.this.this$0.yScale = canvas.getHeight() / size.getHeight();
                        canvas.scale(Canvas2DContext$canvasFactoryMap$2.this.this$0.xScale, Canvas2DContext$canvasFactoryMap$2.this.this$0.yScale);
                    }

                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.SizeChangeAction
                    public void onPrepare(MyPaint paint, Canvas2DContext.SizeF size) {
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(size, "size");
                        size.setSize((float) data.optDouble(0), (float) data.optDouble(1));
                    }
                });
            }
        })), TuplesKt.to("clearRect", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(new Canvas2DContext.CreateExtraAction<RectF>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.2.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public RectF onCreateExtra() {
                        float fOptDouble = (float) data.optDouble(0);
                        float fOptDouble2 = (float) data.optDouble(1);
                        return new RectF(fOptDouble, fOptDouble2, ((float) data.optDouble(2)) + fOptDouble, ((float) data.optDouble(3)) + fOptDouble2);
                    }

                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public void onDraw(Canvas canvas, MyPaint paint, RectF t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        canvas.save();
                        canvas.clipRect(t);
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        canvas.restore();
                    }
                });
            }
        })), TuplesKt.to("fillText", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext.CreateExtraAction.INSTANCE.builder(new Function0<Canvas2DContext.Text>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.Text invoke() throws JSONException {
                        String text = data.getString(0);
                        float fOptDouble = (float) data.optDouble(1);
                        float fOptDouble2 = (float) data.optDouble(2);
                        float fA = (float) s.a(data.optDouble(3), Float.valueOf(-1.0f));
                        Intrinsics.checkExpressionValueIsNotNull(text, "text");
                        return new Canvas2DContext.Text(text, fOptDouble, fOptDouble2, fA);
                    }
                }).onDraw(new Function3<Canvas, MyPaint, Canvas2DContext.Text, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.3.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, Canvas2DContext.Text text) {
                        invoke2(canvas, myPaint, text);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, Canvas2DContext.Text t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        canvas.drawText(t.getText(), t.getX(), paint.getTextBaselineYOf(t.getY()), paint.toFillPaint());
                    }
                }).createStep(Canvas2DContext$canvasFactoryMap$2.this.this$0);
            }
        })), TuplesKt.to("strokeText", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.4
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext.CreateExtraAction.INSTANCE.builder(new Function0<Canvas2DContext.Text>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.4.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.Text invoke() throws JSONException {
                        String text = data.getString(0);
                        float fOptDouble = (float) data.optDouble(1);
                        float fOptDouble2 = (float) data.optDouble(2);
                        float fA = (float) s.a(data.optDouble(3), Float.valueOf(-1.0f));
                        Intrinsics.checkExpressionValueIsNotNull(text, "text");
                        return new Canvas2DContext.Text(text, fOptDouble, fOptDouble2, fA);
                    }
                }).onDraw(new Function3<Canvas, MyPaint, Canvas2DContext.Text, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.4.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, Canvas2DContext.Text text) {
                        invoke2(canvas, myPaint, text);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, Canvas2DContext.Text t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        canvas.drawText(t.getText(), t.getX(), paint.getTextBaselineYOf(t.getY()), paint.toStrokePaint());
                    }
                }).createStep(Canvas2DContext$canvasFactoryMap$2.this.this$0);
            }
        })), TuplesKt.to("save", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.5
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext.CreateExtraAction.INSTANCE.builder(new Function0<MyPaint>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.5.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final MyPaint invoke() {
                        return new MyPaint();
                    }
                }).onDraw(new Function3<Canvas, MyPaint, MyPaint, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.5.2
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, MyPaint myPaint2) {
                        invoke2(canvas, myPaint, myPaint2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, MyPaint t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        t.set(paint);
                        Canvas2DContext$canvasFactoryMap$2.this.this$0.savedPaints.push(t);
                        Canvas2DContext$canvasFactoryMap$2.this.this$0.onDrawStates.getSaveCountStack().push(Integer.valueOf(canvas.save()));
                    }
                }).createStep(Canvas2DContext$canvasFactoryMap$2.this.this$0);
            }
        })), TuplesKt.to("restore", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.6
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.onDrawOnly(new Function2<Canvas, MyPaint, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.6.1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint) {
                        invoke2(canvas, myPaint);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        if (Canvas2DContext$canvasFactoryMap$2.this.this$0.savedPaints.isEmpty()) {
                            return;
                        }
                        paint.set((MyPaint) Canvas2DContext$canvasFactoryMap$2.this.this$0.savedPaints.pop());
                        Integer saveCount = Canvas2DContext$canvasFactoryMap$2.this.this$0.onDrawStates.getSaveCountStack().pop();
                        Intrinsics.checkExpressionValueIsNotNull(saveCount, "saveCount");
                        canvas.restoreToCount(saveCount.intValue());
                    }
                });
            }
        })), TuplesKt.to("rotate", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.7
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(new Canvas2DContext.CreateExtraAction<Float>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.7.1
                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public /* bridge */ /* synthetic */ void onDraw(Canvas canvas, MyPaint myPaint, Float f) {
                        onDraw(canvas, myPaint, f.floatValue());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public Float onCreateExtra() {
                        return Float.valueOf((float) Math.toDegrees(s.a(data.optDouble(0), (Number) 0)));
                    }

                    public void onDraw(Canvas canvas, MyPaint paint, float t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        canvas.rotate(t);
                    }
                });
            }
        })), TuplesKt.to("scale", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.8
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext.CreateExtraAction.INSTANCE.builder(new Function0<Canvas2DContext.Transform>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.8.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.Transform invoke() {
                        return new Canvas2DContext.Transform((float) data.optDouble(0), (float) data.optDouble(0), 0.0f, 0.0f, 0.0f, 0.0f, new Matrix());
                    }
                }).onDraw(new Function3<Canvas, MyPaint, Canvas2DContext.Transform, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.8.2
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, Canvas2DContext.Transform transform) {
                        invoke2(canvas, myPaint, transform);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, Canvas2DContext.Transform t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        canvas.getMatrix(t.getMatrix());
                        Matrix matrix = t.getMatrix();
                        matrix.postScale(t.getScaleX(), t.getScaleY());
                        matrix.postSkew(t.getSkewX(), t.getSkewY());
                        matrix.postTranslate(t.getTranslateX() * Canvas2DContext$canvasFactoryMap$2.this.this$0.xScale, t.getTranslateY() * Canvas2DContext$canvasFactoryMap$2.this.this$0.yScale);
                        canvas.setMatrix(t.getMatrix());
                    }
                }).createStep(Canvas2DContext$canvasFactoryMap$2.this.this$0);
            }
        })), TuplesKt.to("translate", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.9
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(new Canvas2DContext.CreateExtraAction<PointF>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.9.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public PointF onCreateExtra() {
                        return new PointF((float) data.optDouble(0), (float) data.optDouble(1));
                    }

                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public void onDraw(Canvas canvas, MyPaint paint, PointF t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        canvas.translate(t.x, t.y);
                    }
                });
            }
        })), TuplesKt.to("setTransform", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.10
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(new Canvas2DContext.CreateExtraAction<Canvas2DContext.Transform>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.10.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public Canvas2DContext.Transform onCreateExtra() {
                        float fOptDouble = (float) data.optDouble(0);
                        float fOptDouble2 = (float) data.optDouble(1);
                        return new Canvas2DContext.Transform(fOptDouble, (float) data.optDouble(3), (float) data.optDouble(2), fOptDouble2, (float) data.optDouble(4), (float) data.optDouble(5), new Matrix());
                    }

                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public void onDraw(Canvas canvas, MyPaint paint, Canvas2DContext.Transform t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        Matrix matrix = t.getMatrix();
                        matrix.reset();
                        matrix.postScale(t.getScaleX() * Canvas2DContext$canvasFactoryMap$2.this.this$0.xScale, t.getScaleY() * Canvas2DContext$canvasFactoryMap$2.this.this$0.yScale);
                        matrix.postSkew(t.getSkewX(), t.getSkewY());
                        matrix.postTranslate(t.getTranslateX() * Canvas2DContext$canvasFactoryMap$2.this.this$0.xScale, t.getTranslateY() * Canvas2DContext$canvasFactoryMap$2.this.this$0.yScale);
                        canvas.setMatrix(t.getMatrix());
                    }
                });
            }
        })), TuplesKt.to("transform", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.11
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(new Canvas2DContext.CreateExtraAction<Canvas2DContext.Transform>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.canvasFactoryMap.2.11.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public Canvas2DContext.Transform onCreateExtra() {
                        float fOptDouble = (float) data.optDouble(0);
                        float fOptDouble2 = (float) data.optDouble(1);
                        return new Canvas2DContext.Transform(fOptDouble, (float) data.optDouble(3), (float) data.optDouble(2), fOptDouble2, (float) data.optDouble(4), (float) data.optDouble(5), new Matrix());
                    }

                    @Override // com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.CreateExtraAction
                    public void onDraw(Canvas canvas, MyPaint paint, Canvas2DContext.Transform t) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        canvas.getMatrix(t.getMatrix());
                        Matrix matrix = t.getMatrix();
                        matrix.postScale(t.getScaleX(), t.getScaleY());
                        matrix.postSkew(t.getSkewX(), t.getSkewY());
                        matrix.postTranslate(t.getTranslateX() * Canvas2DContext$canvasFactoryMap$2.this.this$0.xScale, t.getTranslateY() * Canvas2DContext$canvasFactoryMap$2.this.this$0.yScale);
                        canvas.setMatrix(t.getMatrix());
                    }
                });
            }
        })), TuplesKt.to("drawImage", this.this$0.factory(new AnonymousClass12())), TuplesKt.to("preloadImage", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$canvasFactoryMap$2.13
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$canvasFactoryMap$2.this.this$0.newStep(new Canvas2DContext.UnsupportedAction(method, data));
            }
        })));
    }
}
