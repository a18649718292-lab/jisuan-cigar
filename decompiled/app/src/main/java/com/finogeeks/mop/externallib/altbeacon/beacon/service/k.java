package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: RunningAverageRssiFilter.java */
/* JADX INFO: loaded from: classes2.dex */
public class k implements j {
    private static long b = 20000;
    private ArrayList<b> a = new ArrayList<>();

    /* JADX INFO: compiled from: RunningAverageRssiFilter.java */
    private class b implements Comparable<b> {
        Integer a;
        long b;

        private b(k kVar) {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return this.a.compareTo(bVar.a);
        }
    }

    private synchronized void d() {
        ArrayList<b> arrayList = new ArrayList<>();
        for (b bVar : this.a) {
            if (SystemClock.elapsedRealtime() - bVar.b < b) {
                arrayList.add(bVar);
            }
        }
        this.a = arrayList;
        Collections.sort(arrayList);
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.j
    public void a(Integer num) {
        b bVar = new b();
        bVar.a = num;
        bVar.b = SystemClock.elapsedRealtime();
        this.a.add(bVar);
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.j
    public boolean b() {
        return this.a.size() == 0;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.j
    public double c() {
        int i;
        d();
        int size = this.a.size();
        int i2 = size - 1;
        if (size > 2) {
            int i3 = size / 10;
            i = i3 + 1;
            i2 = (size - i3) - 2;
        } else {
            i = 0;
        }
        double dIntValue = 0.0d;
        for (int i4 = i; i4 <= i2; i4++) {
            dIntValue += (double) this.a.get(i4).a.intValue();
        }
        double d = dIntValue / ((double) ((i2 - i) + 1));
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("RunningAverageRssiFilter", "Running average mRssi based on %s measurements: %s", Integer.valueOf(size), Double.valueOf(d));
        return d;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.service.j
    public int a() {
        return this.a.size();
    }
}
