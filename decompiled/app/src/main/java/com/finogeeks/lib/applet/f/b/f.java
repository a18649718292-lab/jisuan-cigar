package com.finogeeks.lib.applet.f.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MultiTypePool.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements h {
    private final List<Class<?>> a = new ArrayList();
    private final List<c<?, ?>> b = new ArrayList();
    private final List<d<?>> c = new ArrayList();

    @Override // com.finogeeks.lib.applet.f.b.h
    public <T> void a(Class<? extends T> cls, c<T, ?> cVar, d<T> dVar) {
        g.a(cls);
        g.a(cVar);
        g.a(dVar);
        this.a.add(cls);
        this.b.add(cVar);
        this.c.add(dVar);
    }

    @Override // com.finogeeks.lib.applet.f.b.h
    public int b(Class<?> cls) {
        g.a(cls);
        int iIndexOf = this.a.indexOf(cls);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).isAssignableFrom(cls)) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.finogeeks.lib.applet.f.b.h
    public boolean a(Class<?> cls) {
        g.a(cls);
        boolean z = false;
        while (true) {
            int iIndexOf = this.a.indexOf(cls);
            if (iIndexOf == -1) {
                return z;
            }
            this.a.remove(iIndexOf);
            this.b.remove(iIndexOf);
            this.c.remove(iIndexOf);
            z = true;
        }
    }

    @Override // com.finogeeks.lib.applet.f.b.h
    public c<?, ?> b(int i) {
        return this.b.get(i);
    }

    @Override // com.finogeeks.lib.applet.f.b.h
    public d<?> a(int i) {
        return this.c.get(i);
    }
}
