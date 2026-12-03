package com.dothantech.g;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.text.TextUtils;
import com.dothantech.b.s;
import com.dothantech.printer.ab;
import java.util.HashMap;

/* JADX INFO: compiled from: USBDeviceMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public final UsbManager a;
    private Context c;
    private boolean b = s.a(ab.a.p, true);
    private BroadcastReceiver d = new d(this);
    private BroadcastReceiver e = new e(this);

    protected abstract void a(UsbDevice usbDevice);

    protected abstract void b(UsbDevice usbDevice);

    public c(Context context) {
        this.c = context;
        UsbManager usbManager = (UsbManager) context.getSystemService("usb");
        this.a = usbManager;
        if (usbManager == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        if (Build.VERSION.SDK_INT >= 34) {
            context.registerReceiver(this.d, intentFilter, 4);
        } else {
            context.registerReceiver(this.d, intentFilter);
        }
        IntentFilter intentFilter2 = new IntentFilter("com.dothantech.usb.action");
        if (Build.VERSION.SDK_INT >= 34) {
            context.registerReceiver(this.e, intentFilter2, 4);
        } else {
            context.registerReceiver(this.e, intentFilter2);
        }
    }

    public final void a() {
        this.c.unregisterReceiver(this.d);
        this.c.unregisterReceiver(this.e);
    }

    public static UsbDeviceConnection a(UsbManager usbManager, UsbDevice usbDevice) {
        if (usbManager != null && usbDevice != null) {
            try {
                return usbManager.openDevice(usbDevice);
            } catch (Throwable th) {
                a.a.f(th.getMessage());
            }
        }
        return null;
    }

    public static void a(UsbDeviceConnection usbDeviceConnection) {
        if (usbDeviceConnection != null) {
            try {
                usbDeviceConnection.close();
            } catch (Throwable th) {
                a.a.f(th.getMessage());
            }
        }
    }

    public static String d(UsbDevice usbDevice) {
        if (usbDevice == null) {
            return null;
        }
        try {
            return usbDevice.getDeviceName();
        } catch (Throwable th) {
            a.a.f(th.getMessage());
            return null;
        }
    }

    public final UsbDevice b() {
        UsbManager usbManager = this.a;
        if (usbManager == null) {
            return null;
        }
        try {
            HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
            if (deviceList == null) {
                return null;
            }
            for (UsbDevice usbDevice : deviceList.values()) {
                if (c(usbDevice)) {
                    return usbDevice;
                }
            }
        } catch (Throwable th) {
            a.a.f(th.getMessage());
        }
        return null;
    }

    public final UsbDevice a(String str, boolean z) {
        if (this.a != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap<String, UsbDevice> deviceList = this.a.getDeviceList();
                if (deviceList == null) {
                    return null;
                }
                for (UsbDevice usbDevice : deviceList.values()) {
                    if (com.dothantech.common.ab.a((CharSequence) str, (CharSequence) d(usbDevice)) && c(usbDevice)) {
                        return usbDevice;
                    }
                }
            } catch (Throwable th) {
                a.a.f(th.getMessage());
            }
        }
        return null;
    }

    public final UsbDevice b(String str, boolean z) {
        if (this.a == null) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                if (com.dothantech.common.ab.d(str, "DP23 ") || com.dothantech.common.ab.d(str, "DP26 ") || com.dothantech.common.ab.d(str, "DP27 ") || com.dothantech.common.ab.d(str, "DP28 ")) {
                    str = "DP20 " + str.substring(5);
                } else if (com.dothantech.common.ab.d(str, "DT60 ") || com.dothantech.common.ab.d(str, "DT63 ") || com.dothantech.common.ab.d(str, "DT66 ")) {
                    str = "DT20 " + str.substring(5);
                } else if (com.dothantech.common.ab.d(str, "DT60PLUS ") || com.dothantech.common.ab.d(str, "DT63PLUS ") || com.dothantech.common.ab.d(str, "DT66PLUS ")) {
                    str = "DT20PLUS " + str.substring(5);
                }
            }
            HashMap<String, UsbDevice> deviceList = this.a.getDeviceList();
            if (deviceList == null) {
                return null;
            }
            for (UsbDevice usbDevice : deviceList.values()) {
                if (TextUtils.isEmpty(str)) {
                    return usbDevice;
                }
                if (com.dothantech.common.ab.d(usbDevice.getProductName(), str) && c(usbDevice)) {
                    return usbDevice;
                }
            }
        } catch (Throwable th) {
            a.a.f(th.getMessage());
        }
        return null;
    }

    public final boolean e(UsbDevice usbDevice) {
        if (usbDevice != null && this.a != null) {
            if (com.dothantech.common.a.e() != com.dothantech.common.a.b.Visible && this.b) {
                return false;
            }
            try {
                if (this.a.hasPermission(usbDevice)) {
                    a(usbDevice);
                    return true;
                }
                this.a.requestPermission(usbDevice, PendingIntent.getBroadcast(this.c.getApplicationContext(), 0, new Intent("com.dothantech.usb.action").setPackage(this.c.getPackageName()), 33554432));
                return true;
            } catch (Throwable th) {
                a.a.f(th.getMessage());
            }
        }
        return false;
    }

    public boolean c(UsbDevice usbDevice) {
        if (usbDevice == null) {
            return false;
        }
        int vendorId = usbDevice.getVendorId();
        int productId = usbDevice.getProductId();
        if ((vendorId != 1155 || ((productId < 23056 || productId > 23087) && (productId < 23568 || productId > 23631))) && vendorId != 13619) {
            return false;
        }
        String strB = com.dothantech.common.ab.b(com.dothantech.common.ab.c(usbDevice.getManufacturerName()));
        return strB.indexOf("DETONG") >= 0 || strB.indexOf("THANMORE") >= 0 || strB.indexOf("DOTHANTECH") >= 0 || strB.indexOf("YINLIFUN") >= 0 || strB.indexOf("INNIFUN") >= 0 || strB.indexOf("INMIFUN") >= 0 || strB.indexOf("PINGJIANG") >= 0 || strB.indexOf("PINGDONG") >= 0;
    }
}
