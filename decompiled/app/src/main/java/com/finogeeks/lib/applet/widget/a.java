package com.finogeeks.lib.applet.widget;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: CenterVerticalLineSpaceSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements LineHeightSpan {
    private final int b;

    public a(int i) {
        this.b = i;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i, int i2, int i3, int i4, Paint.FontMetricsInt fm) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(fm, "fm");
        int i5 = fm.bottom;
        int i6 = fm.top;
        if (i5 - i6 <= 0) {
            return;
        }
        float f = fm.ascent / i6;
        float f2 = fm.descent / i5;
        int iRoundToInt = MathKt.roundToInt(this.b / 2.0f);
        int iRoundToInt2 = MathKt.roundToInt(((-fm.ascent) - fm.descent) / 2.0f);
        fm.top = (-iRoundToInt) - iRoundToInt2;
        fm.bottom = iRoundToInt - iRoundToInt2;
        fm.ascent = MathKt.roundToInt(fm.top * f);
        fm.descent = MathKt.roundToInt(fm.bottom * f2);
    }
}
