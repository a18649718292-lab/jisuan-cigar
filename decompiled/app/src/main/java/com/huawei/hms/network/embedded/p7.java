package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public final class p7 extends u7 {
    public static final o7 f = o7.a("multipart/mixed");
    public static final o7 g = o7.a("multipart/alternative");
    public static final o7 h = o7.a("multipart/digest");
    public static final o7 i = o7.a("multipart/parallel");
    public static final o7 j = o7.a("multipart/form-data");
    public static final byte[] k = {58, 32};
    public static final byte[] l = {13, 10};
    public static final byte[] m = {45, 45};
    public final eb a;
    public final o7 b;
    public final o7 c;
    public final List<b> d;
    public long e = -1;

    public static final class a {
        public final eb a;
        public o7 b;
        public final List<b> c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a(String str) {
            this.b = p7.f;
            this.c = new ArrayList();
            this.a = eb.d(str);
        }

        public a a(@Nullable j7 j7Var, u7 u7Var) {
            return a(b.a(j7Var, u7Var));
        }

        public a a(o7 o7Var) {
            if (o7Var == null) {
                throw new NullPointerException("type == null");
            }
            if (o7Var.c().equals("multipart")) {
                this.b = o7Var;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + o7Var);
        }

        public a a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.c.add(bVar);
            return this;
        }

        public a a(u7 u7Var) {
            return a(b.a(u7Var));
        }

        public a a(String str, String str2) {
            return a(b.a(str, str2));
        }

        public a a(String str, @Nullable String str2, u7 u7Var) {
            return a(b.a(str, str2, u7Var));
        }

        public p7 a() {
            if (this.c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new p7(this.a, this.b, this.c);
        }
    }

    public static final class b {

        @Nullable
        public final j7 a;
        public final u7 b;

        public b(@Nullable j7 j7Var, u7 u7Var) {
            this.a = j7Var;
            this.b = u7Var;
        }

        public static b a(@Nullable j7 j7Var, u7 u7Var) {
            if (u7Var == null) {
                throw new NullPointerException("body == null");
            }
            if (j7Var != null && j7Var.a(x0.KEY_CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (j7Var == null || j7Var.a("Content-Length") == null) {
                return new b(j7Var, u7Var);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static b a(u7 u7Var) {
            return a((j7) null, u7Var);
        }

        public static b a(String str, String str2) {
            return a(str, null, u7.create((o7) null, str2));
        }

        public static b a(String str, @Nullable String str2, u7 u7Var) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            p7.a(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                p7.a(sb, str2);
            }
            return a(new j7.a().c("Content-Disposition", sb.toString()).a(), u7Var);
        }

        public u7 a() {
            return this.b;
        }

        @Nullable
        public j7 b() {
            return this.a;
        }
    }

    public p7(eb ebVar, o7 o7Var, List<b> list) {
        this.a = ebVar;
        this.b = o7Var;
        this.c = o7.a(o7Var + "; boundary=" + ebVar.n());
        this.d = f8.a(list);
    }

    private long a(@Nullable cb cbVar, boolean z) throws IOException {
        cb cbVar2;
        bb bbVar;
        if (z) {
            bbVar = new bb();
            cbVar2 = bbVar;
        } else {
            cbVar2 = cbVar;
            bbVar = null;
        }
        int size = this.d.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.d.get(i2);
            j7 j7Var = bVar.a;
            u7 u7Var = bVar.b;
            cbVar2.write(m);
            cbVar2.a(this.a);
            cbVar2.write(l);
            if (j7Var != null) {
                int iD = j7Var.d();
                for (int i3 = 0; i3 < iD; i3++) {
                    cbVar2.a(j7Var.a(i3)).write(k).a(j7Var.b(i3)).write(l);
                }
            }
            o7 o7VarContentType = u7Var.contentType();
            if (o7VarContentType != null) {
                cbVar2.a("Content-Type: ").a(o7VarContentType.toString()).write(l);
            }
            long jContentLength = u7Var.contentLength();
            if (jContentLength != -1) {
                cbVar2.a("Content-Length: ").a(jContentLength).write(l);
            } else if (z) {
                bbVar.s();
                return -1L;
            }
            byte[] bArr = l;
            cbVar2.write(bArr);
            if (z) {
                j2 += jContentLength;
            } else {
                u7Var.writeTo(cbVar2);
            }
            cbVar2.write(bArr);
        }
        byte[] bArr2 = m;
        cbVar2.write(bArr2);
        cbVar2.a(this.a);
        cbVar2.write(bArr2);
        cbVar2.write(l);
        if (!z) {
            return j2;
        }
        long jB = j2 + bbVar.B();
        bbVar.s();
        return jB;
    }

    public static void a(StringBuilder sb, String str) {
        String str2;
        sb.append(Typography.quote);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\n') {
                str2 = "%0A";
            } else if (cCharAt != '\r') {
                if (cCharAt != '\"') {
                    sb.append(cCharAt);
                } else {
                    str2 = "%22";
                }
            } else {
                str2 = "%0D";
            }
            sb.append(str2);
        }
        sb.append(Typography.quote);
    }

    public b a(int i2) {
        return this.d.get(i2);
    }

    public String a() {
        return this.a.n();
    }

    public List<b> b() {
        return this.d;
    }

    public int c() {
        return this.d.size();
    }

    @Override // com.huawei.hms.network.embedded.u7
    public long contentLength() throws IOException {
        long j2 = this.e;
        if (j2 != -1) {
            return j2;
        }
        long jA = a((cb) null, true);
        this.e = jA;
        return jA;
    }

    @Override // com.huawei.hms.network.embedded.u7
    public o7 contentType() {
        return this.c;
    }

    public o7 d() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.u7
    public void writeTo(cb cbVar) throws IOException {
        a(cbVar, false);
    }
}
