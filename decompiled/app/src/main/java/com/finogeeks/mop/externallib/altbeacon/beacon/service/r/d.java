package com.finogeeks.mop.externallib.altbeacon.beacon.service.r;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: compiled from: CycledLeScannerForJellyBeanMr2.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b {
    private BluetoothAdapter.LeScanCallback y;

    /* JADX INFO: compiled from: CycledLeScannerForJellyBeanMr2.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a((Boolean) true);
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForJellyBeanMr2.java */
    class b implements Runnable {
        final /* synthetic */ BluetoothAdapter a;
        final /* synthetic */ BluetoothAdapter.LeScanCallback b;

        b(d dVar, BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
            this.a = bluetoothAdapter;
            this.b = leScanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.startLeScan(this.b);
            } catch (Exception e) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "CycledLeScannerForJellyBeanMr2", "Internal Android exception in startLeScan()", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForJellyBeanMr2.java */
    class c implements Runnable {
        final /* synthetic */ BluetoothAdapter a;
        final /* synthetic */ BluetoothAdapter.LeScanCallback b;

        c(d dVar, BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
            this.a = bluetoothAdapter;
            this.b = leScanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.stopLeScan(this.b);
            } catch (Exception e) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "CycledLeScannerForJellyBeanMr2", "Internal Android exception in stopLeScan()", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.externallib.altbeacon.beacon.service.r.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CycledLeScannerForJellyBeanMr2.java */
    class C0222d implements BluetoothAdapter.LeScanCallback {
        C0222d() {
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) throws Throwable {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForJellyBeanMr2", "got record", new Object[0]);
            d.this.t.onLeScan(bluetoothDevice, i, bArr);
            d dVar = d.this;
            com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar = dVar.s;
            if (bVar != null) {
                bVar.a(bluetoothDevice, dVar.n());
            }
        }
    }

    public d(Context context, long j, long j2, boolean z, com.finogeeks.mop.externallib.altbeacon.beacon.service.r.a aVar, com.finogeeks.mop.externallib.altbeacon.bluetooth.b bVar) {
        super(context, j, j2, z, aVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BluetoothAdapter.LeScanCallback n() {
        if (this.y == null) {
            this.y = new C0222d();
        }
        return this.y;
    }

    private void o() {
        BluetoothAdapter bluetoothAdapterE = e();
        if (bluetoothAdapterE == null) {
            return;
        }
        BluetoothAdapter.LeScanCallback leScanCallbackN = n();
        this.q.removeCallbacksAndMessages(null);
        this.q.post(new b(this, bluetoothAdapterE, leScanCallbackN));
    }

    private void p() {
        BluetoothAdapter bluetoothAdapterE = e();
        if (bluetoothAdapterE == null) {
            return;
        }
        BluetoothAdapter.LeScanCallback leScanCallbackN = n();
        this.q.removeCallbacksAndMessages(null);
        this.q.post(new c(this, bluetoothAdapterE, leScanCallbackN));
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected boolean b() {
        long jElapsedRealtime = this.d - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            return false;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CycledLeScannerForJellyBeanMr2", "Waiting to start next Bluetooth scan for another %s milliseconds", Long.valueOf(jElapsedRealtime));
        if (this.u) {
            i();
        }
        Handler handler = this.p;
        a aVar = new a();
        if (jElapsedRealtime > 1000) {
            jElapsedRealtime = 1000;
        }
        handler.postDelayed(aVar, jElapsedRealtime);
        return true;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected void d() {
        p();
        this.i = true;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected void k() {
        o();
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.r.b
    protected void m() {
        p();
    }
}
