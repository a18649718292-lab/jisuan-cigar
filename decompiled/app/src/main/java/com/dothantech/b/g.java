package com.dothantech.b;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements Runnable {
    private /* synthetic */ e a;

    g(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.b(512, 0, null) != 2) {
            this.a.b();
        }
    }
}
