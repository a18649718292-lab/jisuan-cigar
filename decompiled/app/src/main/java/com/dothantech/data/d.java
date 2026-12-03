package com.dothantech.data;

import com.dothantech.b.s;
import com.dothantech.printer.IDzPrinter;
import com.dothantech.printer.IDzPrinter2;
import com.dothantech.printer.ab;

/* JADX INFO: compiled from: Command.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static int[] a = {2, 3, 0};
    private static int[] b = {22, 12};
    private static int[] c = {17, 1};
    private static IDzPrinter2.PrinterParam d = new IDzPrinter2.PrinterParam(2, "DPXX-XXXXXXXX", "2.0", "2.0.20160118", "", 0, s.a(ab.a.a, com.umeng.ccg.c.n), s.a(ab.a.b, 384), 5, 15, 15, 5, 2, 5, 5, 2, 300, 0, 15, 17, a, b, c, "", "", "", 0, 0, 0, 0, 0, 0, 0);

    public static IDzPrinter2.PrinterParam a(IDzPrinter.PrinterAddress printerAddress) {
        IDzPrinter2.PrinterParam printerParamM206clone = d.m206clone();
        if (printerAddress != null) {
            printerParamM206clone.deviceAddress = printerAddress.macAddress;
            printerParamM206clone.deviceAddrType = IDzPrinter.AddressType.value(printerAddress.addressType);
            printerParamM206clone.deviceName = printerAddress.shownName;
            com.dothantech.b.b.a aVar = new com.dothantech.b.b.a();
            com.dothantech.b.b.a(printerParamM206clone.deviceName, aVar);
            printerParamM206clone.printerDPI = aVar.d;
        }
        return printerParamM206clone;
    }
}
