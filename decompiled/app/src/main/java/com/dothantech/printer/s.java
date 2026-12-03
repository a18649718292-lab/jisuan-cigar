package com.dothantech.printer;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class s implements Runnable {
    private /* synthetic */ DzPrinter a;

    s(DzPrinter dzPrinter) {
        this.a = dzPrinter;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0064 A[Catch: all -> 0x0073, TryCatch #2 {, blocks: (B:35:0x005a, B:37:0x0064, B:40:0x0071, B:39:0x006e), top: B:52:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[Catch: all -> 0x0073, TryCatch #2 {, blocks: (B:35:0x005a, B:37:0x0064, B:40:0x0071, B:39:0x006e), top: B:52:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        BluetoothSocket bluetoothSocket;
        String str;
        BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord;
        synchronized (this.a.LOCK$50ec9bf9) {
            bluetoothSocket = null;
            str = this.a.l != null ? this.a.l.macAddress : null;
        }
        BluetoothDevice bluetoothDeviceA = str != null ? com.dothantech.b.b.a(str) : null;
        if (bluetoothDeviceA != null) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException unused) {
            }
            synchronized (this.a.LOCK$50ec9bf9) {
                if (this.a.e != Thread.currentThread()) {
                    return;
                }
                try {
                    bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDeviceA.createRfcommSocketToServiceRecord(com.dothantech.b.b.a);
                    try {
                        bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
                    } catch (Throwable unused2) {
                        if (bluetoothSocketCreateRfcommSocketToServiceRecord != null) {
                            com.dothantech.b.b.a(bluetoothSocketCreateRfcommSocketToServiceRecord);
                        }
                        synchronized (this.a.LOCK$50ec9bf9) {
                            if (this.a.e == Thread.currentThread()) {
                                this.a.sendMessage(8388608, bluetoothSocket);
                            } else if (bluetoothSocket != null) {
                                com.dothantech.b.b.a(bluetoothSocket);
                            }
                        }
                    }
                } catch (Throwable unused3) {
                    bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                }
                bluetoothSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            }
        }
        synchronized (this.a.LOCK$50ec9bf9) {
            if (this.a.e == Thread.currentThread()) {
                this.a.sendMessage(8388608, bluetoothSocket);
            } else if (bluetoothSocket != null) {
                com.dothantech.b.b.a(bluetoothSocket);
            }
        }
    }
}
