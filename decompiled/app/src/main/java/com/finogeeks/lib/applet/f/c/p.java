package com.finogeeks.lib.applet.f.c;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: EventListener.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final p a = new a();

    /* JADX INFO: compiled from: EventListener.java */
    static class a extends p {
        a() {
        }
    }

    /* JADX INFO: compiled from: EventListener.java */
    static class b implements c {
        b() {
        }

        @Override // com.finogeeks.lib.applet.f.c.p.c
        public p a(e eVar) {
            return p.this;
        }
    }

    /* JADX INFO: compiled from: EventListener.java */
    public interface c {
        p a(e eVar);
    }

    static c a(p pVar) {
        return pVar.new b();
    }

    public void a(e eVar) {
    }

    public void a(e eVar, long j) {
    }

    public void a(e eVar, a0 a0Var) {
    }

    public void a(e eVar, c0 c0Var) {
    }

    public void a(e eVar, i iVar) {
    }

    public void a(e eVar, @Nullable r rVar) {
    }

    public void a(e eVar, IOException iOException) {
    }

    public void a(e eVar, String str) {
    }

    public void a(e eVar, String str, List<InetAddress> list) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable y yVar) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable y yVar, IOException iOException) {
    }

    public void b(e eVar) {
    }

    public void b(e eVar, long j) {
    }

    public void b(e eVar, i iVar) {
    }

    public void c(e eVar) {
    }

    public void d(e eVar) {
    }

    public void e(e eVar) {
    }

    public void f(e eVar) {
    }

    public void g(e eVar) {
    }
}
