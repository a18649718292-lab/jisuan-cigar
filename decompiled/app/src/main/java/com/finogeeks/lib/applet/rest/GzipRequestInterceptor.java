package com.finogeeks.lib.applet.rest;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.d.d;
import com.finogeeks.lib.applet.f.d.k;
import com.finogeeks.lib.applet.f.d.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.k.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: GzipRequestInterceptor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/rest/GzipRequestInterceptor;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Interceptor;", "<init>", "()V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/RequestBody;", "requestBody", "forceContentLength", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/RequestBody;)Lcom/finogeeks/lib/applet/externallib/okhttp3/RequestBody;", "body", "gzip", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Interceptor$Chain;", "chain", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "intercept", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Interceptor$Chain;)Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class GzipRequestInterceptor implements u {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.k.d$a */
    /* JADX INFO: compiled from: GzipRequestInterceptor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.k.d$b */
    /* JADX INFO: compiled from: GzipRequestInterceptor.kt */
    public static final class b extends b0 {
        final /* synthetic */ b0 a;
        final /* synthetic */ com.finogeeks.lib.applet.f.d.c b;

        b(b0 b0Var, com.finogeeks.lib.applet.f.d.c cVar) {
            this.a = b0Var;
            this.b = cVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public long a() {
            return this.b.v();
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public v b() {
            return this.a.b();
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public void a(d sink) {
            Intrinsics.checkParameterIsNotNull(sink, "sink");
            sink.a(this.b.w());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.k.d$c */
    /* JADX INFO: compiled from: GzipRequestInterceptor.kt */
    public static final class c extends b0 {
        final /* synthetic */ b0 a;

        c(b0 b0Var) {
            this.a = b0Var;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public long a() {
            return -1L;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public void a(d sink) {
            Intrinsics.checkParameterIsNotNull(sink, "sink");
            d dVarA = n.a(new k(sink));
            b0 b0Var = this.a;
            if (b0Var != null) {
                b0Var.a(dVarA);
            }
            dVarA.close();
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public v b() {
            b0 b0Var = this.a;
            if (b0Var != null) {
                return b0Var.b();
            }
            return null;
        }
    }

    static {
        new a(null);
    }

    private final b0 b(b0 b0Var) {
        return new c(b0Var);
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a chain) {
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        a0 a0VarA = chain.a();
        Intrinsics.checkExpressionValueIsNotNull(a0VarA, "chain.request()");
        b0 b0VarA = a0VarA.a();
        if (b0VarA == null || (!Intrinsics.areEqual(a0VarA.a("Content-Encoding"), "gzip"))) {
            c0 c0VarA = chain.a(a0VarA);
            Intrinsics.checkExpressionValueIsNotNull(c0VarA, "chain.proceed(request)");
            return c0VarA;
        }
        a0 a0VarA2 = a0VarA.f().a(a0VarA.e(), a(b(b0VarA))).a();
        Intrinsics.checkExpressionValueIsNotNull(a0VarA2, "request.newBuilder()\n   …\n                .build()");
        c0 c0VarA2 = chain.a(a0VarA2);
        Intrinsics.checkExpressionValueIsNotNull(c0VarA2, "chain.proceed(gzipRequest)");
        return c0VarA2;
    }

    private final b0 a(b0 b0Var) {
        com.finogeeks.lib.applet.f.d.c cVar = new com.finogeeks.lib.applet.f.d.c();
        b0Var.a(cVar);
        return new b(b0Var, cVar);
    }
}
