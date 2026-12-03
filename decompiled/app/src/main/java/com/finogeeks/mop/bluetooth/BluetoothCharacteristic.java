package com.finogeeks.mop.bluetooth;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003JZ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\t\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006'"}, d2 = {"Lcom/finogeeks/mop/bluetooth/BluetoothCharacteristic;", "", "uuid", "", "properties", "Lcom/finogeeks/mop/bluetooth/CharacteristicProperties;", "permission", "Lcom/finogeeks/mop/bluetooth/CharacteristicPermission;", "value", "isBase64", "", "descriptors", "", "Lcom/finogeeks/mop/bluetooth/CharacteristicDescriptor;", "(Ljava/lang/String;Lcom/finogeeks/mop/bluetooth/CharacteristicProperties;Lcom/finogeeks/mop/bluetooth/CharacteristicPermission;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getDescriptors", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPermission", "()Lcom/finogeeks/mop/bluetooth/CharacteristicPermission;", "getProperties", "()Lcom/finogeeks/mop/bluetooth/CharacteristicProperties;", "getUuid", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/finogeeks/mop/bluetooth/CharacteristicProperties;Lcom/finogeeks/mop/bluetooth/CharacteristicPermission;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/finogeeks/mop/bluetooth/BluetoothCharacteristic;", "equals", "other", "hashCode", "", "toString", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class BluetoothCharacteristic {
    private final List<CharacteristicDescriptor> descriptors;
    private final Boolean isBase64;
    private final CharacteristicPermission permission;
    private final CharacteristicProperties properties;
    private final String uuid;
    private final String value;

    public BluetoothCharacteristic(String uuid, CharacteristicProperties characteristicProperties, CharacteristicPermission characteristicPermission, String str, Boolean bool, List<CharacteristicDescriptor> list) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        this.uuid = uuid;
        this.properties = characteristicProperties;
        this.permission = characteristicPermission;
        this.value = str;
        this.isBase64 = bool;
        this.descriptors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BluetoothCharacteristic copy$default(BluetoothCharacteristic bluetoothCharacteristic, String str, CharacteristicProperties characteristicProperties, CharacteristicPermission characteristicPermission, String str2, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bluetoothCharacteristic.uuid;
        }
        if ((i & 2) != 0) {
            characteristicProperties = bluetoothCharacteristic.properties;
        }
        CharacteristicProperties characteristicProperties2 = characteristicProperties;
        if ((i & 4) != 0) {
            characteristicPermission = bluetoothCharacteristic.permission;
        }
        CharacteristicPermission characteristicPermission2 = characteristicPermission;
        if ((i & 8) != 0) {
            str2 = bluetoothCharacteristic.value;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            bool = bluetoothCharacteristic.isBase64;
        }
        Boolean bool2 = bool;
        if ((i & 32) != 0) {
            list = bluetoothCharacteristic.descriptors;
        }
        return bluetoothCharacteristic.copy(str, characteristicProperties2, characteristicPermission2, str3, bool2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharacteristicProperties getProperties() {
        return this.properties;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharacteristicPermission getPermission() {
        return this.permission;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsBase64() {
        return this.isBase64;
    }

    public final List<CharacteristicDescriptor> component6() {
        return this.descriptors;
    }

    public final BluetoothCharacteristic copy(String uuid, CharacteristicProperties properties, CharacteristicPermission permission, String value, Boolean isBase64, List<CharacteristicDescriptor> descriptors) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        return new BluetoothCharacteristic(uuid, properties, permission, value, isBase64, descriptors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BluetoothCharacteristic)) {
            return false;
        }
        BluetoothCharacteristic bluetoothCharacteristic = (BluetoothCharacteristic) other;
        return Intrinsics.areEqual(this.uuid, bluetoothCharacteristic.uuid) && Intrinsics.areEqual(this.properties, bluetoothCharacteristic.properties) && Intrinsics.areEqual(this.permission, bluetoothCharacteristic.permission) && Intrinsics.areEqual(this.value, bluetoothCharacteristic.value) && Intrinsics.areEqual(this.isBase64, bluetoothCharacteristic.isBase64) && Intrinsics.areEqual(this.descriptors, bluetoothCharacteristic.descriptors);
    }

    public final List<CharacteristicDescriptor> getDescriptors() {
        return this.descriptors;
    }

    public final CharacteristicPermission getPermission() {
        return this.permission;
    }

    public final CharacteristicProperties getProperties() {
        return this.properties;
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
        CharacteristicProperties characteristicProperties = this.properties;
        int iHashCode2 = (iHashCode + (characteristicProperties != null ? characteristicProperties.hashCode() : 0)) * 31;
        CharacteristicPermission characteristicPermission = this.permission;
        int iHashCode3 = (iHashCode2 + (characteristicPermission != null ? characteristicPermission.hashCode() : 0)) * 31;
        String str2 = this.value;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.isBase64;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        List<CharacteristicDescriptor> list = this.descriptors;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final Boolean isBase64() {
        return this.isBase64;
    }

    public String toString() {
        return "BluetoothCharacteristic(uuid=" + this.uuid + ", properties=" + this.properties + ", permission=" + this.permission + ", value=" + this.value + ", isBase64=" + this.isBase64 + ", descriptors=" + this.descriptors + ")";
    }
}
