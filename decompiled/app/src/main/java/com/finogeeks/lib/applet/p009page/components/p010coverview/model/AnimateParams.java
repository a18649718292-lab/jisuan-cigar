package com.finogeeks.lib.applet.p009page.components.p010coverview.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B'\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u001aH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/AnimateParams;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "duration", "", "easing", "", "finalStyle", "Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle;", "viewId", "(JLjava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle;Ljava/lang/String;)V", "getDuration", "()J", "getEasing", "()Ljava/lang/String;", "getFinalStyle", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/FinalStyle;", "getViewId", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AnimateParams implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long duration;
    private final String easing;
    private final FinalStyle finalStyle;
    private final String viewId;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.coverview.model.AnimateParams$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/AnimateParams$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/AnimateParams;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/page/components/coverview/model/AnimateParams;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<AnimateParams> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnimateParams createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new AnimateParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnimateParams[] newArray(int size) {
            return new AnimateParams[size];
        }
    }

    public AnimateParams(long j, String easing, FinalStyle finalStyle, String viewId) {
        Intrinsics.checkParameterIsNotNull(easing, "easing");
        Intrinsics.checkParameterIsNotNull(viewId, "viewId");
        this.duration = j;
        this.easing = easing;
        this.finalStyle = finalStyle;
        this.viewId = viewId;
    }

    public static /* synthetic */ AnimateParams copy$default(AnimateParams animateParams, long j, String str, FinalStyle finalStyle, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = animateParams.duration;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = animateParams.easing;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            finalStyle = animateParams.finalStyle;
        }
        FinalStyle finalStyle2 = finalStyle;
        if ((i & 8) != 0) {
            str2 = animateParams.viewId;
        }
        return animateParams.copy(j2, str3, finalStyle2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEasing() {
        return this.easing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FinalStyle getFinalStyle() {
        return this.finalStyle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    public final AnimateParams copy(long duration, String easing, FinalStyle finalStyle, String viewId) {
        Intrinsics.checkParameterIsNotNull(easing, "easing");
        Intrinsics.checkParameterIsNotNull(viewId, "viewId");
        return new AnimateParams(duration, easing, finalStyle, viewId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimateParams)) {
            return false;
        }
        AnimateParams animateParams = (AnimateParams) other;
        return this.duration == animateParams.duration && Intrinsics.areEqual(this.easing, animateParams.easing) && Intrinsics.areEqual(this.finalStyle, animateParams.finalStyle) && Intrinsics.areEqual(this.viewId, animateParams.viewId);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getEasing() {
        return this.easing;
    }

    public final FinalStyle getFinalStyle() {
        return this.finalStyle;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        long j = this.duration;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.easing;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        FinalStyle finalStyle = this.finalStyle;
        int iHashCode2 = (iHashCode + (finalStyle != null ? finalStyle.hashCode() : 0)) * 31;
        String str2 = this.viewId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AnimateParams(duration=" + this.duration + ", easing=" + this.easing + ", finalStyle=" + this.finalStyle + ", viewId=" + this.viewId + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeLong(this.duration);
        parcel.writeString(this.easing);
        parcel.writeParcelable(this.finalStyle, flags);
        parcel.writeString(this.viewId);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnimateParams(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        long j = parcel.readLong();
        String string = parcel.readString();
        if (string == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string, "parcel.readString()!!");
        FinalStyle finalStyle = (FinalStyle) parcel.readParcelable(FinalStyle.class.getClassLoader());
        String string2 = parcel.readString();
        if (string2 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string2, "parcel.readString()!!");
        this(j, string, finalStyle, string2);
    }
}
