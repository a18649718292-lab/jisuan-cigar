package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {
    private /* synthetic */ com.dothantech.data.f a;
    private /* synthetic */ DzPrinter b;

    e(DzPrinter dzPrinter, com.dothantech.data.f fVar) {
        this.b = dzPrinter;
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a(this.a);
    }
}
