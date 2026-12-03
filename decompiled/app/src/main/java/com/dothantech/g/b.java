package com.dothantech.g;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import com.dothantech.common.ab;
import com.dothantech.printer.IDzPrinter;
import com.umeng.analytics.pro.dn;
import kotlin.UByte;

/* JADX INFO: compiled from: DataChannelUSB.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends f {
    private /* synthetic */ a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(a aVar, UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint) {
        super(usbDeviceConnection, usbEndpoint);
        this.d = aVar;
    }

    @Override // com.dothantech.g.f
    protected final void a(com.dothantech.data.f fVar) {
        this.d.a(fVar);
    }

    @Override // com.dothantech.g.f
    protected final void a(byte[] bArr, int i) {
        if (this.d.b != 3) {
            this.a.a(bArr, 0, i);
            return;
        }
        if (i >= 2) {
            byte b = bArr[0];
            if (b == 30) {
                int i2 = bArr[1];
                int i3 = i2 & 255;
                if (i3 >= 192) {
                    int i4 = ((i2 & 63) << 8) + (bArr[2] & 255);
                    int i5 = i - 3;
                    if (i4 > i5) {
                        i4 = i5;
                    }
                    this.a.a(bArr, 3, i4);
                    return;
                }
                int i6 = i - 2;
                if (i3 > i6) {
                    i3 = i6;
                }
                this.a.a(bArr, 2, i3);
                return;
            }
            if (b < 16 || b >= 30) {
                return;
            }
            if ((bArr[1] & UByte.MAX_VALUE) >= 192) {
                if (a.a.c()) {
                    a.a.d("DEVLOG-" + (bArr[0] - dn.n) + " " + ab.a(bArr, 3, i));
                    return;
                }
                return;
            }
            if (a.a.c()) {
                a.a.d("DEVLOG-" + (bArr[0] - dn.n) + " " + ab.a(bArr, 2, i));
            }
        }
    }

    @Override // com.dothantech.g.f
    protected final void a() {
        this.d.a(IDzPrinter.PrinterState.Disconnected);
    }
}
