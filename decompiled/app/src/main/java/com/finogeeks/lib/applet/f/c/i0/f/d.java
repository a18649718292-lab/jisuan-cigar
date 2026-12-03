package com.finogeeks.lib.applet.f.c.i0.f;

import com.finogeeks.lib.applet.f.c.e0;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: RouteDatabase.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private final Set<e0> a = new LinkedHashSet();

    public synchronized void a(e0 e0Var) {
        this.a.remove(e0Var);
    }

    public synchronized void b(e0 e0Var) {
        this.a.add(e0Var);
    }

    public synchronized boolean c(e0 e0Var) {
        return this.a.contains(e0Var);
    }
}
