package com.finogeeks.lib.applet.p004e;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.i;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.d.d;
import com.finogeeks.lib.applet.f.d.e;
import com.finogeeks.lib.applet.f.d.n;
import com.finogeeks.lib.applet.p004e.f.j.h;
import com.finogeeks.lib.applet.p004e.f.j.k;
import com.finogeeks.lib.applet.p004e.f.j.l;
import com.finogeeks.lib.applet.p004e.f.j.o;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: StethoInterceptor.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements u {
    private final k a = l.b();

    /* JADX INFO: compiled from: StethoInterceptor.java */
    private static class a extends d0 {
        private final d0 c;
        private final e d;

        public a(d0 d0Var, InputStream inputStream) {
            this.c = d0Var;
            this.d = n.a(n.a(inputStream));
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public long d() {
            return this.c.d();
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public v e() {
            return this.c.e();
        }

        @Override // com.finogeeks.lib.applet.f.c.d0
        public e q() {
            return this.d;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StethoInterceptor.java */
    private static class C0057b implements k.b {
        private final String a;
        private final a0 b;
        private o c;

        public C0057b(String str, a0 a0Var, o oVar) {
            this.a = str;
            this.b = a0Var;
            this.c = oVar;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.b
        public String a() {
            return this.b.g().toString();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        public String b(int i) {
            return this.b.c().b(i);
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        public int c() {
            return this.b.c().d();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.b
        @Nullable
        public byte[] d() {
            b0 b0VarA = this.b.a();
            if (b0VarA == null) {
                return null;
            }
            d dVarA = n.a(n.a(this.c.a(a("Content-Encoding"))));
            try {
                b0VarA.a(dVarA);
                return this.c.a();
            } finally {
                dVarA.close();
            }
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.c
        public String f() {
            return null;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.b
        @Nullable
        public Integer h() {
            return null;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.c
        public String j() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.b
        public String method() {
            return this.b.e();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        public String a(int i) {
            return this.b.c().a(i);
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        @Nullable
        public String a(String str) {
            return this.b.a(str);
        }
    }

    /* JADX INFO: compiled from: StethoInterceptor.java */
    private static class c implements k.d {
        private final String a;
        private final a0 b;
        private final c0 c;

        @Nullable
        private final i d;

        public c(String str, a0 a0Var, c0 c0Var, @Nullable i iVar) {
            this.a = str;
            this.b = a0Var;
            this.c = c0Var;
            this.d = iVar;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.d
        public String a() {
            return this.b.g().toString();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.e
        public String b() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        public int c() {
            return this.c.q().d();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.d
        public boolean e() {
            return false;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.e
        public String g() {
            return this.c.t();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.e
        public int i() {
            return this.c.d();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.d
        public boolean k() {
            return this.c.c() != null;
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.d
        public int l() {
            i iVar = this.d;
            if (iVar == null) {
                return 0;
            }
            return iVar.hashCode();
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        public String a(int i) {
            return this.c.q().a(i);
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        public String b(int i) {
            return this.c.q().b(i);
        }

        @Override // com.finogeeks.lib.applet.e.f.j.k.a
        @Nullable
        public String a(String str) {
            return this.c.a(str);
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a aVar) throws IOException {
        o oVar;
        v vVarE;
        InputStream inputStreamA;
        String strA = this.a.a();
        a0 a0VarA = aVar.a();
        if (this.a.isEnabled()) {
            oVar = new o(this.a, strA);
            this.a.a(new C0057b(strA, a0VarA, oVar));
        } else {
            oVar = null;
        }
        try {
            c0 c0VarA = aVar.a(a0VarA);
            if (!this.a.isEnabled()) {
                return c0VarA;
            }
            if (oVar != null && oVar.b()) {
                oVar.c();
            }
            i iVarE = aVar.e();
            if (iVarE == null) {
                throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
            }
            this.a.a(new c(strA, a0VarA, c0VarA, iVarE));
            d0 d0VarA = c0VarA.a();
            if (d0VarA != null) {
                vVarE = d0VarA.e();
                inputStreamA = d0VarA.a();
            } else {
                vVarE = null;
                inputStreamA = null;
            }
            InputStream inputStreamA2 = this.a.a(strA, vVarE != null ? vVarE.toString() : null, c0VarA.a("Content-Encoding"), inputStreamA, new h(this.a, strA));
            return inputStreamA2 != null ? c0VarA.u().a(new a(d0VarA, inputStreamA2)).a() : c0VarA;
        } catch (IOException e) {
            if (this.a.isEnabled()) {
                this.a.c(strA, e.toString());
            }
            throw e;
        }
    }
}
