package com.huawei.hms.network.ai;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;

/* JADX INFO: loaded from: classes2.dex */
public class k implements Runnable {
    public Runnable a;

    public k(Runnable runnable) {
        this.a = runnable;
    }

    public void a(Throwable th) {
        HianalyticsHelper.getInstance().reportException(th, CrashHianalyticsData.EVENT_ID_CRASH);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.run();
        } catch (Throwable th) {
            Logger.e("ai", "train task exception!", th);
            a(th);
        }
    }
}
