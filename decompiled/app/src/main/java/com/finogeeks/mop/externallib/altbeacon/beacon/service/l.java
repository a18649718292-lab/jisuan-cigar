package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.AsyncTask;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.mop.externallib.altbeacon.beacon.startup.StartupBroadcastReceiver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: ScanHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class l {
    private static final String l = "l";
    private com.finogeeks.mop.externallib.altbeacon.beacon.f b;
    private com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b c;
    private e d;
    private Context j;
    private final Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, f> e = new HashMap();
    private com.finogeeks.mop.externallib.altbeacon.beacon.service.r.f f = new com.finogeeks.mop.externallib.altbeacon.beacon.service.r.f();
    private com.finogeeks.mop.externallib.altbeacon.beacon.service.c g = new com.finogeeks.mop.externallib.altbeacon.beacon.service.c();
    private Set<com.finogeeks.mop.externallib.altbeacon.beacon.g> h = new HashSet();
    private List<com.finogeeks.mop.externallib.altbeacon.beacon.c> i = null;
    private final com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a k = new a();
    private ExecutorService a = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1);

    /* JADX INFO: compiled from: ScanHelper.java */
    class a implements com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a {
        a() {
        }

        @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a
        public void a() {
            l.this.f.a();
            l.this.d.i();
            l.this.h();
            if (l.this.i != null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l.l, "Simulated scan data is deprecated and will be removed in a future release. Please use the new BeaconSimulator interface instead.", new Object[0]);
                ApplicationInfo applicationInfo = l.this.j.getApplicationInfo();
                int i = applicationInfo.flags & 2;
                applicationInfo.flags = i;
                if (i != 0) {
                    Iterator it = l.this.i.iterator();
                    while (it.hasNext()) {
                        l.this.a((com.finogeeks.mop.externallib.altbeacon.beacon.c) it.next());
                    }
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l.l, "Simulated scan data provided, but ignored because we are not running in debug mode.  Please remove simulated scan data for production.", new Object[0]);
                }
            }
            if (com.finogeeks.mop.externallib.altbeacon.beacon.f.w() != null) {
                if (com.finogeeks.mop.externallib.altbeacon.beacon.f.w().a() == null) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l.l, "getBeacons is returning null. No simulated beacons to report.", new Object[0]);
                    return;
                }
                ApplicationInfo applicationInfo2 = l.this.j.getApplicationInfo();
                int i2 = applicationInfo2.flags & 2;
                applicationInfo2.flags = i2;
                if (i2 == 0) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l.l, "Beacon simulations provided, but ignored because we are not running in debug mode.  Please remove beacon simulations for production.", new Object[0]);
                    return;
                }
                Iterator<com.finogeeks.mop.externallib.altbeacon.beacon.c> it2 = com.finogeeks.mop.externallib.altbeacon.beacon.f.w().a().iterator();
                while (it2.hasNext()) {
                    l.this.a(it2.next());
                }
            }
        }

        @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a
        public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
            l.this.a(bluetoothDevice, i, bArr);
        }
    }

    /* JADX INFO: compiled from: ScanHelper.java */
    private class b {
        final int a;
        BluetoothDevice b;
        byte[] c;

        b(l lVar, BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
            this.b = bluetoothDevice;
            this.a = i;
            this.c = bArr;
        }
    }

    /* JADX INFO: compiled from: ScanHelper.java */
    private class c extends AsyncTask<b, Void, Void> {
        final com.finogeeks.mop.externallib.altbeacon.beacon.service.b a = com.finogeeks.mop.externallib.altbeacon.beacon.service.b.c();
        private final com.finogeeks.mop.externallib.altbeacon.beacon.service.r.g b;

        c(com.finogeeks.mop.externallib.altbeacon.beacon.service.r.g gVar) {
            this.b = gVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(b... bVarArr) {
            b bVar = bVarArr[0];
            Iterator it = l.this.h.iterator();
            com.finogeeks.mop.externallib.altbeacon.beacon.c cVarA = null;
            while (it.hasNext() && (cVarA = ((com.finogeeks.mop.externallib.altbeacon.beacon.g) it.next()).a(bVar.c, bVar.a, bVar.b)) == null) {
            }
            if (cVarA != null) {
                if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l.l, "Beacon packet detected for: " + cVarA + " with rssi " + cVarA.h(), new Object[0]);
                }
                this.a.b();
                if (l.this.c != null && !l.this.c.f() && !l.this.f.a(bVar.b.getAddress(), bVar.c)) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(l.l, "Non-distinct packets detected in a single scan.  Restarting scans unecessary.", new Object[0]);
                    l.this.c.a(true);
                }
                l.this.a(cVarA);
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.service.r.g gVar = this.b;
                if (gVar != null) {
                    gVar.a(bVar.b, bVar.a, bVar.c);
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r1) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onProgressUpdate(Void... voidArr) {
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
        }
    }

    l(Context context) {
        this.j = context;
        this.b = com.finogeeks.mop.externallib.altbeacon.beacon.f.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        synchronized (this.e) {
            for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : this.e.keySet()) {
                f fVar = this.e.get(lVar);
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l, "Calling ranging callback", new Object[0]);
                fVar.b().a(this.j, "rangingData", new h(fVar.a(), lVar).c());
            }
        }
    }

    e b() {
        return this.d;
    }

    Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, f> c() {
        return this.e;
    }

    PendingIntent d() {
        Intent intent = new Intent(this.j, (Class<?>) StartupBroadcastReceiver.class);
        intent.putExtra("o-scan", true);
        return PendingIntent.getBroadcast(this.j, 0, intent, 167772160);
    }

    void e() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.b.f());
        boolean z = true;
        for (com.finogeeks.mop.externallib.altbeacon.beacon.g gVar : this.b.f()) {
            if (gVar.a().size() > 0) {
                hashSet.addAll(gVar.a());
                z = false;
            }
        }
        this.h = hashSet;
        this.g = new com.finogeeks.mop.externallib.altbeacon.beacon.service.c(z);
    }

    void f() {
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.j.getApplicationContext().getSystemService(UserMessageType.BLUETOOTH)).getAdapter();
            if (adapter == null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l, "Failed to construct a BluetoothAdapter", new Object[0]);
            } else if (adapter.isEnabled()) {
                BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(d());
                }
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l, "BluetoothAdapter is not enabled", new Object[0]);
            }
        } catch (SecurityException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(l, "SecurityException stopping Android O background scanner", new Object[0]);
        }
    }

    com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b a() {
        return this.c;
    }

    void b(Set<com.finogeeks.mop.externallib.altbeacon.beacon.g> set) {
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
        List<ScanFilter> listA = new com.finogeeks.mop.externallib.altbeacon.beacon.service.r.h().a(new ArrayList(set));
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.j.getApplicationContext().getSystemService(UserMessageType.BLUETOOTH)).getAdapter();
            if (adapter == null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l, "Failed to construct a BluetoothAdapter", new Object[0]);
            } else if (!adapter.isEnabled()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l, "Failed to start background scan on Android O: BluetoothAdapter is not enabled", new Object[0]);
            } else {
                int iStartScan = adapter.getBluetoothLeScanner().startScan((List<ScanFilter>) listA, scanSettingsBuild, d());
                if (iStartScan != 0) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(l, "Failed to start background scan on Android O.  Code: " + iStartScan, new Object[0]);
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l, "Started passive beacon scan", new Object[0]);
                }
            }
        } catch (SecurityException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(l, "SecurityException making Android O background scanner", new Object[0]);
        }
    }

    void a(e eVar) {
        this.d = eVar;
    }

    void a(Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, f> map) {
        synchronized (this.e) {
            this.e.clear();
            this.e.putAll(map);
        }
    }

    void a(com.finogeeks.mop.externallib.altbeacon.beacon.service.c cVar) {
        this.g = cVar;
    }

    void a(Set<com.finogeeks.mop.externallib.altbeacon.beacon.g> set) {
        this.h = set;
    }

    void a(List<com.finogeeks.mop.externallib.altbeacon.beacon.c> list) {
        this.i = list;
    }

    void a(boolean z, com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar) {
        this.c = com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b.a(this.j, 1100L, 0L, z, this.k, bVar);
    }

    void a(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        try {
            new c(this.b.l()).executeOnExecutor(this.a, new b(this, bluetoothDevice, i, bArr));
        } catch (RejectedExecutionException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(l, "Ignoring scan result because we cannot keep up.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        if (q.d().b()) {
            q.d().a(cVar);
        }
        if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l, "beacon detected : %s", cVar.toString());
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.c cVarA = this.g.a(cVar);
        if (cVarA == null) {
            if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l, "not processing detections for GATT extra data beacon", new Object[0]);
                return;
            }
            return;
        }
        this.d.a(cVarA);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l, "looking for ranging region matches for this beacon", new Object[0]);
        synchronized (this.e) {
            for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : a(cVarA, this.e.keySet())) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l, "matches ranging region: %s", lVar);
                f fVar = this.e.get(lVar);
                if (fVar != null) {
                    fVar.a(cVarA);
                }
            }
        }
    }

    private List<com.finogeeks.mop.externallib.altbeacon.beacon.l> a(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar, Collection<com.finogeeks.mop.externallib.altbeacon.beacon.l> collection) {
        ArrayList arrayList = new ArrayList();
        for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : collection) {
            if (lVar.a(cVar)) {
                arrayList.add(lVar);
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(l, "This region (%s) does not match beacon: %s", lVar, cVar);
            }
        }
        return arrayList;
    }
}
