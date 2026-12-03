package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.finogeeks.mop.externallib.altbeacon.beacon.service.BeaconService;
import com.finogeeks.mop.externallib.altbeacon.beacon.service.m;
import com.finogeeks.mop.externallib.altbeacon.beacon.service.o;
import com.finogeeks.mop.externallib.altbeacon.beacon.service.p;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: BeaconManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    protected static volatile f s = null;
    private static boolean t = false;
    private static boolean u = false;
    private static long w = 10000;
    protected static com.finogeeks.mop.externallib.altbeacon.beacon.p.a x = null;
    protected static String y = "http://data.altbeacon.org/android-distance.json";
    private final Context a;
    private final ConcurrentMap<com.finogeeks.mop.externallib.altbeacon.beacon.d, c> b = new ConcurrentHashMap();
    private Messenger c = null;
    protected final Set<k> d = new CopyOnWriteArraySet();
    protected k e = null;
    protected final Set<j> f = new CopyOnWriteArraySet();
    private final ArrayList<l> g = new ArrayList<>();
    private final List<g> h;
    private com.finogeeks.mop.externallib.altbeacon.beacon.service.r.g i;
    private boolean j;
    private boolean k;
    private boolean l;
    private Boolean m;
    private boolean n;
    private long o;
    private long p;
    private long q;
    private long r;
    private static final Object v = new Object();
    protected static Class z = com.finogeeks.mop.externallib.altbeacon.beacon.service.k.class;

    /* JADX INFO: compiled from: BeaconManager.java */
    private class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "we have a connection to the service now", new Object[0]);
            if (f.this.m == null) {
                f.this.m = false;
            }
            f.this.c = new Messenger(iBinder);
            f.this.a();
            synchronized (f.this.b) {
                for (Map.Entry entry : f.this.b.entrySet()) {
                    if (!((c) entry.getValue()).a) {
                        ((com.finogeeks.mop.externallib.altbeacon.beacon.d) entry.getKey()).b();
                        ((c) entry.getValue()).a = true;
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("BeaconManager", "onServiceDisconnected", new Object[0]);
            f.this.c = null;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: BeaconManager.java */
    private class c {
        public boolean a = false;
        public b b;

        public c(f fVar) {
            this.b = new b();
        }
    }

    /* JADX INFO: compiled from: BeaconManager.java */
    public class d extends RuntimeException {
        public d(f fVar) {
            super("The BeaconService is not properly declared in AndroidManifest.xml.  If using Eclipse, please verify that your project.properties has manifestmerger.enabled=true");
        }
    }

    protected f(Context context) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.h = copyOnWriteArrayList;
        this.j = true;
        this.k = false;
        this.l = false;
        this.m = null;
        this.n = false;
        this.o = 1100L;
        this.p = 0L;
        this.q = PreConnectManager.CONNECT_INTERNAL;
        this.r = 300000L;
        this.a = context.getApplicationContext();
        b();
        if (!u) {
            E();
        }
        copyOnWriteArrayList.add(new com.finogeeks.mop.externallib.altbeacon.beacon.b());
        this.n = Build.VERSION.SDK_INT >= 26;
    }

    public static Class A() {
        return z;
    }

    private long B() {
        return this.k ? this.q : this.o;
    }

    public static boolean C() {
        return t;
    }

    private void E() {
        List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent(this.a, (Class<?>) BeaconService.class), 65536);
        if (listQueryIntentServices != null && listQueryIntentServices.isEmpty()) {
            throw new d(this);
        }
    }

    @Deprecated
    public static void c(boolean z2) {
        if (z2) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(com.finogeeks.mop.externallib.altbeacon.beacon.o.f.c());
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(true);
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(com.finogeeks.mop.externallib.altbeacon.beacon.o.f.a());
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(false);
        }
    }

    private String u() {
        String packageName = this.a.getPackageName();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "callback packageName: %s", packageName);
        return packageName;
    }

    private boolean v() {
        if (!s() || q()) {
            return false;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BeaconManager", "Ranging/Monitoring may not be controlled from a separate BeaconScanner process.  To remove this warning, please wrap this call in: if (beaconManager.isMainProcess())", new Object[0]);
        return true;
    }

    public static com.finogeeks.mop.externallib.altbeacon.beacon.p.a w() {
        return x;
    }

    private long x() {
        return this.k ? this.r : this.p;
    }

    public static String y() {
        return y;
    }

    public static long z() {
        return w;
    }

    public boolean d() {
        return this.k;
    }

    public long e() {
        return this.q;
    }

    public List<g> f() {
        return this.h;
    }

    protected k g() {
        return this.e;
    }

    public long h() {
        return this.p;
    }

    public long i() {
        return this.o;
    }

    public Collection<l> j() {
        return com.finogeeks.mop.externallib.altbeacon.beacon.service.e.a(this.a).c();
    }

    public Set<j> k() {
        return Collections.unmodifiableSet(this.f);
    }

    public com.finogeeks.mop.externallib.altbeacon.beacon.service.r.g l() {
        return this.i;
    }

    public Collection<l> m() {
        ArrayList arrayList;
        synchronized (this.g) {
            arrayList = new ArrayList(this.g);
        }
        return arrayList;
    }

    public Set<k> n() {
        return Collections.unmodifiableSet(this.d);
    }

    public boolean o() {
        return this.n;
    }

    public boolean p() {
        boolean z2;
        synchronized (this.b) {
            z2 = this.b.isEmpty() && this.c != null;
        }
        return z2;
    }

    public boolean q() {
        return this.l;
    }

    public boolean r() {
        return this.j;
    }

    public boolean s() {
        Boolean bool = this.m;
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    protected void t() {
        if (this.n) {
            m.b().a(this.a, this);
            return;
        }
        try {
            a(7, (l) null);
        } catch (RemoteException e) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("BeaconManager", "Failed to sync settings to service", e);
        }
    }

    protected void b() {
        com.finogeeks.mop.externallib.altbeacon.beacon.q.a aVar = new com.finogeeks.mop.externallib.altbeacon.beacon.q.a(this.a);
        String strC = aVar.c();
        String strA = aVar.a();
        int iB = aVar.b();
        this.l = aVar.d();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconManager", "BeaconManager started up on pid " + iB + " named '" + strC + "' for application package '" + strA + "'.  isMainProcess=" + this.l, new Object[0]);
    }

    private boolean D() {
        if (this.a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            return true;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BeaconManager", "This device does not support bluetooth LE.", new Object[0]);
        return false;
    }

    public static void a(long j) {
        w = j;
        f fVar = s;
        if (fVar != null) {
            fVar.a();
        }
    }

    public long c() {
        return this.r;
    }

    public static f a(Context context) {
        f fVar = s;
        if (fVar == null) {
            synchronized (v) {
                fVar = s;
                if (fVar == null) {
                    fVar = new f(context);
                    s = fVar;
                }
            }
        }
        return fVar;
    }

    public void b(l lVar) throws RemoteException {
        if (!D()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        if (v()) {
            return;
        }
        synchronized (this.g) {
            l lVar2 = null;
            for (l lVar3 : this.g) {
                if (lVar.a().equals(lVar3.a())) {
                    lVar2 = lVar3;
                }
            }
            this.g.remove(lVar2);
        }
        a(3, lVar);
    }

    public void a(boolean z2) {
        this.m = Boolean.valueOf(z2);
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.d dVar) {
        if (!D()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        if (!this.a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BeaconManager", "This device does not support bluetooth LE.  Will not start beacon scanning.", new Object[0]);
            return;
        }
        synchronized (this.b) {
            c cVar = new c(this);
            if (this.b.putIfAbsent(dVar, cVar) != null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "This consumer is already bound", new Object[0]);
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "This consumer is not bound.  Binding now: %s", dVar);
                if (this.n) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "Not starting beacon scanning service. Using scheduled jobs", new Object[0]);
                    dVar.b();
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "Binding to service", new Object[0]);
                    dVar.a(new Intent(dVar.a(), (Class<?>) BeaconService.class), cVar.b, 1);
                }
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "consumer count is now: %s", Integer.valueOf(this.b.size()));
            }
        }
    }

    public static void b(boolean z2) {
        t = z2;
        f fVar = s;
        if (fVar != null) {
            fVar.a();
        }
    }

    public void a(k kVar) {
        if (kVar != null) {
            this.d.add(kVar);
        }
    }

    public void a(l lVar) throws RemoteException {
        if (!D()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BeaconManager", "Method invocation will be ignored.", new Object[0]);
        } else {
            if (v()) {
                return;
            }
            synchronized (this.g) {
                this.g.add(lVar);
            }
            a(2, lVar);
        }
    }

    public void a() {
        if (v()) {
            return;
        }
        if (!p()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "Not synchronizing settings to service, as it has not started up yet", new Object[0]);
        } else if (s()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "Synchronizing settings to service", new Object[0]);
            t();
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconManager", "Not synchronizing settings to service, as it is in the same process", new Object[0]);
        }
    }

    private void a(int i, l lVar) throws RemoteException {
        if (this.n) {
            m.b().a(this.a, this);
            return;
        }
        if (this.c != null) {
            Message messageObtain = Message.obtain(null, i, 0, 0);
            if (i == 6) {
                messageObtain.setData(new p(B(), x(), this.k).f());
            } else if (i == 7) {
                messageObtain.setData(new o().a(this.a).a());
            } else {
                messageObtain.setData(new p(lVar, u(), B(), x(), this.k).f());
            }
            this.c.send(messageObtain);
            return;
        }
        throw new RemoteException("The BeaconManager is not bound to the service.  Call beaconManager.bind(BeaconConsumer consumer) and wait for a callback to onBeaconServiceConnect()");
    }
}
