package com.dothantech.printer;

import android.bluetooth.BluetoothSocket;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class t extends com.dothantech.b.s {
    private /* synthetic */ DzPrinter a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(DzPrinter dzPrinter, BluetoothSocket bluetoothSocket) {
        super(bluetoothSocket);
        this.a = dzPrinter;
    }

    @Override // com.dothantech.data.e
    public final void a(com.dothantech.data.f fVar) {
        this.a.a(this, fVar);
    }

    @Override // com.dothantech.data.e
    public final void a(IDzPrinter.PrinterState printerState) {
        this.a.a(this, d(), printerState);
    }
}
