package com.finogeeks.lib.applet.p004e.f.j;

import com.finogeeks.lib.applet.debugger.inspector.protocol.module.a;

/* JADX INFO: compiled from: PrettyPrinterDisplayType.java */
/* JADX INFO: loaded from: classes.dex */
public enum n {
    JSON(a.XHR),
    HTML(a.DOCUMENT),
    TEXT(a.DOCUMENT);

    private final a b;

    n(a aVar) {
        this.b = aVar;
    }

    public a a() {
        return this.b;
    }
}
