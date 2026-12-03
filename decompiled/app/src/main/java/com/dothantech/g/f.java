package com.dothantech.g;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import com.dothantech.data.j;

/* JADX INFO: compiled from: USBPackageReader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    protected final j a;
    protected UsbDeviceConnection b;
    protected final UsbEndpoint c;

    protected abstract void a();

    protected abstract void a(com.dothantech.data.f fVar);

    public f(UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint) {
        this(usbDeviceConnection, usbEndpoint, 8);
    }

    private f(UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint, int i) {
        this.a = new h(this);
        this.b = usbDeviceConnection;
        this.c = usbEndpoint;
        g gVar = new g(this);
        gVar.setPriority(8);
        gVar.start();
    }

    public final void b() {
        this.b = null;
    }

    public final void a(j.a aVar) {
        this.a.a(aVar);
    }

    protected final int b(byte[] bArr, int i) {
        return this.b.bulkTransfer(this.c, bArr, bArr.length, 30);
    }

    protected void a(byte[] bArr, int i) {
        this.a.a(bArr, i);
    }
}
