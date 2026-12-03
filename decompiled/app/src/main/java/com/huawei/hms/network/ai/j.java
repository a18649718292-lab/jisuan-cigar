package com.huawei.hms.network.ai;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.conf.api.ConfigAPI;
import com.huawei.hms.network.httpclient.okhttp.OkHttpClientGlobal;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static final String a = "ReportDataUtils";
    public static final String b = "ai";
    public static final String c = "connect_pool_size";
    public static final String d = "request_accuracy";
    public static final String e = "dns_accuracy";
    public static final String f = "connect_count";
    public static final String g = "dns_count";
    public static final String h = "model_type";
    public static final String i = "config_version";
    public static final String j = "core_configversion";
    public static final String k = "real_request_accuracy";
    public static final String l = "domain_accuracy";
    public static final String m = "sorted_ip";
    public static final String n = "dif_connect_time";
    public static final String o = "prediction_result";
    public static final String p = "prediction_time";

    public class a implements Runnable {
        public final /* synthetic */ Map a;

        public a(Map map) {
            this.a = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sdk_type", "UxPP");
            linkedHashMap.put(HianalyticsBaseData.SDK_NAME, "networkkit");
            linkedHashMap.put("sdk_version", "8.0.1.316");
            linkedHashMap.put(j.c, String.valueOf(OkHttpClientGlobal.getInstance().getMaxIdleConnections()));
            linkedHashMap.put("config_version", String.valueOf(ConfigAPI.getValue("core_configversion")));
            for (Map.Entry entry : this.a.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            HianalyticsHelper.getInstance().onEvent(linkedHashMap, "ai");
            Logger.v(j.a, "%s", linkedHashMap);
        }
    }

    public static void a(Map<String, String> map) {
        if (HianalyticsHelper.getInstance().isEnableReport(ContextHolder.getAppContext())) {
            if (map == null) {
                Logger.i(a, "the accuracy data has error! reportInfo = null");
            } else {
                HianalyticsHelper.getInstance().getReportExecutor().execute(new a(map));
            }
        }
    }
}
