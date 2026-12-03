package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: compiled from: Stats.java */
/* JADX INFO: loaded from: classes2.dex */
public class q {
    private static final q g = new q();
    private static final SimpleDateFormat h = new SimpleDateFormat("HH:mm:ss.SSS");
    private ArrayList<a> a;
    private long b = 0;
    private boolean c;
    private boolean d;
    private boolean e;
    private a f;

    /* JADX INFO: compiled from: Stats.java */
    public static class a {
        public long a = 0;
        public long b;
        public Date c;
        public Date d;
        public Date e;
        public Date f;
    }

    private q() {
        a();
    }

    public static q d() {
        return g;
    }

    private void e() {
        boolean z = true;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("Stats", "--- Stats for %s samples", Integer.valueOf(this.a.size()));
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            a(it.next(), z);
            z = false;
        }
    }

    private void f() {
        if (this.f == null || (this.b > 0 && new Date().getTime() - this.f.e.getTime() >= this.b)) {
            c();
        }
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        f();
        a aVar = this.f;
        aVar.a++;
        if (aVar.c == null) {
            aVar.c = new Date();
        }
        if (this.f.d != null) {
            long time = new Date().getTime() - this.f.d.getTime();
            a aVar2 = this.f;
            if (time > aVar2.b) {
                aVar2.b = time;
            }
        }
        this.f.d = new Date();
    }

    public boolean b() {
        return this.e;
    }

    public void c() {
        Date date = new Date();
        a aVar = this.f;
        if (aVar != null) {
            date = new Date(aVar.e.getTime() + this.b);
            a aVar2 = this.f;
            aVar2.f = date;
            if (!this.d && this.c) {
                a(aVar2, true);
            }
        }
        a aVar3 = new a();
        this.f = aVar3;
        aVar3.e = date;
        this.a.add(aVar3);
        if (this.d) {
            e();
        }
    }

    public void a() {
        this.a = new ArrayList<>();
        c();
    }

    private void a(a aVar, boolean z) {
        if (z) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("Stats", "sample start time, sample stop time, first detection time, last detection time, max millis between detections, detection count", new Object[0]);
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("Stats", "%s, %s, %s, %s, %s, %s", a(aVar.e), a(aVar.f), a(aVar.c), a(aVar.d), Long.valueOf(aVar.b), Long.valueOf(aVar.a));
    }

    private String a(Date date) {
        String str = "";
        if (date != null) {
            SimpleDateFormat simpleDateFormat = h;
            synchronized (simpleDateFormat) {
                str = simpleDateFormat.format(date);
            }
        }
        return str;
    }
}
