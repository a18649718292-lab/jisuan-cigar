package com.huawei.hms.network.netdiag.cache;

import android.os.SystemClock;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.embedded.e5;
import com.huawei.hms.network.embedded.r4;
import com.huawei.hms.network.netdiag.info.SignalInfoMetrics;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class SignalInfoCache extends r4<SignalInfoMetrics, Long> {
    public static final String c = "SignalInfoCache";
    public static volatile SignalInfoCache d = new SignalInfoCache();
    public LimitQueue<SignalInfoMetrics> a = new LimitQueue<>(8);
    public SignalInfoMetrics b;

    public static SignalInfoCache getInstance() {
        return d;
    }

    public SignalInfoMetrics getLastInfo() {
        SignalInfoMetrics signalInfoMetrics = this.b;
        return signalInfoMetrics != null ? signalInfoMetrics : new e5();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.huawei.hms.network.embedded.r4
    public SignalInfoMetrics getPeekLastInfo() {
        SignalInfoMetrics signalInfoMetricsPeekLast = this.a.peekLast();
        if (signalInfoMetricsPeekLast != null) {
            return signalInfoMetricsPeekLast;
        }
        Logger.v(c, "the networkInfoMetrics is null,and return new object");
        return new e5();
    }

    public e5 getSignalInfo(long j) {
        e5 e5Var = new e5();
        e5Var.a(NetworkUtil.getWifiRssi(ContextHolder.getResourceContext()));
        e5Var.a(j);
        Logger.v(c, e5Var);
        return e5Var;
    }

    @Override // com.huawei.hms.network.embedded.r4
    public int obtainNetworkQuality(long j, long j2) {
        if (this.a.size() <= 1) {
            return 0;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (int i = 0; i < this.a.size(); i++) {
            SignalInfoMetrics signalInfoMetrics = this.a.get(i);
            if (signalInfoMetrics != null && j <= signalInfoMetrics.getSignalTimeStamp() && signalInfoMetrics.getSignalTimeStamp() <= j2) {
                linkedHashSet.add(Integer.valueOf(signalInfoMetrics.getMobileSignalStrength()));
                linkedHashSet2.add(Integer.valueOf(signalInfoMetrics.getMobileSignalStrength()));
            }
        }
        return (linkedHashSet.size() <= 1 && linkedHashSet2.size() <= 1) ? 0 : 3;
    }

    public SignalInfoMetrics peekLastInfo() {
        SignalInfoMetrics signalInfoMetricsPeekLast = this.a.peekLast();
        if (signalInfoMetricsPeekLast != null) {
            return signalInfoMetricsPeekLast;
        }
        Logger.v(c, "the networkInfoMetrics is null,and return new object");
        e5 e5Var = new e5();
        e5Var.a(NetworkUtil.getWifiRssi(ContextHolder.getResourceContext()));
        return e5Var;
    }

    @Override // com.huawei.hms.network.embedded.r4
    public void updateCacheInfo(Long l) {
        SignalInfoMetrics signalInfoMetricsPeekLast = this.a.peekLast();
        this.b = getSignalInfo(SystemClock.elapsedRealtime());
        if (signalInfoMetricsPeekLast == null || Math.abs(signalInfoMetricsPeekLast.getWifiSignalStrength() - this.b.getWifiSignalStrength()) > 15 || Math.abs(signalInfoMetricsPeekLast.getMobileSignalStrength() - this.b.getMobileSignalStrength()) > 15) {
            this.a.add(this.b);
            return;
        }
        Logger.v(c, "the signal not meet interval!" + this.b.getMobileSignalStrength() + "/" + this.b.getWifiSignalStrength());
    }
}
