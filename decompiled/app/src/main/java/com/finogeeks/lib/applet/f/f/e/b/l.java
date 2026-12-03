package com.finogeeks.lib.applet.f.f.e.b;

import com.finogeeks.lib.applet.f.f.f.q;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ZipStandardCipherOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class l extends b<com.finogeeks.lib.applet.f.f.b.h> {
    public l(j jVar, q qVar, char[] cArr) {
        super(jVar, qVar, cArr);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.b, java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.e.b.b
    public com.finogeeks.lib.applet.f.f.b.h a(OutputStream outputStream, q qVar, char[] cArr) throws IOException {
        com.finogeeks.lib.applet.f.f.b.h hVar = new com.finogeeks.lib.applet.f.f.b.h(cArr, a(qVar));
        a(hVar.a());
        return hVar;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.b, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.b, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        super.write(bArr, i, i2);
    }

    private long a(q qVar) {
        if (qVar.u()) {
            return (com.finogeeks.lib.applet.f.f.i.g.d(qVar.l()) & 65535) << 16;
        }
        return qVar.g();
    }
}
