package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.content.Context;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SettingsData.java */
/* JADX INFO: loaded from: classes2.dex */
public class o implements Serializable {
    private static final String g = "o";
    ArrayList<com.finogeeks.mop.externallib.altbeacon.beacon.g> a;
    Boolean b;
    Boolean c;
    Long d;
    Boolean e;
    Boolean f;

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("SettingsData", this);
        return bundle;
    }

    public static o a(Bundle bundle) {
        bundle.setClassLoader(com.finogeeks.mop.externallib.altbeacon.beacon.l.class.getClassLoader());
        if (bundle.get("SettingsData") != null) {
            return (o) bundle.getSerializable("SettingsData");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    public void a(BeaconService beaconService) {
        e eVarA;
        String str = g;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Applying settings changes to scanner in other process", new Object[0]);
        com.finogeeks.mop.externallib.altbeacon.beacon.f fVarA = com.finogeeks.mop.externallib.altbeacon.beacon.f.a(beaconService);
        List<com.finogeeks.mop.externallib.altbeacon.beacon.g> listF = fVarA.f();
        if (listF.size() != this.a.size()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Beacon parsers have been added or removed.", new Object[0]);
        } else {
            int i = 0;
            while (true) {
                if (i < listF.size()) {
                    if (listF.get(i).equals(this.a.get(i))) {
                        i++;
                    } else {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(g, "Beacon parsers have changed to: " + this.a.get(i).c(), new Object[0]);
                    }
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(g, "Beacon parsers unchanged.", new Object[0]);
                    break;
                }
            }
            eVarA = e.a(beaconService);
            if (!eVarA.b() && !this.b.booleanValue()) {
                eVarA.h();
            } else if (!eVarA.b() && this.b.booleanValue()) {
                eVarA.g();
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.f.b(this.c.booleanValue());
            com.finogeeks.mop.externallib.altbeacon.beacon.f.a(this.d.longValue());
            f.a(this.e.booleanValue());
            com.finogeeks.mop.externallib.altbeacon.beacon.c.a(this.f.booleanValue());
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(g, "Updating beacon parsers", new Object[0]);
        fVarA.f().clear();
        fVarA.f().addAll(this.a);
        beaconService.a();
        eVarA = e.a(beaconService);
        if (!eVarA.b()) {
            if (!eVarA.b()) {
                eVarA.g();
            }
        } else if (!eVarA.b()) {
            eVarA.g();
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.f.b(this.c.booleanValue());
        com.finogeeks.mop.externallib.altbeacon.beacon.f.a(this.d.longValue());
        f.a(this.e.booleanValue());
        com.finogeeks.mop.externallib.altbeacon.beacon.c.a(this.f.booleanValue());
    }

    public o a(Context context) {
        com.finogeeks.mop.externallib.altbeacon.beacon.f fVarA = com.finogeeks.mop.externallib.altbeacon.beacon.f.a(context);
        this.a = new ArrayList<>(fVarA.f());
        this.b = Boolean.valueOf(fVarA.r());
        this.c = Boolean.valueOf(com.finogeeks.mop.externallib.altbeacon.beacon.f.C());
        this.d = Long.valueOf(com.finogeeks.mop.externallib.altbeacon.beacon.f.z());
        this.e = Boolean.valueOf(f.c());
        this.f = Boolean.valueOf(com.finogeeks.mop.externallib.altbeacon.beacon.c.m());
        return this;
    }
}
