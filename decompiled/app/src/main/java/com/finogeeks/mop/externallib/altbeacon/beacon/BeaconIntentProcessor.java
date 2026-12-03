package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.app.IntentService;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public class BeaconIntentProcessor extends IntentService {
    public BeaconIntentProcessor() {
        super("BeaconIntentProcessor");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        new i().a(getApplicationContext(), intent);
    }
}
