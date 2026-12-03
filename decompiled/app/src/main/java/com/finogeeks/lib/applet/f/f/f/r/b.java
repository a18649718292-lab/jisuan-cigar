package com.finogeeks.lib.applet.f.f.f.r;

/* JADX INFO: compiled from: AesVersion.java */
/* JADX INFO: loaded from: classes.dex */
public enum b {
    ONE(1),
    TWO(2);

    private int b;

    b(int i) {
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public static b a(int i) {
        for (b bVar : values()) {
            if (bVar.b == i) {
                return bVar;
            }
        }
        throw new IllegalArgumentException("Unsupported Aes version");
    }
}
