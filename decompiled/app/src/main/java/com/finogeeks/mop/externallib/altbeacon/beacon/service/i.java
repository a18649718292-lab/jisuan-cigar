package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.os.SystemClock;
import java.io.Serializable;

/* JADX INFO: compiled from: RegionMonitoringState.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements Serializable {
    private static final String d = "i";
    private boolean a = false;
    private long b = 0;
    private final a c;

    public i(a aVar) {
        this.c = aVar;
    }

    public a a() {
        return this.c;
    }

    public boolean b() {
        return this.a;
    }

    public boolean c() {
        this.b = SystemClock.elapsedRealtime();
        if (this.a) {
            return false;
        }
        this.a = true;
        return true;
    }

    public void d() {
        this.a = false;
        this.b = 0L;
    }

    public boolean e() {
        if (!this.a || this.b <= 0 || SystemClock.elapsedRealtime() - this.b <= com.finogeeks.mop.externallib.altbeacon.beacon.f.z()) {
            return false;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "We are newly outside the region because the lastSeenTime of %s was %s seconds ago, and that is over the expiration duration of %s", Long.valueOf(this.b), Long.valueOf(SystemClock.elapsedRealtime() - this.b), Long.valueOf(com.finogeeks.mop.externallib.altbeacon.beacon.f.z()));
        d();
        return true;
    }
}
