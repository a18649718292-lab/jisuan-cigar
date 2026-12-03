package com.huawei.hms.network.embedded;

import com.umeng.analytics.pro.bt;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public class q7 implements Cloneable, t6.a, z7.a {
    public static final List<r7> G = f8.a(r7.HTTP_2, r7.HTTP_1_1);
    public static final List<a7> H = f8.a(a7.h, a7.j);
    public static final int I = 100;
    public static final int J = 2000;
    public static final int K = 200;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final d F;
    public final e7 a;

    @Nullable
    public final Proxy b;
    public final List<r7> c;
    public final List<a7> d;
    public final List<n7> e;
    public final List<n7> f;
    public final g7.b g;
    public final ProxySelector h;
    public final c7 i;

    @Nullable
    public final r6 j;

    @Nullable
    public final n8 k;
    public final SocketFactory l;
    public final SSLSocketFactory m;
    public final qa n;
    public final HostnameVerifier o;
    public final v6 p;
    public final q6 q;
    public final q6 r;
    public final z6 s;
    public final f7 t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final int x;
    public final int y;
    public final int z;

    public class a extends c8 {
        @Override // com.huawei.hms.network.embedded.c8
        public int a(v7.a aVar) {
            return aVar.c;
        }

        @Override // com.huawei.hms.network.embedded.c8
        public t6 a(q7 q7Var, t7 t7Var) {
            return s7.a(q7Var, t7Var, true);
        }

        @Override // com.huawei.hms.network.embedded.c8
        @Nullable
        public v8 a(v7 v7Var) {
            return v7Var.m;
        }

        @Override // com.huawei.hms.network.embedded.c8
        public z8 a(z6 z6Var) {
            return z6Var.delegate;
        }

        @Override // com.huawei.hms.network.embedded.c8
        public void a(a7 a7Var, SSLSocket sSLSocket, boolean z) {
            a7Var.a(sSLSocket, z);
        }

        @Override // com.huawei.hms.network.embedded.c8
        public void a(j7.a aVar, String str) {
            aVar.b(str);
        }

        @Override // com.huawei.hms.network.embedded.c8
        public void a(j7.a aVar, String str, String str2) {
            aVar.b(str, str2);
        }

        @Override // com.huawei.hms.network.embedded.c8
        public void a(v7.a aVar, v8 v8Var) {
            aVar.a(v8Var);
        }

        @Override // com.huawei.hms.network.embedded.c8
        public boolean a(p6 p6Var, p6 p6Var2) {
            return p6Var.a(p6Var2);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r7.values().length];
            a = iArr;
            try {
                iArr[r7.HTTP_2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[r7.HTTP_1_0.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[r7.HTTP_1_1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[r7.SPDY_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class c {
        public int A;
        public int B;
        public int C;
        public int D;
        public int E;
        public e7 a;

        @Nullable
        public Proxy b;
        public List<r7> c;
        public List<a7> d;
        public final List<n7> e;
        public final List<n7> f;
        public g7.b g;
        public ProxySelector h;
        public c7 i;

        @Nullable
        public r6 j;

        @Nullable
        public n8 k;
        public SocketFactory l;

        @Nullable
        public SSLSocketFactory m;

        @Nullable
        public qa n;
        public HostnameVerifier o;
        public v6 p;
        public q6 q;
        public q6 r;
        public z6 s;
        public f7 t;
        public boolean u;
        public boolean v;
        public boolean w;
        public int x;
        public int y;
        public int z;

        public c() {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.a = new e7();
            this.c = q7.G;
            this.d = q7.H;
            this.g = g7.a(g7.NONE);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.h = proxySelector;
            if (proxySelector == null) {
                this.h = new na();
            }
            this.i = c7.a;
            this.l = SocketFactory.getDefault();
            this.o = sa.a;
            this.p = v6.c;
            q6 q6Var = q6.a;
            this.q = q6Var;
            this.r = q6Var;
            this.s = new z6();
            this.t = f7.a;
            this.u = true;
            this.v = true;
            this.w = true;
            this.x = 0;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
            this.B = 0;
            this.E = 0;
            this.C = 200;
            this.D = 0;
        }

        public c(q7 q7Var) {
            ArrayList arrayList = new ArrayList();
            this.e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f = arrayList2;
            this.a = q7Var.a;
            this.b = q7Var.b;
            this.c = q7Var.c;
            this.d = q7Var.d;
            arrayList.addAll(q7Var.e);
            arrayList2.addAll(q7Var.f);
            this.g = q7Var.g;
            this.h = q7Var.h;
            this.i = q7Var.i;
            this.k = q7Var.k;
            this.j = q7Var.j;
            this.l = q7Var.l;
            this.m = q7Var.m;
            this.n = q7Var.n;
            this.o = q7Var.o;
            this.p = q7Var.p;
            this.q = q7Var.q;
            this.r = q7Var.r;
            this.s = q7Var.s;
            this.t = q7Var.t;
            this.u = q7Var.u;
            this.v = q7Var.v;
            this.w = q7Var.w;
            this.x = q7Var.x;
            this.y = q7Var.y;
            this.z = q7Var.z;
            this.A = q7Var.A;
            this.B = q7Var.B;
            this.C = q7Var.C;
            this.D = 0;
            this.E = q7Var.E;
        }

        public e7 a(r7 r7Var) {
            int i = b.a[r7Var.ordinal()];
            if (i == 1) {
                return new k7();
            }
            if (i == 2 || i == 3 || i == 4) {
                return new e7();
            }
            throw new IllegalArgumentException("there is no dispatcher fit for the protocol " + r7Var.toString());
        }

        public c a(int i) {
            if (i < 0 || i > 255) {
                ma.f().a(5, "The trafficClass must be in the range 0 <= tc <= 255", (Throwable) null);
                return this;
            }
            this.E = i;
            return this;
        }

        public c a(long j, TimeUnit timeUnit) {
            this.x = f8.a("timeout", j, timeUnit);
            return this;
        }

        public c a(c7 c7Var) {
            if (c7Var == null) {
                throw new NullPointerException("cookieJar == null");
            }
            this.i = c7Var;
            return this;
        }

        public c a(e7 e7Var) {
            if (e7Var == null) {
                throw new IllegalArgumentException("dispatcher == null");
            }
            this.a = e7Var;
            return this;
        }

        public c a(f7 f7Var) {
            if (f7Var == null) {
                throw new NullPointerException("dns == null");
            }
            this.t = f7Var;
            return this;
        }

        public c a(g7.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("eventListenerFactory == null");
            }
            this.g = bVar;
            return this;
        }

        public c a(g7 g7Var) {
            if (g7Var == null) {
                throw new NullPointerException("eventListener == null");
            }
            this.g = g7.a(g7Var);
            return this;
        }

        public c a(n7 n7Var) {
            if (n7Var == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.e.add(n7Var);
            return this;
        }

        public c a(q6 q6Var) {
            if (q6Var == null) {
                throw new NullPointerException("authenticator == null");
            }
            this.r = q6Var;
            return this;
        }

        public c a(@Nullable r6 r6Var) {
            this.j = r6Var;
            this.k = null;
            return this;
        }

        public c a(v6 v6Var) {
            if (v6Var == null) {
                throw new NullPointerException("certificatePinner == null");
            }
            this.p = v6Var;
            return this;
        }

        public c a(z6 z6Var) {
            if (z6Var == null) {
                throw new NullPointerException("connectionPool == null");
            }
            this.s = z6Var;
            return this;
        }

        public c a(@Nullable Proxy proxy) {
            this.b = proxy;
            return this;
        }

        public c a(ProxySelector proxySelector) {
            if (proxySelector == null) {
                throw new NullPointerException("proxySelector == null");
            }
            this.h = proxySelector;
            return this;
        }

        public c a(Duration duration) {
            this.x = f8.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public c a(List<a7> list) {
            this.d = f8.a(list);
            return this;
        }

        public c a(SocketFactory socketFactory) {
            if (socketFactory == null) {
                throw new NullPointerException("socketFactory == null");
            }
            if (socketFactory instanceof SSLSocketFactory) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
            }
            this.l = socketFactory;
            return this;
        }

        public c a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier == null) {
                throw new NullPointerException("hostnameVerifier == null");
            }
            this.o = hostnameVerifier;
            return this;
        }

        public c a(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            this.m = sSLSocketFactory;
            this.n = ma.f().a(sSLSocketFactory);
            return this;
        }

        public c a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            if (x509TrustManager == null) {
                throw new NullPointerException("trustManager == null");
            }
            this.m = sSLSocketFactory;
            this.n = qa.a(x509TrustManager);
            return this;
        }

        public c a(boolean z) {
            this.v = z;
            return this;
        }

        public q7 a() {
            return new q7(this);
        }

        public c b(long j, TimeUnit timeUnit) {
            this.y = f8.a("timeout", j, timeUnit);
            return this;
        }

        public c b(n7 n7Var) {
            if (n7Var == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f.add(n7Var);
            return this;
        }

        public c b(q6 q6Var) {
            if (q6Var == null) {
                throw new NullPointerException("proxyAuthenticator == null");
            }
            this.q = q6Var;
            return this;
        }

        public c b(Duration duration) {
            int i = this.y;
            int iA = f8.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            this.y = iA;
            if (this.C < iA) {
                return this;
            }
            String str = "Connection Attempt Delay (" + this.C + " ms) is greater than or equal to Connect Timeout (" + this.y + " ms)";
            this.y = i;
            throw new IllegalArgumentException(str);
        }

        public c b(List<r7> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(r7.H2_PRIOR_KNOWLEDGE) && !arrayList.contains(r7.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(r7.H2_PRIOR_KNOWLEDGE) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (arrayList.contains(r7.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(r7.SPDY_3);
            this.c = Collections.unmodifiableList(arrayList);
            return this;
        }

        public c b(boolean z) {
            this.u = z;
            return this;
        }

        public List<n7> b() {
            return this.e;
        }

        public c c(long j, TimeUnit timeUnit) {
            int iA = f8.a("connectionAttemptDelay", j, timeUnit);
            this.C = iA;
            if (iA < 100 || iA > 2000) {
                String str = "Connection Attempt Delay " + this.C + " ms is out of range (100ms ~ 2000ms).";
                this.C = 200;
                throw new IllegalArgumentException(str);
            }
            if (iA < this.y) {
                return this;
            }
            String str2 = "Connection Attempt Delay " + this.C + " ms is out of range (100ms ~ 2000ms).";
            this.C = 200;
            throw new IllegalArgumentException(str2);
        }

        public c c(Duration duration) {
            this.B = f8.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public c c(boolean z) {
            this.w = z;
            return this;
        }

        public List<n7> c() {
            return this.f;
        }

        public c d(long j, TimeUnit timeUnit) {
            this.D = f8.a("firstConnectionAttemptDelay", j, timeUnit);
            return this;
        }

        public c d(Duration duration) {
            this.z = f8.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public c e(long j, TimeUnit timeUnit) {
            this.B = f8.a(bt.aS, j, timeUnit);
            return this;
        }

        public c e(Duration duration) {
            this.A = f8.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public c f(long j, TimeUnit timeUnit) {
            this.z = f8.a("timeout", j, timeUnit);
            return this;
        }

        public c g(long j, TimeUnit timeUnit) {
            this.A = f8.a("timeout", j, timeUnit);
            return this;
        }
    }

    public class d implements z6.a {
        public d() {
        }

        public /* synthetic */ d(q7 q7Var, a aVar) {
            this();
        }

        @Override // com.huawei.hms.network.embedded.z6.a
        public void a(String str, int i, String str2) {
            q7.this.a.b(str, i, str2);
        }
    }

    static {
        c8.a = new a();
    }

    public q7() {
        this(new c());
    }

    public q7(c cVar) {
        boolean z;
        qa qaVarA;
        this.F = new d(this, null);
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        List<a7> list = cVar.d;
        this.d = list;
        this.e = f8.a(cVar.e);
        this.f = f8.a(cVar.f);
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
        this.j = cVar.j;
        this.k = cVar.k;
        this.l = cVar.l;
        Iterator<a7> it = list.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z = z || it.next().b();
                }
            }
        }
        if (cVar.m == null && z) {
            X509TrustManager x509TrustManagerA = f8.a();
            this.m = a(x509TrustManagerA);
            qaVarA = qa.a(x509TrustManagerA);
        } else {
            this.m = cVar.m;
            qaVarA = cVar.n;
        }
        this.n = qaVarA;
        if (this.m != null) {
            ma.f().b(this.m);
        }
        this.o = cVar.o;
        this.p = cVar.p.a(this.n);
        this.q = cVar.q;
        this.r = cVar.r;
        z6 z6Var = cVar.s;
        this.s = z6Var;
        this.t = cVar.t;
        this.u = cVar.u;
        this.v = cVar.v;
        this.w = cVar.w;
        this.x = cVar.x;
        this.y = cVar.y;
        this.z = cVar.z;
        this.A = cVar.A;
        this.B = cVar.B;
        this.E = cVar.E;
        if (this.e.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.e);
        }
        if (this.f.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f);
        }
        this.C = cVar.C;
        this.D = cVar.D;
        z6Var.a(this.F);
    }

    public static String F() {
        return g8.a();
    }

    public static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextB = ma.f().b();
            sSLContextB.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextB.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    public int A() {
        return this.z;
    }

    public boolean B() {
        return this.w;
    }

    public SocketFactory C() {
        return this.l;
    }

    public SSLSocketFactory D() {
        return this.m;
    }

    public int E() {
        return this.A;
    }

    public q6 a() {
        return this.r;
    }

    @Override // com.huawei.hms.network.embedded.t6.a
    public t6 a(t7 t7Var) {
        return s7.a(this, t7Var, false);
    }

    @Override // com.huawei.hms.network.embedded.z7.a
    public z7 a(t7 t7Var, a8 a8Var) {
        ua uaVar = new ua(t7Var, a8Var, new Random(), this.B);
        uaVar.a(this);
        return uaVar;
    }

    public void a(String str, int i, String str2) {
        this.a.a(str, i, str2);
    }

    public int b(String str, int i, String str2) {
        return this.s.a(str, i, str2);
    }

    @Nullable
    public r6 b() {
        return this.j;
    }

    public int c() {
        return this.x;
    }

    public boolean c(String str, int i, String str2) {
        return this.s.b(str, i, str2);
    }

    public v6 d() {
        return this.p;
    }

    public int e() {
        return this.y;
    }

    public int f() {
        return this.C;
    }

    public z6 g() {
        return this.s;
    }

    public List<a7> h() {
        return this.d;
    }

    public c7 i() {
        return this.i;
    }

    public e7 j() {
        return this.a;
    }

    public f7 k() {
        return this.t;
    }

    public g7.b l() {
        return this.g;
    }

    public int m() {
        return this.D;
    }

    public boolean n() {
        return this.v;
    }

    public boolean o() {
        return this.u;
    }

    public int p() {
        return this.E;
    }

    public HostnameVerifier q() {
        return this.o;
    }

    public List<n7> r() {
        return this.e;
    }

    @Nullable
    public n8 s() {
        r6 r6Var = this.j;
        return r6Var != null ? r6Var.a : this.k;
    }

    public List<n7> t() {
        return this.f;
    }

    public c u() {
        return new c(this);
    }

    public int v() {
        return this.B;
    }

    public List<r7> w() {
        return this.c;
    }

    @Nullable
    public Proxy x() {
        return this.b;
    }

    public q6 y() {
        return this.q;
    }

    public ProxySelector z() {
        return this.h;
    }
}
