package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements Runnable {
    private /* synthetic */ a a;

    b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, false);
        this.a.b.cancel(131072);
        if (this.a.a != null) {
            try {
                this.a.a.onProgress(IDzPrinter.GeneralProgress.Timeout, null);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
