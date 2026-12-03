package com.finogeeks.lib.applet.p004e.f.j;

import java.io.IOException;

/* JADX INFO: compiled from: DefaultResponseHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements s {
    private final k a;
    private final String b;
    private int c = 0;
    private int d = -1;

    public h(k kVar, String str) {
        this.a = kVar;
        this.b = str;
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.s
    public void a(int i) {
        this.c += i;
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.s
    public void b(int i) {
        if (this.d == -1) {
            this.d = 0;
        }
        this.d += i;
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.s
    public void a() {
        b();
        this.a.b(this.b);
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.s
    public void a(IOException iOException) {
        b();
        this.a.b(this.b, iOException.toString());
    }

    private void b() {
        k kVar = this.a;
        String str = this.b;
        int i = this.c;
        int i2 = this.d;
        if (i2 < 0) {
            i2 = i;
        }
        kVar.b(str, i, i2);
    }
}
