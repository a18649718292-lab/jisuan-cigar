package com.finogeeks.mop.externallib.altbeacon.bluetooth;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Handler;
import android.os.HandlerThread;
import com.huawei.hms.network.httpclient.util.PreConnectManager;

/* JADX INFO: loaded from: classes2.dex */
public class BluetoothTestJob extends JobService {
    private static final String c = "BluetoothTestJob";
    private Handler a = null;
    private HandlerThread b = null;

    class a implements Runnable {
        final /* synthetic */ JobParameters a;

        a(JobParameters jobParameters) {
            this.a = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c(BluetoothTestJob.c, "Bluetooth Test Job running", new Object[0]);
            int i = this.a.getExtras().getInt("test_type");
            boolean z2 = true;
            if (i == 0) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(BluetoothTestJob.c, "No test specified.  Done with job.", new Object[0]);
                z = true;
            } else {
                z = false;
            }
            if ((i & 1) == 1) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(BluetoothTestJob.c, "Scan test specified.", new Object[0]);
                if (!c.d().a(BluetoothTestJob.this)) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(BluetoothTestJob.c, "scan test failed", new Object[0]);
                }
                z = true;
            }
            if ((i & 2) == 2) {
                if (z) {
                    try {
                        Thread.sleep(PreConnectManager.CONNECT_INTERNAL);
                    } catch (InterruptedException unused) {
                    }
                }
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(BluetoothTestJob.c, "Transmit test specified.", new Object[0]);
                if (!c.d().b(BluetoothTestJob.this)) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(BluetoothTestJob.c, "transmit test failed", new Object[0]);
                }
            } else {
                z2 = z;
            }
            if (!z2) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(BluetoothTestJob.c, "Unknown test type:" + i + "  Exiting.", new Object[0]);
            }
            BluetoothTestJob.this.jobFinished(this.a, false);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.b == null) {
            HandlerThread handlerThread = new HandlerThread("BluetoothTestThread");
            this.b = handlerThread;
            handlerThread.start();
        }
        if (this.a == null) {
            this.a = new Handler(this.b.getLooper());
        }
        this.a.post(new a(jobParameters));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
