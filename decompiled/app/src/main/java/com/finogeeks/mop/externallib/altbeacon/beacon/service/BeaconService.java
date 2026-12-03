package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import androidx.core.app.NotificationCompat;
import com.finogeeks.mop.externallib.altbeacon.beacon.startup.StartupBroadcastReceiver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BeaconService extends Service {
    private com.finogeeks.mop.externallib.altbeacon.bluetooth.b b;
    private l c;
    private final Handler a = new Handler();
    final Messenger d = new Messenger(new a(this));

    static class a extends Handler {
        private final WeakReference<BeaconService> a;

        a(BeaconService beaconService) {
            super(Looper.getMainLooper());
            this.a = new WeakReference<>(beaconService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BeaconService beaconService = this.a.get();
            if (beaconService != null) {
                p pVarA = p.a(message.getData());
                if (pVarA == null) {
                    if (message.what != 7) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "Received unknown message from other process : " + message.what, new Object[0]);
                        return;
                    } else {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "Received settings update from other process", new Object[0]);
                        o oVarA = o.a(message.getData());
                        if (oVarA != null) {
                            oVarA.a(beaconService);
                            return;
                        } else {
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BeaconService", "Settings data missing", new Object[0]);
                            return;
                        }
                    }
                }
                int i = message.what;
                if (i == 2) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "start ranging received", new Object[0]);
                    beaconService.b(pVarA.d(), new com.finogeeks.mop.externallib.altbeacon.beacon.service.a(pVarA.c()));
                    beaconService.a(pVarA.e(), pVarA.b(), pVarA.a());
                    return;
                }
                if (i == 3) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "stop ranging received", new Object[0]);
                    beaconService.b(pVarA.d());
                    beaconService.a(pVarA.e(), pVarA.b(), pVarA.a());
                    return;
                }
                if (i == 4) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "start monitoring received", new Object[0]);
                    beaconService.a(pVarA.d(), new com.finogeeks.mop.externallib.altbeacon.beacon.service.a(pVarA.c()));
                    beaconService.a(pVarA.e(), pVarA.b(), pVarA.a());
                } else if (i == 5) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "stop monitoring received", new Object[0]);
                    beaconService.a(pVarA.d());
                    beaconService.a(pVarA.e(), pVarA.b(), pVarA.a());
                } else if (i != 6) {
                    super.handleMessage(message);
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "set scan intervals received", new Object[0]);
                    beaconService.a(pVarA.e(), pVarA.b(), pVarA.a());
                }
            }
        }
    }

    private PendingIntent b() {
        return PendingIntent.getBroadcast(getApplicationContext(), 1, new Intent(getApplicationContext(), (Class<?>) StartupBroadcastReceiver.class), 1140850688);
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar, com.finogeeks.mop.externallib.altbeacon.beacon.service.a aVar) {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "startMonitoring called", new Object[0]);
        this.c.b().a(lVar, aVar);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.c.b().d()));
        this.c.a().j();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "binding", new Object[0]);
        return this.d.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar = new com.finogeeks.mop.externallib.altbeacon.bluetooth.b(this);
        this.b = bVar;
        bVar.c();
        l lVar = new l(this);
        this.c = lVar;
        if (lVar.a() == null) {
            this.c.a(false, this.b);
        }
        this.c.a(e.a(this));
        this.c.a(new HashMap());
        this.c.a(new HashSet());
        this.c.a(new c());
        com.finogeeks.mop.externallib.altbeacon.beacon.f fVarA = com.finogeeks.mop.externallib.altbeacon.beacon.f.a(getApplicationContext());
        fVarA.a(true);
        if (fVarA.q()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "beaconService version %s is starting up on the main process", "2.54.3");
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "beaconService version %s is starting up on a separate process", "2.54.3");
            com.finogeeks.mop.externallib.altbeacon.beacon.q.a aVar = new com.finogeeks.mop.externallib.altbeacon.beacon.q.a(this);
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "beaconService PID is " + aVar.b() + " with process name " + aVar.c(), new Object[0]);
        }
        try {
            ServiceInfo serviceInfo = getPackageManager().getServiceInfo(new ComponentName(this, (Class<?>) BeaconService.class), 128);
            if (serviceInfo != null && ((PackageItemInfo) serviceInfo).metaData != null && ((PackageItemInfo) serviceInfo).metaData.get("longScanForcingEnabled") != null && ((PackageItemInfo) serviceInfo).metaData.get("longScanForcingEnabled").toString().equals("true")) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "longScanForcingEnabled to keep scans going on Android N for > 30 minutes", new Object[0]);
                this.c.a().b(true);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        this.c.e();
        com.finogeeks.mop.externallib.altbeacon.beacon.c.a(new com.finogeeks.mop.externallib.altbeacon.beacon.n.e(this, com.finogeeks.mop.externallib.altbeacon.beacon.f.y()));
        try {
            this.c.a((List<com.finogeeks.mop.externallib.altbeacon.beacon.c>) Class.forName("com.finogeeks.mop.externallib.altbeacon.beacon.SimulatedScanData").getField("beacons").get(null));
        } catch (ClassNotFoundException unused2) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "No com.finogeeks.mop.externallib.altbeacon.beacon.SimulatedScanData class exists.", new Object[0]);
        } catch (Exception e) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "BeaconService", "Cannot get simulated Scan data.  Make sure your com.finogeeks.mop.externallib.altbeacon.beacon.SimulatedScanData class defines a field with the signature 'public static List<Beacon> beacons'", new Object[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() throws Throwable {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("BeaconService", "onDestroy()", new Object[0]);
        this.b.d();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "onDestroy called.  stopping scanning", new Object[0]);
        this.a.removeCallbacksAndMessages(null);
        this.c.a().l();
        this.c.a().c();
        this.c.b().h();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String str;
        if (intent == null) {
            str = "starting with null intent";
        } else {
            str = "starting with intent " + intent.toString();
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", str, new Object[0]);
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "task removed", new Object[0]);
        if (Build.VERSION.RELEASE.contains("4.4.1") || Build.VERSION.RELEASE.contains("4.4.2") || Build.VERSION.RELEASE.contains("4.4.3")) {
            ((AlarmManager) getApplicationContext().getSystemService(NotificationCompat.CATEGORY_ALARM)).set(0, System.currentTimeMillis() + 1000, b());
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "Setting a wakeup alarm to go off due to Android 4.4.2 service restarting bug.", new Object[0]);
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "unbinding", new Object[0]);
        return false;
    }

    public void b(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar, com.finogeeks.mop.externallib.altbeacon.beacon.service.a aVar) {
        synchronized (this.c.c()) {
            if (this.c.c().containsKey(lVar)) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("BeaconService", "Already ranging that region -- will replace existing region.", new Object[0]);
                this.c.c().remove(lVar);
            }
            this.c.c().put(lVar, new f(aVar));
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.c.c().size()));
        }
        this.c.a().j();
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "stopMonitoring called", new Object[0]);
        this.c.b().c(lVar);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.c.b().d()));
        if (this.c.b().d() == 0 && this.c.c().size() == 0) {
            this.c.a().l();
        }
    }

    public void a(long j, long j2, boolean z) {
        this.c.a().a(j, j2, z);
    }

    public void a() {
        this.c.e();
    }

    public void b(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        int size;
        synchronized (this.c.c()) {
            this.c.c().remove(lVar);
            size = this.c.c().size();
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.c.c().size()));
        }
        if (size == 0 && this.c.b().d() == 0) {
            this.c.a().l();
        }
    }
}
