package com.huawei.hms.network.embedded;

import android.os.SystemClock;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PowerUtils;

/* JADX INFO: loaded from: classes2.dex */
public class u4 extends r4<g5, Boolean> {
    public static final String a = "SystemControlCache";
    public static u4 b = new u4();

    public static u4 getInstance() {
        return b;
    }

    public f5 a(long j) {
        f5 f5Var = new f5();
        f5Var.c(PowerUtils.isDozeIdleMode(ContextHolder.getResourceContext()));
        f5Var.b(PowerUtils.isAppIdleMode(ContextHolder.getResourceContext()));
        f5Var.a(PowerUtils.isWhilteList(ContextHolder.getResourceContext()));
        f5Var.b(PowerUtils.readPowerSaverMode(ContextHolder.getResourceContext()));
        f5Var.a(PowerUtils.readDataSaverMode(ContextHolder.getResourceContext()));
        f5Var.a(j);
        return f5Var;
    }

    @Override // com.huawei.hms.network.embedded.r4
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void updateCacheInfo(Boolean bool) {
        a(SystemClock.elapsedRealtime());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.huawei.hms.network.embedded.r4
    public g5 getPeekLastInfo() {
        return a(SystemClock.elapsedRealtime());
    }

    @Override // com.huawei.hms.network.embedded.r4
    public int obtainNetworkQuality(long j, long j2) {
        Logger.v(a, "the data will not be update,and always default");
        return 0;
    }
}
