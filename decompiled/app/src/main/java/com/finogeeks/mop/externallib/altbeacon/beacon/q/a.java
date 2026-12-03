package com.finogeeks.mop.externallib.altbeacon.beacon.q;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.huawei.hms.network.embedded.q2;
import java.util.List;

/* JADX INFO: compiled from: ProcessUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    Context a;

    public a(Context context) {
        this.a = context;
    }

    public String a() {
        return this.a.getApplicationContext().getPackageName();
    }

    public int b() {
        return Process.myPid();
    }

    public String c() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.a.getSystemService(q2.b)).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == b()) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    public boolean d() {
        return a().equals(c());
    }
}
