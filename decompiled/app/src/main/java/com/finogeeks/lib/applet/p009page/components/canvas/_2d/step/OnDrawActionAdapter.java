package com.finogeeks.lib.applet.p009page.components.canvas._2d.step;

import android.graphics.Canvas;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.MyPaint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnDrawActionAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/OnDrawActionAdapter;", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/OnDrawAction;", "()V", "onCreate", "", "paint", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onPrepare", "onRecycle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class OnDrawActionAdapter implements OnDrawAction {
    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public void onCreate(MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public void onDraw(Canvas canvas, MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public void onPrepare(MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.OnDrawAction
    public void onRecycle() {
    }
}
