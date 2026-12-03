package com.dothantech.g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;

/* JADX INFO: compiled from: USBDeviceMonitor.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends BroadcastReceiver {
    private /* synthetic */ c a;

    e(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
        if (intent.getBooleanExtra("permission", false) && this.a.a.hasPermission(usbDevice) && this.a.c(usbDevice)) {
            this.a.a(usbDevice);
        }
    }
}
