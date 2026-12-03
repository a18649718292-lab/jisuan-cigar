package com.huawei.hms.network.embedded;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.excutor.PolicyExecutor;
import org.chromium.net.CronetEngine;

/* JADX INFO: loaded from: classes2.dex */
public class k2 implements d1.a {
    public static final String d = "CronetRequestTaskFactory";
    public CronetEngine a;
    public boolean b;
    public PolicyExecutor c;

    public k2(Context context, PolicyExecutor policyExecutor) {
        this.b = false;
        if (context == null) {
            Logger.w(d, "the context is null,and the CronetRequestTaskFactory cann't been Initialized!");
            return;
        }
        this.c = policyExecutor;
        c2 cronetEngineFeature = d2.getInstance().getCronetEngineFeature(context, policyExecutor);
        if (cronetEngineFeature != null) {
            this.a = cronetEngineFeature.getCronetEngine();
            this.b = cronetEngineFeature.isEnableConnectionMigrated();
        }
    }

    @Override // com.huawei.hms.network.embedded.d1.a
    public String getChannel() {
        return x0.TYPE_CRONET;
    }

    public PolicyExecutor getPolicyExecutor() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.d1.a
    public boolean isAvailable() {
        return this.a != null;
    }

    public boolean isEnableConnectionMigrated() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.d1.a
    public d1 newTask() {
        return new j2(this.a, this);
    }
}
