package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {
    private /* synthetic */ DzPrinter.g a;

    y(DzPrinter.g gVar) {
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (DzPrinter.this.k == null && DzPrinter.this.j == null) {
            this.a.b();
        } else {
            this.a.c();
            DzPrinter.this.postRunnableDelayed(this, 300L);
        }
    }
}
