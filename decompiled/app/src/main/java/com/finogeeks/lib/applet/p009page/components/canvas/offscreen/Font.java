package com.finogeeks.lib.applet.p009page.components.canvas.offscreen;

import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvas;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Font.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/Font;", "", "textSize", "", "typeface", "Landroid/graphics/Typeface;", "(FLandroid/graphics/Typeface;)V", "getTextSize", "()F", "getTypeface", "()Landroid/graphics/Typeface;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class Font {
    private final float textSize;
    private final Typeface typeface;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex textSizeRegex = new Regex("\\d+[.\\d+]?\\w+");
    private static final Regex textSizeNumRegex = new Regex("\\d+[.\\d+]?");
    private static final float defaultTextSizePx = new Paint().getTextSize();

    /* JADX INFO: compiled from: Font.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/Font$Companion;", "", "()V", "defaultTextSizePx", "", "textSizeNumRegex", "Lkotlin/text/Regex;", "getTextSizeNumRegex", "()Lkotlin/text/Regex;", "textSizeRegex", "getTextSizeRegex", TypedValues.TransitionType.S_FROM, "Lcom/finogeeks/lib/applet/page/components/canvas/offscreen/Font;", "iCanvas", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "font", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final Font from(ICanvas iCanvas, String font) {
            Typeface typeface;
            Intrinsics.checkParameterIsNotNull(iCanvas, "iCanvas");
            Intrinsics.checkParameterIsNotNull(font, "font");
            iCanvas.getContext();
            float pixelRatioX = Font.defaultTextSizePx;
            MatchResult matchResultFind$default = Regex.find$default(getTextSizeRegex(), font, 0, 2, null);
            if (matchResultFind$default != null) {
                MatchResult matchResultFind$default2 = Regex.find$default(Font.INSTANCE.getTextSizeNumRegex(), matchResultFind$default.getValue(), 0, 2, null);
                if (matchResultFind$default2 == null) {
                    Intrinsics.throwNpe();
                }
                float f = Float.parseFloat(matchResultFind$default2.getValue());
                String strReplace = Font.INSTANCE.getTextSizeNumRegex().replace(matchResultFind$default.getValue(), "");
                if (strReplace == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = strReplace.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (lowerCase.hashCode() != 3592 || !lowerCase.equals("px")) {
                    throw new IllegalArgumentException("Unknown text unit(" + strReplace + ") in Font#from method.");
                }
                pixelRatioX = f * iCanvas.getPixelRatioX();
            }
            boolean zContains = StringsKt.contains((CharSequence) font, (CharSequence) "italic", true);
            boolean zContains2 = StringsKt.contains((CharSequence) font, (CharSequence) "bold", true);
            if (zContains && zContains2) {
                typeface = Typeface.create(Typeface.SANS_SERIF, 3);
            } else if (zContains2) {
                typeface = Typeface.create(Typeface.SANS_SERIF, 1);
            } else {
                typeface = zContains ? Typeface.create(Typeface.SANS_SERIF, 2) : Typeface.SANS_SERIF;
            }
            Intrinsics.checkExpressionValueIsNotNull(typeface, "typeface");
            return new Font(pixelRatioX, typeface);
        }

        public final Regex getTextSizeNumRegex() {
            return Font.textSizeNumRegex;
        }

        public final Regex getTextSizeRegex() {
            return Font.textSizeRegex;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Font(float f, Typeface typeface) {
        Intrinsics.checkParameterIsNotNull(typeface, "typeface");
        this.textSize = f;
        this.typeface = typeface;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final Typeface getTypeface() {
        return this.typeface;
    }
}
