package com.finogeeks.mop.externallib.altbeacon.beacon.service.r;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: CycledLeScanCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a {
    void a();

    void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr);
}
