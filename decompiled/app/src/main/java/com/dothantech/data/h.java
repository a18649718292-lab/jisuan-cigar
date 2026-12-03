package com.dothantech.data;

import android.os.Bundle;
import com.dothantech.printer.IDzPrinter;
import com.dothantech.printer.IDzPrinter2;
import com.dothantech.printer.aa;

/* JADX INFO: compiled from: ESCPOSPackage.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    private i.a a = new i.a();

    public h(aa aaVar, Bundle bundle) {
        if (bundle != null) {
            int i = bundle.getInt("PRINT_DENSITY", -1);
            if (i >= 0 && i <= 255) {
                this.a.a((byte) 67, (byte) i);
            }
            int i2 = bundle.getInt(IDzPrinter.PrintParamName.PRINT_SPEED, -1);
            if (i2 >= 0 && i2 <= 255) {
                this.a.a((byte) 68, (byte) i2);
            }
            int i3 = bundle.getInt(IDzPrinter.PrintParamName.GAP_TYPE, -1);
            if (i3 >= 0 && i3 <= 255) {
                this.a.a((byte) 66, (byte) i3);
            }
            int i4 = bundle.getInt("GAP_LENGTH_01MM", -1);
            if (i4 >= 0) {
                if (i4 > 16383) {
                    int iMin = Math.min(i4, 4194303);
                    this.a.a(new f((byte) 69, new byte[]{(byte) ((iMin >>> 16) | 192), (byte) (iMin >>> 8), (byte) iMin}));
                } else {
                    this.a.a(new f((byte) 69, (short) i4, true));
                }
            }
            int i5 = bundle.getInt(IDzPrinter2.PrinterParamName.MOTOR_MODE, -1);
            if (i5 >= 0 && i5 <= 255) {
                this.a.a((byte) 71, (byte) i5);
            }
        }
        this.a.a(aaVar.a());
    }
}
