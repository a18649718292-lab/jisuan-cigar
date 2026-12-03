package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {
    private /* synthetic */ IDzPrinter2.DiscoveriedPrinter a;
    private /* synthetic */ h b;

    i(h hVar, IDzPrinter2.DiscoveriedPrinter discoveriedPrinter) {
        this.b = hVar;
        this.a = discoveriedPrinter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.a.k != null) {
            this.b.a.g.a(this.a, false);
            this.b.a.onPrinterDiscovery(this.a, IDzPrinter.GeneralProgress.Info);
            this.b.a.a(IDzPrinter.GeneralProgress.Info, this.a);
        }
    }
}
