package com.dothantech.printer;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class x extends com.dothantech.g.a {
    private /* synthetic */ DzPrinter c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x(DzPrinter dzPrinter, UsbDevice usbDevice, UsbDeviceConnection usbDeviceConnection, com.dothantech.g.a.C0011a c0011a) {
        super(usbDevice, usbDeviceConnection, c0011a);
        this.c = dzPrinter;
    }

    @Override // com.dothantech.data.e
    public final void a(IDzPrinter.PrinterState printerState) {
        this.c.a(this, d(), printerState);
    }

    @Override // com.dothantech.data.e
    public final void a(com.dothantech.data.f fVar) {
        this.c.a(this, fVar);
    }
}
