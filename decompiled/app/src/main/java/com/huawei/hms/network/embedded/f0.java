package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 implements Runnable {
    public static final String g = "DnRsv";
    public final String a;
    public final int b;
    public m0 c;
    public a d;
    public s0 e;
    public String f;

    public interface a {
        void a(String str, m0 m0Var);

        void a(String str, Throwable th);
    }

    public static final class b implements a {
        @Override // com.huawei.hms.network.embedded.f0.a
        public void a(String str, m0 m0Var) {
            a0.a(str, m0Var);
        }

        @Override // com.huawei.hms.network.embedded.f0.a
        public void a(String str, Throwable th) {
        }
    }

    public f0(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.f = str2;
        this.d = null;
        this.e = t.m().d().a(this);
    }

    public f0(String str, int i, String str2, a aVar) {
        this.a = str;
        this.b = i;
        this.f = str2;
        this.e = t.m().d().a(this);
        this.d = aVar;
    }

    public m0 a() {
        return this.c;
    }

    public void a(m0 m0Var) {
        this.c = m0Var;
    }

    public String b() {
        return this.f;
    }

    public abstract m0 c();

    @Override // java.lang.Runnable
    public void run() {
        this.e.a();
        if (TextUtils.isEmpty(this.a)) {
            this.e.a(new Exception("domain == null"));
            return;
        }
        a(c());
        if (!y.b(this.c)) {
            this.e.a(this.c);
            a aVar = this.d;
            if (aVar != null) {
                aVar.a(this.a, this.c);
                return;
            }
            return;
        }
        Logger.i(g, t.m().a(this.b) + " query failed, dnsResult is null, domain:" + this.a);
        StringBuilder sb = new StringBuilder("query failed, dnsResult is null, domain:");
        sb.append(this.a);
        Exception exc = new Exception(sb.toString());
        this.e.a(exc);
        a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.a(this.a, exc);
        }
    }
}
