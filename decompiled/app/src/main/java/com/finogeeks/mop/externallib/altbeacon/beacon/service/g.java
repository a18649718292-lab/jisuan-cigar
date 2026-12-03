package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.os.SystemClock;
import java.io.Serializable;

/* JADX INFO: compiled from: RangedBeacon.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements Serializable {
    public static long f = 5000;
    com.finogeeks.mop.externallib.altbeacon.beacon.c c;
    private boolean a = true;
    protected long b = 0;
    protected transient j d = null;
    private int e = 0;

    public g(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        a(cVar);
    }

    private j g() {
        if (this.d == null) {
            try {
                this.d = (j) com.finogeeks.mop.externallib.altbeacon.beacon.f.A().getConstructors()[0].newInstance(null);
            } catch (Exception unused) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("RangedBeacon", "Could not construct RssiFilterImplClass %s", com.finogeeks.mop.externallib.altbeacon.beacon.f.A().getName());
            }
        }
        return this.d;
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        this.e++;
        this.c = cVar;
        a(Integer.valueOf(cVar.h()));
    }

    public com.finogeeks.mop.externallib.altbeacon.beacon.c b() {
        return this.c;
    }

    public long c() {
        return SystemClock.elapsedRealtime() - this.b;
    }

    public boolean d() {
        return c() > f;
    }

    public boolean e() {
        return this.a;
    }

    public boolean f() {
        return g().b();
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void a() {
        if (!g().b()) {
            double dC = g().c();
            this.c.a(dC);
            this.c.d(g().a());
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("RangedBeacon", "calculated new runningAverageRssi: %s", Double.valueOf(dC));
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("RangedBeacon", "No measurements available to calculate running average", new Object[0]);
        }
        this.c.b(this.e);
        this.e = 0;
    }

    public void a(Integer num) {
        if (num.intValue() != 127) {
            this.a = true;
            this.b = SystemClock.elapsedRealtime();
            g().a(num);
        }
    }
}
