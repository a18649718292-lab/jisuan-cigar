package com.finogeeks.lib.applet.f.c.i0.i;

import java.util.List;

/* JADX INFO: compiled from: PushObserver.java */
/* JADX INFO: loaded from: classes.dex */
public interface l {
    public static final l a = new a();

    /* JADX INFO: compiled from: PushObserver.java */
    static class a implements l {
        a() {
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.l
        public void a(int i, b bVar) {
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.l
        public boolean a(int i, com.finogeeks.lib.applet.f.d.e eVar, int i2, boolean z) {
            eVar.skip(i2);
            return true;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.l
        public boolean a(int i, List<c> list) {
            return true;
        }

        @Override // com.finogeeks.lib.applet.f.c.i0.i.l
        public boolean a(int i, List<c> list, boolean z) {
            return true;
        }
    }

    void a(int i, b bVar);

    boolean a(int i, com.finogeeks.lib.applet.f.d.e eVar, int i2, boolean z);

    boolean a(int i, List<c> list);

    boolean a(int i, List<c> list, boolean z);
}
