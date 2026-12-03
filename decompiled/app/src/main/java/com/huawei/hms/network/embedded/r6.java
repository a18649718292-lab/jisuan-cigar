package com.huawei.hms.network.embedded;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class r6 implements Closeable, Flushable {
    public static final int h = 201105;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public final n8 a;
    public final l8 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public class a implements n8 {
        public a() {
        }

        @Override // com.huawei.hms.network.embedded.n8
        @Nullable
        public j8 a(v7 v7Var) throws IOException {
            return r6.this.a(v7Var);
        }

        @Override // com.huawei.hms.network.embedded.n8
        @Nullable
        public v7 a(t7 t7Var) throws IOException {
            return r6.this.a(t7Var);
        }

        @Override // com.huawei.hms.network.embedded.n8
        public void a() {
            r6.this.C();
        }

        @Override // com.huawei.hms.network.embedded.n8
        public void a(k8 k8Var) {
            r6.this.a(k8Var);
        }

        @Override // com.huawei.hms.network.embedded.n8
        public void a(v7 v7Var, v7 v7Var2) {
            r6.this.a(v7Var, v7Var2);
        }

        @Override // com.huawei.hms.network.embedded.n8
        public void b(t7 t7Var) throws IOException {
            r6.this.b(t7Var);
        }
    }

    public class b implements Iterator<String> {
        public final Iterator<l8.f> a;

        @Nullable
        public String b;
        public boolean c;

        public b() throws IOException {
            this.a = r6.this.b.B();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b != null) {
                return true;
            }
            this.c = false;
            while (this.a.hasNext()) {
                try {
                    l8.f next = this.a.next();
                    try {
                        continue;
                        this.b = ob.a(next.e(0)).n();
                        if (next != null) {
                            next.close();
                        }
                        return true;
                    } catch (Throwable th) {
                        if (next != null) {
                            try {
                                next.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.b;
            this.b = null;
            this.c = true;
            return str;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.c) {
                throw new IllegalStateException("remove() before next()");
            }
            this.a.remove();
        }
    }

    public final class c implements j8 {
        public final l8.d a;
        public yb b;
        public yb c;
        public boolean d;

        public class a extends gb {
            public final /* synthetic */ r6 b;
            public final /* synthetic */ l8.d c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(yb ybVar, r6 r6Var, l8.d dVar) {
                super(ybVar);
                this.b = r6Var;
                this.c = dVar;
            }

            @Override // com.huawei.hms.network.embedded.gb, com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
            public void close() throws IOException {
                synchronized (r6.this) {
                    if (c.this.d) {
                        return;
                    }
                    c.this.d = true;
                    r6.this.c++;
                    super.close();
                    this.c.c();
                }
            }
        }

        public c(l8.d dVar) {
            this.a = dVar;
            yb ybVarA = dVar.a(1);
            this.b = ybVarA;
            this.c = new a(ybVarA, r6.this, dVar);
        }

        @Override // com.huawei.hms.network.embedded.j8
        public yb a() {
            return this.c;
        }

        @Override // com.huawei.hms.network.embedded.j8
        public void abort() {
            synchronized (r6.this) {
                if (this.d) {
                    return;
                }
                this.d = true;
                r6.this.d++;
                f8.a(this.b);
                try {
                    this.a.a();
                } catch (IOException unused) {
                }
            }
        }
    }

    public static class d extends w7 {
        public final l8.f b;
        public final db c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        public class a extends hb {
            public final /* synthetic */ l8.f b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(zb zbVar, l8.f fVar) {
                super(zbVar);
                this.b = fVar;
            }

            @Override // com.huawei.hms.network.embedded.hb, com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
            public void close() throws IOException {
                this.b.close();
                super.close();
            }
        }

        public d(l8.f fVar, String str, String str2) {
            this.b = fVar;
            this.d = str;
            this.e = str2;
            this.c = ob.a(new a(fVar.e(1), fVar));
        }

        @Override // com.huawei.hms.network.embedded.w7
        public long v() {
            try {
                String str = this.e;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.huawei.hms.network.embedded.w7
        public o7 w() {
            String str = this.d;
            if (str != null) {
                return o7.b(str);
            }
            return null;
        }

        @Override // com.huawei.hms.network.embedded.w7
        public db x() {
            return this.c;
        }
    }

    public static final class e {
        public static final String k = ma.f().a() + "-Sent-Millis";
        public static final String l = ma.f().a() + "-Received-Millis";
        public final String a;
        public final j7 b;
        public final String c;
        public final r7 d;
        public final int e;
        public final String f;
        public final j7 g;

        @Nullable
        public final i7 h;
        public final long i;
        public final long j;

        public e(v7 v7Var) {
            this.a = v7Var.H().k().toString();
            this.b = i9.e(v7Var);
            this.c = v7Var.H().h();
            this.d = v7Var.F();
            this.e = v7Var.w();
            this.f = v7Var.B();
            this.g = v7Var.y();
            this.h = v7Var.x();
            this.i = v7Var.I();
            this.j = v7Var.G();
        }

        public e(zb zbVar) throws IOException {
            try {
                db dbVarA = ob.a(zbVar);
                this.a = dbVarA.n();
                this.c = dbVarA.n();
                j7.a aVar = new j7.a();
                int iA = r6.a(dbVarA);
                for (int i = 0; i < iA; i++) {
                    aVar.b(dbVarA.n());
                }
                this.b = aVar.a();
                o9 o9VarA = o9.a(dbVarA.n());
                this.d = o9VarA.a;
                this.e = o9VarA.b;
                this.f = o9VarA.c;
                j7.a aVar2 = new j7.a();
                int iA2 = r6.a(dbVarA);
                for (int i2 = 0; i2 < iA2; i2++) {
                    aVar2.b(dbVarA.n());
                }
                String str = k;
                String strC = aVar2.c(str);
                String str2 = l;
                String strC2 = aVar2.c(str2);
                aVar2.d(str);
                aVar2.d(str2);
                this.i = strC != null ? Long.parseLong(strC) : 0L;
                this.j = strC2 != null ? Long.parseLong(strC2) : 0L;
                this.g = aVar2.a();
                if (a()) {
                    String strN = dbVarA.n();
                    if (strN.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strN + "\"");
                    }
                    this.h = i7.a(!dbVarA.i() ? y7.a(dbVarA.n()) : y7.SSL_3_0, x6.a(dbVarA.n()), a(dbVarA), a(dbVarA));
                } else {
                    this.h = null;
                }
                zbVar.close();
            } catch (Throwable th) {
                zbVar.close();
                throw th;
            }
        }

        private List<Certificate> a(db dbVar) throws IOException {
            int iA = r6.a(dbVar);
            if (iA == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iA);
                for (int i = 0; i < iA; i++) {
                    String strN = dbVar.n();
                    bb bbVar = new bb();
                    bbVar.a(eb.a(strN));
                    arrayList.add(certificateFactory.generateCertificate(bbVar.m()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        private void a(cb cbVar, List<Certificate> list) throws IOException {
            try {
                cbVar.a(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    cbVar.a(eb.e(list.get(i).getEncoded()).b()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        private boolean a() {
            return this.a.startsWith("https://");
        }

        public v7 a(l8.f fVar) {
            String strA = this.g.a(x0.KEY_CONTENT_TYPE);
            String strA2 = this.g.a("Content-Length");
            return new v7.a().a(new t7.a().c(this.a).a(this.c, (u7) null).a(this.b).a()).a(this.d).a(this.e).a(this.f).a(this.g).a(new d(fVar, strA, strA2)).a(this.h).b(this.i).a(this.j).a();
        }

        public void a(l8.d dVar) throws IOException {
            cb cbVarA = ob.a(dVar.a(0));
            cbVarA.a(this.a).writeByte(10);
            cbVarA.a(this.c).writeByte(10);
            cbVarA.a(this.b.d()).writeByte(10);
            int iD = this.b.d();
            for (int i = 0; i < iD; i++) {
                cbVarA.a(this.b.a(i)).a(": ").a(this.b.b(i)).writeByte(10);
            }
            cbVarA.a(new o9(this.d, this.e, this.f).toString()).writeByte(10);
            cbVarA.a(this.g.d() + 2).writeByte(10);
            int iD2 = this.g.d();
            for (int i2 = 0; i2 < iD2; i2++) {
                cbVarA.a(this.g.a(i2)).a(": ").a(this.g.b(i2)).writeByte(10);
            }
            cbVarA.a(k).a(": ").a(this.i).writeByte(10);
            cbVarA.a(l).a(": ").a(this.j).writeByte(10);
            if (a()) {
                cbVarA.writeByte(10);
                cbVarA.a(this.h.a().a()).writeByte(10);
                a(cbVarA, this.h.d());
                a(cbVarA, this.h.b());
                cbVarA.a(this.h.f().a()).writeByte(10);
            }
            cbVarA.close();
        }

        public boolean a(t7 t7Var, v7 v7Var) {
            return this.a.equals(t7Var.k().toString()) && this.c.equals(t7Var.h()) && i9.a(v7Var, this.b, t7Var);
        }
    }

    public r6(File file, long j2) {
        this(file, j2, ea.a);
    }

    public r6(File file, long j2, ea eaVar) {
        this.a = new a();
        this.b = l8.a(eaVar, file, h, 2, j2);
    }

    public static int a(db dbVar) throws IOException {
        try {
            long jP = dbVar.p();
            String strN = dbVar.n();
            if (jP >= 0 && jP <= 2147483647L && strN.isEmpty()) {
                return (int) jP;
            }
            throw new IOException("expected an int but was \"" + jP + strN + "\"");
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public static String a(m7 m7Var) {
        return eb.d(m7Var.toString()).f().d();
    }

    private void a(@Nullable l8.d dVar) {
        if (dVar != null) {
            try {
                dVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public synchronized int A() {
        return this.g;
    }

    public long B() throws IOException {
        return this.b.A();
    }

    public synchronized void C() {
        this.f++;
    }

    public Iterator<String> D() throws IOException {
        return new b();
    }

    public synchronized int E() {
        return this.d;
    }

    public synchronized int F() {
        return this.c;
    }

    @Nullable
    public j8 a(v7 v7Var) {
        l8.d dVarB;
        String strH = v7Var.H().h();
        if (j9.a(v7Var.H().h())) {
            try {
                b(v7Var.H());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strH.equals("GET") || i9.c(v7Var)) {
            return null;
        }
        e eVar = new e(v7Var);
        try {
            dVarB = this.b.b(a(v7Var.H().k()));
            if (dVarB == null) {
                return null;
            }
            try {
                eVar.a(dVarB);
                return new c(dVarB);
            } catch (IOException unused2) {
                a(dVarB);
                return null;
            }
        } catch (IOException unused3) {
            dVarB = null;
        }
    }

    @Nullable
    public v7 a(t7 t7Var) {
        try {
            l8.f fVarC = this.b.c(a(t7Var.k()));
            if (fVarC == null) {
                return null;
            }
            try {
                e eVar = new e(fVarC.e(0));
                v7 v7VarA = eVar.a(fVarC);
                if (eVar.a(t7Var, v7VarA)) {
                    return v7VarA;
                }
                f8.a(v7VarA.s());
                return null;
            } catch (IOException unused) {
                f8.a(fVarC);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public synchronized void a(k8 k8Var) {
        this.g++;
        if (k8Var.a != null) {
            this.e++;
        } else if (k8Var.b != null) {
            this.f++;
        }
    }

    public void a(v7 v7Var, v7 v7Var2) {
        l8.d dVarS;
        e eVar = new e(v7Var2);
        try {
            dVarS = ((d) v7Var.s()).b.s();
            if (dVarS != null) {
                try {
                    eVar.a(dVarS);
                    dVarS.c();
                } catch (IOException unused) {
                    a(dVarS);
                }
            }
        } catch (IOException unused2) {
            dVarS = null;
        }
    }

    public void b(t7 t7Var) throws IOException {
        this.b.d(a(t7Var.k()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.b.flush();
    }

    public void s() throws IOException {
        this.b.s();
    }

    public File t() {
        return this.b.u();
    }

    public void u() throws IOException {
        this.b.t();
    }

    public synchronized int v() {
        return this.f;
    }

    public void w() throws IOException {
        this.b.w();
    }

    public boolean x() {
        return this.b.x();
    }

    public long y() {
        return this.b.v();
    }

    public synchronized int z() {
        return this.e;
    }
}
