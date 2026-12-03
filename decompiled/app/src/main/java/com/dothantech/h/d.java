package com.dothantech.h;

/* JADX INFO: compiled from: FormatException.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends f {
    private static final d c;

    static {
        d dVar = new d();
        c = dVar;
        dVar.setStackTrace(b);
    }

    private d() {
    }

    public static d a() {
        return a ? new d() : c;
    }
}
