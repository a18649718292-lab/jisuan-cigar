package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ScanJob extends JobService {
    private static final String e = "ScanJob";
    private static int f = -1;
    private static int g = -1;
    private n a;
    private l c;
    private Handler b = new Handler();
    private boolean d = false;

    class a implements Runnable {
        final /* synthetic */ JobParameters a;

        /* JADX INFO: renamed from: com.finogeeks.mop.externallib.altbeacon.beacon.service.ScanJob$a$a, reason: collision with other inner class name */
        class RunnableC0220a implements Runnable {
            RunnableC0220a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScanJob.this.d();
            }
        }

        a(JobParameters jobParameters) {
            this.a = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(ScanJob.e, "Scan job runtime expired: " + ScanJob.this, new Object[0]);
            ScanJob.this.g();
            ScanJob.this.a.l();
            ScanJob.this.jobFinished(this.a, false);
            ScanJob.this.b.post(new RunnableC0220a());
        }
    }

    private void e() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Checking to see if we need to start a passive scan", new Object[0]);
        Iterator it = new ArrayList(this.a.h().c()).iterator();
        boolean z = false;
        while (it.hasNext()) {
            i iVarD = this.a.h().d((com.finogeeks.mop.externallib.altbeacon.beacon.l) it.next());
            if (iVarD != null && iVarD.b()) {
                z = true;
            }
        }
        if (z) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "We are inside a beacon region.  We will not scan between cycles.", new Object[0]);
        } else if (Build.VERSION.SDK_INT >= 26) {
            this.c.b(this.a.d());
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "This is not Android O.  No scanning between cycles when using ScanJob", new Object[0]);
        }
    }

    private boolean f() {
        com.finogeeks.mop.externallib.altbeacon.beacon.f fVarA = com.finogeeks.mop.externallib.altbeacon.beacon.f.a(getApplicationContext());
        fVarA.a(true);
        if (fVarA.q()) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "scanJob version %s is starting up on the main process", "2.54.3");
        } else {
            String str = e;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(str, "beaconScanJob library version %s is starting up on a separate process", "2.54.3");
            com.finogeeks.mop.externallib.altbeacon.beacon.q.a aVar = new com.finogeeks.mop.externallib.altbeacon.beacon.q.a(this);
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(str, "beaconScanJob PID is " + aVar.b() + " with process name " + aVar.c(), new Object[0]);
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.c.a(new com.finogeeks.mop.externallib.altbeacon.beacon.n.e(this, com.finogeeks.mop.externallib.altbeacon.beacon.f.y()));
        return c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.d = false;
        this.c.a().l();
        this.c.a().c();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Scanning stopped", new Object[0]);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        boolean zF;
        b();
        if (jobParameters.getJobId() == a((Context) this)) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "Running immediate scan job: instance is " + this, new Object[0]);
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "Running periodic scan job: instance is " + this, new Object[0]);
        }
        List<ScanResult> listA = m.b().a();
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Processing %d queued scan resuilts", Integer.valueOf(listA.size()));
        for (ScanResult scanResult : listA) {
            ScanRecord scanRecord = scanResult.getScanRecord();
            if (scanRecord != null) {
                this.c.a(scanResult.getDevice(), scanResult.getRssi(), scanRecord.getBytes());
            }
        }
        String str = e;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Done processing queued scan resuilts", new Object[0]);
        if (this.d) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Scanning already started.  Resetting for current parameters", new Object[0]);
            zF = c();
        } else {
            zF = f();
        }
        this.b.removeCallbacksAndMessages(null);
        if (zF) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(str, "Scan job running for " + this.a.k() + " millis", new Object[0]);
            this.b.postDelayed(new a(jobParameters), (long) this.a.k());
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(str, "Scanning not started so Scan job is complete.", new Object[0]);
            jobFinished(jobParameters, false);
        }
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (jobParameters.getJobId() == b((Context) this)) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "onStopJob called for periodic scan " + this, new Object[0]);
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "onStopJob called for immediate scan " + this, new Object[0]);
        }
        this.b.removeCallbacksAndMessages(null);
        g();
        e();
        return false;
    }

    private void b() {
        this.c = new l(this);
        n nVarA = n.a(this);
        this.a = nVarA;
        nVarA.a(System.currentTimeMillis());
        this.c.a(this.a.h());
        this.c.a(this.a.i());
        this.c.a(this.a.d());
        this.c.a(this.a.e());
        if (this.c.a() == null) {
            this.c.a(this.a.b().booleanValue(), (com.finogeeks.mop.externallib.altbeacon.bluetooth.b) null);
        }
    }

    private boolean c() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.c.f();
        }
        long jLongValue = (this.a.b().booleanValue() ? this.a.c() : this.a.g()).longValue();
        this.c.a().a(jLongValue, (this.a.b().booleanValue() ? this.a.a() : this.a.f()).longValue(), this.a.b().booleanValue());
        this.d = true;
        if (jLongValue <= 0) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(e, "Starting scan with scan period of zero.  Exiting ScanJob.", new Object[0]);
            this.c.a().l();
            return false;
        }
        if (this.c.c().size() > 0 || this.c.b().c().size() > 0) {
            this.c.a().j();
            return true;
        }
        this.c.a().l();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.a.b().booleanValue()) {
            e();
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "In foreground mode, schedule next scan", new Object[0]);
            m.b().a(this);
        }
    }

    public static int a(Context context) {
        if (f >= 0) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "Using ImmediateScanJobId from static override: " + f, new Object[0]);
            return f;
        }
        return a(context, "immediateScanJobId");
    }

    private static int a(Context context, String str) {
        ServiceInfo serviceInfo;
        Bundle bundle;
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ScanJob.class), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            serviceInfo = null;
        }
        if (serviceInfo != null && (bundle = ((PackageItemInfo) serviceInfo).metaData) != null && bundle.get(str) != null) {
            int i = ((PackageItemInfo) serviceInfo).metaData.getInt(str);
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "Using " + str + " from manifest: " + i, new Object[0]);
            return i;
        }
        throw new RuntimeException("Cannot get job id from manifest.  Make sure that the " + str + " is configured in the manifest for the ScanJob.");
    }

    public static int b(Context context) {
        if (f >= 0) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(e, "Using PeriodicScanJobId from static override: " + g, new Object[0]);
            return g;
        }
        return a(context, "periodicScanJobId");
    }
}
