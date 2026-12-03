package com.finogeeks.lib.applet.sdk.map.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomCalloutCoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B/\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\nHÆ\u0003J8\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0018\u0010#\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u001bH\u0016R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/model/CustomCalloutCoverParams;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "markerId", "", "data", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "child", "", "(Ljava/lang/Long;Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;Ljava/util/List;)V", "getChild", "()Ljava/util/List;", "getData", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "getMarkerId", "()Ljava/lang/Long;", "setMarkerId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;Ljava/util/List;)Lcom/finogeeks/lib/applet/sdk/map/model/CustomCalloutCoverParams;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CustomCalloutCoverParams implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<CustomCalloutCoverParams> child;
    private final CoverParams data;
    private Long markerId;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.map.model.CustomCalloutCoverParams$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomCalloutCoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/model/CustomCalloutCoverParams$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/sdk/map/model/CustomCalloutCoverParams;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/sdk/map/model/CustomCalloutCoverParams;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<CustomCalloutCoverParams> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomCalloutCoverParams createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new CustomCalloutCoverParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomCalloutCoverParams[] newArray(int size) {
            return new CustomCalloutCoverParams[size];
        }
    }

    public CustomCalloutCoverParams() {
        this(null, null, null, 7, null);
    }

    public CustomCalloutCoverParams(Long l, CoverParams coverParams, List<CustomCalloutCoverParams> list) {
        this.markerId = l;
        this.data = coverParams;
        this.child = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomCalloutCoverParams copy$default(CustomCalloutCoverParams customCalloutCoverParams, Long l, CoverParams coverParams, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = customCalloutCoverParams.markerId;
        }
        if ((i & 2) != 0) {
            coverParams = customCalloutCoverParams.data;
        }
        if ((i & 4) != 0) {
            list = customCalloutCoverParams.child;
        }
        return customCalloutCoverParams.copy(l, coverParams, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getMarkerId() {
        return this.markerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CoverParams getData() {
        return this.data;
    }

    public final List<CustomCalloutCoverParams> component3() {
        return this.child;
    }

    public final CustomCalloutCoverParams copy(Long markerId, CoverParams data, List<CustomCalloutCoverParams> child) {
        return new CustomCalloutCoverParams(markerId, data, child);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomCalloutCoverParams)) {
            return false;
        }
        CustomCalloutCoverParams customCalloutCoverParams = (CustomCalloutCoverParams) other;
        return Intrinsics.areEqual(this.markerId, customCalloutCoverParams.markerId) && Intrinsics.areEqual(this.data, customCalloutCoverParams.data) && Intrinsics.areEqual(this.child, customCalloutCoverParams.child);
    }

    public final List<CustomCalloutCoverParams> getChild() {
        return this.child;
    }

    public final CoverParams getData() {
        return this.data;
    }

    public final Long getMarkerId() {
        return this.markerId;
    }

    public int hashCode() {
        Long l = this.markerId;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        CoverParams coverParams = this.data;
        int iHashCode2 = (iHashCode + (coverParams != null ? coverParams.hashCode() : 0)) * 31;
        List<CustomCalloutCoverParams> list = this.child;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setMarkerId(Long l) {
        this.markerId = l;
    }

    public String toString() {
        return "CustomCalloutCoverParams(markerId=" + this.markerId + ", data=" + this.data + ", child=" + this.child + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeValue(this.markerId);
        parcel.writeParcelable(this.data, flags);
        parcel.writeTypedList(this.child);
    }

    public /* synthetic */ CustomCalloutCoverParams(Long l, CoverParams coverParams, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : coverParams, (i & 4) != 0 ? null : list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomCalloutCoverParams(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        Object value = parcel.readValue(Long.TYPE.getClassLoader());
        this((Long) (value instanceof Long ? value : null), (CoverParams) parcel.readParcelable(CoverParams.class.getClassLoader()), parcel.createTypedArrayList(INSTANCE));
    }
}
