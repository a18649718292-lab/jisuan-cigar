package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements IDzPrinter.IActionCallback {
    final /* synthetic */ IDzPrinter.IActionCallback a;
    final /* synthetic */ DzPrinter b;
    private boolean c = true;
    private final Runnable d = new b(this);
    private /* synthetic */ com.dothantech.e.a e;

    a(DzPrinter dzPrinter, IDzPrinter.IActionCallback iActionCallback, com.dothantech.e.a aVar) {
        this.b = dzPrinter;
        this.a = iActionCallback;
        this.e = aVar;
    }

    static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.c = false;
        return false;
    }

    @Override // com.dothantech.printer.IDzPrinter.IActionCallback
    public final void onProgress(IDzPrinter.GeneralProgress generalProgress, Object obj) {
        int i = n.b[generalProgress.ordinal()];
        if (i == 1) {
            this.b.postRunnableDelayed(this.d, 5000L);
            IDzPrinter.IActionCallback iActionCallback = this.a;
            if (iActionCallback != null) {
                try {
                    iActionCallback.onProgress(generalProgress, null);
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (i == 2) {
            IDzPrinter.PrinterAddress printerAddress = obj instanceof IDzPrinter.PrinterAddress ? (IDzPrinter.PrinterAddress) obj : null;
            if (printerAddress == null || !this.e.a(printerAddress.shownName)) {
                return;
            }
            this.c = false;
            this.b.removeCallbacks(this.d);
            this.b.cancel(131072);
            this.b.connect(printerAddress, this.a);
            return;
        }
        if (i == 3) {
            this.b.removeCallbacks(this.d);
            IDzPrinter.IActionCallback iActionCallback2 = this.a;
            if (iActionCallback2 != null) {
                try {
                    iActionCallback2.onProgress(generalProgress, null);
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (i != 4) {
            return;
        }
        this.b.removeCallbacks(this.d);
        IDzPrinter.IActionCallback iActionCallback3 = this.a;
        if (iActionCallback3 == null || !this.c) {
            return;
        }
        try {
            iActionCallback3.onProgress(generalProgress, null);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }
}
