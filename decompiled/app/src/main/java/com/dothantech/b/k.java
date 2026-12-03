package com.dothantech.b;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class k implements Runnable {
    private /* synthetic */ BluetoothGatt a;
    private /* synthetic */ int b;
    private /* synthetic */ int c;
    private /* synthetic */ int d;
    private /* synthetic */ e.a e;

    k(e.a aVar, BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
        this.e = aVar;
        this.a = bluetoothGatt;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.this.a(this.a) && this.b == 0) {
            e.this.a_(this.c, this.d);
        }
    }
}
