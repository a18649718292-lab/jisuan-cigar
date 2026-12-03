package com.finogeeks.lib.applet.f.c;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    final t a;
    final String b;
    final s c;

    @Nullable
    final b0 d;
    final Map<Class<?>, Object> e;
    private volatile d f;

    /* JADX INFO: compiled from: Request.java */
    public static class a {
        t a;
        String b;
        s.a c;
        b0 d;
        Map<Class<?>, Object> e;

        public a() {
            this.e = Collections.emptyMap();
            this.b = "GET";
            this.c = new s.a();
        }

        public a a(t tVar) {
            if (tVar == null) {
                throw new NullPointerException("url == null");
            }
            this.a = tVar;
            return this;
        }

        public a b(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            return a(t.d(str));
        }

        public a c() {
            return a("HEAD", (b0) null);
        }

        public a c(b0 b0Var) {
            return a("PUT", b0Var);
        }

        public a a(URL url) {
            if (url != null) {
                return a(t.d(url.toString()));
            }
            throw new NullPointerException("url == null");
        }

        public a a(String str, String str2) {
            this.c.a(str, str2);
            return this;
        }

        public a a(String str) {
            this.c.b(str);
            return this;
        }

        a(a0 a0Var) {
            this.e = Collections.emptyMap();
            this.a = a0Var.a;
            this.b = a0Var.b;
            this.d = a0Var.d;
            this.e = a0Var.e.isEmpty() ? Collections.emptyMap() : new LinkedHashMap<>(a0Var.e);
            this.c = a0Var.c.c();
        }

        public a a(s sVar) {
            this.c = sVar.c();
            return this;
        }

        public a a(@Nullable b0 b0Var) {
            return a("DELETE", b0Var);
        }

        public a a(String str, @Nullable b0 b0Var) {
            if (str != null) {
                if (str.length() != 0) {
                    if (b0Var != null && !com.finogeeks.lib.applet.f.c.i0.g.f.b(str)) {
                        throw new IllegalArgumentException("method " + str + " must not have a request body.");
                    }
                    if (b0Var == null && com.finogeeks.lib.applet.f.c.i0.g.f.e(str)) {
                        throw new IllegalArgumentException("method " + str + " must have a request body.");
                    }
                    this.b = str;
                    this.d = b0Var;
                    return this;
                }
                throw new IllegalArgumentException("method.length() == 0");
            }
            throw new NullPointerException("method == null");
        }

        public a b(String str, String str2) {
            this.c.c(str, str2);
            return this;
        }

        public a b() {
            return a("GET", (b0) null);
        }

        public a b(b0 b0Var) {
            return a("POST", b0Var);
        }

        public a0 a() {
            if (this.a != null) {
                return new a0(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    a0(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c.a();
        this.d = aVar.d;
        this.e = com.finogeeks.lib.applet.f.c.i0.c.a(aVar.e);
    }

    @Nullable
    public String a(String str) {
        return this.c.a(str);
    }

    public d b() {
        d dVar = this.f;
        if (dVar != null) {
            return dVar;
        }
        d dVarA = d.a(this.c);
        this.f = dVarA;
        return dVarA;
    }

    public s c() {
        return this.c;
    }

    public boolean d() {
        return this.a.h();
    }

    public String e() {
        return this.b;
    }

    public a f() {
        return new a(this);
    }

    public t g() {
        return this.a;
    }

    public String toString() {
        return "Request{method=" + this.b + ", url=" + this.a + ", tags=" + this.e + '}';
    }

    @Nullable
    public b0 a() {
        return this.d;
    }
}
