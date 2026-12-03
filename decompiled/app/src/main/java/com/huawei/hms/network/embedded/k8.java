package com.huawei.hms.network.embedded;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class k8 {

    @Nullable
    public final t7 a;

    @Nullable
    public final v7 b;

    public static class a {
        public final long a;
        public final t7 b;
        public final v7 c;
        public Date d;
        public String e;
        public Date f;
        public String g;
        public Date h;
        public long i;
        public long j;
        public String k;
        public int l;

        public a(long j, t7 t7Var, v7 v7Var) {
            this.l = -1;
            this.a = j;
            this.b = t7Var;
            this.c = v7Var;
            if (v7Var != null) {
                this.i = v7Var.I();
                this.j = v7Var.G();
                j7 j7VarY = v7Var.y();
                int iD = j7VarY.d();
                for (int i = 0; i < iD; i++) {
                    String strA = j7VarY.a(i);
                    String strB = j7VarY.b(i);
                    if ("Date".equalsIgnoreCase(strA)) {
                        this.d = h9.a(strB);
                        this.e = strB;
                    } else if ("Expires".equalsIgnoreCase(strA)) {
                        this.h = h9.a(strB);
                    } else if ("Last-Modified".equalsIgnoreCase(strA)) {
                        this.f = h9.a(strB);
                        this.g = strB;
                    } else if ("ETag".equalsIgnoreCase(strA)) {
                        this.k = strB;
                    } else if ("Age".equalsIgnoreCase(strA)) {
                        this.l = i9.a(strB, -1);
                    }
                }
            }
        }

        public static boolean a(t7 t7Var) {
            return (t7Var.a(r1.b.o) == null && t7Var.a(r1.b.n) == null) ? false : true;
        }

        private long b() {
            Date date = this.d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            int i = this.l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.j;
            return jMax + (j - this.i) + (this.a - j);
        }

        private long c() {
            s6 s6VarT = this.c.t();
            if (s6VarT.d() != -1) {
                return TimeUnit.SECONDS.toMillis(s6VarT.d());
            }
            if (this.h != null) {
                Date date = this.d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f == null || this.c.H().k().o() != null) {
                return 0L;
            }
            Date date2 = this.d;
            long time2 = (date2 != null ? date2.getTime() : this.i) - this.f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private k8 d() {
            String str;
            if (this.c == null) {
                return new k8(this.b, null);
            }
            if ((!this.b.g() || this.c.x() != null) && k8.a(this.c, this.b)) {
                s6 s6VarC = this.b.c();
                if (s6VarC.h() || a(this.b)) {
                    return new k8(this.b, null);
                }
                s6 s6VarT = this.c.t();
                long jB = b();
                long jC = c();
                if (s6VarC.d() != -1) {
                    jC = Math.min(jC, TimeUnit.SECONDS.toMillis(s6VarC.d()));
                }
                long millis = 0;
                long millis2 = s6VarC.f() != -1 ? TimeUnit.SECONDS.toMillis(s6VarC.f()) : 0L;
                if (!s6VarT.g() && s6VarC.e() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(s6VarC.e());
                }
                if (!s6VarT.h()) {
                    long j = millis2 + jB;
                    if (j < millis + jC) {
                        v7.a aVarD = this.c.D();
                        if (j >= jC) {
                            aVarD.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (jB > 86400000 && e()) {
                            aVarD.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new k8(null, aVarD.a());
                    }
                }
                String str2 = this.k;
                if (str2 != null) {
                    str = r1.b.n;
                } else {
                    if (this.f != null) {
                        str2 = this.g;
                    } else {
                        if (this.d == null) {
                            return new k8(this.b, null);
                        }
                        str2 = this.e;
                    }
                    str = r1.b.o;
                }
                j7.a aVarC = this.b.e().c();
                c8.a.a(aVarC, str, str2);
                return new k8(this.b.i().a(aVarC.a()).a(), this.c);
            }
            return new k8(this.b, null);
        }

        private boolean e() {
            return this.c.t().d() == -1 && this.h == null;
        }

        public k8 a() {
            k8 k8VarD = d();
            return (k8VarD.a == null || !this.b.c().k()) ? k8VarD : new k8(null, null);
        }
    }

    public k8(t7 t7Var, v7 v7Var) {
        this.a = t7Var;
        this.b = v7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.t().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.huawei.hms.network.embedded.v7 r3, com.huawei.hms.network.embedded.t7 r4) {
        /*
            int r0 = r3.w()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.b(r0)
            if (r0 != 0) goto L5a
            com.huawei.hms.network.embedded.s6 r0 = r3.t()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L5a
            com.huawei.hms.network.embedded.s6 r0 = r3.t()
            boolean r0 = r0.c()
            if (r0 != 0) goto L5a
            com.huawei.hms.network.embedded.s6 r0 = r3.t()
            boolean r0 = r0.b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            com.huawei.hms.network.embedded.s6 r3 = r3.t()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            com.huawei.hms.network.embedded.s6 r3 = r4.c()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.k8.a(com.huawei.hms.network.embedded.v7, com.huawei.hms.network.embedded.t7):boolean");
    }
}
