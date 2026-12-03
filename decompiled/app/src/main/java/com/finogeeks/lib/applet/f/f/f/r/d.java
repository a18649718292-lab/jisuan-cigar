package com.finogeeks.lib.applet.f.f.f.r;

/* JADX INFO: compiled from: CompressionMethod.java */
/* JADX INFO: loaded from: classes.dex */
public enum d {
    STORE(0),
    DEFLATE(8),
    AES_INTERNAL_ONLY(99);

    private int b;

    d(int i) {
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public static d a(int i) throws com.finogeeks.lib.applet.f.f.c.a {
        for (d dVar : values()) {
            if (dVar.a() == i) {
                return dVar;
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Unknown compression method", com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.UNKNOWN_COMPRESSION_METHOD);
    }
}
