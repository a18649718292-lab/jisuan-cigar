package com.dothantech.b;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {
    private /* synthetic */ byte[] a;
    private /* synthetic */ boolean b;
    private /* synthetic */ e c;

    i(e eVar, byte[] bArr, boolean z) {
        this.c = eVar;
        this.a = bArr;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.b(this.b);
    }
}
