package com.finogeeks.mop.externallib.altbeacon.bluetooth;

import android.app.NotificationManager;
import android.app.TaskStackBuilder;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import java.util.List;

/* JADX INFO: compiled from: BluetoothMedic.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final String j = "c";
    private static c k;
    private BluetoothAdapter a;
    private LocalBroadcastManager b;
    private Handler c = new Handler();
    private Boolean d = null;
    private Boolean e = null;
    private boolean f = false;
    private int g = 0;
    private long h = 0;
    private BroadcastReceiver i = new a();

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(c.j, "Broadcast notification received.", new Object[0]);
            String action = intent.getAction();
            if (action != null) {
                if (action.equalsIgnoreCase("onScanFailed")) {
                    if (intent.getIntExtra("errorCode", -1) == 2) {
                        c.this.a(context, "scan failed", "Power cycling bluetooth");
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(c.j, "Detected a SCAN_FAILED_APPLICATION_REGISTRATION_FAILED.  We need to cycle bluetooth to recover", new Object[0]);
                        if (c.this.c()) {
                            return;
                        }
                        c.this.a(context, "scan failed", "Cannot power cycle bluetooth again");
                        return;
                    }
                    return;
                }
                if (!action.equalsIgnoreCase("onStartFailed")) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(c.j, "Unknown event.", new Object[0]);
                } else if (intent.getIntExtra("errorCode", -1) == 4) {
                    c.this.a(context, "advertising failed", "Expected failure.  Power cycling.");
                    if (c.this.c()) {
                        return;
                    }
                    c.this.a(context, "advertising failed", "Cannot power cycle bluetooth again");
                }
            }
        }
    }

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class b extends ScanCallback {
        final /* synthetic */ BluetoothLeScanner a;
        final /* synthetic */ Context b;

        b(BluetoothLeScanner bluetoothLeScanner, Context context) {
            this.a = bluetoothLeScanner;
            this.b = context;
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            super.onScanFailed(i);
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(c.j, "Sending onScanFailed broadcast with " + c.this.b, new Object[0]);
            Intent intent = new Intent("onScanFailed");
            intent.putExtra("errorCode", i);
            if (c.this.b != null) {
                c.this.b.sendBroadcast(intent);
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(c.j, "broadcast: " + intent + " should be received by " + c.this.i, new Object[0]);
            if (i != 2) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(c.j, "Scan test failed in a way we do not consider a failure", new Object[0]);
                c.this.e = true;
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(c.j, "Scan test failed in a way we consider a failure", new Object[0]);
                c.this.a(this.b, "scan failed", "bluetooth not ok");
                c.this.e = false;
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            super.onScanResult(i, scanResult);
            c.this.e = true;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(c.j, "Scan test succeeded", new Object[0]);
            try {
                this.a.stopScan(this);
            } catch (IllegalStateException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.externallib.altbeacon.bluetooth.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BluetoothMedic.java */
    class C0224c extends AdvertiseCallback {
        final /* synthetic */ BluetoothLeAdvertiser a;
        final /* synthetic */ Context b;

        C0224c(BluetoothLeAdvertiser bluetoothLeAdvertiser, Context context) {
            this.a = bluetoothLeAdvertiser;
            this.b = context;
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int i) {
            super.onStartFailure(i);
            Intent intent = new Intent("onStartFailed");
            intent.putExtra("errorCode", i);
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(c.j, "Sending onStartFailure broadcast with " + c.this.b, new Object[0]);
            if (c.this.b != null) {
                c.this.b.sendBroadcast(intent);
            }
            if (i != 4) {
                c.this.d = true;
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(c.j, "Transmitter test failed, but not in a way we consider a test failure", new Object[0]);
            } else {
                c.this.d = false;
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(c.j, "Transmitter test failed in a way we consider a test failure", new Object[0]);
                c.this.a(this.b, "transmitter failed", "bluetooth not ok");
            }
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings advertiseSettings) {
            super.onStartSuccess(advertiseSettings);
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(c.j, "Transmitter test succeeded", new Object[0]);
            this.a.stopAdvertising(this);
            c.this.d = true;
        }
    }

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(c.j, "Turning Bluetooth back on.", new Object[0]);
            if (c.this.a != null) {
                c.this.a.enable();
            }
        }
    }

    private c() {
    }

    private void c(Context context) {
        if (this.a == null || this.b == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(UserMessageType.BLUETOOTH);
            if (bluetoothManager == null) {
                throw new NullPointerException("Cannot get BluetoothManager");
            }
            this.a = bluetoothManager.getAdapter();
            this.b = LocalBroadcastManager.getInstance(context);
        }
    }

    public static c d() {
        if (k == null) {
            k = new c();
        }
        return k;
    }

    public boolean b(Context context) {
        c(context);
        this.d = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.a;
        if (bluetoothAdapter != null) {
            BluetoothLeAdvertiser bluetoothLeAdvertiser = bluetoothAdapter.getBluetoothLeAdvertiser();
            if (bluetoothLeAdvertiser != null) {
                AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(0).build();
                AdvertiseData advertiseDataBuild = new AdvertiseData.Builder().addManufacturerData(0, new byte[]{0}).build();
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(j, "Starting transmitter test", new Object[0]);
                bluetoothLeAdvertiser.startAdvertising(advertiseSettingsBuild, advertiseDataBuild, new C0224c(bluetoothLeAdvertiser, context));
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "Cannot get advertiser", new Object[0]);
            }
            while (this.d == null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "Waiting for transmitter test to complete...", new Object[0]);
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > 5000) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "Timeout running transmitter test", new Object[0]);
                    break;
                }
            }
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "transmitter test complete", new Object[0]);
        Boolean bool = this.d;
        return bool != null && bool.booleanValue();
    }

    public boolean a(Context context) {
        c(context);
        this.e = null;
        String str = j;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(str, "Starting scan test", new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.a;
        if (bluetoothAdapter != null) {
            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            b bVar = new b(bluetoothLeScanner, context);
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.startScan(bVar);
                while (this.e == null) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "Waiting for scan test to complete...", new Object[0]);
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                    }
                    if (System.currentTimeMillis() - jCurrentTimeMillis > 5000) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "Timeout running scan test", new Object[0]);
                        break;
                    }
                }
                try {
                    bluetoothLeScanner.stopScan(bVar);
                } catch (IllegalStateException unused2) {
                }
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Cannot get scanner", new Object[0]);
            }
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "scan test complete", new Object[0]);
        Boolean bool = this.e;
        return bool == null || bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
        if (jCurrentTimeMillis < 60000) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "Not cycling bluetooth because we just did so " + jCurrentTimeMillis + " milliseconds ago.", new Object[0]);
            return false;
        }
        this.h = System.currentTimeMillis();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(j, "Power cycling bluetooth", new Object[0]);
        b();
        return true;
    }

    private void b() {
        String str = j;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Power cycling bluetooth", new Object[0]);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Turning Bluetooth off.", new Object[0]);
        BluetoothAdapter bluetoothAdapter = this.a;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.disable();
            this.c.postDelayed(new d(), 1000L);
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(str, "Cannot cycle bluetooth.  Manager is null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2) {
        c(context);
        if (this.f) {
            NotificationCompat.Builder contentText = new NotificationCompat.Builder(context, NotificationCompat.CATEGORY_ERROR).setContentTitle("BluetoothMedic: " + str).setSmallIcon(this.g).setVibrate(new long[]{200, 100, 200}).setContentText(str2);
            TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(context);
            taskStackBuilderCreate.addNextIntent(new Intent("NoOperation"));
            contentText.setContentIntent(taskStackBuilderCreate.getPendingIntent(0, 201326592));
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.notify(1, contentText.build());
            }
        }
    }
}
