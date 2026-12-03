package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public enum r7 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC(g2.QUIC);

    public final String a;

    r7(String str) {
        this.a = str;
    }

    public static r7 a(String str) throws IOException {
        r7 r7Var = HTTP_1_0;
        if (str.equals(r7Var.a)) {
            return r7Var;
        }
        r7 r7Var2 = HTTP_1_1;
        if (str.equals(r7Var2.a)) {
            return r7Var2;
        }
        r7 r7Var3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(r7Var3.a)) {
            return r7Var3;
        }
        r7 r7Var4 = HTTP_2;
        if (str.equals(r7Var4.a)) {
            return r7Var4;
        }
        r7 r7Var5 = SPDY_3;
        if (str.equals(r7Var5.a)) {
            return r7Var5;
        }
        r7 r7Var6 = QUIC;
        if (str.equals(r7Var6.a)) {
            return r7Var6;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
