package com.finogeeks.lib.applet.p004e.j;

import android.content.Context;
import android.net.LocalSocket;

/* JADX INFO: compiled from: SecureSocketHandler.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements i {
    public g(Context context) {
    }

    @Override // com.finogeeks.lib.applet.p004e.j.i
    public final void a(LocalSocket localSocket) {
        b(localSocket);
    }

    protected abstract void b(LocalSocket localSocket);
}
