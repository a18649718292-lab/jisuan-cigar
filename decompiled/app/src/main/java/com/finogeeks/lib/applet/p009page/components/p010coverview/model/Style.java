package com.finogeeks.lib.applet.p009page.components.p010coverview.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b?\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 a2\u00020\u0001:\u0001aB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0097\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010I\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010J\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010K\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010L\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010O\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010Q\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010R\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010S\u001a\u0004\u0018\u00010\u0006HÆ\u0003J¼\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010UJ\b\u0010V\u001a\u00020\u0019H\u0016J\u0013\u0010W\u001a\u00020\u000e2\b\u0010X\u001a\u0004\u0018\u00010YHÖ\u0003J\t\u0010Z\u001a\u00020\u0019HÖ\u0001J\t\u0010[\u001a\u00020\u0006HÖ\u0001J\u000e\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\u0000J\u0018\u0010_\u001a\u00020]2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010`\u001a\u00020\u0019H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b=\u0010\"\"\u0004\b>\u0010$R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010$R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006b"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "bgColor", "", "borderColor", "borderRadius", "", "borderWidth", "contentSize", "Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;", "fixed", "", "needScrollEvent", "opacity", "overflow", "padding", "", "", "rotate", "scaleX", "scaleY", "zIndex", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)V", "getBgColor", "()Ljava/lang/String;", "setBgColor", "(Ljava/lang/String;)V", "getBorderColor", "setBorderColor", "getBorderRadius", "()Ljava/lang/Float;", "setBorderRadius", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getBorderWidth", "setBorderWidth", "getContentSize", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;", "setContentSize", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;)V", "getFixed", "()Ljava/lang/Boolean;", "setFixed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getNeedScrollEvent", "setNeedScrollEvent", "getOpacity", "setOpacity", "getOverflow", "setOverflow", "getPadding", "()Ljava/util/List;", "setPadding", "(Ljava/util/List;)V", "getRotate", "setRotate", "getScaleX", "setScaleX", "getScaleY", "setScaleY", "getZIndex", "()Ljava/lang/Integer;", "setZIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;", "describeContents", "equals", "other", "", "hashCode", "toString", "update", "", "style", "writeToParcel", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class Style implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String bgColor;
    private String borderColor;
    private Float borderRadius;
    private Float borderWidth;
    private ContentSize contentSize;
    private Boolean fixed;
    private Boolean needScrollEvent;
    private Float opacity;
    private String overflow;
    private List<Double> padding;
    private Float rotate;
    private Float scaleX;
    private Float scaleY;
    private Integer zIndex;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.coverview.model.Style$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/Style$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<Style> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Style createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new Style(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Style[] newArray(int size) {
            return new Style[size];
        }
    }

    public Style(String str, String str2, Float f, Float f2, ContentSize contentSize, Boolean bool, Boolean bool2, Float f3, String str3, List<Double> list, Float f4, Float f5, Float f6, Integer num) {
        this.bgColor = str;
        this.borderColor = str2;
        this.borderRadius = f;
        this.borderWidth = f2;
        this.contentSize = contentSize;
        this.fixed = bool;
        this.needScrollEvent = bool2;
        this.opacity = f3;
        this.overflow = str3;
        this.padding = list;
        this.rotate = f4;
        this.scaleX = f5;
        this.scaleY = f6;
        this.zIndex = num;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    public final List<Double> component10() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Float getRotate() {
        return this.rotate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Float getScaleX() {
        return this.scaleX;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Float getScaleY() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getBorderRadius() {
        return this.borderRadius;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getBorderWidth() {
        return this.borderWidth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContentSize getContentSize() {
        return this.contentSize;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getFixed() {
        return this.fixed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getNeedScrollEvent() {
        return this.needScrollEvent;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Float getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOverflow() {
        return this.overflow;
    }

    public final Style copy(String bgColor, String borderColor, Float borderRadius, Float borderWidth, ContentSize contentSize, Boolean fixed, Boolean needScrollEvent, Float opacity, String overflow, List<Double> padding, Float rotate, Float scaleX, Float scaleY, Integer zIndex) {
        return new Style(bgColor, borderColor, borderRadius, borderWidth, contentSize, fixed, needScrollEvent, opacity, overflow, padding, rotate, scaleX, scaleY, zIndex);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Style)) {
            return false;
        }
        Style style = (Style) other;
        return Intrinsics.areEqual(this.bgColor, style.bgColor) && Intrinsics.areEqual(this.borderColor, style.borderColor) && Intrinsics.areEqual((Object) this.borderRadius, (Object) style.borderRadius) && Intrinsics.areEqual((Object) this.borderWidth, (Object) style.borderWidth) && Intrinsics.areEqual(this.contentSize, style.contentSize) && Intrinsics.areEqual(this.fixed, style.fixed) && Intrinsics.areEqual(this.needScrollEvent, style.needScrollEvent) && Intrinsics.areEqual((Object) this.opacity, (Object) style.opacity) && Intrinsics.areEqual(this.overflow, style.overflow) && Intrinsics.areEqual(this.padding, style.padding) && Intrinsics.areEqual((Object) this.rotate, (Object) style.rotate) && Intrinsics.areEqual((Object) this.scaleX, (Object) style.scaleX) && Intrinsics.areEqual((Object) this.scaleY, (Object) style.scaleY) && Intrinsics.areEqual(this.zIndex, style.zIndex);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Float getBorderRadius() {
        return this.borderRadius;
    }

    public final Float getBorderWidth() {
        return this.borderWidth;
    }

    public final ContentSize getContentSize() {
        return this.contentSize;
    }

    public final Boolean getFixed() {
        return this.fixed;
    }

    public final Boolean getNeedScrollEvent() {
        return this.needScrollEvent;
    }

    public final Float getOpacity() {
        return this.opacity;
    }

    public final String getOverflow() {
        return this.overflow;
    }

    public final List<Double> getPadding() {
        return this.padding;
    }

    public final Float getRotate() {
        return this.rotate;
    }

    public final Float getScaleX() {
        return this.scaleX;
    }

    public final Float getScaleY() {
        return this.scaleY;
    }

    public final Integer getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        String str = this.bgColor;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.borderColor;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Float f = this.borderRadius;
        int iHashCode3 = (iHashCode2 + (f != null ? f.hashCode() : 0)) * 31;
        Float f2 = this.borderWidth;
        int iHashCode4 = (iHashCode3 + (f2 != null ? f2.hashCode() : 0)) * 31;
        ContentSize contentSize = this.contentSize;
        int iHashCode5 = (iHashCode4 + (contentSize != null ? contentSize.hashCode() : 0)) * 31;
        Boolean bool = this.fixed;
        int iHashCode6 = (iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.needScrollEvent;
        int iHashCode7 = (iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Float f3 = this.opacity;
        int iHashCode8 = (iHashCode7 + (f3 != null ? f3.hashCode() : 0)) * 31;
        String str3 = this.overflow;
        int iHashCode9 = (iHashCode8 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<Double> list = this.padding;
        int iHashCode10 = (iHashCode9 + (list != null ? list.hashCode() : 0)) * 31;
        Float f4 = this.rotate;
        int iHashCode11 = (iHashCode10 + (f4 != null ? f4.hashCode() : 0)) * 31;
        Float f5 = this.scaleX;
        int iHashCode12 = (iHashCode11 + (f5 != null ? f5.hashCode() : 0)) * 31;
        Float f6 = this.scaleY;
        int iHashCode13 = (iHashCode12 + (f6 != null ? f6.hashCode() : 0)) * 31;
        Integer num = this.zIndex;
        return iHashCode13 + (num != null ? num.hashCode() : 0);
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setBorderRadius(Float f) {
        this.borderRadius = f;
    }

    public final void setBorderWidth(Float f) {
        this.borderWidth = f;
    }

    public final void setContentSize(ContentSize contentSize) {
        this.contentSize = contentSize;
    }

    public final void setFixed(Boolean bool) {
        this.fixed = bool;
    }

    public final void setNeedScrollEvent(Boolean bool) {
        this.needScrollEvent = bool;
    }

    public final void setOpacity(Float f) {
        this.opacity = f;
    }

    public final void setOverflow(String str) {
        this.overflow = str;
    }

    public final void setPadding(List<Double> list) {
        this.padding = list;
    }

    public final void setRotate(Float f) {
        this.rotate = f;
    }

    public final void setScaleX(Float f) {
        this.scaleX = f;
    }

    public final void setScaleY(Float f) {
        this.scaleY = f;
    }

    public final void setZIndex(Integer num) {
        this.zIndex = num;
    }

    public String toString() {
        return "Style(bgColor=" + this.bgColor + ", borderColor=" + this.borderColor + ", borderRadius=" + this.borderRadius + ", borderWidth=" + this.borderWidth + ", contentSize=" + this.contentSize + ", fixed=" + this.fixed + ", needScrollEvent=" + this.needScrollEvent + ", opacity=" + this.opacity + ", overflow=" + this.overflow + ", padding=" + this.padding + ", rotate=" + this.rotate + ", scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", zIndex=" + this.zIndex + ")";
    }

    public final void update(Style style) {
        Intrinsics.checkParameterIsNotNull(style, "style");
        String str = style.bgColor;
        if (str != null) {
            this.bgColor = str;
        }
        String str2 = style.borderColor;
        if (str2 != null) {
            this.borderColor = str2;
        }
        Float f = style.borderRadius;
        if (f != null) {
            this.borderRadius = Float.valueOf(f.floatValue());
        }
        Float f2 = style.borderWidth;
        if (f2 != null) {
            this.borderWidth = Float.valueOf(f2.floatValue());
        }
        ContentSize contentSize = style.contentSize;
        if (contentSize != null) {
            ContentSize contentSize2 = this.contentSize;
            if (contentSize2 == null) {
                this.contentSize = contentSize;
            } else if (contentSize2 != null) {
                contentSize2.update(contentSize);
            }
        }
        Boolean bool = style.fixed;
        if (bool != null) {
            bool.booleanValue();
            this.fixed = bool;
        }
        Boolean bool2 = style.needScrollEvent;
        if (bool2 != null) {
            bool2.booleanValue();
            this.needScrollEvent = bool2;
        }
        Float f3 = style.opacity;
        if (f3 != null) {
            this.opacity = Float.valueOf(f3.floatValue());
        }
        String str3 = style.overflow;
        if (str3 != null) {
            this.overflow = str3;
        }
        List<Double> list = style.padding;
        if (list != null) {
            this.padding = list;
        }
        Float f4 = style.rotate;
        if (f4 != null) {
            this.rotate = Float.valueOf(f4.floatValue());
        }
        Float f5 = style.scaleX;
        if (f5 != null) {
            this.scaleX = Float.valueOf(f5.floatValue());
        }
        Float f6 = style.scaleY;
        if (f6 != null) {
            this.scaleY = Float.valueOf(f6.floatValue());
        }
        Integer num = style.zIndex;
        if (num != null) {
            this.zIndex = Integer.valueOf(num.intValue());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeString(this.bgColor);
        parcel.writeString(this.borderColor);
        parcel.writeValue(this.borderRadius);
        parcel.writeValue(this.borderWidth);
        parcel.writeParcelable(this.contentSize, flags);
        parcel.writeValue(this.fixed);
        parcel.writeValue(this.needScrollEvent);
        parcel.writeValue(this.opacity);
        parcel.writeString(this.overflow);
        List<Double> list = this.padding;
        parcel.writeDoubleArray(list != null ? CollectionsKt.toDoubleArray(list) : null);
        parcel.writeValue(this.rotate);
        parcel.writeValue(this.scaleX);
        parcel.writeValue(this.scaleY);
        parcel.writeValue(this.zIndex);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Style(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        Object value = parcel.readValue(Float.TYPE.getClassLoader());
        Float f = (Float) (value instanceof Float ? value : null);
        Object value2 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f2 = (Float) (value2 instanceof Float ? value2 : null);
        ContentSize contentSize = (ContentSize) parcel.readParcelable(ContentSize.class.getClassLoader());
        Object value3 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool = (Boolean) (value3 instanceof Boolean ? value3 : null);
        Object value4 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool2 = (Boolean) (value4 instanceof Boolean ? value4 : null);
        Object value5 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f3 = (Float) (value5 instanceof Float ? value5 : null);
        String string3 = parcel.readString();
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        List<Double> list = dArrCreateDoubleArray != null ? ArraysKt.toList(dArrCreateDoubleArray) : null;
        Object value6 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f4 = (Float) (value6 instanceof Float ? value6 : null);
        Object value7 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f5 = (Float) (value7 instanceof Float ? value7 : null);
        Object value8 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f6 = (Float) (value8 instanceof Float ? value8 : null);
        Object value9 = parcel.readValue(Integer.TYPE.getClassLoader());
        this(string, string2, f, f2, contentSize, bool, bool2, f3, string3, list, f4, f5, f6, (Integer) (value9 instanceof Integer ? value9 : null));
    }
}
