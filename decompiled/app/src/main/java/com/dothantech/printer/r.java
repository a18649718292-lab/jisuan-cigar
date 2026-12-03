package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {
    private /* synthetic */ IDzPrinter.PrinterInfo a;
    private /* synthetic */ DzPrinter b;

    r(DzPrinter dzPrinter, IDzPrinter.PrinterInfo printerInfo) {
        this.b = dzPrinter;
        this.a = printerInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.onPrinterDiscovery(DzPrinter.a(this.a.getPrinterAddress(), true), this.a);
    }
}
