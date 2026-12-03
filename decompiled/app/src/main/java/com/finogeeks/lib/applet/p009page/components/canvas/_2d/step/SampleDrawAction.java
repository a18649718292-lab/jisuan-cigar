package com.finogeeks.lib.applet.p009page.components.canvas._2d.step;

import android.graphics.Canvas;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.MyPaint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SampleDrawAction.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001d\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fJ%\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u0006\u0010\u0013\u001a\u00020\nJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0003\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/SampleDrawAction;", "T", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/OnDrawAction;", "param", "(Ljava/lang/Object;)V", "getParam", "()Ljava/lang/Object;", "setParam", "Ljava/lang/Object;", "onCreate", "", "paint", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "(Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;Ljava/lang/Object;)V", "onDraw", "canvas", "Landroid/graphics/Canvas;", "(Landroid/graphics/Canvas;Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;Ljava/lang/Object;)V", "onPrepare", "onRecycle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class SampleDrawAction<T> implements OnDrawAction {
    private T param;

    public SampleDrawAction(T t) {
        this.param = t;
    }

    public final T getParam() {
        return this.param;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public final void onCreate(MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        onCreate(paint, this.param);
    }

    public void onCreate(MyPaint paint, T param) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public final void onDraw(Canvas canvas, MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        onDraw(canvas, paint, this.param);
    }

    public void onDraw(Canvas canvas, MyPaint paint, T param) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public final void onPrepare(MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        onPrepare(paint, this.param);
    }

    public void onPrepare(MyPaint paint, T param) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public final void onRecycle() {
        onRecycle(this.param);
    }

    public void onRecycle(T param) {
    }

    public final void setParam(T t) {
        this.param = t;
    }
}
