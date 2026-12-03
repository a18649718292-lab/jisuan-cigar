package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class w implements Runnable {
    private /* synthetic */ IDzPrinter2.DiscoveriedPrinter a;
    private /* synthetic */ u b;

    w(u uVar, IDzPrinter2.DiscoveriedPrinter discoveriedPrinter) {
        this.b = uVar;
        this.a = discoveriedPrinter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.n.g.a(this.a, true);
        this.b.n.onPrinterDiscovery(this.a, IDzPrinter.GeneralProgress.Info);
    }
}
