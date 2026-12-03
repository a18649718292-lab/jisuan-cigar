package com.dothantech.printer;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class q extends BroadcastReceiver {
    private /* synthetic */ DzPrinter a;

    q(DzPrinter dzPrinter) {
        this.a = dzPrinter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equalsIgnoreCase("android.bluetooth.adapter.action.STATE_CHANGED")) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
            switch (intExtra) {
                case 10:
                    DzPrinter.a.c("BluetoothAdapter.STATE_OFF");
                    break;
                case 11:
                    DzPrinter.a.c("BluetoothAdapter.STATE_TURNING_ON");
                    this.a.a(intExtra);
                    break;
                case 12:
                    DzPrinter.a.c("BluetoothAdapter.STATE_ON");
                    this.a.a(intExtra);
                    break;
                case 13:
                    DzPrinter.a.c("BluetoothAdapter.STATE_TURNING_OFF");
                    this.a.a(intExtra);
                    break;
            }
        }
        if (intent.getAction().equalsIgnoreCase("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
            int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.REASON", -1);
            switch (intExtra2) {
                case 10:
                    DzPrinter.a.c("BluetoothDevice.BOND_NONE " + bluetoothDevice.toString());
                    this.a.a(bluetoothDevice, intExtra2, intExtra3);
                    break;
                case 11:
                    DzPrinter.a.c("BluetoothDevice.BOND_BONDING " + bluetoothDevice.toString());
                    this.a.a(bluetoothDevice, intExtra2, intExtra3);
                    break;
                case 12:
                    DzPrinter.a.c("BluetoothDevice.BOND_BONDED " + bluetoothDevice.toString());
                    this.a.a(bluetoothDevice, intExtra2, intExtra3);
                    break;
            }
        }
        if (intent.getAction().equalsIgnoreCase("android.bluetooth.device.action.PAIRING_REQUEST")) {
            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            DzPrinter.a.c("BluetoothDevice.ACTION_PAIRING_REQUEST " + bluetoothDevice2.toString());
            this.a.a(bluetoothDevice2, 10000, -1);
        }
    }
}
