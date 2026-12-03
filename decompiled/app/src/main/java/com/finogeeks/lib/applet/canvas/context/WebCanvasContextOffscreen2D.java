package com.finogeeks.lib.applet.canvas.context;

import android.graphics.Bitmap;
import com.finogeeks.lib.applet.canvas._2d.ICanvasOffscreen2D;
import com.finogeeks.lib.applet.canvas.image.ImageData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebCanvasContextOffscreen2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContextOffscreen2D;", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvasOffscreen2D;", "offscreenCanvas2D", "<init>", "(Lcom/finogeeks/lib/applet/canvas/_2d/ICanvasOffscreen2D;)V", "", "sx", "sy", "sw", "sh", "Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "getImageData", "(IIII)Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvasOffscreen2D;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebCanvasContextOffscreen2D extends WebCanvasContext2D {
    private final ICanvasOffscreen2D l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.c$a */
    /* JADX INFO: compiled from: WebCanvasContextOffscreen2D.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebCanvasContextOffscreen2D(ICanvasOffscreen2D offscreenCanvas2D) {
        super(offscreenCanvas2D);
        Intrinsics.checkParameterIsNotNull(offscreenCanvas2D, "offscreenCanvas2D");
        this.l = offscreenCanvas2D;
    }

    @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D, com.finogeeks.lib.applet.canvas.context.a
    public ImageData a(int i, int i2, int i3, int i4) {
        Bitmap scaledBmp = Bitmap.createScaledBitmap(this.l.getBitmap(), MathKt.roundToInt(this.l.getLogicSize().c().floatValue()), MathKt.roundToInt(this.l.getLogicSize().b().floatValue()), true);
        Intrinsics.checkExpressionValueIsNotNull(scaledBmp, "scaledBmp");
        Bitmap resultBmp = Bitmap.createBitmap(scaledBmp, i, i2, Math.min(i3, scaledBmp.getWidth()), Math.min(i4, scaledBmp.getHeight()));
        scaledBmp.recycle();
        Intrinsics.checkExpressionValueIsNotNull(resultBmp, "resultBmp");
        return new ImageData(resultBmp);
    }
}
