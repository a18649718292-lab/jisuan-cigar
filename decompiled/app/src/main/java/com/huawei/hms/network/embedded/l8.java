package com.huawei.hms.network.embedded;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class l8 implements Closeable, Flushable {
    public static final Pattern A = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final String B = "CLEAN";
    public static final String C = "DIRTY";
    public static final String D = "REMOVE";
    public static final String E = "READ";
    public static final /* synthetic */ boolean F = true;
    public static final String u = "journal";
    public static final String v = "journal.tmp";
    public static final String w = "journal.bkp";
    public static final String x = "libcore.io.DiskLruCache";
    public static final String y = "1";
    public static final long z = -1;
    public final ea a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final int f;
    public long g;
    public final int h;
    public cb j;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final Executor s;
    public long i = 0;
    public final LinkedHashMap<String, e> k = new LinkedHashMap<>(0, 0.75f, true);
    public long r = 0;
    public final Runnable t = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (l8.this) {
                if ((!l8.this.n) || l8.this.o) {
                    return;
                }
                try {
                    l8.this.C();
                } catch (IOException unused) {
                    l8.this.p = true;
                }
                try {
                    if (l8.this.y()) {
                        l8.this.z();
                        l8.this.l = 0;
                    }
                } catch (IOException unused2) {
                    l8.this.q = true;
                    l8.this.j = ob.a(ob.a());
                }
            }
        }
    }

    public class b extends m8 {
        public static final /* synthetic */ boolean d = true;

        public b(yb ybVar) {
            super(ybVar);
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(IOException iOException) {
            if (!d && !Thread.holdsLock(l8.this)) {
                throw new AssertionError();
            }
            l8.this.m = true;
        }
    }

    public class c implements Iterator<f> {
        public final Iterator<e> a;
        public f b;
        public f c;

        public c() {
            this.a = new ArrayList(l8.this.k.values()).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            f fVarA;
            if (this.b != null) {
                return true;
            }
            synchronized (l8.this) {
                if (l8.this.o) {
                    return false;
                }
                while (this.a.hasNext()) {
                    e next = this.a.next();
                    if (next.e && (fVarA = next.a()) != null) {
                        this.b = fVarA;
                        return true;
                    }
                }
                return false;
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public f next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            f fVar = this.b;
            this.c = fVar;
            this.b = null;
            return fVar;
        }

        @Override // java.util.Iterator
        public void remove() {
            f fVar = this.c;
            if (fVar == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                l8.this.d(fVar.a);
            } catch (IOException unused) {
            } finally {
                this.c = null;
            }
        }
    }

    public final class d {
        public final e a;
        public final boolean[] b;
        public boolean c;

        public class a extends m8 {
            public a(yb ybVar) {
                super(ybVar);
            }

            @Override // com.huawei.hms.network.embedded.m8
            public void a(IOException iOException) {
                synchronized (l8.this) {
                    d.this.d();
                }
            }
        }

        public d(e eVar) {
            this.a = eVar;
            this.b = eVar.e ? null : new boolean[l8.this.h];
        }

        public yb a(int i) {
            synchronized (l8.this) {
                if (this.c) {
                    throw new IllegalStateException();
                }
                if (this.a.f != this) {
                    return ob.a();
                }
                if (!this.a.e) {
                    this.b[i] = true;
                }
                try {
                    return new a(l8.this.a.e(this.a.d[i]));
                } catch (FileNotFoundException unused) {
                    return ob.a();
                }
            }
        }

        public void a() throws IOException {
            synchronized (l8.this) {
                if (this.c) {
                    throw new IllegalStateException();
                }
                if (this.a.f == this) {
                    l8.this.a(this, false);
                }
                this.c = true;
            }
        }

        public zb b(int i) {
            synchronized (l8.this) {
                if (this.c) {
                    throw new IllegalStateException();
                }
                if (!this.a.e || this.a.f != this) {
                    return null;
                }
                try {
                    return l8.this.a.c(this.a.c[i]);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        public void b() {
            synchronized (l8.this) {
                if (!this.c && this.a.f == this) {
                    try {
                        l8.this.a(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public void c() throws IOException {
            synchronized (l8.this) {
                if (this.c) {
                    throw new IllegalStateException();
                }
                if (this.a.f == this) {
                    l8.this.a(this, true);
                }
                this.c = true;
            }
        }

        public void d() {
            if (this.a.f != this) {
                return;
            }
            int i = 0;
            while (true) {
                l8 l8Var = l8.this;
                if (i >= l8Var.h) {
                    this.a.f = null;
                    return;
                } else {
                    try {
                        l8Var.a.b(this.a.d[i]);
                    } catch (IOException unused) {
                    }
                    i++;
                }
            }
        }
    }

    public final class e {
        public final String a;
        public final long[] b;
        public final File[] c;
        public final File[] d;
        public boolean e;
        public d f;
        public long g;

        public e(String str) {
            this.a = str;
            int i = l8.this.h;
            this.b = new long[i];
            this.c = new File[i];
            this.d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < l8.this.h; i2++) {
                sb.append(i2);
                this.c[i2] = new File(l8.this.b, sb.toString());
                sb.append(".tmp");
                this.d[i2] = new File(l8.this.b, sb.toString());
                sb.setLength(length);
            }
        }

        private IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public f a() {
            zb zbVar;
            if (!Thread.holdsLock(l8.this)) {
                throw new AssertionError();
            }
            zb[] zbVarArr = new zb[l8.this.h];
            long[] jArr = (long[]) this.b.clone();
            for (int i = 0; i < l8.this.h; i++) {
                try {
                    zbVarArr[i] = l8.this.a.c(this.c[i]);
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < l8.this.h && (zbVar = zbVarArr[i2]) != null; i2++) {
                        f8.a(zbVar);
                    }
                    try {
                        l8.this.a(this);
                        return null;
                    } catch (IOException unused2) {
                        return null;
                    }
                }
            }
            return l8.this.new f(this.a, this.g, zbVarArr, jArr);
        }

        public void a(cb cbVar) throws IOException {
            for (long j : this.b) {
                cbVar.writeByte(32).a(j);
            }
        }

        public void a(String[] strArr) throws IOException {
            if (strArr.length != l8.this.h) {
                throw b(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw b(strArr);
                }
            }
        }
    }

    public final class f implements Closeable {
        public final String a;
        public final long b;
        public final zb[] c;
        public final long[] d;

        public f(String str, long j, zb[] zbVarArr, long[] jArr) {
            this.a = str;
            this.b = j;
            this.c = zbVarArr;
            this.d = jArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (zb zbVar : this.c) {
                f8.a(zbVar);
            }
        }

        public long d(int i) {
            return this.d[i];
        }

        public zb e(int i) {
            return this.c[i];
        }

        @Nullable
        public d s() throws IOException {
            return l8.this.a(this.a, this.b);
        }

        public String t() {
            return this.a;
        }
    }

    public l8(ea eaVar, File file, int i, int i2, long j, Executor executor) {
        this.a = eaVar;
        this.b = file;
        this.f = i;
        this.c = new File(file, "journal");
        this.d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
        this.h = i2;
        this.g = j;
        this.s = executor;
    }

    private synchronized void D() {
        if (x()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private cb E() throws FileNotFoundException {
        return ob.a(new b(this.a.g(this.c)));
    }

    private void F() throws IOException {
        this.a.b(this.d);
        Iterator<e> it = this.k.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.h) {
                    this.i += next.b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.h) {
                    this.a.b(next.c[i]);
                    this.a.b(next.d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    private void G() throws IOException {
        db dbVarA = ob.a(this.a.c(this.c));
        try {
            String strN = dbVarA.n();
            String strN2 = dbVarA.n();
            String strN3 = dbVarA.n();
            String strN4 = dbVarA.n();
            String strN5 = dbVarA.n();
            if (!"libcore.io.DiskLruCache".equals(strN) || !"1".equals(strN2) || !Integer.toString(this.f).equals(strN3) || !Integer.toString(this.h).equals(strN4) || !"".equals(strN5)) {
                throw new IOException("unexpected journal header: [" + strN + ", " + strN2 + ", " + strN4 + ", " + strN5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    e(dbVarA.n());
                    i++;
                } catch (EOFException unused) {
                    this.l = i - this.k.size();
                    if (dbVarA.i()) {
                        this.j = E();
                    } else {
                        z();
                    }
                    if (dbVarA != null) {
                        dbVarA.close();
                        return;
                    }
                    return;
                }
            }
        } catch (Throwable th) {
            if (dbVarA != null) {
                try {
                    dbVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static l8 a(ea eaVar, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            return new l8(eaVar, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f8.a("OkHttp DiskLruCache", true)));
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    private void e(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        e eVar = this.k.get(strSubstring);
        if (eVar == null) {
            eVar = new e(strSubstring);
            this.k.put(strSubstring, eVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            eVar.e = true;
            eVar.f = null;
            eVar.a(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            eVar.f = new d(eVar);
        } else {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
    }

    private void f(String str) {
        if (A.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public synchronized long A() throws IOException {
        w();
        return this.i;
    }

    public synchronized Iterator<f> B() throws IOException {
        w();
        return new c();
    }

    public void C() throws IOException {
        while (this.i > this.g) {
            a(this.k.values().iterator().next());
        }
        this.p = false;
    }

    public synchronized d a(String str, long j) throws IOException {
        w();
        D();
        f(str);
        e eVar = this.k.get(str);
        if (j != -1 && (eVar == null || eVar.g != j)) {
            return null;
        }
        if (eVar != null && eVar.f != null) {
            return null;
        }
        if (!this.p && !this.q) {
            this.j.a("DIRTY").writeByte(32).a(str).writeByte(10);
            this.j.flush();
            if (this.m) {
                return null;
            }
            if (eVar == null) {
                eVar = new e(str);
                this.k.put(str, eVar);
            }
            d dVar = new d(eVar);
            eVar.f = dVar;
            return dVar;
        }
        this.s.execute(this.t);
        return null;
    }

    public synchronized void a(d dVar, boolean z2) throws IOException {
        e eVar = dVar.a;
        if (eVar.f != dVar) {
            throw new IllegalStateException();
        }
        if (z2 && !eVar.e) {
            for (int i = 0; i < this.h; i++) {
                if (!dVar.b[i]) {
                    dVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.a.a(eVar.d[i])) {
                    dVar.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.h; i2++) {
            File file = eVar.d[i2];
            if (!z2) {
                this.a.b(file);
            } else if (this.a.a(file)) {
                File file2 = eVar.c[i2];
                this.a.a(file, file2);
                long j = eVar.b[i2];
                long jD = this.a.d(file2);
                eVar.b[i2] = jD;
                this.i = (this.i - j) + jD;
            }
        }
        this.l++;
        eVar.f = null;
        if (eVar.e || z2) {
            eVar.e = true;
            this.j.a("CLEAN").writeByte(32);
            this.j.a(eVar.a);
            eVar.a(this.j);
            this.j.writeByte(10);
            if (z2) {
                long j2 = this.r;
                this.r = 1 + j2;
                eVar.g = j2;
            }
        } else {
            this.k.remove(eVar.a);
            this.j.a("REMOVE").writeByte(32);
            this.j.a(eVar.a);
            this.j.writeByte(10);
        }
        this.j.flush();
        if (this.i > this.g || y()) {
            this.s.execute(this.t);
        }
    }

    public boolean a(e eVar) throws IOException {
        d dVar = eVar.f;
        if (dVar != null) {
            dVar.d();
        }
        for (int i = 0; i < this.h; i++) {
            this.a.b(eVar.c[i]);
            long j = this.i;
            long[] jArr = eVar.b;
            this.i = j - jArr[i];
            jArr[i] = 0;
        }
        this.l++;
        this.j.a("REMOVE").writeByte(32).a(eVar.a).writeByte(10);
        this.k.remove(eVar.a);
        if (y()) {
            this.s.execute(this.t);
        }
        return true;
    }

    @Nullable
    public d b(String str) throws IOException {
        return a(str, -1L);
    }

    public synchronized f c(String str) throws IOException {
        w();
        D();
        f(str);
        e eVar = this.k.get(str);
        if (eVar != null && eVar.e) {
            f fVarA = eVar.a();
            if (fVarA == null) {
                return null;
            }
            this.l++;
            this.j.a("READ").writeByte(32).a(str).writeByte(10);
            if (y()) {
                this.s.execute(this.t);
            }
            return fVarA;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.n && !this.o) {
            for (e eVar : (e[]) this.k.values().toArray(new e[this.k.size()])) {
                d dVar = eVar.f;
                if (dVar != null) {
                    dVar.a();
                }
            }
            C();
            this.j.close();
            this.j = null;
            this.o = true;
            return;
        }
        this.o = true;
    }

    public synchronized boolean d(String str) throws IOException {
        w();
        D();
        f(str);
        e eVar = this.k.get(str);
        if (eVar == null) {
            return false;
        }
        boolean zA = a(eVar);
        if (zA && this.i <= this.g) {
            this.p = false;
        }
        return zA;
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.n) {
            D();
            C();
            this.j.flush();
        }
    }

    public synchronized void j(long j) {
        this.g = j;
        if (this.n) {
            this.s.execute(this.t);
        }
    }

    public void s() throws IOException {
        close();
        this.a.f(this.b);
    }

    public synchronized void t() throws IOException {
        w();
        for (e eVar : (e[]) this.k.values().toArray(new e[this.k.size()])) {
            a(eVar);
        }
        this.p = false;
    }

    public File u() {
        return this.b;
    }

    public synchronized long v() {
        return this.g;
    }

    public synchronized void w() throws IOException {
        if (!F && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.n) {
            return;
        }
        if (this.a.a(this.e)) {
            if (this.a.a(this.c)) {
                this.a.b(this.e);
            } else {
                this.a.a(this.e, this.c);
            }
        }
        if (this.a.a(this.c)) {
            try {
                G();
                F();
                this.n = true;
                return;
            } catch (IOException e2) {
                ma.f().a(5, "DiskLruCache " + this.b + " is corrupt: " + e2.getMessage() + ", removing", e2);
                try {
                    s();
                    this.o = false;
                    z();
                    this.n = true;
                } catch (Throwable th) {
                    this.o = false;
                    throw th;
                }
            }
        }
        z();
        this.n = true;
    }

    public synchronized boolean x() {
        return this.o;
    }

    public boolean y() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }

    public synchronized void z() throws IOException {
        cb cbVar = this.j;
        if (cbVar != null) {
            cbVar.close();
        }
        cb cbVarA = ob.a(this.a.e(this.d));
        try {
            cbVarA.a("libcore.io.DiskLruCache").writeByte(10);
            cbVarA.a("1").writeByte(10);
            cbVarA.a(this.f).writeByte(10);
            cbVarA.a(this.h).writeByte(10);
            cbVarA.writeByte(10);
            for (e eVar : this.k.values()) {
                if (eVar.f != null) {
                    cbVarA.a("DIRTY").writeByte(32);
                    cbVarA.a(eVar.a);
                } else {
                    cbVarA.a("CLEAN").writeByte(32);
                    cbVarA.a(eVar.a);
                    eVar.a(cbVarA);
                }
                cbVarA.writeByte(10);
            }
            if (cbVarA != null) {
                cbVarA.close();
            }
            if (this.a.a(this.c)) {
                this.a.a(this.c, this.e);
            }
            this.a.a(this.d, this.c);
            this.a.b(this.e);
            this.j = E();
            this.m = false;
            this.q = false;
        } catch (Throwable th) {
            if (cbVarA != null) {
                try {
                    cbVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
