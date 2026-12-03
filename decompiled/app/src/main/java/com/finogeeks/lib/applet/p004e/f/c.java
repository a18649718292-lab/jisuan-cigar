package com.finogeeks.lib.applet.p004e.f;

import android.content.Context;
import com.finogeeks.lib.applet.p004e.f.k.a;
import com.finogeeks.lib.applet.p004e.j.k;
import com.finogeeks.lib.applet.p004e.j.l;
import com.finogeeks.lib.applet.p004e.j.m.b;
import com.finogeeks.lib.applet.p004e.j.m.h;
import java.io.IOException;

/* JADX INFO: compiled from: DevtoolsSocketHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements l {
    private final Context a;
    private final Iterable<a> b;
    private final h c = a();

    public c(Context context, Iterable<a> iterable) {
        this.a = context;
        this.b = iterable;
    }

    private h a() {
        b bVar = new b();
        new b(this.a, "/inspector").a(bVar);
        bVar.a(new com.finogeeks.lib.applet.p004e.j.m.a("/inspector"), new com.finogeeks.lib.applet.p004e.k.h(new a(this.b)));
        return new h(bVar);
    }

    @Override // com.finogeeks.lib.applet.p004e.j.l
    public void a(k kVar) throws IOException {
        this.c.a(kVar);
    }
}
