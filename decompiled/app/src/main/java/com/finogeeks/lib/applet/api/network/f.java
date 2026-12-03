package com.finogeeks.lib.applet.api.network;

import android.content.Context;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.f.c.p;
import com.finogeeks.lib.applet.f.c.r;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.y;
import com.finogeeks.lib.applet.modules.common.c;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailedPerformanceEventListener.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p {
    private long b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private int o;
    private boolean p;
    private long q;
    private long r;
    private long s;
    private long t;
    private String n = "";
    private String u = "unknown";

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call, String domainName) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        Intrinsics.checkParameterIsNotNull(domainName, "domainName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b = jCurrentTimeMillis;
        this.c = jCurrentTimeMillis;
        this.i = jCurrentTimeMillis;
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void b(e call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void b(e call, long j) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.j = jCurrentTimeMillis;
        this.l = jCurrentTimeMillis;
        this.t = j;
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void e(e call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void f(e call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.k = jCurrentTimeMillis;
        this.m = jCurrentTimeMillis - this.i;
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void g(e call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        this.g = System.currentTimeMillis();
    }

    private final int b(Context context) {
        String strA = c.a(context);
        if (strA == null) {
            strA = "none";
        }
        int iHashCode = strA.hashCode();
        if (iHashCode != -284840886) {
            if (iHashCode != 1653) {
                if (iHashCode != 1684) {
                    if (iHashCode != 1715) {
                        if (iHashCode == 1746) {
                            strA.equals("5g");
                        } else if (iHashCode != 3387192) {
                            if (iHashCode == 3649301) {
                                strA.equals(AppConfig.PRELOAD_RULE_NETWORK_WIFI);
                            }
                        } else if (strA.equals("none")) {
                            return 1;
                        }
                    } else if (strA.equals("4g")) {
                        return 5;
                    }
                } else if (strA.equals("3g")) {
                    return 4;
                }
            } else if (strA.equals("2g")) {
                return 3;
            }
        } else if (strA.equals("unknown")) {
            return 0;
        }
        return 6;
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call, String domainName, List<? extends InetAddress> inetAddressList) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        Intrinsics.checkParameterIsNotNull(domainName, "domainName");
        Intrinsics.checkParameterIsNotNull(inetAddressList, "inetAddressList");
        this.d = System.currentTimeMillis();
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        Intrinsics.checkParameterIsNotNull(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkParameterIsNotNull(proxy, "proxy");
        this.e = System.currentTimeMillis();
        InetAddress address = inetSocketAddress.getAddress();
        String hostAddress = address != null ? address.getHostAddress() : null;
        if (hostAddress == null) {
            hostAddress = "";
        }
        this.n = hostAddress;
        this.o = inetSocketAddress.getPort();
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call, r rVar) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        this.h = System.currentTimeMillis();
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call, InetSocketAddress inetSocketAddress, Proxy proxy, y yVar) {
        String string;
        Intrinsics.checkParameterIsNotNull(call, "call");
        Intrinsics.checkParameterIsNotNull(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkParameterIsNotNull(proxy, "proxy");
        this.f = System.currentTimeMillis();
        if (yVar == null || (string = yVar.toString()) == null) {
            string = "unknown";
        }
        this.u = string;
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e eVar, a0 a0Var) {
        s sVarC;
        Long lValueOf = (a0Var == null || (sVarC = a0Var.c()) == null) ? null : Long.valueOf(sVarC.a());
        if (lValueOf != null) {
            this.q = lValueOf.longValue();
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call, long j) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        this.r = j;
    }

    @Override // com.finogeeks.lib.applet.f.c.p
    public void a(e call, c0 response) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        Intrinsics.checkParameterIsNotNull(response, "response");
        this.s = response.q().a();
    }

    public final Map<String, Object> a(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return MapsKt.mapOf(TuplesKt.to("fetchStart", Long.valueOf(this.b)), TuplesKt.to("domainLookUpStart", Long.valueOf(this.c)), TuplesKt.to("domainLookUpEnd", Long.valueOf(this.d)), TuplesKt.to("connectStart", Long.valueOf(this.e)), TuplesKt.to("connectEnd", Long.valueOf(this.f)), TuplesKt.to("SSLconnectionStart", Long.valueOf(this.g)), TuplesKt.to("SSLconnectionEnd", Long.valueOf(this.h)), TuplesKt.to("requestStart", Long.valueOf(this.i)), TuplesKt.to("requestEnd", Long.valueOf(this.j)), TuplesKt.to("responseStart", Long.valueOf(this.k)), TuplesKt.to("responseEnd", Long.valueOf(this.l)), TuplesKt.to("rtt", Long.valueOf(this.m)), TuplesKt.to("estimate_nettype", Integer.valueOf(b(context))), TuplesKt.to("httpRttEstimate", Long.valueOf(this.m)), TuplesKt.to("transportRttEstimate", Long.valueOf(this.m)), TuplesKt.to("downstreamThroughputKbpsEstimate", Long.valueOf(b())), TuplesKt.to("throughputKbps", Long.valueOf(a())), TuplesKt.to("peerIP", this.n), TuplesKt.to("port", Integer.valueOf(this.o)), TuplesKt.to("socketReused", Boolean.valueOf(this.p)), TuplesKt.to("sendBytesCount", Long.valueOf(this.q + this.r)), TuplesKt.to("receivedBytedCount", Long.valueOf(this.s + this.t)), TuplesKt.to("protocol", this.u), TuplesKt.to("usingHighPerformanceMode", false));
    }

    private final long b() {
        return (long) ((((this.s + this.t) * ((long) 8)) / ((long) 1024)) / ((this.l - this.k) / 1000.0d));
    }

    private final long a() {
        return (long) (((((this.q + this.r) + (this.s + this.t)) * ((long) 8)) / ((long) 1024)) / ((this.l - this.i) / 1000.0d));
    }
}
