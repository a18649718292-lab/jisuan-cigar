package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* JADX INFO: compiled from: BeaconConsumer.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d {
    Context a();

    boolean a(Intent intent, ServiceConnection serviceConnection, int i);

    void b();
}
