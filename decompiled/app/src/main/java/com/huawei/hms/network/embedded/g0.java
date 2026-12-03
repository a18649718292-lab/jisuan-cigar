package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.inner.DomainManager;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class g0 {
    public static final String a = "DNResolverManager";
    public static Set<String> b = Collections.synchronizedSet(new HashSet());
    public static final r0 c = r0.a();

    public static class a implements f0.a {
        @Override // com.huawei.hms.network.embedded.f0.a
        public void a(String str, m0 m0Var) {
            Logger.v(g0.a, "lazyUpdateCallback onRespone : " + m0Var);
            a0.a(str, m0Var);
            g0.b.remove(str);
        }

        @Override // com.huawei.hms.network.embedded.f0.a
        public void a(String str, Throwable th) {
            Logger.v(g0.a, "lazyUpdateCallback onFailure");
            g0.b.remove(str);
        }
    }

    public static class b extends f0 {
        public b(String str, int i, String str2) {
            super(str, i, str2);
        }

        @Override // com.huawei.hms.network.embedded.f0
        public m0 c() {
            m0 m0VarB = g0.c.b(this.a);
            g0.b.remove(this.a);
            return m0VarB;
        }
    }

    public static m0 a(f0 f0Var) {
        f0Var.run();
        return f0Var.a();
    }

    public static m0 a(String str, int i) throws UnknownHostException {
        m0 m0VarA = i != 1 ? c.a(str) : h0.c.lookup(str);
        Logger.i(a, str + " from server result is: " + m0VarA);
        return m0VarA;
    }

    public static void a(String str, String str2, int i) {
        if (DomainManager.getInstance().isExcludePrefetch(str)) {
            Logger.v(a, "exclude dnsLazyUpdate");
        } else {
            if (TextUtils.isEmpty(str) || b.contains(str)) {
                return;
            }
            b.add(str);
            Logger.i(a, "enter Dns lazy update flow, domain: %s, trigger type: %s, source: %s", str, str2, t.m().a(i));
            c.a(i == 3 ? new b(str, i, str2) : new k0(str, str2, new a()));
        }
    }
}
