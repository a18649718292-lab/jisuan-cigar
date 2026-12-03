package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes2.dex */
public interface h0 {
    public static final String a = "Dns";
    public static final h0 b = new a();
    public static final h0 c = new b();
    public static final h0 d = new c();

    public class a implements h0 {
        @Override // com.huawei.hms.network.embedded.h0
        public m0 lookup(String str) {
            return g0.a(new k0(str, "dns_sync_query", new f0.b()));
        }
    }

    public class b implements h0 {
        @Override // com.huawei.hms.network.embedded.h0
        public m0 lookup(String str) {
            return g0.a(new e0(str, null));
        }
    }

    public class c implements h0 {
        @Override // com.huawei.hms.network.embedded.h0
        public m0 lookup(String str) {
            return g0.a(new j0(str, "dns_sync_query", new f0.b()));
        }
    }

    m0 lookup(String str);
}
