package com.finogeeks.lib.applet.f.f.e.b;

import com.finogeeks.lib.applet.f.f.f.q;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: AesCipherOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class a extends b<com.finogeeks.lib.applet.f.f.b.b> {
    private byte[] d;
    private int e;

    public a(j jVar, q qVar, char[] cArr) {
        super(jVar, qVar, cArr);
        this.d = new byte[16];
        this.e = 0;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.b, java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.e.b.b
    public com.finogeeks.lib.applet.f.f.b.b a(OutputStream outputStream, q qVar, char[] cArr) throws IOException {
        com.finogeeks.lib.applet.f.f.b.b bVar = new com.finogeeks.lib.applet.f.f.b.b(cArr, qVar.a());
        a(bVar);
        return bVar;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.b, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.b, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.e;
        int i5 = 16 - i4;
        if (i2 >= i5) {
            System.arraycopy(bArr, i, this.d, i4, i5);
            byte[] bArr2 = this.d;
            super.write(bArr2, 0, bArr2.length);
            int i6 = 16 - this.e;
            int i7 = i2 - i6;
            this.e = 0;
            if (i7 != 0 && (i3 = i7 % 16) != 0) {
                System.arraycopy(bArr, (i7 + i6) - i3, this.d, 0, i3);
                this.e = i3;
                i7 -= i3;
            }
            super.write(bArr, i6, i7);
            return;
        }
        System.arraycopy(bArr, i, this.d, i4, i2);
        this.e += i2;
    }

    private void a(com.finogeeks.lib.applet.f.f.b.b bVar) throws IOException {
        a(bVar.c());
        a(bVar.a());
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.b
    public void a() throws IOException {
        int i = this.e;
        if (i != 0) {
            super.write(this.d, 0, i);
            this.e = 0;
        }
        a(b().b());
        super.a();
    }
}
