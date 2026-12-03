package com.finogeeks.lib.applet.p004e.f.j;

import android.content.Context;
import com.finogeeks.lib.applet.p004e.f.h.c;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: NetworkPeerManager.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends com.finogeeks.lib.applet.p004e.f.h.a {
    private static m h;
    private final r d;
    private d e;
    private e f;
    private final c g;

    /* JADX INFO: compiled from: NetworkPeerManager.java */
    class a extends c {
        a() {
        }

        @Override // com.finogeeks.lib.applet.p004e.f.h.c
        protected void a() {
            b.a();
            if (m.this.f == null && m.this.e != null) {
                m.this.f = new e();
                m.this.e.a(m.this.f);
            }
            m.this.d.a();
        }

        @Override // com.finogeeks.lib.applet.p004e.f.h.c
        protected void b() {
            m.this.d.a();
            b.c();
        }
    }

    public m(r rVar) {
        a aVar = new a();
        this.g = aVar;
        this.d = rVar;
        a(aVar);
    }

    @Nullable
    public static synchronized m d() {
        return h;
    }

    @Nullable
    public e b() {
        return this.f;
    }

    public r c() {
        return this.d;
    }

    public static synchronized m a(Context context) {
        if (h == null) {
            h = new m(new r(context.getApplicationContext()));
        }
        return h;
    }
}
