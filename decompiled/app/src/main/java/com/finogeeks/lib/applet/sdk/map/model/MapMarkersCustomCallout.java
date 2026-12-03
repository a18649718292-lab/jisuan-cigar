package com.finogeeks.lib.applet.sdk.map.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapMarkersCustomCallout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0013H\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/model/MapMarkersCustomCallout;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "mapId", "", "customCallout", "", "Lcom/finogeeks/lib/applet/sdk/map/model/CustomCalloutCoverParams;", "(Ljava/lang/String;Ljava/util/List;)V", "getCustomCallout", "()Ljava/util/List;", "getMapId", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class MapMarkersCustomCallout implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<CustomCalloutCoverParams> customCallout;
    private final String mapId;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.map.model.MapMarkersCustomCallout$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MapMarkersCustomCallout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/model/MapMarkersCustomCallout$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/sdk/map/model/MapMarkersCustomCallout;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/sdk/map/model/MapMarkersCustomCallout;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<MapMarkersCustomCallout> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapMarkersCustomCallout createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new MapMarkersCustomCallout(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapMarkersCustomCallout[] newArray(int size) {
            return new MapMarkersCustomCallout[size];
        }
    }

    public MapMarkersCustomCallout(String mapId, List<CustomCalloutCoverParams> list) {
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        this.mapId = mapId;
        this.customCallout = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MapMarkersCustomCallout copy$default(MapMarkersCustomCallout mapMarkersCustomCallout, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mapMarkersCustomCallout.mapId;
        }
        if ((i & 2) != 0) {
            list = mapMarkersCustomCallout.customCallout;
        }
        return mapMarkersCustomCallout.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMapId() {
        return this.mapId;
    }

    public final List<CustomCalloutCoverParams> component2() {
        return this.customCallout;
    }

    public final MapMarkersCustomCallout copy(String mapId, List<CustomCalloutCoverParams> customCallout) {
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        return new MapMarkersCustomCallout(mapId, customCallout);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapMarkersCustomCallout)) {
            return false;
        }
        MapMarkersCustomCallout mapMarkersCustomCallout = (MapMarkersCustomCallout) other;
        return Intrinsics.areEqual(this.mapId, mapMarkersCustomCallout.mapId) && Intrinsics.areEqual(this.customCallout, mapMarkersCustomCallout.customCallout);
    }

    public final List<CustomCalloutCoverParams> getCustomCallout() {
        return this.customCallout;
    }

    public final String getMapId() {
        return this.mapId;
    }

    public int hashCode() {
        String str = this.mapId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<CustomCalloutCoverParams> list = this.customCallout;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MapMarkersCustomCallout(mapId=" + this.mapId + ", customCallout=" + this.customCallout + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeString(this.mapId);
        parcel.writeTypedList(this.customCallout);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MapMarkersCustomCallout(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string, "parcel.readString()!!");
        this(string, parcel.createTypedArrayList(CustomCalloutCoverParams.INSTANCE));
    }
}
