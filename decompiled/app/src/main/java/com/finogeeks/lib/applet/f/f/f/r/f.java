package com.finogeeks.lib.applet.f.f.f.r;

/* JADX INFO: compiled from: RandomAccessFileMode.java */
/* JADX INFO: loaded from: classes.dex */
public enum f {
    READ("r"),
    WRITE("rw");

    private String b;

    f(String str) {
        this.b = str;
    }

    public String a() {
        return this.b;
    }
}
