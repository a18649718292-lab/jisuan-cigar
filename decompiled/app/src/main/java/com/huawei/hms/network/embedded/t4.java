package com.huawei.hms.network.embedded;

import android.os.SystemClock;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class t4 extends r4<c5, String> {
    public static final String b = "NetworkInfoCache";
    public static volatile t4 c = new t4();
    public LimitQueue<c5> a = new LimitQueue<>(8);

    public static t4 getInstance() {
        return c;
    }

    public b5 a(long j) {
        b5 b5Var = new b5();
        b5Var.a(NetworkUtil.getCurrentNetworkType());
        b5Var.a(NetworkUtil.getNetworkStatus(ContextHolder.getResourceContext()));
        b5Var.a(j);
        return b5Var;
    }

    @Override // com.huawei.hms.network.embedded.r4
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void updateCacheInfo(String str) {
        b5 b5VarA = a(SystemClock.elapsedRealtime());
        c5 c5VarPeekLast = this.a.peekLast();
        if (c5VarPeekLast != null && c5VarPeekLast.c() == b5VarA.c() && c5VarPeekLast.a() == b5VarA.a()) {
            Logger.v(b, "the network change don't meet interval!");
        } else {
            this.a.add(b5VarA);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.huawei.hms.network.embedded.r4
    public c5 getPeekLastInfo() {
        c5 c5VarPeekLast = this.a.peekLast();
        if (c5VarPeekLast != null) {
            return c5VarPeekLast;
        }
        Logger.v(b, "the networkInfoMetrics is null,and return new object");
        return new b5();
    }

    @Override // com.huawei.hms.network.embedded.r4
    public int obtainNetworkQuality(long j, long j2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (int i = 0; i < this.a.size(); i++) {
            c5 c5Var = this.a.get(i);
            if (c5Var != null && j <= c5Var.b() && c5Var.b() <= j2) {
                linkedHashSet.add(Integer.valueOf(c5Var.c()));
                linkedHashSet2.add(c5Var.a());
            }
        }
        if (linkedHashSet.isEmpty()) {
            return !linkedHashSet2.isEmpty() ? 2 : 0;
        }
        return 1;
    }
}
