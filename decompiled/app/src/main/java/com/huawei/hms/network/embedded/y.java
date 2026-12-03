package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class y {
    public static final String a = "DnsUtil";
    public static final int b = 10000;
    public static final int c = 15000;
    public static int d = 10000;
    public static final int e = 4;
    public static final int f = 16;
    public static ExecutorService g = ExecutorsUtils.newCachedThreadPool("Dns_executor");

    public static class a extends HianalyticsBaseData {
        public a(n5 n5Var, long j) {
            put("sdk_version", "8.0.1.316");
            put(b.f, b.g);
            put("trigger_type", b.h);
            put(b.b, n5Var.d());
            put("error_code", n5Var.h() ? 10020000L : 10020001L);
            put("protocol_impl", b.j);
            put("tcpconn_time", n5Var.f() - n5Var.a());
            put("ssl_time", n5Var.g());
            put("connect_time", n5Var.b());
            put(b.o, j);
            put("server_ip", n5Var.e());
        }
    }

    public static class b {
        public static final String a = "trigger_type";
        public static final String b = "request_domain";
        public static final String c = "error_code";
        public static final int d = 10020000;
        public static final int e = 10020001;
        public static final String f = "dns_subtype";
        public static final String g = "site_detect";
        public static final String h = "dns_change";
        public static final String i = "protocol_impl";
        public static final String j = "okhttp";
        public static final String k = "tcpconn_time";
        public static final String l = "ssl_time";
        public static final String m = "connect_time";
        public static final String n = "dns_request";
        public static final String o = "site_detect_threshold";
        public static final String p = "server_ip";
    }

    public static int a() {
        return d;
    }

    public static HianalyticsBaseData a(n5 n5Var, long j) {
        if (n5Var != null) {
            return new a(n5Var, j);
        }
        Logger.w(a, "Site detect metrics is null");
        return null;
    }

    public static m0 a(InetAddress[] inetAddressArr) {
        boolean z;
        m0 m0Var = new m0();
        boolean z2 = false;
        if (inetAddressArr == null || inetAddressArr.length <= 0) {
            z = false;
        } else {
            boolean z3 = false;
            z = false;
            for (InetAddress inetAddress : inetAddressArr) {
                if (inetAddress.getAddress().length == 4) {
                    z3 = true;
                } else if (inetAddress.getAddress().length == 16) {
                    z = true;
                }
                m0Var.a(inetAddress.getHostAddress());
            }
            z2 = z3;
        }
        a(m0Var, z2, z);
        return m0Var;
    }

    public static List<String> a(m0 m0Var) {
        List<String> listD = m0Var.d();
        b(listD);
        return listD;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0015  */
    public static List<InetAddress> a(String str, String str2) throws UnknownHostException {
        r0 r0VarA;
        h0 h0Var;
        byte b2 = 0;
        t.m().d(0);
        str2.hashCode();
        switch (str2.hashCode()) {
            case -1387696287:
                if (!str2.equals(w.m)) {
                    b2 = -1;
                }
                break;
            case 1001410588:
                if (!str2.equals(w.l)) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case 1965413854:
                if (!str2.equals(w.k)) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                t.m().f(3);
                r0VarA = r0.a();
                h0Var = h0.d;
                break;
            case 1:
                t.m().f(1);
                r0VarA = r0.a();
                h0Var = h0.c;
                break;
            case 2:
                t.m().f(2);
                r0VarA = r0.a();
                h0Var = h0.b;
                break;
            default:
                return Collections.emptyList();
        }
        return r0VarA.a(str, h0Var);
    }

    public static List<InetAddress> a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            try {
                arrayList.add(InetAddress.getByName(str));
            } catch (UnknownHostException unused) {
                Logger.w(a, "convertAddress failed, ip:" + str);
            }
        }
        return arrayList;
    }

    public static void a(int i) {
        if (i <= 0 || i > 15000) {
            return;
        }
        d = i;
    }

    public static void a(m0 m0Var, boolean z, boolean z2) {
        String str;
        if (m0Var == null) {
            Logger.w(a, "dnsResult is null.");
            return;
        }
        if (z && z2) {
            str = m0.k;
        } else if (z) {
            str = "A";
        } else {
            if (!z2) {
                Logger.w(a, "invalid ip type");
                return;
            }
            str = "AAAA";
        }
        m0Var.c(str);
    }

    public static boolean a(String str) {
        try {
            return InetAddress.getByName(str) instanceof Inet4Address;
        } catch (SecurityException | UnknownHostException e2) {
            Logger.d(a, "isIPv4 failed,exception message is:" + e2.getMessage());
            return false;
        }
    }

    public static boolean a(InetAddress inetAddress) {
        return inetAddress instanceof Inet4Address;
    }

    public static List<InetAddress> b(String str) throws UnknownHostException {
        return r0.a().a(str, h0.b);
    }

    public static ExecutorService b() {
        return g;
    }

    public static <T> void b(List<T> list) {
        if (list == null) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(list.size());
        linkedHashSet.addAll(list);
        list.clear();
        list.addAll(linkedHashSet);
    }

    public static boolean b(m0 m0Var) {
        return m0Var == null || m0Var.j();
    }

    public static void c(m0 m0Var) {
        List<InetAddress> listA;
        if (b(m0Var) || (listA = a(m0Var.d())) == null || listA.size() <= 0) {
            return;
        }
        boolean z = false;
        boolean z2 = false;
        for (InetAddress inetAddress : listA) {
            if (inetAddress.getAddress().length == 4) {
                z = true;
            } else if (inetAddress.getAddress().length == 16) {
                z2 = true;
            }
        }
        a(m0Var, z, z2);
    }
}
