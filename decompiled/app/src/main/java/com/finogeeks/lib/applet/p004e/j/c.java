package com.finogeeks.lib.applet.p004e.j;

import android.net.LocalSocket;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: LazySocketHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements i {
    private final j a;

    @Nullable
    private i b;

    public c(j jVar) {
        this.a = jVar;
    }

    @Override // com.finogeeks.lib.applet.p004e.j.i
    public void a(LocalSocket localSocket) {
        a().a(localSocket);
    }

    @Nonnull
    private synchronized i a() {
        if (this.b == null) {
            this.b = this.a.a();
        }
        return this.b;
    }
}
