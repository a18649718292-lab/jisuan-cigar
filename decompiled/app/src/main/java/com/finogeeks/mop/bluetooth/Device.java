package com.finogeeks.mop.bluetooth;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eHÆ\u0003Jz\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/finogeeks/mop/bluetooth/Device;", "", "name", "", "deviceId", "RSSI", "", "connectable", "", "advertisData", "advertisServiceUUIDs", "", "localName", "serviceData", "", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)V", "getRSSI", "()I", "getAdvertisData", "()Ljava/lang/String;", "getAdvertisServiceUUIDs", "()Ljava/util/List;", "getConnectable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeviceId", "getLocalName", "getName", "getServiceData", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)Lcom/finogeeks/mop/bluetooth/Device;", "equals", "other", "hashCode", "toString", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class Device {
    private final int RSSI;
    private final String advertisData;
    private final List<String> advertisServiceUUIDs;
    private final Boolean connectable;
    private final String deviceId;
    private final String localName;
    private final String name;
    private final Map<String, Object> serviceData;

    public Device(String name, String deviceId, int i, Boolean bool, String str, List<String> list, String str2, Map<String, ? extends Object> map) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(deviceId, "deviceId");
        this.name = name;
        this.deviceId = deviceId;
        this.RSSI = i;
        this.connectable = bool;
        this.advertisData = str;
        this.advertisServiceUUIDs = list;
        this.localName = str2;
        this.serviceData = map;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRSSI() {
        return this.RSSI;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getConnectable() {
        return this.connectable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAdvertisData() {
        return this.advertisData;
    }

    public final List<String> component6() {
        return this.advertisServiceUUIDs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLocalName() {
        return this.localName;
    }

    public final Map<String, Object> component8() {
        return this.serviceData;
    }

    public final Device copy(String name, String deviceId, int RSSI, Boolean connectable, String advertisData, List<String> advertisServiceUUIDs, String localName, Map<String, ? extends Object> serviceData) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(deviceId, "deviceId");
        return new Device(name, deviceId, RSSI, connectable, advertisData, advertisServiceUUIDs, localName, serviceData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Device)) {
            return false;
        }
        Device device = (Device) other;
        return Intrinsics.areEqual(this.name, device.name) && Intrinsics.areEqual(this.deviceId, device.deviceId) && this.RSSI == device.RSSI && Intrinsics.areEqual(this.connectable, device.connectable) && Intrinsics.areEqual(this.advertisData, device.advertisData) && Intrinsics.areEqual(this.advertisServiceUUIDs, device.advertisServiceUUIDs) && Intrinsics.areEqual(this.localName, device.localName) && Intrinsics.areEqual(this.serviceData, device.serviceData);
    }

    public final String getAdvertisData() {
        return this.advertisData;
    }

    public final List<String> getAdvertisServiceUUIDs() {
        return this.advertisServiceUUIDs;
    }

    public final Boolean getConnectable() {
        return this.connectable;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getLocalName() {
        return this.localName;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRSSI() {
        return this.RSSI;
    }

    public final Map<String, Object> getServiceData() {
        return this.serviceData;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.deviceId;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.RSSI) * 31;
        Boolean bool = this.connectable;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str3 = this.advertisData;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<String> list = this.advertisServiceUUIDs;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        String str4 = this.localName;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Map<String, Object> map = this.serviceData;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "Device(name=" + this.name + ", deviceId=" + this.deviceId + ", RSSI=" + this.RSSI + ", connectable=" + this.connectable + ", advertisData=" + this.advertisData + ", advertisServiceUUIDs=" + this.advertisServiceUUIDs + ", localName=" + this.localName + ", serviceData=" + this.serviceData + ")";
    }
}
