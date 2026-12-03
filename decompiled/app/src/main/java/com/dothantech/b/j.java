package com.dothantech.b;

import android.bluetooth.BluetoothGatt;
import com.dothantech.printer.IDzPrinter;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {
    private /* synthetic */ BluetoothGatt a;
    private /* synthetic */ int b;
    private /* synthetic */ int c;
    private /* synthetic */ e.a d;

    j(e.a aVar, BluetoothGatt bluetoothGatt, int i, int i2) {
        this.d = aVar;
        this.a = bluetoothGatt;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.this.a(this.a)) {
            if (this.b == 0) {
                e.this.b(1, this.c, null);
                if (this.c != 0) {
                    return;
                }
            }
            e.this.a(IDzPrinter.PrinterState.Disconnected);
        }
    }
}
