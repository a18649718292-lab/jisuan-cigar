package com.finogeeks.lib.applet.canvas._2d.paint;

import android.graphics.BlurMaskFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.graphics.Xfermode;
import android.util.Log;
import com.huawei.hms.network.embedded.g4;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebPaint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002xyB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0011\u0010(\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b'\u0010\"R$\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00104\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010:\u001a\u0002052\u0006\u0010*\u001a\u0002058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010?\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010B\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b@\u00101\"\u0004\bA\u00103R$\u0010E\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u00101\"\u0004\bD\u00103R(\u0010K\u001a\u0004\u0018\u00010F2\b\u0010*\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010N\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u00101\"\u0004\bM\u00103R$\u0010Q\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bO\u0010<\"\u0004\bP\u0010>R$\u0010T\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bR\u0010<\"\u0004\bS\u0010>R\u0014\u0010U\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010Y\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bW\u0010<\"\u0004\bX\u0010>R$\u0010_\u001a\u00020Z2\u0006\u0010*\u001a\u00020Z8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010b\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010<\"\u0004\ba\u0010>R$\u0010e\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bc\u0010<\"\u0004\bd\u0010>R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020$0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0011\u0010j\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\bi\u0010\"R$\u0010m\u001a\u00020)2\u0006\u0010*\u001a\u00020)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bk\u0010,\"\u0004\bl\u0010.R$\u0010p\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bn\u00101\"\u0004\bo\u00103R$\u0010s\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bq\u00101\"\u0004\br\u00103R \u0010v\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020u0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010w¨\u0006z"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint;", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint;", "<init>", "()V", "", "y", "computeRealY", "(F)F", "", "text", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/TextMetrics;", "measureText", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/canvas/_2d/paint/TextMetrics;", "", "reset", "restore", "save", "stateFont", "stateGlobalAlpha", "stateGlobalCompositeOperation", "stateLineCap", "stateLineDash", "stateLineJoin", "stateLineWidth", "stateMaskFilter", "stateMiterLimit", "statePaint", "stateShadow", "stateTextAlign", "", "colorMatrix", "[F", "Landroid/graphics/Paint;", "getCurrentPaint$finapplet_release", "()Landroid/graphics/Paint;", "currentPaint", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint$State;", "currentState", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint$State;", "getFillPaint", "fillPaint", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "value", "getFillStyle", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "setFillStyle", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;)V", "fillStyle", "getFilter", "()Ljava/lang/String;", "setFilter", "(Ljava/lang/String;)V", "filter", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "getFont", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "setFont", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;)V", "font", "getGlobalAlpha", "()F", "setGlobalAlpha", "(F)V", "globalAlpha", "getGlobalCompositeOperation", "setGlobalCompositeOperation", "globalCompositeOperation", "getLineCap", "setLineCap", "lineCap", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "getLineDash", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "setLineDash", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;)V", "lineDash", "getLineJoin", "setLineJoin", "lineJoin", "getLineWidth", "setLineWidth", "lineWidth", "getMiterLimit", "setMiterLimit", "miterLimit", "paint", "Landroid/graphics/Paint;", "getShadowBlur", "setShadowBlur", "shadowBlur", "", "getShadowColor", "()I", "setShadowColor", "(I)V", "shadowColor", "getShadowOffsetX", "setShadowOffsetX", "shadowOffsetX", "getShadowOffsetY", "setShadowOffsetY", "shadowOffsetY", "Ljava/util/Stack;", "stateStack", "Ljava/util/Stack;", "getStrokePaint", "strokePaint", "getStrokeStyle", "setStrokeStyle", "strokeStyle", "getTextAlign", "setTextAlign", "textAlign", "getTextBaseline", "setTextBaseline", "textBaseline", "", "Landroid/graphics/Xfermode;", "xfermodeMap", "Ljava/util/Map;", "Companion", "State", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebPaint implements IWebPaint {
    private final b a;
    private final Paint b;
    private final Stack<b> c;
    private final float[] d;
    private final Map<String, Xfermode> e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.e$a */
    /* JADX INFO: compiled from: WebPaint.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.e$b */
    /* JADX INFO: compiled from: WebPaint.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b8\b\u0002\u0018\u00002\u00020\u0001:\u0001XBµ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b:\u0010+\"\u0004\b;\u0010-R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010)\u001a\u0004\bA\u0010+\"\u0004\bB\u0010-R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00103\u001a\u0004\bC\u00105\"\u0004\bD\u00107R\"\u0010\u0011\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00103\u001a\u0004\bE\u00105\"\u0004\bF\u00107R\"\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00103\u001a\u0004\bG\u00105\"\u0004\bH\u00107R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00103\u001a\u0004\bN\u00105\"\u0004\bO\u00107R\"\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00103\u001a\u0004\bP\u00105\"\u0004\bQ\u00107R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\bR\u0010&\"\u0004\bS\u0010(R\"\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010)\u001a\u0004\bT\u0010+\"\u0004\bU\u0010-R\"\u0010\u0018\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010)\u001a\u0004\bV\u0010+\"\u0004\bW\u0010-¨\u0006Y"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint$State;", "", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "fillStyle", "strokeStyle", "", "filter", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "font", "", "globalAlpha", "globalCompositeOperation", "lineCap", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "lineDash", "lineJoin", "lineWidth", "miterLimit", "shadowBlur", "", "shadowColor", "shadowOffsetX", "shadowOffsetY", "textAlign", "textBaseline", "<init>", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;Ljava/lang/String;Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;FLjava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;Ljava/lang/String;FFFIFFLjava/lang/String;Ljava/lang/String;)V", "copy", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint$State;", "Landroid/graphics/MaskFilter;", "getMaskFilter", "()Landroid/graphics/MaskFilter;", "state", "", "load", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint$State;)V", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "getFillStyle", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "setFillStyle", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;)V", "Ljava/lang/String;", "getFilter", "()Ljava/lang/String;", "setFilter", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "getFont", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "setFont", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;)V", "F", "getGlobalAlpha", "()F", "setGlobalAlpha", "(F)V", "getGlobalCompositeOperation", "setGlobalCompositeOperation", "getLineCap", "setLineCap", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "getLineDash", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "setLineDash", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;)V", "getLineJoin", "setLineJoin", "getLineWidth", "setLineWidth", "getMiterLimit", "setMiterLimit", "getShadowBlur", "setShadowBlur", "I", "getShadowColor", "()I", "setShadowColor", "(I)V", "getShadowOffsetX", "setShadowOffsetX", "getShadowOffsetY", "setShadowOffsetY", "getStrokeStyle", "setStrokeStyle", "getTextAlign", "setTextAlign", "getTextBaseline", "setTextBaseline", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
    private static final class b {
        private static final Regex r;
        private Style a;
        private Style b;
        private String c;
        private IWebPaint.a d;
        private float e;
        private String f;
        private String g;
        private IWebPaint.b h;
        private String i;
        private float j;
        private float k;
        private float l;
        private int m;
        private float n;
        private float o;
        private String p;
        private String q;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.e$b$a */
        /* JADX INFO: compiled from: WebPaint.kt */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new a(null);
            r = new Regex("\\d+\\.?\\d*");
        }

        public b() {
            this(null, null, null, null, 0.0f, null, null, null, null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, null, null, 131071, null);
        }

        public b(Style fillStyle, Style strokeStyle, String str, IWebPaint.a font, float f, String globalCompositeOperation, String lineCap, IWebPaint.b bVar, String lineJoin, float f2, float f3, float f4, int i, float f5, float f6, String textAlign, String textBaseline) {
            Intrinsics.checkParameterIsNotNull(fillStyle, "fillStyle");
            Intrinsics.checkParameterIsNotNull(strokeStyle, "strokeStyle");
            Intrinsics.checkParameterIsNotNull(font, "font");
            Intrinsics.checkParameterIsNotNull(globalCompositeOperation, "globalCompositeOperation");
            Intrinsics.checkParameterIsNotNull(lineCap, "lineCap");
            Intrinsics.checkParameterIsNotNull(lineJoin, "lineJoin");
            Intrinsics.checkParameterIsNotNull(textAlign, "textAlign");
            Intrinsics.checkParameterIsNotNull(textBaseline, "textBaseline");
            this.a = fillStyle;
            this.b = strokeStyle;
            this.c = str;
            this.d = font;
            this.e = f;
            this.f = globalCompositeOperation;
            this.g = lineCap;
            this.h = bVar;
            this.i = lineJoin;
            this.j = f2;
            this.k = f3;
            this.l = f4;
            this.m = i;
            this.n = f5;
            this.o = f6;
            this.p = textAlign;
            this.q = textBaseline;
        }

        public final void a(Style style) {
            Intrinsics.checkParameterIsNotNull(style, "<set-?>");
            this.a = style;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Style getA() {
            return this.a;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final IWebPaint.a getD() {
            return this.d;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getE() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getF() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getG() {
            return this.g;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final IWebPaint.b getH() {
            return this.h;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getI() {
            return this.i;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final float getJ() {
            return this.j;
        }

        public final MaskFilter j() {
            String value;
            Float floatOrNull;
            String str = this.c;
            if (str == null) {
                return null;
            }
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, g4.k, 0, false, 6, (Object) null);
            if (str == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if (strSubstring.hashCode() == 3027047 && strSubstring.equals("blur")) {
                MatchResult matchResultFind$default = Regex.find$default(r, str, 0, 2, null);
                return new BlurMaskFilter((matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null || (floatOrNull = StringsKt.toFloatOrNull(value)) == null) ? 0.0f : floatOrNull.floatValue(), BlurMaskFilter.Blur.SOLID);
            }
            throw new IllegalArgumentException("Not supported type of mask filter " + str);
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final float getK() {
            return this.k;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final float getL() {
            return this.l;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final int getM() {
            return this.m;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final float getN() {
            return this.n;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final float getO() {
            return this.o;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final Style getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final String getP() {
            return this.p;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final String getQ() {
            return this.q;
        }

        public /* synthetic */ b(Style style, Style style2, String str, IWebPaint.a aVar, float f, String str2, String str3, IWebPaint.b bVar, String str4, float f2, float f3, float f4, int i, float f5, float f6, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            IWebPaint.a aVar2;
            Style aVar3 = (i2 & 1) != 0 ? new Style.a(-16777216) : style;
            Style aVar4 = (i2 & 2) != 0 ? new Style.a(-16777216) : style2;
            String str7 = (i2 & 4) != 0 ? null : str;
            if ((i2 & 8) != 0) {
                Typeface typeface = Typeface.DEFAULT;
                Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
                aVar2 = new IWebPaint.a(typeface, 10.0f);
            } else {
                aVar2 = aVar;
            }
            this(aVar3, aVar4, str7, aVar2, (i2 & 16) != 0 ? 1.0f : f, (i2 & 32) != 0 ? "source-over" : str2, (i2 & 64) != 0 ? "butt" : str3, (i2 & 128) == 0 ? bVar : null, (i2 & 256) != 0 ? "miter" : str4, (i2 & 512) == 0 ? f2 : 1.0f, (i2 & 1024) != 0 ? 4.0f : f3, (i2 & 2048) != 0 ? 0.0f : f4, (i2 & 4096) == 0 ? i : -16777216, (i2 & 8192) != 0 ? 0.0f : f5, (i2 & 16384) != 0 ? 0.0f : f6, (i2 & 32768) != 0 ? "start" : str5, (i2 & 65536) != 0 ? "alphabetic" : str6);
        }

        public final void a(IWebPaint.a aVar) {
            Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
            this.d = aVar;
        }

        public final void b(Style style) {
            Intrinsics.checkParameterIsNotNull(style, "<set-?>");
            this.b = style;
        }

        public final void c(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.i = str;
        }

        public final void d(float f) {
            this.l = f;
        }

        public final void e(float f) {
            this.n = f;
        }

        public final void f(float f) {
            this.o = f;
        }

        public final void a(float f) {
            this.e = f;
        }

        public final void b(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.g = str;
        }

        public final void c(float f) {
            this.k = f;
        }

        public final void d(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.p = str;
        }

        public final void e(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.q = str;
        }

        public final void a(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.f = str;
        }

        public final void b(float f) {
            this.j = f;
        }

        public final void a(IWebPaint.b bVar) {
            this.h = bVar;
        }

        public final void a(int i) {
            this.m = i;
        }

        public final void a(b state) {
            Intrinsics.checkParameterIsNotNull(state, "state");
            this.a = state.a;
            this.b = state.b;
            this.c = state.c;
            this.d = state.d;
            this.e = state.e;
            this.f = state.f;
            this.g = state.g;
            this.h = state.h;
            this.i = state.i;
            this.j = state.j;
            this.k = state.k;
            this.l = state.l;
            this.m = state.m;
            this.n = state.n;
            this.o = state.o;
            this.p = state.p;
            this.q = state.q;
        }

        public final b a() {
            return new b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }

    static {
        new a(null);
    }

    public WebPaint() {
        float f = 0.0f;
        this.a = new b(null, null, null, null, 0.0f, null, null, null, null, 0.0f, 0.0f, 0.0f, 0, f, f, null, null, 131071, null);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.b = paint;
        this.c = new Stack<>();
        this.d = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.e = MapsKt.mapOf(TuplesKt.to("source-over", new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER)), TuplesKt.to("source-in", new PorterDuffXfermode(PorterDuff.Mode.SRC_IN)), TuplesKt.to("source-out", new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT)), TuplesKt.to("source-atop", new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP)), TuplesKt.to("destination-over", new PorterDuffXfermode(PorterDuff.Mode.DST_OVER)), TuplesKt.to("destination-in", new PorterDuffXfermode(PorterDuff.Mode.DST_IN)), TuplesKt.to("destination-out", new PorterDuffXfermode(PorterDuff.Mode.DST_OUT)), TuplesKt.to("destination-atop", new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP)), TuplesKt.to("lighter", new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN)), TuplesKt.to("xor", new PorterDuffXfermode(PorterDuff.Mode.XOR)), TuplesKt.to("multiply", new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY)), TuplesKt.to("screen", new PorterDuffXfermode(PorterDuff.Mode.SCREEN)), TuplesKt.to("overlay", new PorterDuffXfermode(PorterDuff.Mode.OVERLAY)), TuplesKt.to("darken", new PorterDuffXfermode(PorterDuff.Mode.DARKEN)), TuplesKt.to("lighten", new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN)));
    }

    private final void A() {
        Xfermode xfermode = this.e.get(n());
        if (xfermode == null) {
            Log.w("WebPaint", "globalCompositeOperation for " + n() + " not supported");
        }
        Log.d("WebPaint", "stateGlobalCompositeOperation globalCompositeOperation=" + n());
        this.b.setXfermode(xfermode);
    }

    private final void B() {
        Paint.Cap cap;
        Paint paint = this.b;
        String strO = o();
        int iHashCode = strO.hashCode();
        if (iHashCode == -894674659) {
            if (strO.equals("square")) {
                cap = Paint.Cap.SQUARE;
                paint.setStrokeCap(cap);
                return;
            }
            throw new IllegalArgumentException("Unknown lineCap " + o());
        }
        if (iHashCode == 3035667) {
            if (strO.equals("butt")) {
                cap = Paint.Cap.BUTT;
                paint.setStrokeCap(cap);
                return;
            }
            throw new IllegalArgumentException("Unknown lineCap " + o());
        }
        if (iHashCode == 108704142 && strO.equals("round")) {
            cap = Paint.Cap.ROUND;
            paint.setStrokeCap(cap);
            return;
        }
        throw new IllegalArgumentException("Unknown lineCap " + o());
    }

    private final void C() {
        IWebPaint.b h = this.a.getH();
        if (h != null) {
            this.b.setPathEffect(new DashPathEffect(h.a(), h.b()));
        } else {
            this.b.setPathEffect(null);
        }
    }

    private final void D() {
        Paint.Join join;
        Paint paint = this.b;
        String strP = p();
        int iHashCode = strP.hashCode();
        if (iHashCode == 93630586) {
            if (strP.equals("bevel")) {
                join = Paint.Join.BEVEL;
                paint.setStrokeJoin(join);
                return;
            }
            throw new IllegalArgumentException("Unknown lineJoin " + p());
        }
        if (iHashCode == 103906565) {
            if (strP.equals("miter")) {
                join = Paint.Join.MITER;
                paint.setStrokeJoin(join);
                return;
            }
            throw new IllegalArgumentException("Unknown lineJoin " + p());
        }
        if (iHashCode == 108704142 && strP.equals("round")) {
            join = Paint.Join.ROUND;
            paint.setStrokeJoin(join);
            return;
        }
        throw new IllegalArgumentException("Unknown lineJoin " + p());
    }

    private final void E() {
        this.b.setStrokeWidth(this.a.getJ());
    }

    private final void F() {
        this.b.setMaskFilter(this.a.j());
    }

    private final void G() {
        this.b.setStrokeMiter(this.a.getK());
    }

    private final void H() {
        this.b.setAntiAlias(true);
        F();
        y();
    }

    private final void I() {
        this.b.setShadowLayer(q(), s(), t(), r());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (r1.equals("left") != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        r1 = android.graphics.Paint.Align.LEFT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r1.equals("end") != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        r1 = android.graphics.Paint.Align.RIGHT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r1.equals("start") != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r1.equals("right") != false) goto L16;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void J() {
        /*
            r3 = this;
            android.graphics.Paint r0 = r3.b
            java.lang.String r1 = r3.w()
            int r2 = r1.hashCode()
            switch(r2) {
                case -1364013995: goto L36;
                case 100571: goto L2b;
                case 3317767: goto L20;
                case 108511772: goto L17;
                case 109757538: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L44
        Le:
            java.lang.String r2 = "start"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L44
            goto L28
        L17:
            java.lang.String r2 = "right"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L44
            goto L33
        L20:
            java.lang.String r2 = "left"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L44
        L28:
            android.graphics.Paint$Align r1 = android.graphics.Paint.Align.LEFT
            goto L40
        L2b:
            java.lang.String r2 = "end"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L44
        L33:
            android.graphics.Paint$Align r1 = android.graphics.Paint.Align.RIGHT
            goto L40
        L36:
            java.lang.String r2 = "center"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L44
            android.graphics.Paint$Align r1 = android.graphics.Paint.Align.CENTER
        L40:
            r0.setTextAlign(r1)
            return
        L44:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown textAlign "
            r1.<init>(r2)
            java.lang.String r2 = r3.w()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.canvas._2d.paint.WebPaint.J():void");
    }

    private final void y() {
        IWebPaint.a d = this.a.getD();
        this.b.setTextSize(d.a());
        this.b.setTypeface(d.b());
    }

    private final void z() {
        this.d[18] = m();
        this.b.setColorFilter(new ColorMatrixColorFilter(this.d));
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(Style value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.b(value);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(Style value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.a(value);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void c(float f) {
        this.a.a(f);
        z();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void d(float f) {
        this.a.f(f);
        I();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void e(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.a(value);
        A();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void f(float f) {
        this.a.b(f);
        E();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void g(float f) {
        this.a.d(f);
        I();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    public final float h(float f) {
        float f2;
        float f3;
        float f4;
        switch (x()) {
            case "bottom":
                f2 = this.b.getFontMetrics().descent;
                break;
            case "middle":
                float f5 = 2;
                f2 = ((this.b.getFontMetrics().ascent + this.b.getFontMetrics().descent) / f5) + (this.b.getFontMetrics().descent / f5);
                break;
            case "top":
                f3 = this.b.getFontMetrics().top;
                f4 = this.b.getFontMetrics().descent;
                f2 = f3 + f4;
                break;
            case "ideographic":
                f2 = this.b.getFontMetrics().bottom;
                break;
            case "hanging":
                f3 = this.b.getFontMetrics().ascent;
                f4 = this.b.getFontMetrics().descent;
                f2 = f3 + f4;
                break;
            default:
                f2 = 0.0f;
                break;
        }
        return f - f2;
    }

    public final void i() {
        this.c.clear();
        this.b.reset();
        this.a.a(new b(null, null, null, null, 0.0f, null, null, null, null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, null, null, 131071, null));
        H();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Paint getB() {
        return this.b;
    }

    public final Paint k() {
        Paint paint = this.b;
        paint.setStyle(Paint.Style.FILL);
        l().a(paint);
        H();
        return paint;
    }

    public Style l() {
        return this.a.getA();
    }

    public float m() {
        return this.a.getE();
    }

    public String n() {
        return this.a.getF();
    }

    public String o() {
        return this.a.getG();
    }

    public String p() {
        return this.a.getI();
    }

    public float q() {
        return this.a.getL();
    }

    public int r() {
        return this.a.getM();
    }

    public float s() {
        return this.a.getN();
    }

    public float t() {
        return this.a.getO();
    }

    public final Paint u() {
        Paint paint = this.b;
        paint.setStyle(Paint.Style.STROKE);
        v().a(paint);
        H();
        B();
        C();
        D();
        E();
        return paint;
    }

    public Style v() {
        return this.a.getB();
    }

    public String w() {
        return this.a.getP();
    }

    public String x() {
        return this.a.getQ();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(IWebPaint.a value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.a(value);
        y();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public IWebPaint.a b() {
        return this.a.getD();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.c(value);
        D();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void c(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.d(value);
        J();
    }

    public final d d(String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        return new d(this.b.measureText(text), this.b);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void e(float f) {
        this.a.c(f);
        G();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void f(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.e(value);
    }

    public final void g() {
        this.c.push(this.a.a());
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a.b(value);
        B();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(float f) {
        this.a.e(f);
        I();
    }

    public final void e() {
        b s = this.c.pop();
        b bVar = this.a;
        Intrinsics.checkExpressionValueIsNotNull(s, "s");
        bVar.a(s);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(IWebPaint.b bVar) {
        this.a.a(bVar);
        C();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(int i) {
        this.a.a(i);
        I();
    }
}
