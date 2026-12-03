package com.finogeeks.lib.applet.p004e.f.i;

import com.finogeeks.lib.applet.p004e.e.d;
import com.finogeeks.lib.applet.p004e.f.i.g.a;

/* JADX INFO: compiled from: JsonRpcException.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Exception {
    private final a b;

    public b(a aVar) {
        super(aVar.code + ": " + aVar.message);
        this.b = (a) d.a(aVar);
    }

    public a a() {
        return this.b;
    }
}
