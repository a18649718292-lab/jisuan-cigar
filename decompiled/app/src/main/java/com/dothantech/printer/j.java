package com.dothantech.printer;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends BroadcastReceiver {
    final /* synthetic */ DzPrinter a;

    j(DzPrinter dzPrinter) {
        this.a = dzPrinter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.a.j != null) {
            String action = intent.getAction();
            if ("android.bluetooth.device.action.FOUND".equalsIgnoreCase(action) || "android.bluetooth.device.action.NAME_CHANGED".equalsIgnoreCase(action)) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (DzPrinter.a.a() && bluetoothDevice != null) {
                    DzPrinter.a.b(String.format("SPP discovery: %s, %s, %s", bluetoothDevice.getName(), bluetoothDevice.getAddress(), com.dothantech.b.b.b(bluetoothDevice)));
                }
                IDzPrinter2.DiscoveriedPrinter discoveriedPrinterA = DzPrinter.a(bluetoothDevice, DzPrinter.a(intent));
                if (discoveriedPrinterA != null) {
                    this.a.postRunnable(new k(this, discoveriedPrinterA));
                }
            }
        }
    }
}
