package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public class s8 {
    public final CopyOnWriteArrayList<InetSocketAddress> a;
    public final int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public Selector j;
    public InetSocketAddress m;
    public int n;
    public final CopyOnWriteArrayList<InetSocketAddress> b = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<b> c = new CopyOnWriteArrayList<>();
    public Object k = new Object();
    public volatile boolean l = false;

    public final class b {
        public SocketChannel a;
        public InetSocketAddress b;
        public long c;

        public b() {
            this.a = null;
            this.b = null;
            this.c = 0L;
        }

        public void a() {
            SocketChannel socketChannel = this.a;
            if (socketChannel == null) {
                return;
            }
            try {
                try {
                    socketChannel.close();
                } catch (IOException unused) {
                    s8.this.a("Socket channel close error", (Throwable) null);
                }
            } finally {
                this.a = null;
            }
        }

        public void a(InetSocketAddress inetSocketAddress, long j, int i, Proxy proxy, t6 t6Var, g7 g7Var) throws IOException {
            this.b = inetSocketAddress;
            this.c = TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) + j;
            g7Var.connectStart(t6Var, inetSocketAddress, proxy);
            SocketChannel socketChannelOpen = SocketChannel.open();
            this.a = socketChannelOpen;
            socketChannelOpen.configureBlocking(false);
            this.a.socket().setTrafficClass(i);
            this.a.connect(inetSocketAddress);
        }

        public long b() {
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
            long j = this.c;
            if (millis >= j) {
                return 0L;
            }
            return j - millis;
        }

        public boolean c() {
            return TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) >= this.c;
        }
    }

    public s8(CopyOnWriteArrayList<InetSocketAddress> copyOnWriteArrayList, int i, int i2, int i3) {
        this.a = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        this.e = i;
        this.f = i3;
        this.g = i;
        this.h = i / 2;
        this.n = i2;
        this.d = copyOnWriteArrayList.size();
    }

    private SocketChannel a(long j, Proxy proxy, t6 t6Var, g7 g7Var) {
        boolean z;
        long j2 = this.e;
        long j3 = j - j2;
        SocketChannel socketChannelD = null;
        boolean z2 = false;
        loop0: while (true) {
            boolean z3 = true;
            while (!this.l) {
                if (this.a.size() > 0 && z3) {
                    InetSocketAddress inetSocketAddressRemove = this.a.remove(0);
                    if (this.f <= 0 || z2 || !(inetSocketAddressRemove.getAddress() instanceof Inet6Address)) {
                        if (this.a.isEmpty()) {
                            a(inetSocketAddressRemove, (InetSocketAddress) null);
                        } else {
                            a(inetSocketAddressRemove, this.a.get(0));
                        }
                        this.e = this.i ? this.g : this.h;
                        z = z2;
                    } else {
                        this.e = this.f;
                        z = true;
                    }
                    long j4 = this.e;
                    long j5 = j - j4;
                    if (a(inetSocketAddressRemove, j, proxy, t6Var, g7Var)) {
                        j3 = j5 + ((long) this.e);
                        z2 = z;
                        j2 = j4;
                        z3 = false;
                    } else {
                        z2 = z;
                        j2 = j4;
                        j3 = j5;
                    }
                }
                if (this.c.isEmpty() && this.a.isEmpty()) {
                    return null;
                }
                long jB = this.c.size() > 0 ? this.c.get(0).b() : j3;
                if (this.a.size() > 0 && jB > j2) {
                    jB = j2;
                }
                long jNanoTime = System.nanoTime();
                try {
                    this.j.select(jB);
                    if (this.l) {
                        return null;
                    }
                    long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                    socketChannelD = d();
                    if (socketChannelD != null) {
                        break loop0;
                    }
                    a(millis);
                    if (this.b.size() == this.d || millis >= j3) {
                        break loop0;
                    }
                    j3 -= millis;
                    if (this.a.size() <= 0) {
                        continue;
                    } else if (millis >= j2) {
                        long j6 = this.e;
                        j2 = j6 - ((millis - j2) % j6);
                    } else {
                        j2 -= millis;
                    }
                } catch (IOException unused) {
                    return null;
                }
            }
            break loop0;
        }
        return socketChannelD;
    }

    private void a(long j) {
        while (this.c.size() > 0) {
            b bVar = this.c.get(0);
            if (!bVar.c()) {
                return;
            } else {
                a(bVar);
            }
        }
    }

    private void a(b bVar) {
        this.b.add(bVar.b);
        this.c.remove(bVar);
        bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Throwable th) {
        ma.f().a(4, str, th);
    }

    private boolean a(InetSocketAddress inetSocketAddress, long j, Proxy proxy, t6 t6Var, g7 g7Var) {
        b bVar = new b();
        try {
            bVar.a(inetSocketAddress, j, this.n, proxy, t6Var, g7Var);
            synchronized (this.k) {
                if (this.j == null) {
                    return false;
                }
                bVar.a.register(this.j, 8).attach(bVar);
                this.c.add(bVar);
                return true;
            }
        } catch (IOException unused) {
            a("Failed to parepare socket channel for " + inetSocketAddress.toString(), (Throwable) null);
            this.b.add(inetSocketAddress);
            bVar.a();
            return false;
        }
    }

    private void c() {
        Iterator<b> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.c.clear();
        Selector selector = this.j;
        if (selector != null) {
            try {
                try {
                    try {
                        selector.close();
                    } catch (Exception e) {
                        a("Selector close error", e);
                    }
                } catch (IOException unused) {
                    a("Selector close error", (Throwable) null);
                }
            } finally {
                this.j = null;
            }
        }
    }

    private SocketChannel d() {
        Iterator<SelectionKey> it = this.j.selectedKeys().iterator();
        SocketChannel socketChannel = null;
        while (it.hasNext()) {
            SelectionKey next = it.next();
            it.remove();
            if (next.isConnectable() && next.attachment() != null) {
                b bVar = (b) next.attachment();
                try {
                    SocketChannel socketChannel2 = bVar.a;
                    if (socketChannel2.finishConnect()) {
                        next.cancel();
                        try {
                            this.c.remove(bVar);
                            this.m = bVar.b;
                            return socketChannel2;
                        } catch (IOException unused) {
                            socketChannel = socketChannel2;
                            next.cancel();
                            a(bVar);
                        }
                    } else {
                        next.cancel();
                        a(bVar);
                    }
                } catch (IOException unused2) {
                }
            }
        }
        return socketChannel;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0033  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public Socket a(long j, SocketFactory socketFactory, Proxy proxy, t6 t6Var, g7 g7Var) {
        SocketChannel socketChannelA;
        try {
            this.j = Selector.open();
            try {
                socketChannelA = a(j, proxy, t6Var, g7Var);
                if (socketChannelA != null) {
                    try {
                        try {
                            socketChannelA.configureBlocking(true);
                        } catch (IOException unused) {
                            a("Socket channel close error", (Throwable) null);
                            socketChannelA = null;
                            c();
                            if (socketChannelA != null) {
                                return socketChannelA.socket();
                            }
                            return null;
                        }
                    } catch (IOException unused2) {
                        socketChannelA.close();
                        socketChannelA = null;
                        c();
                        if (socketChannelA != null) {
                            return socketChannelA.socket();
                        }
                        return null;
                    } catch (ClosedSelectorException e) {
                        e = e;
                        a("Selector is already closed", e);
                    }
                }
            } catch (ClosedSelectorException e2) {
                e = e2;
                socketChannelA = null;
            }
            c();
            if (socketChannelA != null) {
                return socketChannelA.socket();
            }
            return null;
        } catch (IOException unused3) {
            return null;
        }
    }

    public void a() {
        String str;
        if (this.j != null) {
            synchronized (this.k) {
                try {
                    try {
                        this.l = true;
                        Selector selector = this.j;
                        if (selector != null) {
                            selector.close();
                        }
                    } catch (IOException unused) {
                        str = "Selector close error";
                        a(str, (Throwable) null);
                    } catch (Exception unused2) {
                        str = "Selector close exception";
                        a(str, (Throwable) null);
                    }
                    this.j = null;
                } catch (Throwable th) {
                    this.j = null;
                    throw th;
                }
            }
        }
    }

    public void a(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        this.i = inetSocketAddress2 == null || inetSocketAddress.getAddress().getAddress().length == inetSocketAddress2.getAddress().getAddress().length;
    }

    public List<InetSocketAddress> b() {
        return this.b;
    }
}
