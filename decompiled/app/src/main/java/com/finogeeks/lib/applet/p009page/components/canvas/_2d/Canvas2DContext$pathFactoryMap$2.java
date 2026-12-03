package com.finogeeks.lib.applet.p009page.components.canvas._2d;

import android.graphics.Canvas;
import android.graphics.Matrix;
import com.finogeeks.lib.applet.g.e.vector.AnchorPath;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStepGroup;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawActionFactory;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Canvas2DContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/OnDrawActionFactory;", "invoke"}, k = 3, mv = {1, 1, 16})
final class Canvas2DContext$pathFactoryMap$2 extends Lambda implements Function0<Map<String, ? extends OnDrawActionFactory>> {
    final /* synthetic */ Canvas2DContext this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Canvas2DContext$pathFactoryMap$2(Canvas2DContext canvas2DContext) {
        super(0);
        this.this$0 = canvas2DContext;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<String, ? extends OnDrawActionFactory> invoke() {
        return MapsKt.mapOf(TuplesKt.to("strokePath", this.this$0.factory(new Function2<String, JSONArray, DrawStepGroup>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStepGroup invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                ArrayList arrayList = new ArrayList(Canvas2DContext$pathFactoryMap$2.this.this$0.parse(data));
                if (!arrayList.isEmpty()) {
                    if (!Intrinsics.areEqual(((DrawStep) arrayList.get(0)).getName(), "beginPath")) {
                        arrayList.add(0, Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                                invoke2(canvas, myPaint, anchorPath);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                                Intrinsics.checkParameterIsNotNull(paint, "paint");
                                Intrinsics.checkParameterIsNotNull(path, "path");
                                path.reset();
                            }
                        }));
                    }
                    if (Canvas2DContext$pathFactoryMap$2.this.this$0.hasAction(arrayList, "state")) {
                        arrayList.add(0, Canvas2DContext.CreateExtraAction.INSTANCE.builder(new Function0<Matrix>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.1.2
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Matrix invoke() {
                                return new Matrix();
                            }
                        }).onDraw(new Function3<Canvas, MyPaint, Matrix, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.1.3
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, Matrix matrix) {
                                invoke2(canvas, myPaint, matrix);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Canvas canvas, MyPaint paint, Matrix t) {
                                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                                Intrinsics.checkParameterIsNotNull(paint, "paint");
                                Intrinsics.checkParameterIsNotNull(t, "t");
                                canvas.getMatrix(t);
                                t.reset();
                                t.postScale(Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                canvas.setMatrix(t);
                            }
                        }).createStep(Canvas2DContext$pathFactoryMap$2.this.this$0));
                    }
                    arrayList.add(Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.1.4
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                            invoke2(canvas, myPaint, anchorPath);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                            Intrinsics.checkParameterIsNotNull(paint, "paint");
                            Intrinsics.checkParameterIsNotNull(path, "path");
                            Canvas2DContext.State lastState = Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.getLastState();
                            if (lastState != null) {
                                Matrix matrix = lastState.getMatrix();
                                canvas.getMatrix(matrix);
                                matrix.reset();
                                matrix.postScale(lastState.getScaleX() * Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, lastState.getScaleY() * Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                matrix.postSkew(lastState.getSkewX(), lastState.getSkewY());
                                matrix.postTranslate(lastState.getTranslateX() * Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, lastState.getTranslateY() * Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                canvas.setMatrix(matrix);
                            }
                            canvas.drawPath(path, paint.toStrokePaint());
                            Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.setLastState(null);
                        }
                    }));
                }
                DrawStepGroup drawStepGroup = new DrawStepGroup(arrayList);
                drawStepGroup.setName(method);
                return drawStepGroup;
            }
        })), TuplesKt.to("fillPath", this.this$0.factory(new Function2<String, JSONArray, DrawStepGroup>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStepGroup invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                ArrayList arrayList = new ArrayList(Canvas2DContext$pathFactoryMap$2.this.this$0.parse(data));
                if (!arrayList.isEmpty()) {
                    if (!Intrinsics.areEqual(((DrawStep) arrayList.get(0)).getName(), "beginPath")) {
                        arrayList.add(0, Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.2.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                                invoke2(canvas, myPaint, anchorPath);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                                Intrinsics.checkParameterIsNotNull(paint, "paint");
                                Intrinsics.checkParameterIsNotNull(path, "path");
                                path.reset();
                            }
                        }));
                    }
                    if (Canvas2DContext$pathFactoryMap$2.this.this$0.hasAction(arrayList, "state")) {
                        arrayList.add(0, Canvas2DContext.CreateExtraAction.INSTANCE.builder(new Function0<Matrix>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.2.2
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Matrix invoke() {
                                return new Matrix();
                            }
                        }).onDraw(new Function3<Canvas, MyPaint, Matrix, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.2.3
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, Matrix matrix) {
                                invoke2(canvas, myPaint, matrix);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Canvas canvas, MyPaint paint, Matrix t) {
                                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                                Intrinsics.checkParameterIsNotNull(paint, "paint");
                                Intrinsics.checkParameterIsNotNull(t, "t");
                                canvas.getMatrix(t);
                                t.reset();
                                t.postScale(Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                canvas.setMatrix(t);
                            }
                        }).createStep(Canvas2DContext$pathFactoryMap$2.this.this$0));
                    }
                    if (!Intrinsics.areEqual(((DrawStep) CollectionsKt.last((List) arrayList)).getName(), "closePath")) {
                        arrayList.add(Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.2.4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                                invoke2(canvas, myPaint, anchorPath);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                                Intrinsics.checkParameterIsNotNull(paint, "paint");
                                Intrinsics.checkParameterIsNotNull(path, "path");
                                path.close();
                            }
                        }));
                    }
                    arrayList.add(Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.2.5
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                            invoke2(canvas, myPaint, anchorPath);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                            Intrinsics.checkParameterIsNotNull(paint, "paint");
                            Intrinsics.checkParameterIsNotNull(path, "path");
                            Canvas2DContext.State lastState = Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.getLastState();
                            if (lastState != null) {
                                Matrix matrix = lastState.getMatrix();
                                canvas.getMatrix(matrix);
                                matrix.reset();
                                matrix.postScale(lastState.getScaleX() * Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, lastState.getScaleY() * Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                matrix.postSkew(lastState.getSkewX(), lastState.getSkewY());
                                matrix.postTranslate(lastState.getTranslateX() * Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, lastState.getTranslateY() * Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                canvas.setMatrix(matrix);
                            }
                            canvas.drawPath(path, paint.toFillPaint());
                            Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.setLastState(null);
                        }
                    }));
                }
                DrawStepGroup drawStepGroup = new DrawStepGroup(arrayList);
                drawStepGroup.setName(method);
                return drawStepGroup;
            }
        })), TuplesKt.to("clip", this.this$0.factory(new Function2<String, JSONArray, DrawStepGroup>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStepGroup invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                Canvas2DContext$pathFactoryMap$2.this.this$0.isClipping = true;
                Canvas2DContext$pathFactoryMap$2.this.this$0.clipPath.reset();
                ArrayList arrayList = new ArrayList(Canvas2DContext$pathFactoryMap$2.this.this$0.parse(data));
                if (!arrayList.isEmpty()) {
                    if (Canvas2DContext$pathFactoryMap$2.this.this$0.hasAction(arrayList, "state")) {
                        arrayList.add(0, Canvas2DContext.CreateExtraAction.INSTANCE.builder(new Function0<Matrix>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.3.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Matrix invoke() {
                                return new Matrix();
                            }
                        }).onDraw(new Function3<Canvas, MyPaint, Matrix, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.3.2
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, Matrix matrix) {
                                invoke2(canvas, myPaint, matrix);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Canvas canvas, MyPaint paint, Matrix t) {
                                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                                Intrinsics.checkParameterIsNotNull(paint, "paint");
                                Intrinsics.checkParameterIsNotNull(t, "t");
                                canvas.getMatrix(t);
                                t.reset();
                                t.postScale(Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                canvas.setMatrix(t);
                            }
                        }).createStep(Canvas2DContext$pathFactoryMap$2.this.this$0));
                    }
                    if (!Canvas2DContext$pathFactoryMap$2.this.this$0.hasAction(arrayList, "closePath") && (!Intrinsics.areEqual(((DrawStep) CollectionsKt.last((List) arrayList)).getName(), "closePath"))) {
                        arrayList.add(Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                                invoke2(canvas, myPaint, anchorPath);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                                Intrinsics.checkParameterIsNotNull(paint, "paint");
                                Intrinsics.checkParameterIsNotNull(path, "path");
                                path.close();
                            }
                        }));
                    }
                    arrayList.add(Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.3.4
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                            invoke2(canvas, myPaint, anchorPath);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                            Intrinsics.checkParameterIsNotNull(paint, "paint");
                            Intrinsics.checkParameterIsNotNull(path, "path");
                            int iSave = canvas.save();
                            if (Canvas2DContext$pathFactoryMap$2.this.this$0.clipSaveCount < 0) {
                                Canvas2DContext$pathFactoryMap$2.this.this$0.clipSaveCount = iSave;
                            }
                            Canvas2DContext.State lastState = Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.getLastState();
                            if (lastState != null) {
                                Matrix matrix = lastState.getMatrix();
                                canvas.getMatrix(matrix);
                                matrix.reset();
                                matrix.postScale(lastState.getScaleX() * Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, lastState.getScaleY() * Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                matrix.postSkew(lastState.getSkewX(), lastState.getSkewY());
                                matrix.postTranslate(lastState.getTranslateX() * Canvas2DContext$pathFactoryMap$2.this.this$0.xScale, lastState.getTranslateY() * Canvas2DContext$pathFactoryMap$2.this.this$0.yScale);
                                canvas.setMatrix(matrix);
                            }
                            canvas.clipPath(path);
                            path.reset();
                            Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.setLastState(null);
                        }
                    }));
                }
                Canvas2DContext$pathFactoryMap$2.this.this$0.isClipping = false;
                DrawStepGroup drawStepGroup = new DrawStepGroup(arrayList);
                drawStepGroup.setName(method);
                return drawStepGroup;
            }
        })), TuplesKt.to("state", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.4
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                DrawStep drawStepThePath = Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.State>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.4.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.State invoke() throws JSONException {
                        JSONObject jSONObject = data.getJSONObject(0);
                        float fOptDouble = (float) jSONObject.optDouble(bt.at);
                        float fOptDouble2 = (float) jSONObject.optDouble("b");
                        return new Canvas2DContext.State(fOptDouble, (float) jSONObject.optDouble("d"), (float) jSONObject.optDouble(bt.aD), fOptDouble2, (float) jSONObject.optDouble("e"), (float) jSONObject.optDouble("f"));
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.State, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.4.2
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.State state) {
                        invoke2(canvas, myPaint, anchorPath, state);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.State params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        Canvas2DContext.State lastState = Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.getLastState();
                        if (lastState != null) {
                            path.transform(lastState.getMatrix());
                        }
                        Canvas2DContext$pathFactoryMap$2.this.this$0.onDrawStates.setLastState(params);
                    }
                });
                drawStepThePath.setName(method);
                return drawStepThePath;
            }
        })), TuplesKt.to("beginPath", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.5
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.5.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                        invoke2(canvas, myPaint, anchorPath);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        path.reset();
                    }
                });
            }
        })), TuplesKt.to("closePath", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.6
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath(new Function3<Canvas, MyPaint, AnchorPath, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.6.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath) {
                        invoke2(canvas, myPaint, anchorPath);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        path.close();
                    }
                });
            }
        })), TuplesKt.to("moveTo", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.7
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.To>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.7.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.To invoke() {
                        return new Canvas2DContext.To((float) data.optDouble(0, 0.0d), (float) data.optDouble(1, 0.0d));
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.To, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.7.2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.To to) {
                        invoke2(canvas, myPaint, anchorPath, to);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.To params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        path.moveTo(params.getX(), params.getY());
                    }
                });
            }
        })), TuplesKt.to("lineTo", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.8
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.To>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.8.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.To invoke() {
                        return new Canvas2DContext.To((float) data.optDouble(0, 0.0d), (float) data.optDouble(1, 0.0d));
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.To, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.8.2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.To to) {
                        invoke2(canvas, myPaint, anchorPath, to);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.To params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        path.lineTo(params.getX(), params.getY());
                    }
                });
            }
        })), TuplesKt.to("rect", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.9
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.Rect>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.9.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.Rect invoke() {
                        return new Canvas2DContext.Rect((float) data.optDouble(0), (float) data.optDouble(1), (float) data.optDouble(2), (float) data.optDouble(3));
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.Rect, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.9.2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.Rect rect) {
                        invoke2(canvas, myPaint, anchorPath, rect);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.Rect params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        path.a(params.getRect());
                    }
                });
            }
        })), TuplesKt.to("arc", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.10
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.Arc>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.10.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.Arc invoke() {
                        float fOptDouble = (float) data.optDouble(0);
                        float fOptDouble2 = (float) data.optDouble(1);
                        float fOptDouble3 = (float) data.optDouble(2);
                        double d = 360;
                        double dOptDouble = data.optDouble(3) % d;
                        double dOptDouble2 = data.optDouble(4) % d;
                        boolean zOptBoolean = data.optBoolean(5);
                        float degrees = (float) Math.toDegrees(dOptDouble);
                        float degrees2 = ((float) Math.toDegrees(dOptDouble2)) - degrees;
                        float f = 0.0f;
                        if (degrees2 != 0.0f) {
                            float f2 = 360;
                            float f3 = degrees2 % f2;
                            if (f3 == 0.0f) {
                                f = zOptBoolean ? -360.0f : 360.0f;
                            } else {
                                f = zOptBoolean ? f3 - f2 : degrees2;
                            }
                        }
                        return new Canvas2DContext.Arc(fOptDouble, fOptDouble2, fOptDouble3, degrees, f);
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.Arc, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.10.2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.Arc arc) {
                        invoke2(canvas, myPaint, anchorPath, arc);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.Arc params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        if (Math.abs(params.getSweepDegrees()) % 360 != 0.0f) {
                            path.arcTo(params.getRect(), params.getStartDegrees(), params.getSweepDegrees(), false);
                            return;
                        }
                        float sweepDegrees = params.getSweepDegrees() / 2;
                        path.arcTo(params.getRect(), params.getStartDegrees(), sweepDegrees, false);
                        path.arcTo(params.getRect(), params.getStartDegrees() + sweepDegrees, sweepDegrees, false);
                    }
                });
            }
        })), TuplesKt.to("arcTo", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.11
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.ArcTo>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.11.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.ArcTo invoke() {
                        return new Canvas2DContext.ArcTo((float) data.optDouble(0), (float) data.optDouble(1), (float) data.optDouble(2), (float) data.optDouble(3), (float) data.optDouble(4));
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.ArcTo, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.11.2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.ArcTo arcTo) {
                        invoke2(canvas, myPaint, anchorPath, arcTo);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.ArcTo params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        path.a(params.getX1(), params.getY1(), params.getX2(), params.getY2(), params.getRadius());
                    }
                });
            }
        })), TuplesKt.to("bezierCurveTo", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.12
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.BezierCurveTo>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.12.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.BezierCurveTo invoke() {
                        return new Canvas2DContext.BezierCurveTo((float) data.optDouble(0), (float) data.optDouble(1), (float) data.optDouble(2), (float) data.optDouble(3), (float) data.optDouble(4), (float) data.optDouble(5));
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.BezierCurveTo, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.12.2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.BezierCurveTo bezierCurveTo) {
                        invoke2(canvas, myPaint, anchorPath, bezierCurveTo);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.BezierCurveTo params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        path.cubicTo(params.getCp1x(), params.getCp1y(), params.getCp2x(), params.getCp2y(), params.getX(), params.getY());
                    }
                });
            }
        })), TuplesKt.to("quadraticCurveTo", this.this$0.factory(new Function2<String, JSONArray, DrawStep>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext$pathFactoryMap$2.13
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final DrawStep invoke(String method, final JSONArray data) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                Intrinsics.checkParameterIsNotNull(data, "data");
                return Canvas2DContext$pathFactoryMap$2.this.this$0.thePath((Function0) new Function0<Canvas2DContext.QuadraticCurveTo>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.13.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Canvas2DContext.QuadraticCurveTo invoke() {
                        return new Canvas2DContext.QuadraticCurveTo((float) data.optDouble(0), (float) data.optDouble(1), (float) data.optDouble(2), (float) data.optDouble(3));
                    }
                }, (Function4) new Function4<Canvas, MyPaint, AnchorPath, Canvas2DContext.QuadraticCurveTo, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext.pathFactoryMap.2.13.2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, MyPaint myPaint, AnchorPath anchorPath, Canvas2DContext.QuadraticCurveTo quadraticCurveTo) {
                        invoke2(canvas, myPaint, anchorPath, quadraticCurveTo);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Canvas canvas, MyPaint paint, AnchorPath path, Canvas2DContext.QuadraticCurveTo params) {
                        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                        Intrinsics.checkParameterIsNotNull(paint, "paint");
                        Intrinsics.checkParameterIsNotNull(path, "path");
                        Intrinsics.checkParameterIsNotNull(params, "params");
                        path.quadTo(params.getCpx(), params.getCpy(), params.getX(), params.getY());
                    }
                });
            }
        })));
    }
}
