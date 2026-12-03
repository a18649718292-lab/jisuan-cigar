package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: AltBeaconParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends g {
    public b() {
        this.v = new int[]{280};
        a("m:2-3=beac,i:4-19,i:20-21,i:22-23,p:24-24,d:25-25");
        this.u = "altbeacon";
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.g
    public c a(byte[] bArr, int i, BluetoothDevice bluetoothDevice) {
        return a(bArr, i, bluetoothDevice, new a());
    }
}
