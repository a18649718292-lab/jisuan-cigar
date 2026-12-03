package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: compiled from: BeaconLocalBroadcastProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    static int d;
    private Context a;
    int b = 0;
    private BroadcastReceiver c = new a(this);

    /* JADX INFO: compiled from: BeaconLocalBroadcastProcessor.java */
    class a extends BroadcastReceiver {
        a(e eVar) {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            new i().a(context, intent);
        }
    }

    public e(Context context) {
        this.a = context;
    }

    public void a() {
        d++;
        this.b++;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconLocalBroadcastProcessor", "Register calls: global=" + d + " instance=" + this.b, new Object[0]);
        b();
        LocalBroadcastManager.getInstance(this.a).registerReceiver(this.c, new IntentFilter("com.finogeeks.mop.externallib.altbeacon.beacon.range_notification"));
        LocalBroadcastManager.getInstance(this.a).registerReceiver(this.c, new IntentFilter("com.finogeeks.mop.externallib.altbeacon.beacon.monitor_notification"));
    }

    public void b() {
        LocalBroadcastManager.getInstance(this.a).unregisterReceiver(this.c);
    }
}
