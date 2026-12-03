package com.dothantech.b;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class p implements Runnable {
    private /* synthetic */ BluetoothGatt a;
    private /* synthetic */ int b;
    private /* synthetic */ int c;
    private /* synthetic */ e.a d;

    p(e.a aVar, BluetoothGatt bluetoothGatt, int i, int i2) {
        this.d = aVar;
        this.a = bluetoothGatt;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.this.a(this.a)) {
            e.this.b(5, this.b, Integer.valueOf(this.c));
        }
    }
}
