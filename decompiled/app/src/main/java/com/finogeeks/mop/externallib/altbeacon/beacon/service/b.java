package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.os.SystemClock;

/* JADX INFO: compiled from: DetectionTracker.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final b b = new b();
    private long a = 0;

    private b() {
    }

    public static b c() {
        return b;
    }

    public long a() {
        return this.a;
    }

    public void b() {
        this.a = SystemClock.elapsedRealtime();
    }
}
