package com.huawei.hms.network.embedded;

import android.net.NetworkInfo;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.inner.DomainManager;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a0 {
    public static final String a = "CacheManager";
    public static final int c = 300000;
    public static final d0<m0> b = new d0<>();
    public static long d = 0;

    public static m0 a(String str) {
        m0 m0VarB = b.b(str);
        if (m0VarB == null) {
            return null;
        }
        Logger.v(a, "Memory Cache host:" + str);
        m0VarB.a(1);
        int iG = m0VarB.g();
        if (iG == 0) {
            return m0VarB;
        }
        if (iG != 1) {
            c(str);
            return null;
        }
        g0.a(str, t.k.c, t.m().k() ? 3 : 2);
        return m0VarB;
    }

    public static void a() {
        b.a();
    }

    public static void a(NetworkInfo networkInfo) {
        int iC = w.c();
        if (iC == 0) {
            a();
            return;
        }
        if (iC != 1) {
            if (iC != 2) {
                Logger.w(a, "Unkown netowrk change strategy, used to update all cache, strategy:" + w.c());
            }
        } else if (networkInfo == null || NetworkUtil.getNetworkType(networkInfo) != 1) {
            return;
        }
        e();
    }

    public static void a(String str, m0 m0Var) {
        if (TextUtils.isEmpty(str) || y.b(m0Var)) {
            Logger.w(a, "saveValidIP: host or dnsResult is null");
            return;
        }
        if (DomainManager.getInstance().isExcludePrefetch(str)) {
            Logger.v(a, "exclude save db");
            return;
        }
        d0<m0> d0Var = b;
        m0 m0VarB = d0Var.b(str);
        if (m0Var.a(m0VarB) || m0VarB.g() != 0) {
            Logger.v(a, "saveValidIP，host: %s, value: %s", str, m0Var);
            d0Var.a(str, m0Var);
            c0.b(str, m0Var);
        }
    }

    public static m0 b(String str) {
        return c0.a(str);
    }

    public static void b() {
        b.a();
        c0.e();
    }

    public static Map<String, m0> c() {
        return b.b();
    }

    public static void c(String str) {
        if (!TextUtils.isEmpty(str) && b.a(str)) {
            c0.b(str);
        }
    }

    public static void d() {
        Logger.v(a, "enter loadFileCacheToMemeory");
        try {
            for (Map.Entry<String, m0> entry : c0.b().entrySet()) {
                Logger.v(a, "Load a record from File, host:%s, value:%s", entry.getKey(), entry.getValue());
                b.a(entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            Logger.w(a, "loadFileCacheToMemeory error:" + e.getMessage());
        }
    }

    public static void e() {
        Map<String, m0> mapC = c();
        if (mapC == null || mapC.isEmpty()) {
            return;
        }
        int i = 0;
        Logger.v(a, "Totol Cache Num: %s", Integer.valueOf(mapC.size()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - d < 300000 || !NetworkUtil.isForeground()) {
            return;
        }
        Logger.v(a, "updateAllCache updateAll all");
        d = jCurrentTimeMillis;
        ListIterator listIterator = new ArrayList(mapC.entrySet()).listIterator(mapC.size());
        while (listIterator.hasPrevious()) {
            String str = (String) ((Map.Entry) listIterator.previous()).getKey();
            if (i >= 5) {
                c(str);
            } else if (t.m().f(str) != 1) {
                g0.a(str, "dns_network_change", 2);
                i++;
            }
        }
    }
}
