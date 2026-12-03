package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.ReflectionUtils;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o5 {
    public static final String b = "RequestMetricsCache";
    public static o5 c = new o5();
    public static volatile boolean d = false;
    public static volatile boolean e = false;
    public static String f = "com.huawei.hms.network.httpclient.Interceptor$Chain";
    public LimitQueue<n5> a = new LimitQueue<>(10, false);

    public class a implements Runnable {
        public final /* synthetic */ Interceptor.Chain a;

        public a(Interceptor.Chain chain) {
            this.a = chain;
        }

        @Override // java.lang.Runnable
        public void run() {
            Interceptor.Chain chain;
            if (!o5.this.b() || (chain = this.a) == null || chain.requestFinishedInfo() == null) {
                return;
            }
            RequestFinishedInfo.MetricsTime metricsTime = this.a.requestFinishedInfo().getMetricsTime();
            if (metricsTime.getConnectEndTime() - metricsTime.getConnectStartTime() == 0) {
                return;
            }
            o5.this.a(new n5(this.a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n5 n5Var) {
        this.a.add(n5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        if (e) {
            return d;
        }
        d = ReflectionUtils.checkCompatible(f, p5.b, new Class[0]);
        e = true;
        return d;
    }

    public static o5 c() {
        return c;
    }

    public String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", "8.0.1.316");
            JSONArray jSONArray = new JSONArray();
            Iterator<n5> it = this.a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().i());
            }
            jSONObject.put(p5.b, jSONArray);
        } catch (JSONException unused) {
            Logger.w(b, "Get RequestMetricsCache Error");
        }
        return jSONObject.toString();
    }

    public void a(Interceptor.Chain chain) {
        q5.a().a(new a(chain));
    }
}
