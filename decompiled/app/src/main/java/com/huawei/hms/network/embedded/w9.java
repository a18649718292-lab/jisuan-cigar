package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class w9 implements g9 {
    public static final String i = "host";
    public final n7.a b;
    public final y8 c;
    public final v9 d;
    public volatile y9 e;
    public final r7 f;
    public volatile boolean g;
    public static final String h = "connection";
    public static final String j = "keep-alive";
    public static final String k = "proxy-connection";
    public static final String m = "te";
    public static final String l = "transfer-encoding";
    public static final String n = "encoding";
    public static final String o = "upgrade";
    public static final List<String> p = f8.a(h, "host", j, k, m, l, n, o, ":method", ":path", ":scheme", ":authority");
    public static final List<String> q = f8.a(h, "host", j, k, m, l, n, o);

    public w9(q7 q7Var, y8 y8Var, n7.a aVar, v9 v9Var) {
        this.c = y8Var;
        this.b = aVar;
        this.d = v9Var;
        this.f = q7Var.w().contains(r7.H2_PRIOR_KNOWLEDGE) ? r7.H2_PRIOR_KNOWLEDGE : r7.HTTP_2;
    }

    public static v7.a a(j7 j7Var, r7 r7Var) throws IOException {
        j7.a aVar = new j7.a();
        int iD = j7Var.d();
        o9 o9VarA = null;
        for (int i2 = 0; i2 < iD; i2++) {
            String strA = j7Var.a(i2);
            String strB = j7Var.b(i2);
            if (strA.equals(":status")) {
                o9VarA = o9.a("HTTP/1.1 " + strB);
            } else if (!q.contains(strA)) {
                c8.a.a(aVar, strA, strB);
            }
        }
        if (o9VarA != null) {
            return new v7.a().a(r7Var).a(o9VarA.b).a(o9VarA.c).a(aVar.a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    public static List<s9> b(t7 t7Var) {
        j7 j7VarE = t7Var.e();
        ArrayList arrayList = new ArrayList(j7VarE.d() + 4);
        arrayList.add(new s9(s9.k, t7Var.h()));
        arrayList.add(new s9(s9.l, m9.a(t7Var.k())));
        String strA = t7Var.a("Host");
        if (strA != null) {
            arrayList.add(new s9(s9.n, strA));
        }
        arrayList.add(new s9(s9.m, t7Var.k().s()));
        int iD = j7VarE.d();
        for (int i2 = 0; i2 < iD; i2++) {
            String lowerCase = j7VarE.a(i2).toLowerCase(Locale.US);
            if (!p.contains(lowerCase) || (lowerCase.equals(m) && j7VarE.b(i2).equals("trailers"))) {
                arrayList.add(new s9(lowerCase, j7VarE.b(i2)));
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.network.embedded.g9
    public long a(v7 v7Var) {
        return i9.a(v7Var);
    }

    @Override // com.huawei.hms.network.embedded.g9
    public v7.a a(boolean z) throws IOException {
        v7.a aVarA = a(this.e.k(), this.f);
        if (z && c8.a.a(aVarA) == 100) {
            return null;
        }
        return aVarA;
    }

    @Override // com.huawei.hms.network.embedded.g9
    public y8 a() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.g9
    public yb a(t7 t7Var, long j2) {
        return this.e.f();
    }

    @Override // com.huawei.hms.network.embedded.g9
    public void a(t7 t7Var) throws IOException {
        if (this.e != null) {
            return;
        }
        this.e = this.d.a(b(t7Var), t7Var.b() != null);
        if (this.g) {
            this.e.a(r9.CANCEL);
            throw new IOException("Canceled");
        }
        this.e.j().timeout(this.b.c(), TimeUnit.MILLISECONDS);
        this.e.n().timeout(this.b.b(), TimeUnit.MILLISECONDS);
    }

    @Override // com.huawei.hms.network.embedded.g9
    public j7 b() throws IOException {
        return this.e.l();
    }

    @Override // com.huawei.hms.network.embedded.g9
    public zb b(v7 v7Var) {
        return this.e.g();
    }

    @Override // com.huawei.hms.network.embedded.g9
    public void c() throws IOException {
        this.e.f().close();
    }

    @Override // com.huawei.hms.network.embedded.g9
    public void cancel() {
        this.g = true;
        if (this.e != null) {
            this.e.a(r9.CANCEL);
        }
    }

    @Override // com.huawei.hms.network.embedded.g9
    public void d() throws IOException {
        this.d.flush();
    }
}
