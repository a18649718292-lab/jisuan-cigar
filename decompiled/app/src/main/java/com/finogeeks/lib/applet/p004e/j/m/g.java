package com.finogeeks.lib.applet.p004e.j.m;

import com.huawei.hms.network.embedded.x0;

/* JADX INFO: compiled from: LightHttpResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends e {
    public int c;
    public String d;
    public d e;

    @Override // com.finogeeks.lib.applet.p004e.j.m.e
    public void a() {
        super.a();
        this.c = -1;
        this.d = null;
        this.e = null;
    }

    public void b() {
        d dVar = this.e;
        if (dVar != null) {
            a(x0.KEY_CONTENT_TYPE, dVar.b());
            a("Content-Length", String.valueOf(this.e.a()));
        }
    }
}
