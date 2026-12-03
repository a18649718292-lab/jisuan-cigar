package com.huawei.hms.network.httpclient;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.network.AdvanceNetworkKitProvider;
import com.huawei.hms.network.api.advance.AdvanceNetworkKit;
import com.huawei.hms.network.embedded.f;
import com.huawei.hms.network.embedded.j1;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultAdvanceNetworkKitProvider extends AdvanceNetworkKitProvider {
    public AdvanceNetworkKit createAdvanceNetworkKit() {
        return f.getInstance();
    }

    public int getApiLevel() {
        return j1.getApiLevel();
    }

    public String getName() {
        return "com.huawei.hms.network.httpclient.DefaultAdvanceNetworkKitProvider";
    }

    public String getVersion() {
        return j1.getVersion();
    }

    public boolean isDynamicProvider() {
        return ContextHolder.getKitContext() != null;
    }
}
