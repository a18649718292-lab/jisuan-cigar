package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.os.Bundle;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: RangingData.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    private final Collection<com.finogeeks.mop.externallib.altbeacon.beacon.c> a;
    private final com.finogeeks.mop.externallib.altbeacon.beacon.l b;

    public h(Collection<com.finogeeks.mop.externallib.altbeacon.beacon.c> collection, com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        synchronized (collection) {
            this.a = collection;
        }
        this.b = lVar;
    }

    public Collection<com.finogeeks.mop.externallib.altbeacon.beacon.c> a() {
        return this.a;
    }

    public com.finogeeks.mop.externallib.altbeacon.beacon.l b() {
        return this.b;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AgConnectInfo.AgConnectKey.REGION, this.b);
        ArrayList arrayList = new ArrayList();
        Iterator<com.finogeeks.mop.externallib.altbeacon.beacon.c> it = this.a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        bundle.putSerializable("beacons", arrayList);
        return bundle;
    }

    public static h a(Bundle bundle) {
        bundle.setClassLoader(com.finogeeks.mop.externallib.altbeacon.beacon.l.class.getClassLoader());
        return new h(bundle.get("beacons") != null ? (Collection) bundle.getSerializable("beacons") : null, bundle.get(AgConnectInfo.AgConnectKey.REGION) != null ? (com.finogeeks.mop.externallib.altbeacon.beacon.l) bundle.getSerializable(AgConnectInfo.AgConnectKey.REGION) : null);
    }
}
