package com.huawei.hms.network.embedded;

import org.chromium.net.CronetEngine;

/* JADX INFO: loaded from: classes2.dex */
public class c2 {
    public CronetEngine a;
    public boolean b = false;

    public CronetEngine getCronetEngine() {
        return this.a;
    }

    public boolean isEnableConnectionMigrated() {
        return this.b;
    }

    public void setCronetEngine(CronetEngine cronetEngine) {
        this.a = cronetEngine;
    }

    public void setEnableConnectionMigrated(boolean z) {
        this.b = z;
    }
}
