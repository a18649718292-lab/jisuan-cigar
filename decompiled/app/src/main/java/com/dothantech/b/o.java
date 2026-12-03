package com.dothantech.b;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class o implements Runnable {
    private /* synthetic */ BluetoothGatt a;
    private /* synthetic */ int b;
    private /* synthetic */ int c;
    private /* synthetic */ e.a d;

    o(e.a aVar, BluetoothGatt bluetoothGatt, int i, int i2) {
        this.d = aVar;
        this.a = bluetoothGatt;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.this.a(this.a)) {
            if (this.b == 0) {
                e.this.h = Math.min(this.c, e.this.g) - 3;
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback mPackageMTU is changed to " + e.this.h);
                }
                e.this.b(4, 0, Integer.valueOf(this.c));
                return;
            }
            e.this.b(4, 257, Integer.valueOf(this.c));
        }
    }
}
