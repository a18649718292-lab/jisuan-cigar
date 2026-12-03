package com.finogeeks.lib.applet.f.c;

import com.huawei.hms.network.embedded.g2;
import java.io.IOException;

/* JADX INFO: compiled from: Protocol.java */
/* JADX INFO: loaded from: classes.dex */
public enum y {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC(g2.QUIC);

    private final String b;

    y(String str) {
        this.b = str;
    }

    public static y a(String str) throws IOException {
        y yVar = HTTP_1_0;
        if (str.equals(yVar.b)) {
            return yVar;
        }
        y yVar2 = HTTP_1_1;
        if (str.equals(yVar2.b)) {
            return yVar2;
        }
        y yVar3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(yVar3.b)) {
            return yVar3;
        }
        y yVar4 = HTTP_2;
        if (str.equals(yVar4.b)) {
            return yVar4;
        }
        y yVar5 = SPDY_3;
        if (str.equals(yVar5.b)) {
            return yVar5;
        }
        y yVar6 = QUIC;
        if (str.equals(yVar6.b)) {
            return yVar6;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}
