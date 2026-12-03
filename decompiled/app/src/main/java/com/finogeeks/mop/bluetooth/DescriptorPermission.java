package com.finogeeks.mop.bluetooth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/mop/bluetooth/DescriptorPermission;", "", "write", "", "read", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getRead", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWrite", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/finogeeks/mop/bluetooth/DescriptorPermission;", "equals", "other", "hashCode", "", "toString", "", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class DescriptorPermission {
    private final Boolean read;
    private final Boolean write;

    public DescriptorPermission(Boolean bool, Boolean bool2) {
        this.write = bool;
        this.read = bool2;
    }

    public static /* synthetic */ DescriptorPermission copy$default(DescriptorPermission descriptorPermission, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = descriptorPermission.write;
        }
        if ((i & 2) != 0) {
            bool2 = descriptorPermission.read;
        }
        return descriptorPermission.copy(bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getWrite() {
        return this.write;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getRead() {
        return this.read;
    }

    public final DescriptorPermission copy(Boolean write, Boolean read) {
        return new DescriptorPermission(write, read);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DescriptorPermission)) {
            return false;
        }
        DescriptorPermission descriptorPermission = (DescriptorPermission) other;
        return Intrinsics.areEqual(this.write, descriptorPermission.write) && Intrinsics.areEqual(this.read, descriptorPermission.read);
    }

    public final Boolean getRead() {
        return this.read;
    }

    public final Boolean getWrite() {
        return this.write;
    }

    public int hashCode() {
        Boolean bool = this.write;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        Boolean bool2 = this.read;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "DescriptorPermission(write=" + this.write + ", read=" + this.read + ")";
    }
}
