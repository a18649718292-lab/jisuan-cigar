package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.bluetooth.le.ScanResult;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.SystemClock;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ScanJobScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static final String d = "m";
    private static final Object e = new Object();
    private static volatile m f;
    private Long a = 0L;
    private List<ScanResult> b = new ArrayList();
    private com.finogeeks.mop.externallib.altbeacon.beacon.e c;

    private m() {
    }

    public static m b() {
        m mVar = f;
        if (mVar == null) {
            synchronized (e) {
                mVar = f;
                if (mVar == null) {
                    mVar = new m();
                    f = mVar;
                }
            }
        }
        return mVar;
    }

    List<ScanResult> a() {
        List<ScanResult> list = this.b;
        this.b = new ArrayList();
        return list;
    }

    private void a(Context context, com.finogeeks.mop.externallib.altbeacon.beacon.f fVar, n nVar) {
        nVar.a(fVar);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "Applying scan job settings with background mode " + nVar.b(), new Object[0]);
        a(context, nVar, false);
    }

    public void a(Context context, com.finogeeks.mop.externallib.altbeacon.beacon.f fVar) {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "Applying settings to ScanJob", new Object[0]);
        a(context, fVar, n.a(context));
    }

    private void b(Context context) {
        if (this.c == null) {
            com.finogeeks.mop.externallib.altbeacon.beacon.e eVar = new com.finogeeks.mop.externallib.altbeacon.beacon.e(context);
            this.c = eVar;
            eVar.a();
        }
    }

    public void a(Context context, List<ScanResult> list) {
        if (list != null) {
            this.b.addAll(list);
        }
        synchronized (this) {
            if (System.currentTimeMillis() - this.a.longValue() > PreConnectManager.CONNECT_INTERNAL) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "scheduling an immediate scan job because last did " + (System.currentTimeMillis() - this.a.longValue()) + "seconds ago.", new Object[0]);
                this.a = Long.valueOf(System.currentTimeMillis());
                a(context, n.a(context), true);
                return;
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "Not scheduling an immediate scan job because we just did recently.", new Object[0]);
        }
    }

    public void a(Context context) {
        a(context, n.a(context), false);
    }

    private void a(Context context, n nVar, boolean z) {
        long jElapsedRealtime;
        b(context);
        long j = nVar.j() - nVar.k();
        if (z) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "We just woke up in the background based on a new scan result.  Start scan job immediately.", new Object[0]);
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = j > 0 ? SystemClock.elapsedRealtime() % ((long) nVar.j()) : 0L;
            if (jElapsedRealtime < 50) {
                jElapsedRealtime = 50;
            }
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (!z && nVar.b().booleanValue()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "Not scheduling an immediate scan because we are in background mode.   Cancelling existing immediate scan.", new Object[0]);
            jobScheduler.cancel(ScanJob.a(context));
        } else if (jElapsedRealtime < nVar.j() - 50) {
            String str = d;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Scheduling immediate ScanJob to run in " + jElapsedRealtime + " millis", new Object[0]);
            int iSchedule = jobScheduler.schedule(new JobInfo.Builder(ScanJob.a(context), new ComponentName(context, (Class<?>) ScanJob.class)).setPersisted(true).setExtras(new PersistableBundle()).setMinimumLatency(jElapsedRealtime).setOverrideDeadline(jElapsedRealtime).build());
            if (iSchedule < 0) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(str, "Failed to schedule scan job.  Beacons will not be detected. Error: " + iSchedule, new Object[0]);
            }
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(d, "Not scheduling immediate scan, assuming periodic is about to run", new Object[0]);
        }
        JobInfo.Builder extras = new JobInfo.Builder(ScanJob.b(context), new ComponentName(context, (Class<?>) ScanJob.class)).setPersisted(true).setExtras(new PersistableBundle());
        if (Build.VERSION.SDK_INT >= 24) {
            extras.setPeriodic(nVar.j(), 0L).build();
        } else {
            extras.setPeriodic(nVar.j()).build();
        }
        JobInfo jobInfoBuild = extras.build();
        String str2 = d;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str2, "Scheduling ScanJob " + jobInfoBuild + " to run every " + nVar.j() + " millis", new Object[0]);
        int iSchedule2 = jobScheduler.schedule(jobInfoBuild);
        if (iSchedule2 < 0) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(str2, "Failed to schedule scan job.  Beacons will not be detected. Error: " + iSchedule2, new Object[0]);
        }
    }
}
