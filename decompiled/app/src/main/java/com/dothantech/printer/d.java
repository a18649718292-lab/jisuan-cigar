package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements Runnable {
    private /* synthetic */ DzPrinter a;

    d(DzPrinter dzPrinter) {
        this.a = dzPrinter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (com.dothantech.common.a.e() != com.dothantech.common.a.b.Visible) {
            this.a.h.a(537001984);
            this.a.i.a(16777216, 0, IDzPrinter.GeneralProgress.Cancelled);
        }
    }
}
