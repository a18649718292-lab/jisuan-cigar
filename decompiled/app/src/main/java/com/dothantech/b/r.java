package com.dothantech.b;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import kotlin.UByte;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {
    private /* synthetic */ BluetoothGatt a;
    private /* synthetic */ BluetoothGattCharacteristic b;
    private /* synthetic */ byte[] c;
    private /* synthetic */ e.a d;

    r(e.a aVar, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        this.d = aVar;
        this.a = bluetoothGatt;
        this.b = bluetoothGattCharacteristic;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.this.a(this.a)) {
            if (this.b == e.this.j) {
                byte[] bArr = this.c;
                byte b = bArr[0];
                if (b == 1) {
                    e.this.l += bArr[1] & UByte.MAX_VALUE;
                    if (e.a.b()) {
                        e.a.c("MyBluetoothGattCallback Credit Count is changed to " + e.this.l);
                    }
                    e.this.b(260, e.this.l, null);
                    return;
                }
                if (b == 2) {
                    e.this.h = ((bArr[1] & UByte.MAX_VALUE) | ((bArr[2] & UByte.MAX_VALUE) << 8)) - 3;
                    if (e.a.b()) {
                        e.a.c("MyBluetoothGattCallback Credit mPackageMTU is changed to " + e.this.h);
                    }
                    e.this.b(259, e.this.h, null);
                    return;
                }
                return;
            }
            if (this.b == e.this.f) {
                e.this.b(258, 0, this.c);
            }
        }
    }
}
