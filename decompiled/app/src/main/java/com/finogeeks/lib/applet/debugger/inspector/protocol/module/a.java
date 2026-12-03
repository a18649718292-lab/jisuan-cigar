package com.finogeeks.lib.applet.debugger.inspector.protocol.module;

import com.finogeeks.lib.applet.p004e.h.b.b;

/* JADX INFO: compiled from: Page.java */
/* JADX INFO: loaded from: classes.dex */
public enum a {
    DOCUMENT("Document"),
    STYLESHEET("Stylesheet"),
    IMAGE("Image"),
    FONT("Font"),
    SCRIPT("Script"),
    XHR("XHR"),
    WEBSOCKET("WebSocket"),
    OTHER("Other");

    private final String b;

    a(String str) {
        this.b = str;
    }

    @b
    public String getProtocolValue() {
        return this.b;
    }
}
