package com.finogeeks.mop.externallib.altbeacon.beacon.service.r;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.mop.externallib.altbeacon.beacon.startup.StartupBroadcastReceiver;
import com.huawei.hms.network.ai.a0;
import java.util.Date;

/* JADX INFO: compiled from: CycledLeScanner.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    private BluetoothAdapter a;
    private boolean h;
    protected boolean i;
    protected final Context l;
    private long m;
    protected long o;
    protected final Handler q;
    private final HandlerThread r;
    protected final com.finogeeks.mop.externallib.altbeacon.bluetooth.b s;
    protected final com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a t;
    protected boolean u;
    private long b = 0;
    private long c = 0;
    protected long d = 0;
    private long e = 0;
    private long f = 0;
    private boolean g = false;
    private boolean j = false;
    private boolean k = false;
    private boolean n = false;
    protected final Handler p = new Handler(Looper.getMainLooper());
    protected boolean v = false;
    private volatile boolean w = false;
    private PendingIntent x = null;

    /* JADX INFO: compiled from: CycledLeScanner.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Quitting scan thread", new Object[0]);
            b.this.r.quit();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CycledLeScanner.java */
    class RunnableC0221b implements Runnable {
        RunnableC0221b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.h();
        }
    }

    protected b(Context context, long j, long j2, boolean z, com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a aVar, com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar) {
        this.u = false;
        this.m = j;
        this.o = j2;
        this.l = context;
        this.t = aVar;
        this.s = bVar;
        this.u = z;
        HandlerThread handlerThread = new HandlerThread("CycledLeScannerThread");
        this.r = handlerThread;
        handlerThread.start();
        this.q = new Handler(handlerThread.getLooper());
    }

    private boolean n() {
        return a("android.permission.ACCESS_COARSE_LOCATION") || a("android.permission.ACCESS_FINE_LOCATION");
    }

    private void o() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Done with scan cycle", new Object[0]);
        try {
            this.t.a();
            if (this.h) {
                if (e() != null) {
                    if (e().isEnabled()) {
                        if (this.w && this.o == 0 && !q()) {
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Not stopping scanning.  Device capable of multiple indistinct detections per scan.", new Object[0]);
                            this.n = true;
                        } else {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (Build.VERSION.SDK_INT < 24 || this.o + this.m >= 6000 || jElapsedRealtime - this.b >= 6000) {
                                try {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "stopping bluetooth le scan", new Object[0]);
                                    d();
                                    this.n = false;
                                } catch (Exception e) {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
                                }
                            } else {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Not stopping scan because this is Android N and we keep scanning for a minimum of 6 seconds at a time. We will stop in " + (6000 - (jElapsedRealtime - this.b)) + " millisconds.", new Object[0]);
                                this.n = true;
                            }
                        }
                        this.c = SystemClock.elapsedRealtime();
                    } else {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Bluetooth is disabled.  Cannot scan for beacons.", new Object[0]);
                        this.v = true;
                    }
                }
                this.d = p();
                if (this.k) {
                    a((Boolean) true);
                }
            }
            if (this.k) {
                return;
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Scanning disabled. ", new Object[0]);
            this.j = false;
            a();
        } catch (SecurityException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScanner", "SecurityException working accessing bluetooth.", new Object[0]);
        }
    }

    private long p() {
        long j = this.o;
        if (j == 0) {
            return SystemClock.elapsedRealtime();
        }
        long jElapsedRealtime = j - (SystemClock.elapsedRealtime() % (this.m + j));
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Normalizing between scan period from %s to %s", Long.valueOf(this.o), Long.valueOf(jElapsedRealtime));
        return SystemClock.elapsedRealtime() + jElapsedRealtime;
    }

    private boolean q() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + this.o + this.m;
        if (Build.VERSION.SDK_INT >= 24) {
            long j = this.f;
            if (j > 0 && jElapsedRealtime - j > a0.f) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "The next scan cycle would go over the Android N max duration.", new Object[0]);
                if (this.g) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Stopping scan to prevent Android N scan timeout.", new Object[0]);
                    return true;
                }
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScanner", "Allowing a long running scan to be stopped by the OS.  To prevent this, set longScanForcingEnabled in the AndroidBeaconLibrary.", new Object[0]);
            }
        }
        return false;
    }

    public void b(boolean z) {
        this.g = z;
    }

    protected abstract boolean b();

    public void c() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Destroying", new Object[0]);
        this.p.removeCallbacksAndMessages(null);
        this.q.post(new a());
    }

    protected abstract void d();

    protected BluetoothAdapter e() {
        try {
            if (this.a == null) {
                BluetoothAdapter adapter = ((BluetoothManager) this.l.getApplicationContext().getSystemService(UserMessageType.BLUETOOTH)).getAdapter();
                this.a = adapter;
                if (adapter == null) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScanner", "Failed to construct a BluetoothAdapter", new Object[0]);
                }
            }
        } catch (SecurityException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScanner", "Cannot consruct bluetooth adapter.  Security Exception", new Object[0]);
        }
        return this.a;
    }

    public boolean f() {
        return this.w;
    }

    protected PendingIntent g() {
        if (this.x == null) {
            Intent intent = new Intent(this.l, (Class<?>) StartupBroadcastReceiver.class);
            intent.putExtra("wakeup", true);
            this.x = PendingIntent.getBroadcast(this.l, 0, intent, 201326592);
        }
        return this.x;
    }

    protected void h() {
        long jElapsedRealtime = this.e - SystemClock.elapsedRealtime();
        if (!this.k || jElapsedRealtime <= 0) {
            o();
            return;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Waiting to stop scan cycle for another %s milliseconds", Long.valueOf(jElapsedRealtime));
        if (this.u) {
            i();
        }
        Handler handler = this.p;
        RunnableC0221b runnableC0221b = new RunnableC0221b();
        if (jElapsedRealtime > 1000) {
            jElapsedRealtime = 1000;
        }
        handler.postDelayed(runnableC0221b, jElapsedRealtime);
    }

    protected void i() {
        long j = this.o;
        if (300000 >= j) {
            j = 300000;
        }
        long j2 = this.m;
        if (j < j2) {
            j = j2;
        }
        ((AlarmManager) this.l.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(2, SystemClock.elapsedRealtime() + j, g());
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Set a wakeup alarm to go off in %s ms: %s", Long.valueOf(j), g());
    }

    public void j() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "start called", new Object[0]);
        this.k = true;
        if (this.j) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "scanning already started", new Object[0]);
        } else {
            a((Boolean) true);
        }
    }

    protected abstract void k();

    public void l() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "stop called", new Object[0]);
        this.k = false;
        if (!this.j) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "scanning already stopped", new Object[0]);
            return;
        }
        a((Boolean) false);
        if (this.n) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Stopping scanning previously left on.", new Object[0]);
            this.n = false;
            try {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "stopping bluetooth le scan", new Object[0]);
                d();
            } catch (Exception e) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
            }
        }
    }

    protected abstract void m();

    public static b a(Context context, long j, long j2, boolean z, com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a aVar, com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar) {
        boolean z2 = true;
        boolean z3 = false;
        if (Build.VERSION.SDK_INT >= 26) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("CycledLeScanner", "Using Android O scanner", new Object[0]);
        } else if (com.finogeeks.mop.externallib.altbeacon.beacon.f.C()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("CycledLeScanner", "This is Android 5.0, but L scanning is disabled. We are using old scanning APIs", new Object[0]);
            z2 = false;
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("CycledLeScanner", "This is Android 5.0.  We are using new scanning APIs", new Object[0]);
            z2 = false;
            z3 = true;
        }
        if (z2) {
            return new c(context, j, j2, z, aVar, bVar);
        }
        return z3 ? new e(context, j, j2, z, aVar, bVar) : new d(context, j, j2, z, aVar, bVar);
    }

    public void a(long j, long j2, boolean z) {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Set scan periods called with %s, %s Background mode must have changed.", Long.valueOf(j), Long.valueOf(j2));
        if (this.u != z) {
            this.v = true;
        }
        this.u = z;
        this.m = j;
        this.o = j2;
        if (z) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "We are in the background.  Setting wakeup alarm", new Object[0]);
            i();
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "We are not in the background.  Cancelling wakeup alarm", new Object[0]);
            a();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = this.d;
        if (j3 > jElapsedRealtime) {
            long j4 = this.c + j2;
            if (j4 < j3) {
                this.d = j4;
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("CycledLeScanner", "Adjusted nextScanStartTime to be %s", new Date((this.d - SystemClock.elapsedRealtime()) + System.currentTimeMillis()));
            }
        }
        long j5 = this.e;
        if (j5 > jElapsedRealtime) {
            long j6 = this.b + j;
            if (j6 < j5) {
                this.e = j6;
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("CycledLeScanner", "Adjusted scanStopTime to be %s", Long.valueOf(j6));
            }
        }
    }

    public void a(boolean z) {
        this.w = z;
    }

    protected void a(Boolean bool) {
        try {
            this.j = true;
            if (e() == null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScanner", "No Bluetooth adapter.  beaconService cannot scan.", new Object[0]);
            }
            if (this.k && bool.booleanValue()) {
                if (b()) {
                    return;
                }
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "starting a new scan cycle", new Object[0]);
                if (this.h && !this.i && !this.v) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "We are already scanning and have been for " + (SystemClock.elapsedRealtime() - this.f) + " millis", new Object[0]);
                } else {
                    this.h = true;
                    this.i = false;
                    try {
                        if (e() != null) {
                            if (e().isEnabled()) {
                                com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar = this.s;
                                if (bVar != null && bVar.b()) {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScanner", "Skipping scan because crash recovery is in progress.", new Object[0]);
                                } else if (this.k) {
                                    if (this.v) {
                                        this.v = false;
                                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "restarting a bluetooth le scan", new Object[0]);
                                    } else {
                                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "starting a new bluetooth le scan", new Object[0]);
                                    }
                                    try {
                                        if (Build.VERSION.SDK_INT < 23 || n()) {
                                            this.f = SystemClock.elapsedRealtime();
                                            k();
                                        }
                                    } catch (Exception e) {
                                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
                                    }
                                } else {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Scanning unnecessary - no monitoring or ranging active.", new Object[0]);
                                }
                                this.b = SystemClock.elapsedRealtime();
                            } else {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Bluetooth is disabled.  Cannot scan for beacons.", new Object[0]);
                            }
                        }
                    } catch (Exception e2) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e2, "CycledLeScanner", "Exception starting Bluetooth scan.  Perhaps Bluetooth is disabled or unavailable?", new Object[0]);
                    }
                }
                this.e = SystemClock.elapsedRealtime() + this.m;
                h();
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Scan started", new Object[0]);
                return;
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "disabling scan", new Object[0]);
            this.h = false;
            this.j = false;
            m();
            this.f = 0L;
            this.c = SystemClock.elapsedRealtime();
            this.p.removeCallbacksAndMessages(null);
            o();
        } catch (SecurityException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScanner", "SecurityException working accessing bluetooth.", new Object[0]);
        }
    }

    protected void a() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "cancel wakeup alarm: %s", this.x);
        ((AlarmManager) this.l.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(2, Long.MAX_VALUE, g());
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScanner", "Set a wakeup alarm to go off in %s ms: %s", Long.valueOf(Long.MAX_VALUE - SystemClock.elapsedRealtime()), g());
    }

    private boolean a(String str) {
        return this.l.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
