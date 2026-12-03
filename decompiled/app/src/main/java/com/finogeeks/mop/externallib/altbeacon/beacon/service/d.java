package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.os.Bundle;
import com.huawei.hms.mlsdk.common.AgConnectInfo;

/* JADX INFO: compiled from: MonitoringData.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private final boolean a;
    private final com.finogeeks.mop.externallib.altbeacon.beacon.l b;

    public d(boolean z, com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        this.a = z;
        this.b = lVar;
    }

    public com.finogeeks.mop.externallib.altbeacon.beacon.l a() {
        return this.b;
    }

    public boolean b() {
        return this.a;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AgConnectInfo.AgConnectKey.REGION, this.b);
        bundle.putBoolean("inside", this.a);
        return bundle;
    }

    public static d a(Bundle bundle) {
        bundle.setClassLoader(com.finogeeks.mop.externallib.altbeacon.beacon.l.class.getClassLoader());
        com.finogeeks.mop.externallib.altbeacon.beacon.l lVar = bundle.get(AgConnectInfo.AgConnectKey.REGION) != null ? (com.finogeeks.mop.externallib.altbeacon.beacon.l) bundle.getSerializable(AgConnectInfo.AgConnectKey.REGION) : null;
        boolean z = bundle.getBoolean("inside");
        Boolean.valueOf(z).getClass();
        return new d(z, lVar);
    }
}
