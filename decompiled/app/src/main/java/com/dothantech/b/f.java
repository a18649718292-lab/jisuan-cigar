package com.dothantech.b;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.Build;
import com.dothantech.b.e.a;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements Runnable {
    private /* synthetic */ BluetoothDevice a;
    private /* synthetic */ e b;

    f(e eVar, BluetoothDevice bluetoothDevice) {
        this.b = eVar;
        this.a = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothGatt bluetoothGattConnectGatt;
        if (this.b.c()) {
            this.b.a(this, 10L);
            return;
        }
        this.b.a(269484032);
        if (Build.VERSION.SDK_INT >= 26) {
            bluetoothGattConnectGatt = this.a.connectGatt(this.b.b, false, this.b.new a(), 2, 2);
        } else if (Build.VERSION.SDK_INT >= 23) {
            bluetoothGattConnectGatt = this.a.connectGatt(this.b.b, false, this.b.new a(), 2);
        } else {
            bluetoothGattConnectGatt = this.a.connectGatt(this.b.b, false, this.b.new a());
        }
        if (bluetoothGattConnectGatt == null) {
            this.b.b();
            return;
        }
        synchronized (this.b) {
            this.b.c = this.a;
            this.b.d = bluetoothGattConnectGatt;
            this.b.g = 23;
            this.b.h = 20;
            this.b.i = 5;
            this.b.e = null;
            this.b.f = null;
            this.b.j = null;
            this.b.k = 0;
            this.b.l = 0;
        }
    }
}
