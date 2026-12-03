package com.dothantech.printer;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements BluetoothAdapter.LeScanCallback {
    final /* synthetic */ DzPrinter a;

    h(DzPrinter dzPrinter) {
        this.a = dzPrinter;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public final void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        if (bluetoothDevice != null && i >= DzPrinter.c && i <= 0) {
            String name = bluetoothDevice.getName();
            if (com.dothantech.b.b.a(name, (String) null) && this.a.k != null) {
                if (DzPrinter.a.a()) {
                    DzPrinter.a.b(String.format("BLE discovery: %s, %s, %s", name, bluetoothDevice.getAddress(), com.dothantech.b.b.b(bluetoothDevice)));
                }
                IDzPrinter2.DiscoveriedPrinter discoveriedPrinterA = DzPrinter.a(bluetoothDevice, Integer.valueOf(i));
                if (discoveriedPrinterA != null) {
                    this.a.postRunnable(new i(this, discoveriedPrinterA));
                }
            }
        }
    }
}
