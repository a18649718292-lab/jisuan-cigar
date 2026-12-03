package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class s4 extends r4<w4, w4> {
    public static final String b = "DetectInfoCache";
    public static s4 c = new s4();
    public LimitQueue<w4> a = new LimitQueue<>(5, false);

    public static s4 getInstance() {
        return c;
    }

    @Override // com.huawei.hms.network.embedded.r4
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void updateCacheInfo(w4 w4Var) {
        Logger.v(b, "DetectCache update :" + w4Var.toString());
        this.a.remove(w4Var);
        this.a.add(w4Var);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.huawei.hms.network.embedded.r4
    public w4 getPeekLastInfo() {
        w4 w4VarPeekLast = this.a.peekLast();
        if (w4VarPeekLast == null) {
            return new v4();
        }
        return Math.abs(System.currentTimeMillis() - w4VarPeekLast.b()) < 300000 ? w4VarPeekLast : new v4();
    }

    @Override // com.huawei.hms.network.embedded.r4
    public int obtainNetworkQuality(long j, long j2) {
        w4 peekLastInfo = getPeekLastInfo();
        if (peekLastInfo.b(1).c() == 204) {
            return 4;
        }
        return peekLastInfo.b(0).c() == 204 ? 5 : 0;
    }
}
