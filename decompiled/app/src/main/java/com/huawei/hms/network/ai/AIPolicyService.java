package com.huawei.hms.network.ai;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.embedded.x0;
import com.huawei.hms.network.inner.DomainManager;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.huawei.hms.network.inner.api.RequestContext;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AIPolicyService extends PolicyNetworkService {
    public static final String PRE_DNKEEPER_DOMAIN = "dnkeeper";
    public static final String TAG = "AIInterceptorService";
    public static boolean enableFlag = false;
    public boolean hasCreated = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AIPolicyService.this.initModels();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.c().b();
            h.d().a();
        }
    }

    private void destroyModel() {
        Logger.d(TAG, "model destory");
        h.d().b();
    }

    public static boolean isAiEnable() {
        return enableFlag;
    }

    public static boolean isExcludedDomain(String str) {
        if (!DomainManager.getInstance().isHaDomain(str)) {
            return TextUtils.isEmpty(str) || str.startsWith(PRE_DNKEEPER_DOMAIN);
        }
        Logger.v(TAG, "ha request do not need ai train");
        return true;
    }

    public static boolean isOkHttpTask(RequestContext requestContext) {
        String channel = requestContext.getChannel();
        return channel != null && channel.equals(x0.TYPE_OKHTTP);
    }

    private void registModels() {
        if (DomainManager.getInstance().isHwPhoneAndInChina()) {
            d.c().a(com.huawei.hms.network.ai.b.a, new e0());
            d.c().a(com.huawei.hms.network.ai.b.b, new o());
            h.d().a(com.huawei.hms.network.ai.b.a, new d0());
            h.d().a(com.huawei.hms.network.ai.b.b, new n());
            h.d().a(com.huawei.hms.network.ai.b.c, new c0());
        }
        h0.b().a();
        u.c().b();
        b0.c().b();
        c.f().a();
    }

    public static void setEnableFlag(boolean z) {
        enableFlag = z;
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public void beginRequest(RequestContext requestContext) {
        if (isOkHttpTask(requestContext) && !isExcludedDomain(NetworkUtil.getHost(requestContext.request().getUrl()))) {
            h.d().a(requestContext.request());
        }
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void clear() {
        e.a().b(new b());
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public int compareIp(InetAddress inetAddress, InetAddress inetAddress2) {
        return h0.b().a(inetAddress, inetAddress2);
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public void endRequest(RequestContext requestContext) {
        if (isOkHttpTask(requestContext) && !isExcludedDomain(NetworkUtil.getHost(requestContext.request().getUrl()))) {
            h.d().a(requestContext);
        }
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public int getAiConnectTimeout() {
        return u.c().a();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public String getServiceName() {
        return "ai";
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService, com.huawei.hms.network.inner.api.NetworkService
    public String getServiceType() {
        return AIPolicyService.class.getName();
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public String getValue(String str, String str2) {
        return null;
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public Map<String, String> getValues(String str, String... strArr) {
        return null;
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public String getVersion() {
        return "8.0.1.316";
    }

    public void initModels() {
        Logger.d(TAG, "check init");
        registModels();
        h.d().c();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public boolean initWebSocketPingModelPredictor() {
        return b0.c().a();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public List<List<InetAddress>> ipListsSort(List<List<InetAddress>> list) {
        return h0.b().a(list);
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void onCreate(Context context, Bundle bundle) {
        Logger.i(TAG, "aiServcie onCreate");
        if (this.hasCreated) {
            return;
        }
        this.hasCreated = true;
        setEnableFlag(true);
        c.a(bundle);
        e.a().b(new a());
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void onDestroy(Context context) {
        destroyModel();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public Map<String, String> pingResult(int i, Map<String, String> map) {
        Map<String, Integer> mapA;
        Logger.v(TAG, "pingResult, type:" + i + ", networkData:" + map);
        try {
            mapA = b0.c().a(i, map);
        } catch (Throwable th) {
            Logger.v(TAG, "pingResult error, please search thread_id in report data:" + Process.myTid());
            HianalyticsHelper.getInstance().reportException(th, CrashHianalyticsData.EVENT_ID_CRASH);
            mapA = null;
        }
        if (mapA == null) {
            Logger.v(TAG, "pingResultMap is null");
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Integer> entry : mapA.entrySet()) {
            map2.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        Logger.v(TAG, "pingResult, back:" + map2);
        return map2;
    }
}
