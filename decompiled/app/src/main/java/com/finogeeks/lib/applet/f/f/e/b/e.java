package com.finogeeks.lib.applet.f.f.e.b;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: DeflaterOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class e extends c {
    private byte[] c;
    protected Deflater d;

    public e(b bVar, com.finogeeks.lib.applet.f.f.f.r.c cVar) {
        super(bVar);
        this.c = new byte[4096];
        this.d = new Deflater(cVar.a(), true);
    }

    private void c() throws IOException {
        Deflater deflater = this.d;
        byte[] bArr = this.c;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            super.write(this.c, 0, iDeflate);
        }
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.c
    public void a() throws IOException {
        if (!this.d.finished()) {
            this.d.finish();
            while (!this.d.finished()) {
                c();
            }
        }
        this.d.end();
        super.a();
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.c, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.c, java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.c, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.d.setInput(bArr, i, i2);
        while (!this.d.needsInput()) {
            c();
        }
    }
}
