package com.finogeeks.lib.applet.f.c.i0.f;

import com.finogeeks.lib.applet.f.c.e0;
import com.finogeeks.lib.applet.f.c.p;
import com.finogeeks.lib.applet.f.c.t;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: RouteSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private final com.finogeeks.lib.applet.f.c.a a;
    private final d b;
    private final com.finogeeks.lib.applet.f.c.e c;
    private final p d;
    private int f;
    private List<Proxy> e = Collections.emptyList();
    private List<InetSocketAddress> g = Collections.emptyList();
    private final List<e0> h = new ArrayList();

    /* JADX INFO: compiled from: RouteSelector.java */
    public static final class a {
        private final List<e0> a;
        private int b = 0;

        a(List<e0> list) {
            this.a = list;
        }

        public List<e0> a() {
            return new ArrayList(this.a);
        }

        public boolean b() {
            return this.b < this.a.size();
        }

        public e0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List<e0> list = this.a;
            int i = this.b;
            this.b = i + 1;
            return list.get(i);
        }
    }

    public f(com.finogeeks.lib.applet.f.c.a aVar, d dVar, com.finogeeks.lib.applet.f.c.e eVar, p pVar) {
        this.a = aVar;
        this.b = dVar;
        this.c = eVar;
        this.d = pVar;
        a(aVar.k(), aVar.f());
    }

    private boolean c() {
        return this.f < this.e.size();
    }

    private Proxy d() throws SocketException, UnknownHostException {
        if (!c()) {
            throw new SocketException("No route to " + this.a.k().g() + "; exhausted proxy configurations: " + this.e);
        }
        List<Proxy> list = this.e;
        int i = this.f;
        this.f = i + 1;
        Proxy proxy = list.get(i);
        a(proxy);
        return proxy;
    }

    public boolean a() {
        return c() || !this.h.isEmpty();
    }

    public a b() throws SocketException, UnknownHostException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy proxyD = d();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                e0 e0Var = new e0(this.a, proxyD, this.g.get(i));
                if (this.b.c(e0Var)) {
                    this.h.add(e0Var);
                } else {
                    arrayList.add(e0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.h);
            this.h.clear();
        }
        return new a(arrayList);
    }

    public void a(e0 e0Var, IOException iOException) {
        if (e0Var.b().type() != Proxy.Type.DIRECT && this.a.h() != null) {
            this.a.h().connectFailed(this.a.k().o(), e0Var.b().address(), iOException);
        }
        this.b.b(e0Var);
    }

    private void a(t tVar, Proxy proxy) {
        List<Proxy> listA;
        if (proxy != null) {
            this.e = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.a.h().select(tVar.o());
            if (listSelect != null && !listSelect.isEmpty()) {
                listA = com.finogeeks.lib.applet.f.c.i0.c.a(listSelect);
            } else {
                listA = com.finogeeks.lib.applet.f.c.i0.c.a(Proxy.NO_PROXY);
            }
            this.e = listA;
        }
        this.f = 0;
    }

    private void a(Proxy proxy) throws SocketException, UnknownHostException {
        String strG;
        int iK;
        this.g = new ArrayList();
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress socketAddressAddress = proxy.address();
            if (socketAddressAddress instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                strG = a(inetSocketAddress);
                iK = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
        } else {
            strG = this.a.k().g();
            iK = this.a.k().k();
        }
        if (iK >= 1 && iK <= 65535) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.g.add(InetSocketAddress.createUnresolved(strG, iK));
                return;
            }
            this.d.a(this.c, strG);
            List<InetAddress> listA = this.a.c().a(strG);
            if (!listA.isEmpty()) {
                this.d.a(this.c, strG, listA);
                int size = listA.size();
                for (int i = 0; i < size; i++) {
                    this.g.add(new InetSocketAddress(listA.get(i), iK));
                }
                return;
            }
            throw new UnknownHostException(this.a.c() + " returned no addresses for " + strG);
        }
        throw new SocketException("No route to " + strG + ":" + iK + "; port is out of range");
    }

    static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
