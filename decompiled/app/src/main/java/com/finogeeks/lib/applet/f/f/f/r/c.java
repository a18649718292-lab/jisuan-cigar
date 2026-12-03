package com.finogeeks.lib.applet.f.f.f.r;

/* JADX INFO: compiled from: CompressionLevel.java */
/* JADX INFO: loaded from: classes.dex */
public enum c {
    FASTEST(1),
    FAST(3),
    NORMAL(5),
    MAXIMUM(7),
    ULTRA(9);

    private int b;

    c(int i) {
        this.b = i;
    }

    public int a() {
        return this.b;
    }
}
