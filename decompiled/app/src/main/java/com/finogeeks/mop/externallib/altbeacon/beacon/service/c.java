package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: ExtraDataBeaconTracker.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements Serializable {
    private final HashMap<String, HashMap<Integer, com.finogeeks.mop.externallib.altbeacon.beacon.c>> a;
    private final boolean b;

    public c() {
        this(true);
    }

    private String b(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        if (!this.b) {
            return cVar.a();
        }
        return cVar.a() + cVar.i();
    }

    private com.finogeeks.mop.externallib.altbeacon.beacon.c c(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        if (cVar.j()) {
            d(cVar);
            return null;
        }
        String strB = b(cVar);
        HashMap<Integer, com.finogeeks.mop.externallib.altbeacon.beacon.c> map = this.a.get(strB);
        if (map == null) {
            map = new HashMap<>();
        } else {
            cVar.a(map.values().iterator().next().d());
        }
        map.put(Integer.valueOf(cVar.hashCode()), cVar);
        this.a.put(strB, map);
        return cVar;
    }

    private void d(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        HashMap<Integer, com.finogeeks.mop.externallib.altbeacon.beacon.c> map = this.a.get(b(cVar));
        if (map != null) {
            for (com.finogeeks.mop.externallib.altbeacon.beacon.c cVar2 : map.values()) {
                cVar2.c(cVar.h());
                cVar2.a(cVar.b());
            }
        }
    }

    public synchronized com.finogeeks.mop.externallib.altbeacon.beacon.c a(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        if (cVar.k() || cVar.i() != -1) {
            cVar = c(cVar);
        }
        return cVar;
    }

    public c(boolean z) {
        this.a = new HashMap<>();
        this.b = z;
    }
}
