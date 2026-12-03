package com.finogeeks.lib.applet.netdisk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetDiskUploadResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/netdisk/NetDiskOldUploadResponse;", "", "netdiskID", "", "resourceID", "(Ljava/lang/String;Ljava/lang/String;)V", "getNetdiskID", "()Ljava/lang/String;", "getResourceID", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class NetDiskOldUploadResponse {
    private final String netdiskID;
    private final String resourceID;

    public NetDiskOldUploadResponse(String netdiskID, String resourceID) {
        Intrinsics.checkParameterIsNotNull(netdiskID, "netdiskID");
        Intrinsics.checkParameterIsNotNull(resourceID, "resourceID");
        this.netdiskID = netdiskID;
        this.resourceID = resourceID;
    }

    public static /* synthetic */ NetDiskOldUploadResponse copy$default(NetDiskOldUploadResponse netDiskOldUploadResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = netDiskOldUploadResponse.netdiskID;
        }
        if ((i & 2) != 0) {
            str2 = netDiskOldUploadResponse.resourceID;
        }
        return netDiskOldUploadResponse.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNetdiskID() {
        return this.netdiskID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceID() {
        return this.resourceID;
    }

    public final NetDiskOldUploadResponse copy(String netdiskID, String resourceID) {
        Intrinsics.checkParameterIsNotNull(netdiskID, "netdiskID");
        Intrinsics.checkParameterIsNotNull(resourceID, "resourceID");
        return new NetDiskOldUploadResponse(netdiskID, resourceID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetDiskOldUploadResponse)) {
            return false;
        }
        NetDiskOldUploadResponse netDiskOldUploadResponse = (NetDiskOldUploadResponse) other;
        return Intrinsics.areEqual(this.netdiskID, netDiskOldUploadResponse.netdiskID) && Intrinsics.areEqual(this.resourceID, netDiskOldUploadResponse.resourceID);
    }

    public final String getNetdiskID() {
        return this.netdiskID;
    }

    public final String getResourceID() {
        return this.resourceID;
    }

    public int hashCode() {
        String str = this.netdiskID;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.resourceID;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "NetDiskOldUploadResponse(netdiskID=" + this.netdiskID + ", resourceID=" + this.resourceID + ")";
    }
}
