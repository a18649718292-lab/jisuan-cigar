package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.httpclient.Request;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class g4 {
    public static final String c = "AllLinkDelayAnalysisHelper";
    public static volatile g4 d = null;
    public static final String e = "network-in";
    public static final String f = "network-out";
    public static final String g = "network-vendor";
    public static final String h = "net-msg-id";
    public static final String i = "NWK";
    public static final char j = ';';
    public static final char k = '(';
    public static final char l = ')';
    public static final String m = "time";
    public static final char n = '/';
    public boolean a = false;
    public boolean b = false;

    private String a() {
        return u1.parseCurrentUTCTime();
    }

    private String a(Map<String, List<String>> map, String str, String str2) {
        for (String str3 : map.keySet()) {
            if (str3 != null && StringUtils.strEquals(str3, str)) {
                if (!TextUtils.isEmpty(map.get(str).toString())) {
                    break;
                }
                String string = map.get(str).toString();
                if (string.indexOf(59) == string.length() - 1) {
                    return string + str2;
                }
                return string + ';' + str2;
            }
        }
        return str2;
    }

    private String b() {
        return "NWK(time/" + a() + l;
    }

    public static g4 getInstance() {
        if (d == null) {
            synchronized (g4.class) {
                if (d == null) {
                    d = new g4();
                }
            }
        }
        return d;
    }

    public boolean addQuicTrace() {
        return false;
    }

    public void addUUIDWithoutDash(Request.Builder builder, Map<String, List<String>> map) {
        if (map.containsKey(h)) {
            return;
        }
        builder.addHeader(h, UUID.randomUUID().toString().replaceAll(com.huawei.hms.network.ai.a0.n, ""));
    }

    public void enableAllLinkDelayAnalysis(boolean z) {
        this.a = z;
    }

    public String getNetMsgIdFromRequest(h1.d dVar) {
        return (dVar.getHeaders().get(h) == null || dVar.getHeaders().get(h).size() <= 0) ? "" : dVar.getHeaders().get(h).get(0).toString();
    }

    public h1.d traceRequestNetworkKitInEvent(h1.d dVar) {
        if (!this.a) {
            Logger.v(c, "isEnableAllLinkDelayAnalysis false");
            return dVar;
        }
        Logger.v(c, "[traceRequestNetworkKitInEvent]before update:" + Headers.of(dVar.getHeaders()).toString());
        Map<String, List<String>> headers = dVar.getHeaders();
        Request.Builder builderAddHeader = dVar.newBuilder().removeHeader(e).addHeader(e, a(headers, e, b())).removeHeader(g).addHeader(g, a(headers, g, "NWK"));
        addUUIDWithoutDash(builderAddHeader, headers);
        Request requestBuild = builderAddHeader.build();
        Logger.v(c, "[traceRequestNetworkKitInEvent]after update:" + Headers.of(requestBuild.getHeaders()).toString());
        return new h1.d(requestBuild);
    }

    public h1.d traceRequestNetworkKitOutEvent(h1.d dVar) {
        if (!this.a) {
            Logger.v(c, "isEnableAllLinkDelayAnalysis false");
            return dVar;
        }
        Logger.v(c, "[traceRequestNetworkKitOutEvent]before update:" + Headers.of(dVar.getHeaders()).toString());
        Request requestBuild = dVar.newBuilder().removeHeader(f).addHeader(f, a(dVar.getHeaders(), f, b())).build();
        Logger.v(c, "[traceRequestNetworkKitOutEvent]after update:" + Headers.of(requestBuild.getHeaders()).toString());
        return new h1.d(requestBuild);
    }

    public void traceResponseNetworkKitInEvent(z2 z2Var) {
        if (this.a) {
            z2Var.traceResponseNetworkKitInEvent(b(), "NWK");
        } else {
            Logger.v(c, "isEnableAllLinkDelayAnalysis false");
        }
    }

    public void traceResponseNetworkKitOutEvent(z2 z2Var) {
        if (this.a) {
            z2Var.traceResponseNetworkKitOutEvent(b());
        } else {
            Logger.v(c, "isEnableAllLinkDelayAnalysis false");
        }
    }

    public void userSet(boolean z) {
        this.b = z;
    }
}
