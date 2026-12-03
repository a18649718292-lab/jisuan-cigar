package com.finogeeks.lib.applet.canvas._2d.paint;

import android.graphics.Paint;
import com.finogeeks.lib.applet.canvas._2d.gradient.CanvasGradient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Style.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0006\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "", "setTo", "", "paint", "Landroid/graphics/Paint;", "ColorStyle", "GradientStyle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface Style {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.c$a */
    /* JADX INFO: compiled from: Style.kt */
    public static final class a implements Style {
        private int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.finogeeks.lib.applet.canvas._2d.paint.Style
        public void a(Paint paint) {
            Intrinsics.checkParameterIsNotNull(paint, "paint");
            paint.setShader(null);
            paint.setColor(this.a);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.c$b */
    /* JADX INFO: compiled from: Style.kt */
    public static final class b implements Style {
        private CanvasGradient a;

        public b(CanvasGradient gradient) {
            Intrinsics.checkParameterIsNotNull(gradient, "gradient");
            this.a = gradient;
        }

        @Override // com.finogeeks.lib.applet.canvas._2d.paint.Style
        public void a(Paint paint) {
            Intrinsics.checkParameterIsNotNull(paint, "paint");
            paint.setShader(this.a.c());
        }
    }

    void a(Paint paint);
}
