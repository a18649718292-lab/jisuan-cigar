package com.dothantech.g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;

/* JADX INFO: compiled from: USBDeviceMonitor.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends BroadcastReceiver {
    private /* synthetic */ c a;

    d(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action)) {
            UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
            if (this.a.c(usbDevice)) {
                this.a.e(usbDevice);
                return;
            }
            return;
        }
        if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
            UsbDevice usbDevice2 = (UsbDevice) intent.getParcelableExtra("device");
            if (this.a.c(usbDevice2)) {
                this.a.b(usbDevice2);
            }
        }
    }
}
