package com.finogeeks.lib.applet.p009page.components.canvas._2d.step;

import android.graphics.Canvas;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawStepGroup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/DrawStepGroup;", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/DrawStep;", "steps", "", "(Ljava/util/List;)V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "onCreate", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onPrepare", "onRecycle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class DrawStepGroup implements DrawStep {
    private String name;
    private final List<DrawStep> steps;

    /* JADX WARN: Multi-variable type inference failed */
    public DrawStepGroup(List<? extends DrawStep> steps) {
        Intrinsics.checkParameterIsNotNull(steps, "steps");
        this.steps = steps;
        this.name = "";
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep
    public String getName() {
        return this.name;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep
    public void onCreate() {
        Iterator<T> it = this.steps.iterator();
        while (it.hasNext()) {
            ((DrawStep) it.next()).onCreate();
        }
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep
    public void onDraw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Iterator<T> it = this.steps.iterator();
        while (it.hasNext()) {
            ((DrawStep) it.next()).onDraw(canvas);
        }
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep
    public void onPrepare() {
        Iterator<T> it = this.steps.iterator();
        while (it.hasNext()) {
            ((DrawStep) it.next()).onPrepare();
        }
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep
    public void onRecycle() {
        Iterator<T> it = this.steps.iterator();
        while (it.hasNext()) {
            ((DrawStep) it.next()).onRecycle();
        }
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.step.DrawStep
    public void setName(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.name = str;
    }
}
