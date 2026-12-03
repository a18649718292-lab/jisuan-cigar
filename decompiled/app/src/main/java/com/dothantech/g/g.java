package com.dothantech.g;

/* JADX INFO: compiled from: USBPackageReader.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends Thread {
    private /* synthetic */ f a;

    g(f fVar) {
        this.a = fVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            int maxPacketSize = this.a.c.getMaxPacketSize();
            if (maxPacketSize <= 0) {
                maxPacketSize = 64;
            }
            byte[] bArr = new byte[maxPacketSize];
            while (this.a.b != null) {
                int iB = this.a.b(bArr, 30);
                if (iB > 0) {
                    this.a.a(bArr, iB);
                } else {
                    com.dothantech.common.a.a(1L);
                }
            }
        } catch (Throwable unused) {
            a.a.d("readData() exception!");
        }
        this.a.a();
    }
}
