package com.finogeeks.lib.applet.f.c.i0.g;

import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.v;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: RealResponseBody.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends d0 {

    @Nullable
    private final String c;
    private final long d;
    private final com.finogeeks.lib.applet.f.d.e e;

    public h(@Nullable String str, long j, com.finogeeks.lib.applet.f.d.e eVar) {
        this.c = str;
        this.d = j;
        this.e = eVar;
    }

    @Override // com.finogeeks.lib.applet.f.c.d0
    public long d() {
        return this.d;
    }

    @Override // com.finogeeks.lib.applet.f.c.d0
    public v e() {
        String str = this.c;
        if (str != null) {
            return v.b(str);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.f.c.d0
    public com.finogeeks.lib.applet.f.d.e q() {
        return this.e;
    }
}
