package com.finogeeks.lib.applet.p004e.j;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.e.d;
import com.huawei.hms.network.ai.a0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.BindException;
import java.net.SocketException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;

/* JADX INFO: compiled from: LocalSocketServer.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private final String a;
    private final String b;
    private final i c;
    private final a d;
    private final AtomicInteger e = new AtomicInteger();
    private boolean f;
    private LocalServerSocket g;

    /* JADX INFO: compiled from: LocalSocketServer.java */
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: LocalSocketServer.java */
    private static class b extends Thread {
        private final LocalSocket b;
        private final i c;

        public b(LocalSocket localSocket, i iVar) {
            this.b = localSocket;
            this.c = iVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            LocalSocket localSocket;
            try {
                try {
                    try {
                        this.c.a(this.b);
                        localSocket = this.b;
                    } catch (IOException unused) {
                        return;
                    }
                } catch (IOException e) {
                    FLog.w("LocalSocketServer", "I/O error: " + e);
                    localSocket = this.b;
                }
                localSocket.close();
            } catch (Throwable th) {
                try {
                    this.b.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        }
    }

    public e(String str, String str2, i iVar, a aVar) {
        this.a = (String) d.a(str);
        this.b = (String) d.a(str2);
        this.c = iVar;
        this.d = aVar;
    }

    public String a() {
        return this.a;
    }

    public void b() {
        synchronized (this) {
            if (this.f) {
                return;
            }
            Thread.currentThread();
            b(this.b);
        }
    }

    @Nonnull
    private static LocalServerSocket a(String str) throws BindException {
        int i = 2;
        BindException bindException = null;
        while (true) {
            try {
                FLog.d("LocalSocketServer", "Trying to bind to @" + str);
                return new LocalServerSocket(str);
            } catch (BindException e) {
                FLog.w("LocalSocketServer", "Binding error, sleep 1000 ms...", e);
                if (bindException == null) {
                    bindException = e;
                }
                d.a(1000L);
                int i2 = i - 1;
                if (i <= 0) {
                    throw bindException;
                }
                i = i2;
            }
        }
    }

    private void b(String str) {
        this.g = a(str);
        FLog.i("LocalSocketServer", "Listening on @" + str);
        a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
        while (!Thread.interrupted()) {
            try {
                b bVar = new b(this.g.accept(), this.c);
                bVar.setName("StethoWorker-" + this.a + a0.n + this.e.incrementAndGet());
                bVar.setDaemon(true);
                bVar.start();
            } catch (InterruptedIOException unused) {
            } catch (SocketException e) {
                if (!Thread.interrupted()) {
                    FLog.w("LocalSocketServer", "I/O error", e);
                } else {
                    FLog.i("LocalSocketServer", "Server shutdown on @" + str);
                }
            } catch (IOException e2) {
                FLog.w("LocalSocketServer", "I/O error initialising connection thread", e2);
            }
        }
        FLog.i("LocalSocketServer", "Server shutdown on @" + str);
    }
}
