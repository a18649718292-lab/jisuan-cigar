package com.finogeeks.lib.applet.p009page.components.canvas._2d.step;

import android.graphics.Canvas;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.MyPaint;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnDrawAction.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/OnDrawAction;", "", "onCreate", "", "paint", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onPrepare", "onRecycle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface OnDrawAction {
    void onCreate(MyPaint paint);

    void onDraw(Canvas canvas, MyPaint paint);

    void onPrepare(MyPaint paint);

    void onRecycle();
}
