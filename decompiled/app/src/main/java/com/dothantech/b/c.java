package com.dothantech.b;

import com.dothantech.common.ab;
import com.dothantech.printer.IDzPrinter;
import java.util.Comparator;

/* JADX INFO: compiled from: BluetoothUtils.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements Comparator<IDzPrinter.PrinterAddress> {
    c() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.PrinterAddress printerAddress2) {
        return ab.c(printerAddress.shownName, printerAddress2.shownName);
    }
}
