package com.finogeeks.lib.applet.p004e.k;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ReadHandler.java */
/* JADX INFO: loaded from: classes.dex */
class e {
    private final BufferedInputStream a;
    private final ByteArrayOutputStream b = new ByteArrayOutputStream();

    public e(InputStream inputStream, f fVar) {
        this.a = new BufferedInputStream(inputStream, 1024);
    }

    public void a(d dVar) throws IOException {
        a aVar = new a();
        do {
            aVar.a(this.a);
            this.b.write(aVar.i, 0, (int) aVar.g);
            if (aVar.a) {
                byte[] byteArray = this.b.toByteArray();
                dVar.a(aVar.e, byteArray, byteArray.length);
                this.b.reset();
            }
        } while (aVar.e != 8);
    }
}
