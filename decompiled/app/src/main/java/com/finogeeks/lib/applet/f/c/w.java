package com.finogeeks.lib.applet.f.c;

import com.huawei.hms.network.embedded.x0;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: compiled from: MultipartBody.java */
/* JADX INFO: loaded from: classes.dex */
public final class w extends b0 {
    public static final v e = v.a("multipart/mixed");
    public static final v f;
    private static final byte[] g;
    private static final byte[] h;
    private static final byte[] i;
    private final com.finogeeks.lib.applet.f.d.f a;
    private final v b;
    private final List<b> c;
    private long d = -1;

    /* JADX INFO: compiled from: MultipartBody.java */
    public static final class a {
        private final com.finogeeks.lib.applet.f.d.f a;
        private v b;
        private final List<b> c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a a(v vVar) {
            if (vVar == null) {
                throw new NullPointerException("type == null");
            }
            if (vVar.c().equals("multipart")) {
                this.b = vVar;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + vVar);
        }

        public a(String str) {
            this.b = w.e;
            this.c = new ArrayList();
            this.a = com.finogeeks.lib.applet.f.d.f.c(str);
        }

        public a a(@Nullable s sVar, b0 b0Var) {
            return a(b.a(sVar, b0Var));
        }

        public a a(String str, String str2) {
            return a(b.a(str, str2));
        }

        public a a(String str, @Nullable String str2, b0 b0Var) {
            return a(b.a(str, str2, b0Var));
        }

        public a a(b bVar) {
            if (bVar != null) {
                this.c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public w a() {
            if (!this.c.isEmpty()) {
                return new w(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }

    static {
        v.a("multipart/alternative");
        v.a("multipart/digest");
        v.a("multipart/parallel");
        f = v.a("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    w(com.finogeeks.lib.applet.f.d.f fVar, v vVar, List<b> list) {
        this.a = fVar;
        this.b = v.a(vVar + "; boundary=" + fVar.h());
        this.c = com.finogeeks.lib.applet.f.c.i0.c.a(list);
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public long a() {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jA = a((com.finogeeks.lib.applet.f.d.d) null, true);
        this.d = jA;
        return jA;
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public v b() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public void a(com.finogeeks.lib.applet.f.d.d dVar) {
        a(dVar, false);
    }

    private long a(@Nullable com.finogeeks.lib.applet.f.d.d dVar, boolean z) {
        com.finogeeks.lib.applet.f.d.d dVar2;
        com.finogeeks.lib.applet.f.d.c cVar;
        if (z) {
            cVar = new com.finogeeks.lib.applet.f.d.c();
            dVar2 = cVar;
        } else {
            dVar2 = dVar;
            cVar = null;
        }
        int size = this.c.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.c.get(i2);
            s sVar = bVar.a;
            b0 b0Var = bVar.b;
            dVar2.write(i);
            dVar2.a(this.a);
            dVar2.write(h);
            if (sVar != null) {
                int iD = sVar.d();
                for (int i3 = 0; i3 < iD; i3++) {
                    dVar2.b(sVar.a(i3)).write(g).b(sVar.b(i3)).write(h);
                }
            }
            v vVarB = b0Var.b();
            if (vVarB != null) {
                dVar2.b("Content-Type: ").b(vVarB.toString()).write(h);
            }
            long jA = b0Var.a();
            if (jA != -1) {
                dVar2.b("Content-Length: ").c(jA).write(h);
            } else if (z) {
                cVar.e();
                return -1L;
            }
            byte[] bArr = h;
            dVar2.write(bArr);
            if (z) {
                j += jA;
            } else {
                b0Var.a(dVar2);
            }
            dVar2.write(bArr);
        }
        byte[] bArr2 = i;
        dVar2.write(bArr2);
        dVar2.a(this.a);
        dVar2.write(bArr2);
        dVar2.write(h);
        if (!z) {
            return j;
        }
        long jV = j + cVar.v();
        cVar.e();
        return jV;
    }

    /* JADX INFO: compiled from: MultipartBody.java */
    public static final class b {

        @Nullable
        final s a;
        final b0 b;

        private b(@Nullable s sVar, b0 b0Var) {
            this.a = sVar;
            this.b = b0Var;
        }

        public static b a(@Nullable s sVar, b0 b0Var) {
            if (b0Var == null) {
                throw new NullPointerException("body == null");
            }
            if (sVar != null && sVar.a(x0.KEY_CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (sVar == null || sVar.a("Content-Length") == null) {
                return new b(sVar, b0Var);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static b a(String str, String str2) {
            return a(str, null, b0.a((v) null, str2));
        }

        public static b a(String str, @Nullable String str2, b0 b0Var) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                w.a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    w.a(sb, str2);
                }
                return a(s.a("Content-Disposition", sb.toString()), b0Var);
            }
            throw new NullPointerException("name == null");
        }
    }

    static StringBuilder a(StringBuilder sb, String str) {
        sb.append(Typography.quote);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append(Typography.quote);
        return sb;
    }
}
