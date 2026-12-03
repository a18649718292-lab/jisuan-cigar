package com.finogeeks.lib.applet.p004e.j.m;

import java.util.ArrayList;

/* JADX INFO: compiled from: HandlerRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private final ArrayList<i> a = new ArrayList<>();
    private final ArrayList<c> b = new ArrayList<>();

    public synchronized void a(i iVar, c cVar) {
        this.a.add(iVar);
        this.b.add(cVar);
    }

    public synchronized c a(String str) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (this.a.get(i).a(str)) {
                return this.b.get(i);
            }
        }
        return null;
    }
}
