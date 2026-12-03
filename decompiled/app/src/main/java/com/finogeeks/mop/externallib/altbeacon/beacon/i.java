package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.content.Context;
import android.content.Intent;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: IntentHandler.java */
/* JADX INFO: loaded from: classes2.dex */
class i {
    private static final String a = "i";

    i() {
    }

    public void a(Context context, Intent intent) {
        com.finogeeks.mop.externallib.altbeacon.beacon.service.d dVarA;
        com.finogeeks.mop.externallib.altbeacon.beacon.service.h hVarA = null;
        if (intent == null || intent.getExtras() == null) {
            dVarA = null;
        } else {
            dVarA = intent.getExtras().getBundle("monitoringData") != null ? com.finogeeks.mop.externallib.altbeacon.beacon.service.d.a(intent.getExtras().getBundle("monitoringData")) : null;
            if (intent.getExtras().getBundle("rangingData") != null) {
                hVarA = com.finogeeks.mop.externallib.altbeacon.beacon.service.h.a(intent.getExtras().getBundle("rangingData"));
            }
        }
        if (hVarA != null) {
            String str = a;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "got ranging data", new Object[0]);
            if (hVarA.a() == null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(str, "Ranging data has a null beacons collection", new Object[0]);
            }
            Set<k> setN = f.a(context).n();
            Collection<c> collectionA = hVarA.a();
            if (setN != null) {
                Iterator<k> it = setN.iterator();
                while (it.hasNext()) {
                    it.next().a(collectionA, hVarA.b());
                }
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "but ranging notifier is null, so we're dropping it.", new Object[0]);
            }
            k kVarG = f.a(context).g();
            if (kVarG != null) {
                kVarG.a(collectionA, hVarA.b());
            }
        }
        if (dVarA != null) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(a, "got monitoring data", new Object[0]);
            Set<j> setK = f.a(context).k();
            if (setK != null) {
                for (j jVar : setK) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(a, "Calling monitoring notifier: %s", jVar);
                    l lVarA = dVarA.a();
                    boolean zB = dVarA.b();
                    Integer numValueOf = Integer.valueOf(zB ? 1 : 0);
                    numValueOf.getClass();
                    jVar.a(zB ? 1 : 0, lVarA);
                    com.finogeeks.mop.externallib.altbeacon.beacon.service.e.a(context).a(lVarA, numValueOf);
                    if (dVarA.b()) {
                        jVar.b(dVarA.a());
                    } else {
                        jVar.a(dVarA.a());
                    }
                }
            }
        }
    }
}
