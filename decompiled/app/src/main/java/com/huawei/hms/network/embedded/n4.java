package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n4 {
    public static final String c = "ServicePolicyExecutor";
    public JSONObject a;
    public PolicyNetworkService b;

    public n4(String str) {
        c(str);
    }

    private void c(String str) {
        try {
            this.a = TextUtils.isEmpty(str) ? new JSONObject() : new JSONObject(str);
        } catch (JSONException unused) {
            this.a = new JSONObject();
            Logger.w(c, "call method NetworkServiceManager init set options occur JSONException");
        }
    }

    public Boolean a(String str) {
        try {
            if (this.a.has(str)) {
                return Boolean.valueOf(this.a.getBoolean(str));
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public void a() {
        PolicyNetworkService policyNetworkService = NetworkKitInnerImpl.getInstance().getPolicyNetworkService("config");
        this.b = policyNetworkService;
        if (policyNetworkService == null) {
            throw new IllegalStateException("configPolicyService is error");
        }
    }

    public boolean b(String str) {
        try {
            return this.a.has(str) ? this.a.getBoolean(str) : StringUtils.stringToBoolean(this.b.getConfigValue(str), false);
        } catch (JSONException unused) {
            return StringUtils.stringToBoolean(this.b.getConfigValue(str), false);
        }
    }
}
