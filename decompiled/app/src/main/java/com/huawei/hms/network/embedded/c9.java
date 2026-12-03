package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c9 {
    public final p6 a;
    public final a9 b;
    public final t6 c;
    public final g7 d;
    public int f;
    public boolean i;
    public List<InetAddress> j;
    public List<Proxy> e = Collections.emptyList();
    public List<InetSocketAddress> g = Collections.emptyList();
    public final List<x7> h = new ArrayList();

    public static final class a {
        public final CopyOnWriteArrayList<x7> a;
        public int b;
        public x7 c;
        public int d;
        public int e;
        public final a9 f;
        public boolean g;
        public InetSocketAddress h;

        public a(CopyOnWriteArrayList<x7> copyOnWriteArrayList) {
            this.b = 0;
            this.d = 0;
            this.e = 0;
            this.h = null;
            this.a = copyOnWriteArrayList;
            this.g = false;
            this.f = null;
        }

        public a(CopyOnWriteArrayList<x7> copyOnWriteArrayList, a9 a9Var, boolean z) {
            this.b = 0;
            this.d = 0;
            this.e = 0;
            this.h = null;
            this.a = copyOnWriteArrayList;
            if (copyOnWriteArrayList != null) {
                this.e = copyOnWriteArrayList.size();
            }
            this.f = a9Var;
            this.g = z;
        }

        private x7 b(InetSocketAddress inetSocketAddress) {
            for (x7 x7Var : this.a) {
                if (x7Var.d().equals(inetSocketAddress)) {
                    this.a.remove(x7Var);
                    return x7Var;
                }
            }
            return null;
        }

        public void a(x7 x7Var) {
            if (!this.g) {
                this.f.a(x7Var);
            } else {
                if (this.h == null) {
                    return;
                }
                this.f.a(x7Var);
                this.h = null;
            }
        }

        public void a(InetSocketAddress inetSocketAddress) {
            if (this.g) {
                this.h = inetSocketAddress;
            }
        }

        public void a(List<InetSocketAddress> list) {
            if (this.g) {
                Iterator<InetSocketAddress> it = list.iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
            }
        }

        public boolean a() {
            return this.g;
        }

        public CopyOnWriteArrayList<InetSocketAddress> b() {
            CopyOnWriteArrayList<InetSocketAddress> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            Iterator<x7> it = this.a.iterator();
            while (it.hasNext()) {
                copyOnWriteArrayList.add(it.next().d());
            }
            return copyOnWriteArrayList;
        }

        public void b(x7 x7Var) {
            this.c = x7Var;
        }

        public void c() {
            InetSocketAddress inetSocketAddress;
            if (!this.g || (inetSocketAddress = this.h) == null) {
                return;
            }
            x7 x7VarB = b(inetSocketAddress);
            if (x7VarB != null) {
                this.f.b(x7VarB);
            }
            this.h = null;
        }

        public List<x7> d() {
            return new ArrayList(this.a);
        }

        public x7 e() {
            return this.c;
        }

        public boolean f() {
            if (this.g) {
                return this.a.size() > 0 && this.d < this.e;
            }
            return this.b < this.a.size();
        }

        public x7 g() {
            if (!f()) {
                throw new NoSuchElementException();
            }
            if (this.g) {
                x7 x7Var = this.a.get(0);
                this.c = x7Var;
                this.d++;
                return x7Var;
            }
            CopyOnWriteArrayList<x7> copyOnWriteArrayList = this.a;
            int i = this.b;
            this.b = i + 1;
            return copyOnWriteArrayList.get(i);
        }

        public void h() {
            if (this.g) {
                for (x7 x7Var : this.a) {
                    if (this.c != null && x7Var.d().equals(this.c.d())) {
                        this.a.remove(x7Var);
                        return;
                    }
                }
            }
        }
    }

    public c9(p6 p6Var, a9 a9Var, t6 t6Var, g7 g7Var) {
        this.a = p6Var;
        this.b = a9Var;
        this.c = t6Var;
        this.d = g7Var;
        a(p6Var.l(), p6Var.g());
    }

    public static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    private void a(int i) {
        if (this.i) {
            List<InetAddress> list = this.j;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(this.j.get(size), i);
                    if (this.g.contains(inetSocketAddress)) {
                        this.g.remove(inetSocketAddress);
                    }
                    this.g.add(0, inetSocketAddress);
                }
            }
            if (this.g.size() == 1) {
                this.i = false;
            }
        }
    }

    private void a(m7 m7Var, Proxy proxy) {
        List<Proxy> listA;
        if (proxy != null) {
            listA = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.a.i().select(m7Var.u());
            listA = (listSelect == null || listSelect.isEmpty()) ? f8.a(Proxy.NO_PROXY) : f8.a(listSelect);
        }
        this.e = listA;
        this.f = 0;
    }

    private void a(Proxy proxy) throws IOException {
        String strH;
        int iN;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.a.l().h();
            iN = this.a.l().n();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strH = a(inetSocketAddress);
            iN = inetSocketAddress.getPort();
        }
        if (iN < 1 || iN > 65535) {
            throw new SocketException("No route to " + strH + ":" + iN + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(strH, iN));
        } else if (!this.i || this.j.isEmpty()) {
            this.d.dnsStart(this.c, strH);
            List<InetAddress> listLookup = this.a.c().lookup(strH);
            if (listLookup.isEmpty()) {
                throw new UnknownHostException(this.a.c() + " returned no addresses for " + strH);
            }
            this.d.dnsEnd(this.c, strH, listLookup);
            int size = listLookup.size();
            for (int i = 0; i < size; i++) {
                this.g.add(new InetSocketAddress(listLookup.get(i), iN));
            }
        }
        a(iN);
    }

    private boolean c() {
        return this.f < this.e.size();
    }

    private Proxy d() throws IOException {
        if (!c()) {
            throw new SocketException("No route to " + this.a.l().h() + "; exhausted proxy configurations: " + this.e);
        }
        List<Proxy> list = this.e;
        int i = this.f;
        this.f = i + 1;
        Proxy proxy = list.get(i);
        a(proxy);
        return proxy;
    }

    public c9 a(t7 t7Var) {
        this.i = t7Var.d();
        this.j = t7Var.a();
        if (this.i && (this.e.size() > 1 || (this.e.size() == 1 && this.e.get(0).type() != Proxy.Type.DIRECT))) {
            this.i = false;
        }
        return this;
    }

    public boolean a() {
        return c() || !this.h.isEmpty();
    }

    public a b() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        while (c()) {
            Proxy proxyD = d();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                x7 x7Var = new x7(this.a, proxyD, this.g.get(i));
                if (this.b.c(x7Var)) {
                    this.h.add(x7Var);
                } else {
                    copyOnWriteArrayList.add(x7Var);
                }
            }
            if (!copyOnWriteArrayList.isEmpty()) {
                break;
            }
        }
        if (this.i || copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList.addAll(this.h);
            this.h.clear();
        }
        return new a(copyOnWriteArrayList, this.b, this.i);
    }
}
