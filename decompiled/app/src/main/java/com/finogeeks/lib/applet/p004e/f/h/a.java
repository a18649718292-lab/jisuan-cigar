package com.finogeeks.lib.applet.p004e.f.h;

import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.f.i.c;
import com.finogeeks.lib.applet.p004e.f.i.f;
import java.nio.channels.NotYetConnectedException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: ChromePeerManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final Map<c, com.finogeeks.lib.applet.p004e.f.i.a> a = new HashMap();
    private c[] b;
    private b c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.f.h.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChromePeerManager.java */
    private class C0061a implements com.finogeeks.lib.applet.p004e.f.i.a {
        private final c a;

        public C0061a(c cVar) {
            this.a = cVar;
        }

        @Override // com.finogeeks.lib.applet.p004e.f.i.a
        public void a() {
            a.this.b(this.a);
        }
    }

    public synchronized void a(b bVar) {
        this.c = bVar;
    }

    public synchronized void b(c cVar) {
        if (this.a.remove(cVar) != null) {
            this.b = null;
            b bVar = this.c;
            if (bVar != null) {
                bVar.a(cVar);
            }
        }
    }

    public synchronized boolean a(c cVar) {
        if (this.a.containsKey(cVar)) {
            return false;
        }
        C0061a c0061a = new C0061a(cVar);
        cVar.a(c0061a);
        this.a.put(cVar, c0061a);
        this.b = null;
        b bVar = this.c;
        if (bVar != null) {
            bVar.b(cVar);
        }
        return true;
    }

    private synchronized c[] b() {
        if (this.b == null) {
            this.b = (c[]) this.a.keySet().toArray(new c[this.a.size()]);
        }
        return this.b;
    }

    public synchronized boolean a() {
        return !this.a.isEmpty();
    }

    public void a(String str, Object obj) {
        a(str, obj, null);
    }

    private void a(String str, Object obj, @Nullable f fVar) {
        for (c cVar : b()) {
            try {
                cVar.a(str, obj, fVar);
            } catch (NotYetConnectedException e) {
                FLog.e("ChromePeerManager", "Error delivering data to Chrome", e);
            }
        }
    }
}
