package com.finogeeks.lib.applet.p009page.components.p010coverview.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 22\u00020\u0001:\u00012B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BU\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010Jn\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020'H\u0016J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020'HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001J\u0018\u0010/\u001a\u0002002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00101\u001a\u00020'H\u0016R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001b\u0010\u0010¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "left", "", "opacity", "rotate", "scaleX", "scaleY", "top", "offsetLeft", "offsetTop", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "getLeft", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getOffsetLeft", "setOffsetLeft", "(Ljava/lang/Float;)V", "getOffsetTop", "setOffsetTop", "getOpacity", "getRotate", "getScaleX", "getScaleY", "getTop", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FinalStyle implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Float left;
    private Float offsetLeft;
    private Float offsetTop;
    private final Float opacity;
    private final Float rotate;
    private final Float scaleX;
    private final Float scaleY;
    private final Float top;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.coverview.model.FinalStyle$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<FinalStyle> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FinalStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new FinalStyle(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FinalStyle[] newArray(int size) {
            return new FinalStyle[size];
        }
    }

    public FinalStyle(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8) {
        this.left = f;
        this.opacity = f2;
        this.rotate = f3;
        this.scaleX = f4;
        this.scaleY = f5;
        this.top = f6;
        this.offsetLeft = f7;
        this.offsetTop = f8;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getRotate() {
        return this.rotate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getScaleX() {
        return this.scaleX;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getScaleY() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getOffsetLeft() {
        return this.offsetLeft;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Float getOffsetTop() {
        return this.offsetTop;
    }

    public final FinalStyle copy(Float left, Float opacity, Float rotate, Float scaleX, Float scaleY, Float top, Float offsetLeft, Float offsetTop) {
        return new FinalStyle(left, opacity, rotate, scaleX, scaleY, top, offsetLeft, offsetTop);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinalStyle)) {
            return false;
        }
        FinalStyle finalStyle = (FinalStyle) other;
        return Intrinsics.areEqual((Object) this.left, (Object) finalStyle.left) && Intrinsics.areEqual((Object) this.opacity, (Object) finalStyle.opacity) && Intrinsics.areEqual((Object) this.rotate, (Object) finalStyle.rotate) && Intrinsics.areEqual((Object) this.scaleX, (Object) finalStyle.scaleX) && Intrinsics.areEqual((Object) this.scaleY, (Object) finalStyle.scaleY) && Intrinsics.areEqual((Object) this.top, (Object) finalStyle.top) && Intrinsics.areEqual((Object) this.offsetLeft, (Object) finalStyle.offsetLeft) && Intrinsics.areEqual((Object) this.offsetTop, (Object) finalStyle.offsetTop);
    }

    public final Float getLeft() {
        return this.left;
    }

    public final Float getOffsetLeft() {
        return this.offsetLeft;
    }

    public final Float getOffsetTop() {
        return this.offsetTop;
    }

    public final Float getOpacity() {
        return this.opacity;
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

    public final Float getTop() {
        return this.top;
    }

    public int hashCode() {
        Float f = this.left;
        int iHashCode = (f != null ? f.hashCode() : 0) * 31;
        Float f2 = this.opacity;
        int iHashCode2 = (iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31;
        Float f3 = this.rotate;
        int iHashCode3 = (iHashCode2 + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.scaleX;
        int iHashCode4 = (iHashCode3 + (f4 != null ? f4.hashCode() : 0)) * 31;
        Float f5 = this.scaleY;
        int iHashCode5 = (iHashCode4 + (f5 != null ? f5.hashCode() : 0)) * 31;
        Float f6 = this.top;
        int iHashCode6 = (iHashCode5 + (f6 != null ? f6.hashCode() : 0)) * 31;
        Float f7 = this.offsetLeft;
        int iHashCode7 = (iHashCode6 + (f7 != null ? f7.hashCode() : 0)) * 31;
        Float f8 = this.offsetTop;
        return iHashCode7 + (f8 != null ? f8.hashCode() : 0);
    }

    public final void setOffsetLeft(Float f) {
        this.offsetLeft = f;
    }

    public final void setOffsetTop(Float f) {
        this.offsetTop = f;
    }

    public String toString() {
        return "FinalStyle(left=" + this.left + ", opacity=" + this.opacity + ", rotate=" + this.rotate + ", scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", top=" + this.top + ", offsetLeft=" + this.offsetLeft + ", offsetTop=" + this.offsetTop + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeValue(this.left);
        parcel.writeValue(this.opacity);
        parcel.writeValue(this.rotate);
        parcel.writeValue(this.scaleX);
        parcel.writeValue(this.scaleY);
        parcel.writeValue(this.top);
        parcel.writeValue(this.offsetLeft);
        parcel.writeValue(this.offsetTop);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FinalStyle(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        Object value = parcel.readValue(Float.TYPE.getClassLoader());
        Float f = (Float) (value instanceof Float ? value : null);
        Object value2 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f2 = (Float) (value2 instanceof Float ? value2 : null);
        Object value3 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f3 = (Float) (value3 instanceof Float ? value3 : null);
        Object value4 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f4 = (Float) (value4 instanceof Float ? value4 : null);
        Object value5 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f5 = (Float) (value5 instanceof Float ? value5 : null);
        Object value6 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f6 = (Float) (value6 instanceof Float ? value6 : null);
        Object value7 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f7 = (Float) (value7 instanceof Float ? value7 : null);
        Object value8 = parcel.readValue(Float.TYPE.getClassLoader());
        this(f, f2, f3, f4, f5, f6, f7, (Float) (value8 instanceof Float ? value8 : null));
    }
}
