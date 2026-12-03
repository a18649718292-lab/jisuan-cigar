package com.dothantech.b;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class q implements Runnable {
    private /* synthetic */ BluetoothGatt a;
    private /* synthetic */ int b;
    private /* synthetic */ e.a c;

    q(e.a aVar, BluetoothGatt bluetoothGatt, int i) {
        this.c = aVar;
        this.a = bluetoothGatt;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.this.a(this.a)) {
            e.this.b(257, this.b, null);
        }
    }
}
