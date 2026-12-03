package com.finogeeks.lib.applet.p009page.components.canvas._2d.style;

import android.content.Context;
import android.graphics.Color;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.MyPaint;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: compiled from: ColorStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/ColorStyle;", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/Style;", "canvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "type", "", "colorJA", "Lorg/json/JSONArray;", "(Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;Ljava/lang/String;Lorg/json/JSONArray;)V", TypedValues.Custom.S_COLOR, "", "getColor", "()I", "recycle", "", "setFillStyle", f.X, "Landroid/content/Context;", "paint", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "setStrokeStyle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ColorStyle extends Style {
    private final int color;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorStyle(Canvas2DContext canvasContext, String type, JSONArray colorJA) {
        super(canvasContext, type);
        Intrinsics.checkParameterIsNotNull(canvasContext, "canvasContext");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(colorJA, "colorJA");
        this.color = Color.argb(q.a(colorJA, 3), q.a(colorJA, 0), q.a(colorJA, 1), q.a(colorJA, 2));
    }

    public final int getColor() {
        return this.color;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void recycle() {
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void setFillStyle(Context context, MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        paint.setFillStyle(this.color);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void setStrokeStyle(Context context, MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        paint.setStrokeStyle(this.color);
    }
}
