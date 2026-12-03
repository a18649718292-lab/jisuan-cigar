package com.finogeeks.lib.applet.p004e.j;

import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.IOException;

/* JADX INFO: compiled from: ServerManager.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private final e a;
    private volatile boolean b;

    /* JADX INFO: compiled from: ServerManager.java */
    class a extends Thread {
        final /* synthetic */ e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, String str, e eVar) {
            super(str);
            this.b = eVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.b.b();
            } catch (IOException e) {
                FLog.e("ServerManager", "Could not start Stetho server: " + this.b.a(), e);
            }
        }
    }

    public h(e eVar) {
        this.a = eVar;
    }

    public void a() {
        if (this.b) {
            throw new IllegalStateException("Already started");
        }
        this.b = true;
        a(this.a);
    }

    private void a(e eVar) {
        new a(this, "StethoListener-" + eVar.a(), eVar).start();
    }
}
