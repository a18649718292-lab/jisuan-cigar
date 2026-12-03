package com.finogeeks.lib.applet.f.f.d;

/* JADX INFO: compiled from: VersionNeededToExtract.java */
/* JADX INFO: loaded from: classes.dex */
public enum g {
    DEFAULT(10),
    DEFLATE_COMPRESSED(20),
    ZIP_64_FORMAT(45),
    AES_ENCRYPTED(51);

    private int b;

    g(int i) {
        this.b = i;
    }

    public int a() {
        return this.b;
    }
}
