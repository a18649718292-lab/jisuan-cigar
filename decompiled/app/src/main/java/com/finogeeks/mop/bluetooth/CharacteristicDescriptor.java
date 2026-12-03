package com.finogeeks.mop.bluetooth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\nJ<\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/mop/bluetooth/CharacteristicDescriptor;", "", "uuid", "", "permission", "Lcom/finogeeks/mop/bluetooth/DescriptorPermission;", "value", "isBase64", "", "(Ljava/lang/String;Lcom/finogeeks/mop/bluetooth/DescriptorPermission;Ljava/lang/String;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPermission", "()Lcom/finogeeks/mop/bluetooth/DescriptorPermission;", "getUuid", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/finogeeks/mop/bluetooth/DescriptorPermission;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/finogeeks/mop/bluetooth/CharacteristicDescriptor;", "equals", "other", "hashCode", "", "toString", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CharacteristicDescriptor {
    private final Boolean isBase64;
    private final DescriptorPermission permission;
    private final String uuid;
    private final String value;

    public CharacteristicDescriptor(String uuid, DescriptorPermission descriptorPermission, String str, Boolean bool) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        this.uuid = uuid;
        this.permission = descriptorPermission;
        this.value = str;
        this.isBase64 = bool;
    }

    public static /* synthetic */ CharacteristicDescriptor copy$default(CharacteristicDescriptor characteristicDescriptor, String str, DescriptorPermission descriptorPermission, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = characteristicDescriptor.uuid;
        }
        if ((i & 2) != 0) {
            descriptorPermission = characteristicDescriptor.permission;
        }
        if ((i & 4) != 0) {
            str2 = characteristicDescriptor.value;
        }
        if ((i & 8) != 0) {
            bool = characteristicDescriptor.isBase64;
        }
        return characteristicDescriptor.copy(str, descriptorPermission, str2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DescriptorPermission getPermission() {
        return this.permission;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsBase64() {
        return this.isBase64;
    }

    public final CharacteristicDescriptor copy(String uuid, DescriptorPermission permission, String value, Boolean isBase64) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        return new CharacteristicDescriptor(uuid, permission, value, isBase64);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacteristicDescriptor)) {
            return false;
        }
        CharacteristicDescriptor characteristicDescriptor = (CharacteristicDescriptor) other;
        return Intrinsics.areEqual(this.uuid, characteristicDescriptor.uuid) && Intrinsics.areEqual(this.permission, characteristicDescriptor.permission) && Intrinsics.areEqual(this.value, characteristicDescriptor.value) && Intrinsics.areEqual(this.isBase64, characteristicDescriptor.isBase64);
    }

    public final DescriptorPermission getPermission() {
        return this.permission;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.uuid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        DescriptorPermission descriptorPermission = this.permission;
        int iHashCode2 = (iHashCode + (descriptorPermission != null ? descriptorPermission.hashCode() : 0)) * 31;
        String str2 = this.value;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.isBase64;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isBase64() {
        return this.isBase64;
    }

    public String toString() {
        return "CharacteristicDescriptor(uuid=" + this.uuid + ", permission=" + this.permission + ", value=" + this.value + ", isBase64=" + this.isBase64 + ")";
    }
}
