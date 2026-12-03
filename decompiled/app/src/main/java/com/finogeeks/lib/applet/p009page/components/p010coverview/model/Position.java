package com.finogeeks.lib.applet.p009page.components.p010coverview.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.network.embedded.g4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 92\u00020\u0001:\u00019B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BM\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u0010Jb\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020-H\u0016J\u0013\u0010.\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u00020-HÖ\u0001J\b\u00102\u001a\u000203H\u0016J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0000J\u0018\u00107\u001a\u0002052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00108\u001a\u00020-H\u0016R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "height", "", "left", "top", "width", "offsetLeft", "offsetTop", "fixed", "", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;)V", "getFixed", "()Ljava/lang/Boolean;", "setFixed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getHeight", "()Ljava/lang/Float;", "setHeight", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getLeft", "setLeft", "getOffsetLeft", "setOffsetLeft", "getOffsetTop", "setOffsetTop", "getTop", "setTop", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;)Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "update", "", "position", "writeToParcel", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class Position implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Boolean fixed;
    private Float height;
    private Float left;
    private Float offsetLeft;
    private Float offsetTop;
    private Float top;
    private Float width;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.coverview.model.Position$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/Position$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<Position> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Position createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new Position(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Position[] newArray(int size) {
            return new Position[size];
        }
    }

    public Position(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool) {
        this.height = f;
        this.left = f2;
        this.top = f3;
        this.width = f4;
        this.offsetLeft = f5;
        this.offsetTop = f6;
        this.fixed = bool;
    }

    public static /* synthetic */ Position copy$default(Position position, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            f = position.height;
        }
        if ((i & 2) != 0) {
            f2 = position.left;
        }
        Float f7 = f2;
        if ((i & 4) != 0) {
            f3 = position.top;
        }
        Float f8 = f3;
        if ((i & 8) != 0) {
            f4 = position.width;
        }
        Float f9 = f4;
        if ((i & 16) != 0) {
            f5 = position.offsetLeft;
        }
        Float f10 = f5;
        if ((i & 32) != 0) {
            f6 = position.offsetTop;
        }
        Float f11 = f6;
        if ((i & 64) != 0) {
            bool = position.fixed;
        }
        return position.copy(f, f7, f8, f9, f10, f11, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getOffsetLeft() {
        return this.offsetLeft;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getOffsetTop() {
        return this.offsetTop;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getFixed() {
        return this.fixed;
    }

    public final Position copy(Float height, Float left, Float top, Float width, Float offsetLeft, Float offsetTop, Boolean fixed) {
        return new Position(height, left, top, width, offsetLeft, offsetTop, fixed);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Position)) {
            return false;
        }
        Position position = (Position) other;
        return Intrinsics.areEqual((Object) this.height, (Object) position.height) && Intrinsics.areEqual((Object) this.left, (Object) position.left) && Intrinsics.areEqual((Object) this.top, (Object) position.top) && Intrinsics.areEqual((Object) this.width, (Object) position.width) && Intrinsics.areEqual((Object) this.offsetLeft, (Object) position.offsetLeft) && Intrinsics.areEqual((Object) this.offsetTop, (Object) position.offsetTop) && Intrinsics.areEqual(this.fixed, position.fixed);
    }

    public final Boolean getFixed() {
        return this.fixed;
    }

    public final Float getHeight() {
        return this.height;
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

    public final Float getTop() {
        return this.top;
    }

    public final Float getWidth() {
        return this.width;
    }

    public int hashCode() {
        Float f = this.height;
        int iHashCode = (f != null ? f.hashCode() : 0) * 31;
        Float f2 = this.left;
        int iHashCode2 = (iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31;
        Float f3 = this.top;
        int iHashCode3 = (iHashCode2 + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.width;
        int iHashCode4 = (iHashCode3 + (f4 != null ? f4.hashCode() : 0)) * 31;
        Float f5 = this.offsetLeft;
        int iHashCode5 = (iHashCode4 + (f5 != null ? f5.hashCode() : 0)) * 31;
        Float f6 = this.offsetTop;
        int iHashCode6 = (iHashCode5 + (f6 != null ? f6.hashCode() : 0)) * 31;
        Boolean bool = this.fixed;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setFixed(Boolean bool) {
        this.fixed = bool;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setLeft(Float f) {
        this.left = f;
    }

    public final void setOffsetLeft(Float f) {
        this.offsetLeft = f;
    }

    public final void setOffsetTop(Float f) {
        this.offsetTop = f;
    }

    public final void setTop(Float f) {
        this.top = f;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public String toString() {
        return "Position(offsetLeft=" + this.offsetLeft + ", offsetTop=" + this.offsetTop + ", left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ", fixed=" + this.fixed + g4.l;
    }

    public final void update(Position position) {
        Intrinsics.checkParameterIsNotNull(position, "position");
        Float f = position.height;
        if (f != null) {
            this.height = Float.valueOf(f.floatValue());
        }
        Float f2 = position.left;
        if (f2 != null) {
            this.left = Float.valueOf(f2.floatValue());
        }
        Float f3 = position.top;
        if (f3 != null) {
            this.top = Float.valueOf(f3.floatValue());
        }
        Float f4 = position.width;
        if (f4 != null) {
            this.width = Float.valueOf(f4.floatValue());
        }
        Float f5 = position.offsetLeft;
        if (f5 != null) {
            this.offsetLeft = Float.valueOf(f5.floatValue());
        }
        Float f6 = position.offsetTop;
        if (f6 != null) {
            this.offsetTop = Float.valueOf(f6.floatValue());
        }
        Boolean bool = position.fixed;
        if (bool != null) {
            bool.booleanValue();
            this.fixed = bool;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeValue(this.height);
        parcel.writeValue(this.left);
        parcel.writeValue(this.top);
        parcel.writeValue(this.width);
        parcel.writeValue(this.offsetLeft);
        parcel.writeValue(this.offsetTop);
        parcel.writeValue(this.fixed);
    }

    public /* synthetic */ Position(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5, f6, (i & 64) != 0 ? null : bool);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Position(Parcel parcel) {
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
        Object value7 = parcel.readValue(Boolean.TYPE.getClassLoader());
        this(f, f2, f3, f4, f5, f6, (Boolean) (value7 instanceof Boolean ? value7 : null));
    }
}
