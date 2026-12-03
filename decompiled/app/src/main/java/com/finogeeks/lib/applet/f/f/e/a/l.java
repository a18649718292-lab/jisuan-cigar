package com.finogeeks.lib.applet.f.f.e.a;

/* JADX INFO: compiled from: ZipStandardCipherInputStream.java */
/* JADX INFO: loaded from: classes.dex */
class l extends b<com.finogeeks.lib.applet.f.f.b.g> {
    public l(j jVar, com.finogeeks.lib.applet.f.f.f.k kVar, char[] cArr) {
        super(jVar, kVar, cArr);
    }

    private byte[] d() {
        byte[] bArr = new byte[12];
        a(bArr);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.e.a.b
    public com.finogeeks.lib.applet.f.f.b.g a(com.finogeeks.lib.applet.f.f.f.k kVar, char[] cArr) {
        return new com.finogeeks.lib.applet.f.f.b.g(cArr, kVar.f(), d());
    }
}
