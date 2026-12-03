package com.finogeeks.lib.applet.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/model/PlaceholderStyle;", "", "fontSize", "", "fontWeight", "", TypedValues.Custom.S_COLOR, "(FLjava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getFontSize", "()F", "getFontWeight", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PlaceholderStyle {
    private final String color;
    private final float fontSize;
    private final String fontWeight;

    public PlaceholderStyle(float f, String fontWeight, String color) {
        Intrinsics.checkParameterIsNotNull(fontWeight, "fontWeight");
        Intrinsics.checkParameterIsNotNull(color, "color");
        this.fontSize = f;
        this.fontWeight = fontWeight;
        this.color = color;
    }

    public static /* synthetic */ PlaceholderStyle copy$default(PlaceholderStyle placeholderStyle, float f, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = placeholderStyle.fontSize;
        }
        if ((i & 2) != 0) {
            str = placeholderStyle.fontWeight;
        }
        if ((i & 4) != 0) {
            str2 = placeholderStyle.color;
        }
        return placeholderStyle.copy(f, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final PlaceholderStyle copy(float fontSize, String fontWeight, String color) {
        Intrinsics.checkParameterIsNotNull(fontWeight, "fontWeight");
        Intrinsics.checkParameterIsNotNull(color, "color");
        return new PlaceholderStyle(fontSize, fontWeight, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceholderStyle)) {
            return false;
        }
        PlaceholderStyle placeholderStyle = (PlaceholderStyle) other;
        return Float.compare(this.fontSize, placeholderStyle.fontSize) == 0 && Intrinsics.areEqual(this.fontWeight, placeholderStyle.fontWeight) && Intrinsics.areEqual(this.color, placeholderStyle.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getFontWeight() {
        return this.fontWeight;
    }

    public int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.fontSize) * 31;
        String str = this.fontWeight;
        int iHashCode = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.color;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PlaceholderStyle(fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", color=" + this.color + ")";
    }
}
