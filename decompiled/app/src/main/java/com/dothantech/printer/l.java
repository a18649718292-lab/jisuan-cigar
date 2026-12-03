package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class l implements Runnable {
    private /* synthetic */ DzPrinter a;

    l(DzPrinter dzPrinter) {
        this.a = dzPrinter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(true);
    }
}
