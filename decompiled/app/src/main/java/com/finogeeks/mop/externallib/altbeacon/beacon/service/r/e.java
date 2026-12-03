package com.finogeeks.mop.externallib.altbeacon.beacon.service.r;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.ParcelUuid;
import android.os.SystemClock;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b {
    private long A;
    private long B;
    private boolean C;
    private final com.finogeeks.mop.externallib.altbeacon.beacon.f D;
    private BluetoothLeScanner y;
    private ScanCallback z;

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.a((Boolean) true);
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class b implements Runnable {
        final /* synthetic */ BluetoothLeScanner a;
        final /* synthetic */ List b;
        final /* synthetic */ ScanSettings c;
        final /* synthetic */ ScanCallback d;

        b(e eVar, BluetoothLeScanner bluetoothLeScanner, List list, ScanSettings scanSettings, ScanCallback scanCallback) {
            this.a = bluetoothLeScanner;
            this.b = list;
            this.c = scanSettings;
            this.d = scanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.startScan(this.b, this.c, this.d);
            } catch (IllegalStateException unused) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScannerForLollipop", "Cannot start scan. Bluetooth may be turned off.", new Object[0]);
            } catch (NullPointerException e) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "CycledLeScannerForLollipop", "Cannot start scan. Unexpected NPE.", new Object[0]);
            } catch (SecurityException unused2) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScannerForLollipop", "Cannot start scan.  Security Exception", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class c implements Runnable {
        final /* synthetic */ BluetoothLeScanner a;
        final /* synthetic */ ScanCallback b;

        c(e eVar, BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback) {
            this.a = bluetoothLeScanner;
            this.b = scanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Stopping LE scan on scan handler", new Object[0]);
                this.a.stopScan(this.b);
            } catch (IllegalStateException unused) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScannerForLollipop", "Cannot stop scan. Bluetooth may be turned off.", new Object[0]);
            } catch (NullPointerException e) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "CycledLeScannerForLollipop", "Cannot stop scan. Unexpected NPE.", new Object[0]);
            } catch (SecurityException unused2) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScannerForLollipop", "Cannot stop scan.  Security Exception", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class d extends ScanCallback {
        d() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "got batch records", new Object[0]);
            for (ScanResult scanResult : list) {
                e.this.t.onLeScan(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes());
            }
            if (e.this.A > 0) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "got a filtered batch scan result in the background.", new Object[0]);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            Intent intent = new Intent("onScanFailed");
            intent.putExtra("errorCode", i);
            LocalBroadcastManager.getInstance(e.this.l).sendBroadcast(intent);
            if (i == 1) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScannerForLollipop", "Scan failed: a BLE scan with the same settings is already started by the app", new Object[0]);
                return;
            }
            if (i == 2) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScannerForLollipop", "Scan failed: app cannot be registered", new Object[0]);
                return;
            }
            if (i == 3) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScannerForLollipop", "Scan failed: internal error", new Object[0]);
                return;
            }
            if (i == 4) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScannerForLollipop", "Scan failed: power optimized scan feature is not supported", new Object[0]);
                return;
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("CycledLeScannerForLollipop", "Scan failed with unknown error (errorCode=" + i + ")", new Object[0]);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "got record", new Object[0]);
                List<ParcelUuid> serviceUuids = scanResult.getScanRecord().getServiceUuids();
                if (serviceUuids != null) {
                    Iterator<ParcelUuid> it = serviceUuids.iterator();
                    while (it.hasNext()) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "with service uuid: " + it.next(), new Object[0]);
                    }
                }
            }
            e.this.t.onLeScan(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes());
            if (e.this.A > 0) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "got a filtered scan result in the background.", new Object[0]);
            }
        }
    }

    public e(Context context, long j, long j2, boolean z, com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a aVar, com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar) {
        super(context, j, j2, z, aVar, bVar);
        this.A = 0L;
        this.B = 0L;
        this.C = false;
        this.D = com.finogeeks.mop.externallib.altbeacon.beacon.f.a(this.l);
    }

    private ScanCallback n() {
        if (this.z == null) {
            this.z = new d();
        }
        return this.z;
    }

    private BluetoothLeScanner o() {
        try {
            if (this.y == null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Making new Android L scanner", new Object[0]);
                if (e() != null) {
                    this.y = e().getBluetoothLeScanner();
                }
                if (this.y == null) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScannerForLollipop", "Failed to make new Android L scanner", new Object[0]);
                }
            }
        } catch (SecurityException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScannerForLollipop", "SecurityException making new Android L scanner", new Object[0]);
        }
        return this.y;
    }

    private boolean p() {
        try {
            BluetoothAdapter bluetoothAdapterE = e();
            if (bluetoothAdapterE != null) {
                return bluetoothAdapterE.getState() == 12;
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScannerForLollipop", "Cannot get bluetooth adapter", new Object[0]);
            return false;
        } catch (SecurityException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("CycledLeScannerForLollipop", "SecurityException checking if bluetooth is on", new Object[0]);
        }
    }

    private void q() {
        if (!p()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Not stopping scan because bluetooth is off", new Object[0]);
            return;
        }
        BluetoothLeScanner bluetoothLeScannerO = o();
        if (bluetoothLeScannerO == null) {
            return;
        }
        ScanCallback scanCallbackN = n();
        this.q.removeCallbacksAndMessages(null);
        this.q.post(new c(this, bluetoothLeScannerO, scanCallbackN));
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected boolean b() {
        long jElapsedRealtime = this.d - SystemClock.elapsedRealtime();
        boolean z = jElapsedRealtime > 0;
        boolean z2 = this.C;
        this.C = !z;
        if (z) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - com.finogeeks.mop.externallib.altbeacon.beacon.service.b.c().a();
            if (z2) {
                if (jElapsedRealtime2 > PreConnectManager.CONNECT_INTERNAL) {
                    this.A = SystemClock.elapsedRealtime();
                    this.B = 0L;
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "This is Android L. Preparing to do a filtered scan for the background.", new Object[0]);
                    if (this.o > 6000) {
                        k();
                    } else {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Suppressing scan between cycles because the between scan cycle is too short.", new Object[0]);
                    }
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "This is Android L, but we last saw a beacon only %s ago, so we will not keep scanning in background.", Long.valueOf(jElapsedRealtime2));
                }
            }
            if (this.A > 0 && com.finogeeks.mop.externallib.altbeacon.beacon.service.b.c().a() > this.A) {
                if (this.B == 0) {
                    this.B = com.finogeeks.mop.externallib.altbeacon.beacon.service.b.c().a();
                }
                if (SystemClock.elapsedRealtime() - this.B >= PreConnectManager.CONNECT_INTERNAL) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "We've been detecting for a bit.  Stopping Android L background scanning", new Object[0]);
                    m();
                    this.A = 0L;
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Delivering Android L background scanning results", new Object[0]);
                    this.t.a();
                }
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Waiting to start full Bluetooth scan for another %s milliseconds", Long.valueOf(jElapsedRealtime));
            if (z2 && this.u) {
                i();
            }
            Handler handler = this.p;
            a aVar = new a();
            if (jElapsedRealtime > 1000) {
                jElapsedRealtime = 1000;
            }
            handler.postDelayed(aVar, jElapsedRealtime);
        } else if (this.A > 0) {
            m();
            this.A = 0L;
        }
        return z;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected void d() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Stopping scan", new Object[0]);
        m();
        this.i = true;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected void k() {
        ScanSettings scanSettingsBuild;
        List<ScanFilter> listA;
        if (!p()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "Not starting scan because bluetooth is off", new Object[0]);
            return;
        }
        new ArrayList();
        if (this.C) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "starting non-filtered scan in SCAN_MODE_LOW_LATENCY", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
            listA = new h().a();
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForLollipop", "starting filtered scan in SCAN_MODE_LOW_POWER", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
            listA = new h().a(this.D.f());
        }
        if (scanSettingsBuild != null) {
            a(listA, scanSettingsBuild);
        }
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected void m() {
        q();
    }

    private void a(List<ScanFilter> list, ScanSettings scanSettings) {
        BluetoothLeScanner bluetoothLeScannerO = o();
        if (bluetoothLeScannerO == null) {
            return;
        }
        ScanCallback scanCallbackN = n();
        this.q.removeCallbacksAndMessages(null);
        this.q.post(new b(this, bluetoothLeScannerO, list, scanSettings, scanCallbackN));
    }
}
