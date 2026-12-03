package com.finogeeks.lib.applet.p004e.k;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: WriteHandler.java */
/* JADX INFO: loaded from: classes.dex */
class k {
    private final BufferedOutputStream a;

    public k(OutputStream outputStream) {
        this.a = new BufferedOutputStream(outputStream, 1024);
    }

    public synchronized void a(a aVar, j jVar) {
        try {
            aVar.a(this.a);
            this.a.flush();
            jVar.onSuccess();
        } catch (IOException e) {
            jVar.a(e);
        }
    }
}
