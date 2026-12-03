package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements Runnable {
    private /* synthetic */ String a;
    private /* synthetic */ IDzPrinter.PrinterState b;
    private /* synthetic */ DzPrinter c;

    f(DzPrinter dzPrinter, String str, IDzPrinter.PrinterState printerState) {
        this.c = dzPrinter;
        this.a = str;
        this.b = printerState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.a, this.b);
    }
}
