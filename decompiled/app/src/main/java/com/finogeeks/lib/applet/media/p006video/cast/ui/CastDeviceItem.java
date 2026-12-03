package com.finogeeks.lib.applet.media.p006video.cast.ui;

import com.finogeeks.lib.applet.media.p006video.cast.bean.CastMediaDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastDeviceItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastDeviceItem;", "", "name", "", "device", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;", "isSelected", "", "isConnected", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;ZZ)V", "getDevice", "()Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;", "setDevice", "(Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;)V", "()Z", "setConnected", "(Z)V", "setSelected", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CastDeviceItem {
    private CastMediaDevice device;
    private boolean isConnected;
    private boolean isSelected;
    private final String name;

    public CastDeviceItem(String name, CastMediaDevice device, boolean z, boolean z2) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(device, "device");
        this.name = name;
        this.device = device;
        this.isSelected = z;
        this.isConnected = z2;
    }

    public static /* synthetic */ CastDeviceItem copy$default(CastDeviceItem castDeviceItem, String str, CastMediaDevice castMediaDevice, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = castDeviceItem.name;
        }
        if ((i & 2) != 0) {
            castMediaDevice = castDeviceItem.device;
        }
        if ((i & 4) != 0) {
            z = castDeviceItem.isSelected;
        }
        if ((i & 8) != 0) {
            z2 = castDeviceItem.isConnected;
        }
        return castDeviceItem.copy(str, castMediaDevice, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CastMediaDevice getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    public final CastDeviceItem copy(String name, CastMediaDevice device, boolean isSelected, boolean isConnected) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(device, "device");
        return new CastDeviceItem(name, device, isSelected, isConnected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastDeviceItem)) {
            return false;
        }
        CastDeviceItem castDeviceItem = (CastDeviceItem) other;
        return Intrinsics.areEqual(this.name, castDeviceItem.name) && Intrinsics.areEqual(this.device, castDeviceItem.device) && this.isSelected == castDeviceItem.isSelected && this.isConnected == castDeviceItem.isConnected;
    }

    public final CastMediaDevice getDevice() {
        return this.device;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        CastMediaDevice castMediaDevice = this.device;
        int iHashCode2 = (iHashCode + (castMediaDevice != null ? castMediaDevice.hashCode() : 0)) * 31;
        boolean z = this.isSelected;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode2 + r1) * 31;
        boolean z2 = this.isConnected;
        return i + (z2 ? 1 : z2);
    }

    public final boolean isConnected() {
        return this.isConnected;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setConnected(boolean z) {
        this.isConnected = z;
    }

    public final void setDevice(CastMediaDevice castMediaDevice) {
        Intrinsics.checkParameterIsNotNull(castMediaDevice, "<set-?>");
        this.device = castMediaDevice;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "CastDeviceItem(name=" + this.name + ", device=" + this.device + ", isSelected=" + this.isSelected + ", isConnected=" + this.isConnected + ")";
    }

    public /* synthetic */ CastDeviceItem(String str, CastMediaDevice castMediaDevice, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, castMediaDevice, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }
}
