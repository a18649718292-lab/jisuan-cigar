package com.finogeeks.lib.applet.p009page.components.canvas._2d;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: MyPaint.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0016J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\fJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0006J\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0006J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\fJ\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010'\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010(\u001a\u00020\u0000J\u0006\u0010)\u001a\u00020\u0000J\u0006\u0010*\u001a\u00020\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "Landroid/graphics/Paint;", "()V", "myPaint", "(Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;)V", "baseline", "", "currentFont", "Landroid/graphics/Typeface;", "fillColor", "", "fillShader", "Landroid/graphics/Shader;", "fontFamily", "fontStyle", "fontWeight", "globalAlpha", "strokeColor", "strokeShader", "alphaOf", TypedValues.Custom.S_COLOR, "getTextBaselineYOf", "", "y", "makeFont", "reset", "", "set", "src", "setFillStyle", "style", "setFontFamily", "family", "setFontStyle", "setFontWeight", "weight", "setGlobalAlpha", "alpha", "setStrokeStyle", "setTextBaseline", "toFillPaint", "toImagePaint", "toStrokePaint", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MyPaint extends Paint {
    private static final float DEFAULT_STROKE_WIDTH = 1.4f;
    private static final String TAG = "MyPaint";
    private String baseline;
    private Typeface currentFont;
    private int fillColor;
    private Shader fillShader;
    private String fontFamily;
    private String fontStyle;
    private String fontWeight;
    private int globalAlpha;
    private int strokeColor;
    private Shader strokeShader;

    public MyPaint() {
        this.fillColor = -16777216;
        this.strokeColor = -16777216;
        this.globalAlpha = 255;
        this.fontStyle = "normal";
        this.fontWeight = "normal";
        this.fontFamily = "sans-serif";
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
        this.currentFont = typeface;
        this.baseline = "normal";
        setAntiAlias(true);
        setStrokeWidth(DEFAULT_STROKE_WIDTH);
    }

    private final int alphaOf(int color) {
        return Math.min(255, Math.max(0, MathKt.roundToInt((this.globalAlpha / 255.0f) * Color.alpha(color))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    private final Typeface makeFont() {
        Typeface typeface;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.MyPaint.makeFont.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2() {
                return Intrinsics.areEqual(MyPaint.this.fontWeight, "bold");
            }
        };
        String str = this.fontFamily;
        int iHashCode = str.hashCode();
        if (iHashCode != -1536685117) {
            if (iHashCode != -1431958525) {
                if (iHashCode == 109326717 && str.equals("serif")) {
                    typeface = Typeface.SERIF;
                } else {
                    typeface = Typeface.SANS_SERIF;
                }
            } else if (str.equals("monospace")) {
                typeface = Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SANS_SERIF;
            }
        } else if (str.equals("sans-serif")) {
            typeface = Typeface.SANS_SERIF;
        } else {
            typeface = Typeface.SANS_SERIF;
        }
        String str2 = this.fontStyle;
        if (str2.hashCode() == -1178781136 && str2.equals("italic")) {
            Typeface typefaceCreate = Typeface.create(typeface, function0.invoke2() ? 3 : 2);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate, "if (isBold()) Typeface.c…eate(tf, Typeface.ITALIC)");
            return typefaceCreate;
        }
        Typeface typefaceCreate2 = Typeface.create(typeface, function0.invoke2() ? 1 : 0);
        Intrinsics.checkExpressionValueIsNotNull(typefaceCreate2, "if (isBold()) Typeface.c…eate(tf, Typeface.NORMAL)");
        return typefaceCreate2;
    }

    public final float getTextBaselineYOf(float y) {
        float f;
        FLog.d$default(TAG, "getTextBaselineYOf(leading=" + getFontMetrics().leading + ", top=" + getFontMetrics().top + ", ascent=" + getFontMetrics().ascent + ", descent=" + getFontMetrics().descent + ", bottom=" + getFontMetrics().bottom + ") ", null, 4, null);
        String str = this.baseline;
        switch (str.hashCode()) {
            case -1383228885:
                if (!str.equals("bottom")) {
                    return y;
                }
                f = getFontMetrics().descent;
                return y - f;
            case -1210506547:
                str.equals("alphabetic");
                return y;
            case -1074341483:
                if (!str.equals("middle")) {
                    return y;
                }
                f = (getFontMetrics().ascent + getFontMetrics().descent) / 2;
                return y - f;
            case 115029:
                if (!str.equals("top")) {
                    return y;
                }
                f = getFontMetrics().ascent;
                return y - f;
            case 416642115:
                if (!str.equals("ideographic")) {
                    return y;
                }
                f = getFontMetrics().descent;
                return y - f;
            case 692890160:
                if (!str.equals("hanging")) {
                    return y;
                }
                f = getFontMetrics().ascent;
                return y - f;
            default:
                return y;
        }
    }

    @Override // android.graphics.Paint
    public void reset() {
        super.reset();
        setAntiAlias(true);
        setStrokeWidth(DEFAULT_STROKE_WIDTH);
        this.fillShader = null;
        this.fillColor = -16777216;
        this.globalAlpha = 255;
        this.strokeShader = null;
        this.strokeColor = -16777216;
        this.fontStyle = "normal";
        this.fontWeight = "normal";
        this.fontFamily = "sans-serif";
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
        this.currentFont = typeface;
        this.baseline = "normal";
    }

    @Override // android.graphics.Paint
    public void set(Paint src) {
        super.set(src);
        if (src == null || !(src instanceof MyPaint)) {
            return;
        }
        MyPaint myPaint = (MyPaint) src;
        this.fillShader = myPaint.fillShader;
        this.fillColor = myPaint.fillColor;
        this.strokeShader = myPaint.strokeShader;
        this.strokeColor = myPaint.strokeColor;
        this.globalAlpha = myPaint.globalAlpha;
        this.fontStyle = myPaint.fontStyle;
        this.fontWeight = myPaint.fontWeight;
        this.fontFamily = myPaint.fontFamily;
        this.baseline = myPaint.baseline;
    }

    public final void setFillStyle(Shader style) {
        Intrinsics.checkParameterIsNotNull(style, "style");
        this.fillShader = style;
    }

    public final void setFontFamily(String family) {
        Intrinsics.checkParameterIsNotNull(family, "family");
        this.fontFamily = family;
        this.currentFont = makeFont();
    }

    public final void setFontStyle(String style) {
        Intrinsics.checkParameterIsNotNull(style, "style");
        this.fontStyle = style;
        this.currentFont = makeFont();
    }

    public final void setFontWeight(String weight) {
        Intrinsics.checkParameterIsNotNull(weight, "weight");
        this.fontWeight = weight;
        this.currentFont = makeFont();
    }

    public final void setGlobalAlpha(int alpha) {
        this.globalAlpha = alpha;
    }

    public final void setStrokeStyle(Shader style) {
        Intrinsics.checkParameterIsNotNull(style, "style");
        this.strokeShader = style;
    }

    public final void setTextBaseline(String baseline) {
        Intrinsics.checkParameterIsNotNull(baseline, "baseline");
        this.baseline = baseline;
    }

    public final MyPaint toFillPaint() {
        setStyle(Paint.Style.FILL);
        setColor(this.fillColor);
        setShader(this.fillShader);
        setTypeface(this.currentFont);
        setAlpha(this.fillShader != null ? this.globalAlpha : alphaOf(this.fillColor));
        return this;
    }

    public final MyPaint toImagePaint() {
        setStyle(Paint.Style.FILL_AND_STROKE);
        setShader(null);
        setAlpha(this.globalAlpha);
        return this;
    }

    public final MyPaint toStrokePaint() {
        setStyle(Paint.Style.STROKE);
        setColor(this.strokeColor);
        setShader(this.strokeShader);
        setTypeface(this.currentFont);
        setAlpha(this.strokeShader != null ? this.globalAlpha : alphaOf(this.strokeColor));
        return this;
    }

    public final void setFillStyle(int color) {
        this.fillShader = null;
        this.fillColor = color;
    }

    public final void setStrokeStyle(int color) {
        this.strokeShader = null;
        this.strokeColor = color;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPaint(MyPaint myPaint) {
        super(myPaint);
        Intrinsics.checkParameterIsNotNull(myPaint, "myPaint");
        this.fillColor = -16777216;
        this.strokeColor = -16777216;
        this.globalAlpha = 255;
        this.fontStyle = "normal";
        this.fontWeight = "normal";
        this.fontFamily = "sans-serif";
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
        this.currentFont = typeface;
        this.baseline = "normal";
        setAntiAlias(true);
        setStrokeWidth(DEFAULT_STROKE_WIDTH);
        this.fillShader = myPaint.fillShader;
        this.fillColor = myPaint.fillColor;
        this.strokeShader = myPaint.strokeShader;
        this.strokeColor = myPaint.strokeColor;
        this.fontStyle = myPaint.fontStyle;
        this.fontWeight = myPaint.fontWeight;
        this.fontFamily = myPaint.fontFamily;
        this.baseline = myPaint.baseline;
    }
}
