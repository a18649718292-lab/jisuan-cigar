package com.finogeeks.mop.bluetooth;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/mop/bluetooth/BluetoothService;", "", "uuid", "", "characteristics", "", "Lcom/finogeeks/mop/bluetooth/BluetoothCharacteristic;", "(Ljava/lang/String;Ljava/util/List;)V", "getCharacteristics", "()Ljava/util/List;", "getUuid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class BluetoothService {
    private final List<BluetoothCharacteristic> characteristics;
    private final String uuid;

    public BluetoothService(String uuid, List<BluetoothCharacteristic> characteristics) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        Intrinsics.checkParameterIsNotNull(characteristics, "characteristics");
        this.uuid = uuid;
        this.characteristics = characteristics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BluetoothService copy$default(BluetoothService bluetoothService, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bluetoothService.uuid;
        }
        if ((i & 2) != 0) {
            list = bluetoothService.characteristics;
        }
        return bluetoothService.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public final List<BluetoothCharacteristic> component2() {
        return this.characteristics;
    }

    public final BluetoothService copy(String uuid, List<BluetoothCharacteristic> characteristics) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        Intrinsics.checkParameterIsNotNull(characteristics, "characteristics");
        return new BluetoothService(uuid, characteristics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BluetoothService)) {
            return false;
        }
        BluetoothService bluetoothService = (BluetoothService) other;
        return Intrinsics.areEqual(this.uuid, bluetoothService.uuid) && Intrinsics.areEqual(this.characteristics, bluetoothService.characteristics);
    }

    public final List<BluetoothCharacteristic> getCharacteristics() {
        return this.characteristics;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        String str = this.uuid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<BluetoothCharacteristic> list = this.characteristics;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "BluetoothService(uuid=" + this.uuid + ", characteristics=" + this.characteristics + ")";
    }
}
