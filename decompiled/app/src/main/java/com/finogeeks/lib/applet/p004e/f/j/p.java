package com.finogeeks.lib.applet.p004e.f.j;

import com.finogeeks.lib.applet.debugger.inspector.protocol.module.a;

/* JADX INFO: compiled from: ResourceTypeHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class p {
    private final j<a> a;

    public p() {
        j<a> jVar = new j<>();
        this.a = jVar;
        jVar.a("text/css", a.STYLESHEET);
        jVar.a("image/*", a.IMAGE);
        jVar.a("application/x-javascript", a.SCRIPT);
        jVar.a("text/javascript", a.XHR);
        jVar.a("application/json", a.XHR);
        jVar.a("text/*", a.DOCUMENT);
        jVar.a("*", a.OTHER);
    }

    public a a(String str) {
        return this.a.a(b(str));
    }

    public String b(String str) {
        int iIndexOf = str.indexOf(59);
        return iIndexOf >= 0 ? str.substring(0, iIndexOf) : str;
    }
}
