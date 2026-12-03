package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements Runnable {
    private /* synthetic */ DzPrinter a;

    g(DzPrinter dzPrinter) {
        this.a = dzPrinter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.i.a(16777216, 1, IDzPrinter.GeneralProgress.Success);
    }
}
