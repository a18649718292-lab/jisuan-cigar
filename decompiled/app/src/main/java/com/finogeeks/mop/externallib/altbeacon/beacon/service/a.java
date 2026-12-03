package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import java.io.Serializable;

/* JADX INFO: compiled from: Callback.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Serializable {
    public a(String str) {
    }

    public boolean a(Context context, String str, Bundle bundle) {
        if (com.finogeeks.mop.externallib.altbeacon.beacon.f.a(context).o()) {
            String str2 = str == "rangingData" ? "com.finogeeks.mop.externallib.altbeacon.beacon.range_notification" : "com.finogeeks.mop.externallib.altbeacon.beacon.monitor_notification";
            Intent intent = new Intent(str2);
            intent.putExtra(str, bundle);
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("Callback", "attempting callback via local broadcast intent: %s", str2);
            return LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
        }
        Intent intent2 = new Intent();
        intent2.setComponent(new ComponentName(context.getPackageName(), "com.finogeeks.mop.externallib.altbeacon.beacon.BeaconIntentProcessor"));
        intent2.putExtra(str, bundle);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("Callback", "attempting callback via global broadcast intent: %s", intent2.getComponent());
        try {
            context.startService(intent2);
            return true;
        } catch (Exception e) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("Callback", "Failed attempting to start service: " + intent2.getComponent().flattenToString(), e);
            return false;
        }
    }
}
