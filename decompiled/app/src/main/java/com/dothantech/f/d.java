package com.dothantech.f;

import java.io.IOException;

/* JADX INFO: compiled from: SocketReader.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends Thread {
    private /* synthetic */ c a;

    d(c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                int i = this.a.b.read();
                if (i < 0) {
                    break;
                } else {
                    this.a.a((byte) i);
                }
            } catch (IOException unused) {
                c.a.d("read() exception!");
            }
        }
        c.a.d("read() return -1.");
        this.a.a();
    }
}
