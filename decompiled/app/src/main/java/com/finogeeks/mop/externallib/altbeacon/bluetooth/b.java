package com.finogeeks.mop.externallib.altbeacon.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: BluetoothCrashResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private Context j;
    private InterfaceC0223b k;
    private boolean a = false;
    private boolean b = false;
    private long c = 0;
    private long d = 0;
    private long e = 0;
    private int f = 0;
    private int g = 0;
    private boolean h = false;
    private long i = 0;
    private final Set<String> l = new HashSet();
    private final BroadcastReceiver m = new a();

    /* JADX INFO: compiled from: BluetoothCrashResolver.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            String action = intent.getAction();
            if (action.equals("android.bluetooth.adapter.action.DISCOVERY_FINISHED")) {
                if (b.this.a) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth discovery finished", new Object[0]);
                    b.this.f();
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth discovery finished (external)", new Object[0]);
                }
            }
            if (action.equals("android.bluetooth.adapter.action.DISCOVERY_STARTED")) {
                if (b.this.a) {
                    b.this.b = true;
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth discovery started", new Object[0]);
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth discovery started (external)", new Object[0]);
                }
            }
            if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                if (intExtra == Integer.MIN_VALUE) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth state is ERROR", new Object[0]);
                }
                switch (intExtra) {
                    case 10:
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth state is OFF", new Object[0]);
                        b.this.c = SystemClock.elapsedRealtime();
                        break;
                    case 11:
                        b.this.d = SystemClock.elapsedRealtime();
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth state is TURNING_ON", new Object[0]);
                        break;
                    case 12:
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth state is ON", new Object[0]);
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Bluetooth was turned off for %s milliseconds", Long.valueOf(b.this.d - b.this.c));
                        if (b.this.d - b.this.c < 600) {
                            b.this.a();
                        }
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.externallib.altbeacon.bluetooth.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BluetoothCrashResolver.java */
    public interface InterfaceC0223b {
        void a();
    }

    public b(Context context) throws Throwable {
        this.j = null;
        this.j = context.getApplicationContext();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "constructed", new Object[0]);
        h();
    }

    private void e() {
        try {
            Thread.sleep(5000L);
            if (!this.b) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "BluetoothAdapter.ACTION_DISCOVERY_STARTED never received.  Recovery may fail.", new Object[0]);
            }
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (!defaultAdapter.isDiscovering()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Discovery not running.  Won't cancel it", new Object[0]);
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Cancelling discovery", new Object[0]);
                defaultAdapter.cancelDiscovery();
            }
        } catch (InterruptedException unused) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "DiscoveryCanceller sleep interrupted.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "Recovery attempt finished", new Object[0]);
        synchronized (this.l) {
            this.l.clear();
        }
        this.a = false;
    }

    private int g() {
        return 1590;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r4 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r4 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r6 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h() throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "BluetoothCrashResolver"
            java.lang.String r1 = "BluetoothCrashResolverState.txt"
            r2 = 0
            r3 = 1
            r4 = 0
            android.content.Context r5 = r8.j     // Catch: java.lang.Throwable -> L60 java.lang.NumberFormatException -> L62 java.io.IOException -> L6e
            java.io.FileInputStream r5 = r5.openFileInput(r1)     // Catch: java.lang.Throwable -> L60 java.lang.NumberFormatException -> L62 java.io.IOException -> L6e
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L60 java.lang.NumberFormatException -> L62 java.io.IOException -> L6e
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L60 java.lang.NumberFormatException -> L62 java.io.IOException -> L6e
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L60 java.lang.NumberFormatException -> L62 java.io.IOException -> L6e
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L60 java.lang.NumberFormatException -> L62 java.io.IOException -> L6e
            java.lang.String r4 = r6.readLine()     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L23
            long r4 = java.lang.Long.parseLong(r4)     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            r8.e = r4     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
        L23:
            java.lang.String r4 = r6.readLine()     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L2f
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            r8.f = r4     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
        L2f:
            java.lang.String r4 = r6.readLine()     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L3b
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            r8.g = r4     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
        L3b:
            java.lang.String r4 = r6.readLine()     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L4d
            r8.h = r2     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            java.lang.String r5 = "1"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L4d
            r8.h = r3     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
        L4d:
            java.lang.String r4 = r6.readLine()     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L7a
            java.util.Set<java.lang.String> r5 = r8.l     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            r5.add(r4)     // Catch: java.lang.Throwable -> L59 java.lang.NumberFormatException -> L5c java.io.IOException -> L5e
            goto L4d
        L59:
            r0 = move-exception
            r4 = r6
            goto L91
        L5c:
            r4 = r6
            goto L62
        L5e:
            r4 = r6
            goto L6e
        L60:
            r0 = move-exception
            goto L91
        L62:
            java.lang.String r5 = "Can't parse file %s"
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L60
            r6[r2] = r1     // Catch: java.lang.Throwable -> L60
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(r0, r5, r6)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L7d
            goto L79
        L6e:
            java.lang.String r5 = "Can't read macs from %s"
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L60
            r6[r2] = r1     // Catch: java.lang.Throwable -> L60
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(r0, r5, r6)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L7d
        L79:
            r6 = r4
        L7a:
            r6.close()     // Catch: java.io.IOException -> L7d
        L7d:
            java.util.Set<java.lang.String> r1 = r8.l
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r1
            java.lang.String r1 = "Read %s Bluetooth addresses"
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(r0, r1, r3)
            return
        L91:
            if (r4 == 0) goto L96
            r4.close()     // Catch: java.io.IOException -> L96
        L96:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.mop.externallib.altbeacon.bluetooth.b.h():void");
    }

    private void i() throws Throwable {
        InterfaceC0223b interfaceC0223b = this.k;
        if (interfaceC0223b != null) {
            interfaceC0223b.a();
        }
        if (SystemClock.elapsedRealtime() - this.i > 60000) {
            j();
        }
    }

    private void j() throws Throwable {
        this.i = SystemClock.elapsedRealtime();
        OutputStreamWriter outputStreamWriter = null;
        try {
            try {
                try {
                    OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(this.j.openFileOutput("BluetoothCrashResolverState.txt", 0));
                    try {
                        outputStreamWriter2.write(this.e + "\n");
                        outputStreamWriter2.write(this.f + "\n");
                        outputStreamWriter2.write(this.g + "\n");
                        outputStreamWriter2.write(this.h ? "1\n" : "0\n");
                        synchronized (this.l) {
                            Iterator<String> it = this.l.iterator();
                            while (it.hasNext()) {
                                outputStreamWriter2.write(it.next());
                                outputStreamWriter2.write("\n");
                            }
                        }
                        outputStreamWriter2.close();
                    } catch (IOException unused) {
                        outputStreamWriter = outputStreamWriter2;
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "Can't write macs to %s", "BluetoothCrashResolverState.txt");
                        if (outputStreamWriter != null) {
                            outputStreamWriter.close();
                        }
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Wrote %s Bluetooth addresses", Integer.valueOf(this.l.size()));
                    } catch (Throwable th) {
                        th = th;
                        outputStreamWriter = outputStreamWriter2;
                        if (outputStreamWriter != null) {
                            try {
                                outputStreamWriter.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Wrote %s Bluetooth addresses", Integer.valueOf(this.l.size()));
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void k() {
        this.g++;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "about to check if discovery is active", new Object[0]);
        if (defaultAdapter.isDiscovering()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "Already discovering.  Recovery attempt abandoned.", new Object[0]);
            return;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "Recovery attempt started", new Object[0]);
        this.a = true;
        this.b = false;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "about to command discovery", new Object[0]);
        if (!defaultAdapter.startDiscovery()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "Can't start discovery.  Is Bluetooth turned on?", new Object[0]);
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "startDiscovery commanded.  isDiscovering()=%s", Boolean.valueOf(defaultAdapter.isDiscovering()));
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "We will be cancelling this discovery in %s milliseconds.", 5000);
        e();
    }

    public void c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        this.j.registerReceiver(this.m, intentFilter);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "started listening for BluetoothAdapter events", new Object[0]);
    }

    public void d() throws Throwable {
        this.j.unregisterReceiver(this.m);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "stopped listening for BluetoothAdapter events", new Object[0]);
        j();
    }

    public boolean b() {
        return this.a;
    }

    public void a(BluetoothDevice bluetoothDevice, BluetoothAdapter.LeScanCallback leScanCallback) throws Throwable {
        int size = this.l.size();
        synchronized (this.l) {
            this.l.add(bluetoothDevice.getAddress());
        }
        int size2 = this.l.size();
        if (size != size2 && size2 % 100 == 0) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Distinct Bluetooth devices seen: %s", Integer.valueOf(this.l.size()));
        }
        if (this.l.size() <= g() || this.a) {
            return;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "Large number of Bluetooth devices detected: %s Proactively attempting to clear out address list to prevent a crash", Integer.valueOf(this.l.size()));
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "Stopping LE Scan", new Object[0]);
        BluetoothAdapter.getDefaultAdapter().stopLeScan(leScanCallback);
        k();
        i();
    }

    public void a() throws Throwable {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("BluetoothCrashResolver", "BluetoothService crash detected", new Object[0]);
        if (this.l.size() > 0) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Distinct Bluetooth devices seen at crash: %s", Integer.valueOf(this.l.size()));
        }
        this.e = SystemClock.elapsedRealtime();
        this.f++;
        if (this.a) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BluetoothCrashResolver", "Ignoring Bluetooth crash because recovery is already in progress.", new Object[0]);
        } else {
            k();
        }
        i();
    }
}
