package com.finogeeks.lib.applet.p009page.components.canvas.offscreen;

import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext;
import com.umeng.analytics.pro.bt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffScreenCanvasContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0096\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00060\u00152!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00060\u0015H\u0016¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvasContext;", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "offscreenCanvas", "Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvas;", "(Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/OffScreenCanvas;)V", "canvasToTempFilePath", "", "tempDir", "Ljava/io/File;", "x", "", "y", "width", "height", "destWidth", "", "destHeight", "fileType", "", "quality", "onSuccess", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "path", "onFail", "", bt.aG, "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class OffScreenCanvasContext extends Canvas2DContext {
    private static final String TAG = "OffScreenCanvasContext";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffScreenCanvasContext(OffScreenCanvas offscreenCanvas) {
        super(offscreenCanvas);
        Intrinsics.checkParameterIsNotNull(offscreenCanvas, "offscreenCanvas");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext
    public void canvasToTempFilePath(File tempDir, float x, float y, float width, float height, int destWidth, int destHeight, String fileType, float quality, Function1<? super File, Unit> onSuccess, Function1<? super Throwable, Unit> onFail) {
        Intrinsics.checkParameterIsNotNull(tempDir, "tempDir");
        Intrinsics.checkParameterIsNotNull(fileType, "fileType");
        Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
        Intrinsics.checkParameterIsNotNull(onFail, "onFail");
        onFail.invoke(new UnsupportedOperationException("Offscreen canvas do not support this function."));
    }
}
