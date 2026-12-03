package com.finogeeks.lib.applet.p004e.f.g;

import com.finogeeks.lib.applet.p004e.f.h.a;

/* JADX INFO: compiled from: ConsolePeerManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    private static b d;

    private b() {
    }

    public static synchronized b b() {
        if (d == null) {
            d = new b();
        }
        return d;
    }
}
