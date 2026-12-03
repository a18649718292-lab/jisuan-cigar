package com.finogeeks.lib.applet.f.f.f;

/* JADX INFO: compiled from: AESExtraDataRecord.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends o {
    private int b;
    private com.finogeeks.lib.applet.f.f.f.r.b c;
    private String d;
    private com.finogeeks.lib.applet.f.f.f.r.a e;
    private com.finogeeks.lib.applet.f.f.f.r.d f;

    public a() {
        a(com.finogeeks.lib.applet.f.f.d.c.AES_EXTRA_DATA_RECORD);
        this.b = 7;
        this.c = com.finogeeks.lib.applet.f.f.f.r.b.TWO;
        this.d = "AE";
        this.e = com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_256;
        this.f = com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE;
    }

    public void a(int i) {
        this.b = i;
    }

    public com.finogeeks.lib.applet.f.f.f.r.a b() {
        return this.e;
    }

    public com.finogeeks.lib.applet.f.f.f.r.b c() {
        return this.c;
    }

    public com.finogeeks.lib.applet.f.f.f.r.d d() {
        return this.f;
    }

    public int e() {
        return this.b;
    }

    public String f() {
        return this.d;
    }

    public void a(com.finogeeks.lib.applet.f.f.f.r.b bVar) {
        this.c = bVar;
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(com.finogeeks.lib.applet.f.f.f.r.a aVar) {
        this.e = aVar;
    }

    public void a(com.finogeeks.lib.applet.f.f.f.r.d dVar) {
        this.f = dVar;
    }
}
