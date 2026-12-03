package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RangeState.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements Serializable {
    private static boolean c = false;
    private a a;
    private Map<com.finogeeks.mop.externallib.altbeacon.beacon.c, g> b = new HashMap();

    public f(a aVar) {
        this.a = aVar;
    }

    public static boolean c() {
        return c;
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        if (!this.b.containsKey(cVar)) {
            if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("RangeState", "adding %s to new rangedBeacon", cVar);
            }
            this.b.put(cVar, new g(cVar));
        } else {
            g gVar = this.b.get(cVar);
            if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("RangeState", "adding %s to existing range for: %s", cVar, gVar);
            }
            gVar.a(cVar);
        }
    }

    public a b() {
        return this.a;
    }

    public synchronized Collection<com.finogeeks.mop.externallib.altbeacon.beacon.c> a() {
        ArrayList arrayList;
        HashMap map = new HashMap();
        arrayList = new ArrayList();
        synchronized (this.b) {
            for (com.finogeeks.mop.externallib.altbeacon.beacon.c cVar : this.b.keySet()) {
                g gVar = this.b.get(cVar);
                if (gVar.e()) {
                    gVar.a();
                    if (!gVar.f()) {
                        arrayList.add(gVar.b());
                    }
                }
                if (!gVar.f()) {
                    if (!c || gVar.d()) {
                        gVar.a(false);
                    }
                    map.put(cVar, gVar);
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("RangeState", "Dumping beacon from RangeState because it has no recent measurements.", new Object[0]);
                }
            }
            this.b = map;
        }
        return arrayList;
    }

    public static void a(boolean z) {
        c = z;
    }
}
