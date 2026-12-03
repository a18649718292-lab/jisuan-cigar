package com.finogeeks.lib.applet.f.c.j0;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.i;
import com.finogeeks.lib.applet.f.c.i0.g.e;
import com.finogeeks.lib.applet.f.c.i0.j.f;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.u;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.d.c;
import com.finogeeks.lib.applet.f.d.l;
import com.finogeeks.lib.applet.utils.m0;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.x0;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: HttpLoggingInterceptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements u {
    private static final Charset c = Charset.forName("UTF-8");
    private final b a;
    private volatile EnumC0076a b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.c.j0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpLoggingInterceptor.java */
    public enum EnumC0076a {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* JADX INFO: compiled from: HttpLoggingInterceptor.java */
    public interface b {
        public static final b a = new C0077a();

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.c.j0.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpLoggingInterceptor.java */
        static class C0077a implements b {
            C0077a() {
            }

            @Override // com.finogeeks.lib.applet.f.c.j0.a.b
            public void a(String str) {
                f.c().a(4, str, (Throwable) null);
            }
        }

        void a(String str);
    }

    public a() {
        this(b.a);
    }

    public a a(EnumC0076a enumC0076a) {
        if (enumC0076a == null) {
            throw new NullPointerException("level == null. Use Level.NONE instead.");
        }
        this.b = enumC0076a;
        return this;
    }

    public a(b bVar) {
        this.b = EnumC0076a.NONE;
        this.a = bVar;
    }

    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a aVar) throws Exception {
        boolean z;
        EnumC0076a enumC0076a = this.b;
        a0 a0VarA = aVar.a();
        if (enumC0076a == EnumC0076a.NONE) {
            return aVar.a(a0VarA);
        }
        boolean z2 = enumC0076a == EnumC0076a.BODY;
        boolean z3 = z2 || enumC0076a == EnumC0076a.HEADERS;
        b0 b0VarA = a0VarA.a();
        boolean z4 = b0VarA != null;
        i iVarE = aVar.e();
        StringBuilder sb = new StringBuilder("--> ");
        sb.append(a0VarA.e());
        sb.append(' ');
        sb.append(a0VarA.g());
        sb.append(iVarE != null ? " " + iVarE.a() : "");
        String string = sb.toString();
        if (!z3 && z4) {
            string = string + " (" + b0VarA.a() + "-byte body)";
        }
        this.a.a(string);
        if (z3) {
            if (z4) {
                if (b0VarA.b() != null) {
                    this.a.a("Content-Type: " + b0VarA.b());
                }
                if (b0VarA.a() != -1) {
                    this.a.a("Content-Length: " + b0VarA.a());
                }
            }
            s sVarC = a0VarA.c();
            int iD = sVarC.d();
            int i = 0;
            while (i < iD) {
                String strA = sVarC.a(i);
                int i2 = iD;
                if (!x0.KEY_CONTENT_TYPE.equalsIgnoreCase(strA) && !"Content-Length".equalsIgnoreCase(strA)) {
                    this.a.a(strA + ": " + sVarC.b(i));
                }
                i++;
                iD = i2;
                z3 = z3;
            }
            z = z3;
            if (z2 && z4) {
                if (a(a0VarA.c())) {
                    this.a.a("--> END " + a0VarA.e() + " (encoded body omitted)");
                } else {
                    c cVar = new c();
                    b0VarA.a(cVar);
                    Charset charsetA = c;
                    v vVarB = b0VarA.b();
                    if (vVarB != null) {
                        charsetA = vVarB.a(charsetA);
                    }
                    this.a.a("");
                    if (a(cVar)) {
                        this.a.a(cVar.a(charsetA));
                        this.a.a("--> END " + a0VarA.e() + " (" + b0VarA.a() + "-byte body)");
                    } else {
                        this.a.a("--> END " + a0VarA.e() + " (binary " + b0VarA.a() + "-byte body omitted)");
                    }
                }
            } else {
                this.a.a("--> END " + a0VarA.e());
            }
        } else {
            z = z3;
        }
        long jNanoTime = System.nanoTime();
        try {
            c0 c0VarA = aVar.a(a0VarA);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            d0 d0VarA = c0VarA.a();
            long jD = d0VarA.d();
            v vVarE = d0VarA.e();
            String str = jD != -1 ? jD + "-byte" : "unknown-length";
            b bVar = this.a;
            StringBuilder sb2 = new StringBuilder("<-- ");
            sb2.append(c0VarA.d());
            sb2.append(c0VarA.t().isEmpty() ? "" : " " + c0VarA.t());
            sb2.append(' ');
            sb2.append(c0VarA.x().g());
            sb2.append(" (");
            sb2.append(millis);
            sb2.append("ms");
            sb2.append(z ? "" : ", " + str + " body");
            sb2.append(g4.l);
            bVar.a(sb2.toString());
            if (z) {
                s sVarQ = c0VarA.q();
                int iD2 = sVarQ.d();
                for (int i3 = 0; i3 < iD2; i3++) {
                    this.a.a(sVarQ.a(i3) + ": " + sVarQ.b(i3));
                }
                if (z2 && e.b(c0VarA)) {
                    if (a(c0VarA.q())) {
                        this.a.a("<-- END HTTP (encoded body omitted)");
                    } else if (m0.a(vVarE)) {
                        this.a.a("<-- END HTTP (event stream)");
                    } else {
                        com.finogeeks.lib.applet.f.d.e eVarQ = d0VarA.q();
                        eVarQ.e(Long.MAX_VALUE);
                        c cVarF = eVarQ.f();
                        Long l = null;
                        l lVar = null;
                        if ("gzip".equalsIgnoreCase(sVarQ.a("Content-Encoding"))) {
                            Long lValueOf = Long.valueOf(cVarF.v());
                            try {
                                l lVar2 = new l(cVarF.m208clone());
                                try {
                                    cVarF = new c();
                                    cVarF.a(lVar2);
                                    lVar2.close();
                                    l = lValueOf;
                                } catch (Throwable th) {
                                    th = th;
                                    lVar = lVar2;
                                    if (lVar != null) {
                                        lVar.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        Charset charsetA2 = c;
                        if (vVarE != null) {
                            charsetA2 = vVarE.a(charsetA2);
                        }
                        if (!a(cVarF)) {
                            this.a.a("");
                            this.a.a("<-- END HTTP (binary " + cVarF.v() + "-byte body omitted)");
                            return c0VarA;
                        }
                        if (jD != 0) {
                            this.a.a("");
                            this.a.a(cVarF.m208clone().a(charsetA2));
                        }
                        if (l != null) {
                            this.a.a("<-- END HTTP (" + cVarF.v() + "-byte, " + l + "-gzipped-byte body)");
                        } else {
                            this.a.a("<-- END HTTP (" + cVarF.v() + "-byte body)");
                        }
                    }
                } else {
                    this.a.a("<-- END HTTP");
                }
            }
            return c0VarA;
        } catch (Exception e) {
            this.a.a("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    static boolean a(c cVar) {
        try {
            c cVar2 = new c();
            cVar.a(cVar2, 0L, cVar.v() < 64 ? cVar.v() : 64L);
            for (int i = 0; i < 16 && !cVar2.m(); i++) {
                int iU = cVar2.u();
                if (Character.isISOControl(iU) && !Character.isWhitespace(iU)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    private boolean a(s sVar) {
        String strA = sVar.a("Content-Encoding");
        return (strA == null || strA.equalsIgnoreCase("identity") || strA.equalsIgnoreCase("gzip")) ? false : true;
    }
}
