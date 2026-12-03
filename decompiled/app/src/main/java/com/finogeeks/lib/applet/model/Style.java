package com.finogeeks.lib.applet.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b4\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010C\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010+J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003Jô\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020QHÖ\u0001J\t\u0010R\u001a\u00020\bHÖ\u0001R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001eR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b.\u0010\u001eR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b/\u0010\u001eR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b0\u0010\u001eR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b1\u0010\u001eR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b2\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&¨\u0006S"}, d2 = {"Lcom/finogeeks/lib/applet/model/Style;", "", "width", "", "height", "left", "top", "fontFamily", "", "fontSize", "fontWeight", TypedValues.Custom.S_COLOR, "backgroundColor", "marginBottom", "textAlign", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomLeftRadius", "borderBottomRightRadius", "scrollX", "scrollY", "offsetLeft", "offsetTop", "maxHeight", "lineHeight", "", "(FFFFLjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;)V", "getBackgroundColor", "()Ljava/lang/String;", "getBorderBottomLeftRadius", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBorderBottomRightRadius", "getBorderTopLeftRadius", "getBorderTopRightRadius", "getColor", "getFontFamily", "getFontSize", "()F", "getFontWeight", "getHeight", "getLeft", "getLineHeight", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMarginBottom", "getMaxHeight", "getOffsetLeft", "getOffsetTop", "getScrollX", "getScrollY", "getTextAlign", "getTop", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(FFFFLjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;)Lcom/finogeeks/lib/applet/model/Style;", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class Style {
    private final String backgroundColor;
    private final Float borderBottomLeftRadius;
    private final Float borderBottomRightRadius;
    private final Float borderTopLeftRadius;
    private final Float borderTopRightRadius;
    private final String color;
    private final String fontFamily;
    private final float fontSize;
    private final String fontWeight;
    private final float height;
    private final float left;
    private final Double lineHeight;
    private final float marginBottom;
    private final Float maxHeight;
    private final Float offsetLeft;
    private final Float offsetTop;
    private final Float scrollX;
    private final Float scrollY;
    private final String textAlign;
    private final float top;
    private final float width;

    public Style(float f, float f2, float f3, float f4, String fontFamily, float f5, String fontWeight, String color, String backgroundColor, float f6, String textAlign, Float f7, Float f8, Float f9, Float f10, Float f11, Float f12, Float f13, Float f14, Float f15, Double d) {
        Intrinsics.checkParameterIsNotNull(fontFamily, "fontFamily");
        Intrinsics.checkParameterIsNotNull(fontWeight, "fontWeight");
        Intrinsics.checkParameterIsNotNull(color, "color");
        Intrinsics.checkParameterIsNotNull(backgroundColor, "backgroundColor");
        Intrinsics.checkParameterIsNotNull(textAlign, "textAlign");
        this.width = f;
        this.height = f2;
        this.left = f3;
        this.top = f4;
        this.fontFamily = fontFamily;
        this.fontSize = f5;
        this.fontWeight = fontWeight;
        this.color = color;
        this.backgroundColor = backgroundColor;
        this.marginBottom = f6;
        this.textAlign = textAlign;
        this.borderTopLeftRadius = f7;
        this.borderTopRightRadius = f8;
        this.borderBottomLeftRadius = f9;
        this.borderBottomRightRadius = f10;
        this.scrollX = f11;
        this.scrollY = f12;
        this.offsetLeft = f13;
        this.offsetTop = f14;
        this.maxHeight = f15;
        this.lineHeight = d;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getMarginBottom() {
        return this.marginBottom;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTextAlign() {
        return this.textAlign;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Float getBorderTopLeftRadius() {
        return this.borderTopLeftRadius;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Float getBorderTopRightRadius() {
        return this.borderTopRightRadius;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Float getBorderBottomLeftRadius() {
        return this.borderBottomLeftRadius;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Float getBorderBottomRightRadius() {
        return this.borderBottomRightRadius;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Float getScrollX() {
        return this.scrollX;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Float getScrollY() {
        return this.scrollY;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Float getOffsetLeft() {
        return this.offsetLeft;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Float getOffsetTop() {
        return this.offsetTop;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Float getMaxHeight() {
        return this.maxHeight;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Double getLineHeight() {
        return this.lineHeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Style copy(float width, float height, float left, float top, String fontFamily, float fontSize, String fontWeight, String color, String backgroundColor, float marginBottom, String textAlign, Float borderTopLeftRadius, Float borderTopRightRadius, Float borderBottomLeftRadius, Float borderBottomRightRadius, Float scrollX, Float scrollY, Float offsetLeft, Float offsetTop, Float maxHeight, Double lineHeight) {
        Intrinsics.checkParameterIsNotNull(fontFamily, "fontFamily");
        Intrinsics.checkParameterIsNotNull(fontWeight, "fontWeight");
        Intrinsics.checkParameterIsNotNull(color, "color");
        Intrinsics.checkParameterIsNotNull(backgroundColor, "backgroundColor");
        Intrinsics.checkParameterIsNotNull(textAlign, "textAlign");
        return new Style(width, height, left, top, fontFamily, fontSize, fontWeight, color, backgroundColor, marginBottom, textAlign, borderTopLeftRadius, borderTopRightRadius, borderBottomLeftRadius, borderBottomRightRadius, scrollX, scrollY, offsetLeft, offsetTop, maxHeight, lineHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Style)) {
            return false;
        }
        Style style = (Style) other;
        return Float.compare(this.width, style.width) == 0 && Float.compare(this.height, style.height) == 0 && Float.compare(this.left, style.left) == 0 && Float.compare(this.top, style.top) == 0 && Intrinsics.areEqual(this.fontFamily, style.fontFamily) && Float.compare(this.fontSize, style.fontSize) == 0 && Intrinsics.areEqual(this.fontWeight, style.fontWeight) && Intrinsics.areEqual(this.color, style.color) && Intrinsics.areEqual(this.backgroundColor, style.backgroundColor) && Float.compare(this.marginBottom, style.marginBottom) == 0 && Intrinsics.areEqual(this.textAlign, style.textAlign) && Intrinsics.areEqual((Object) this.borderTopLeftRadius, (Object) style.borderTopLeftRadius) && Intrinsics.areEqual((Object) this.borderTopRightRadius, (Object) style.borderTopRightRadius) && Intrinsics.areEqual((Object) this.borderBottomLeftRadius, (Object) style.borderBottomLeftRadius) && Intrinsics.areEqual((Object) this.borderBottomRightRadius, (Object) style.borderBottomRightRadius) && Intrinsics.areEqual((Object) this.scrollX, (Object) style.scrollX) && Intrinsics.areEqual((Object) this.scrollY, (Object) style.scrollY) && Intrinsics.areEqual((Object) this.offsetLeft, (Object) style.offsetLeft) && Intrinsics.areEqual((Object) this.offsetTop, (Object) style.offsetTop) && Intrinsics.areEqual((Object) this.maxHeight, (Object) style.maxHeight) && Intrinsics.areEqual((Object) this.lineHeight, (Object) style.lineHeight);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Float getBorderBottomLeftRadius() {
        return this.borderBottomLeftRadius;
    }

    public final Float getBorderBottomRightRadius() {
        return this.borderBottomRightRadius;
    }

    public final Float getBorderTopLeftRadius() {
        return this.borderTopLeftRadius;
    }

    public final Float getBorderTopRightRadius() {
        return this.borderTopRightRadius;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getFontWeight() {
        return this.fontWeight;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getLeft() {
        return this.left;
    }

    public final Double getLineHeight() {
        return this.lineHeight;
    }

    public final float getMarginBottom() {
        return this.marginBottom;
    }

    public final Float getMaxHeight() {
        return this.maxHeight;
    }

    public final Float getOffsetLeft() {
        return this.offsetLeft;
    }

    public final Float getOffsetTop() {
        return this.offsetTop;
    }

    public final Float getScrollX() {
        return this.scrollX;
    }

    public final Float getScrollY() {
        return this.scrollY;
    }

    public final String getTextAlign() {
        return this.textAlign;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.width) * 31) + Float.floatToIntBits(this.height)) * 31) + Float.floatToIntBits(this.left)) * 31) + Float.floatToIntBits(this.top)) * 31;
        String str = this.fontFamily;
        int iHashCode = (((iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31) + Float.floatToIntBits(this.fontSize)) * 31;
        String str2 = this.fontWeight;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.color;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.backgroundColor;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Float.floatToIntBits(this.marginBottom)) * 31;
        String str5 = this.textAlign;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Float f = this.borderTopLeftRadius;
        int iHashCode6 = (iHashCode5 + (f != null ? f.hashCode() : 0)) * 31;
        Float f2 = this.borderTopRightRadius;
        int iHashCode7 = (iHashCode6 + (f2 != null ? f2.hashCode() : 0)) * 31;
        Float f3 = this.borderBottomLeftRadius;
        int iHashCode8 = (iHashCode7 + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.borderBottomRightRadius;
        int iHashCode9 = (iHashCode8 + (f4 != null ? f4.hashCode() : 0)) * 31;
        Float f5 = this.scrollX;
        int iHashCode10 = (iHashCode9 + (f5 != null ? f5.hashCode() : 0)) * 31;
        Float f6 = this.scrollY;
        int iHashCode11 = (iHashCode10 + (f6 != null ? f6.hashCode() : 0)) * 31;
        Float f7 = this.offsetLeft;
        int iHashCode12 = (iHashCode11 + (f7 != null ? f7.hashCode() : 0)) * 31;
        Float f8 = this.offsetTop;
        int iHashCode13 = (iHashCode12 + (f8 != null ? f8.hashCode() : 0)) * 31;
        Float f9 = this.maxHeight;
        int iHashCode14 = (iHashCode13 + (f9 != null ? f9.hashCode() : 0)) * 31;
        Double d = this.lineHeight;
        return iHashCode14 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        return "Style(width=" + this.width + ", height=" + this.height + ", left=" + this.left + ", top=" + this.top + ", fontFamily=" + this.fontFamily + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", color=" + this.color + ", backgroundColor=" + this.backgroundColor + ", marginBottom=" + this.marginBottom + ", textAlign=" + this.textAlign + ", borderTopLeftRadius=" + this.borderTopLeftRadius + ", borderTopRightRadius=" + this.borderTopRightRadius + ", borderBottomLeftRadius=" + this.borderBottomLeftRadius + ", borderBottomRightRadius=" + this.borderBottomRightRadius + ", scrollX=" + this.scrollX + ", scrollY=" + this.scrollY + ", offsetLeft=" + this.offsetLeft + ", offsetTop=" + this.offsetTop + ", maxHeight=" + this.maxHeight + ", lineHeight=" + this.lineHeight + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Style(float f, float f2, float f3, float f4, String str, float f5, String str2, String str3, String str4, float f6, String str5, Float f7, Float f8, Float f9, Float f10, Float f11, Float f12, Float f13, Float f14, Float f15, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        int i2 = i & 2048;
        Float fValueOf = Float.valueOf(0.0f);
        this(f, f2, f3, f4, str, f5, str2, str3, str4, f6, str5, i2 != 0 ? fValueOf : f7, (i & 4096) != 0 ? fValueOf : f8, (i & 8192) != 0 ? fValueOf : f9, (i & 16384) != 0 ? fValueOf : f10, (32768 & i) != 0 ? fValueOf : f11, (65536 & i) != 0 ? fValueOf : f12, (131072 & i) != 0 ? fValueOf : f13, (262144 & i) != 0 ? fValueOf : f14, (524288 & i) != 0 ? Float.valueOf(-1.0f) : f15, (i & 1048576) != 0 ? null : d);
    }
}
