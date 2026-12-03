package com.finogeeks.lib.applet.p004e.j;

import android.net.LocalSocket;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: SocketLike.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    private final LocalSocket a;
    private final d b;

    public k(k kVar, d dVar) {
        this(kVar.a, dVar);
    }

    public InputStream a() {
        return this.b.a();
    }

    public OutputStream b() {
        return this.a.getOutputStream();
    }

    public k(LocalSocket localSocket, d dVar) {
        this.a = localSocket;
        this.b = dVar;
    }
}
