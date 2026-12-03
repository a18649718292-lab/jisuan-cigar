package com.huawei.hms.network.embedded;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public final class p8 {
    public static final int k = 1;
    public static final int l = 2;
    public static final eb m = eb.d("OkHttp cache v1\n");
    public static final eb n = eb.d("OkHttp DIRTY :(\n");
    public static final long o = 32;
    public RandomAccessFile a;
    public Thread b;
    public zb c;
    public long e;
    public boolean f;
    public final eb g;
    public final long i;
    public int j;
    public final bb d = new bb();
    public final bb h = new bb();

    public class a implements zb {
        public final ac a = new ac();
        public o8 b;
        public long c;

        public a() {
            this.b = new o8(p8.this.a.getChannel());
        }

        @Override // com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
        public void close() throws IOException {
            if (this.b == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.b = null;
            synchronized (p8.this) {
                p8.this.j--;
                if (p8.this.j == 0) {
                    RandomAccessFile randomAccessFile2 = p8.this.a;
                    p8.this.a = null;
                    randomAccessFile = randomAccessFile2;
                }
            }
            if (randomAccessFile != null) {
                f8.a(randomAccessFile);
            }
        }

        @Override // com.huawei.hms.network.embedded.zb
        public long read(bb bbVar, long j) throws IOException {
            long j2;
            char c;
            if (this.b == null) {
                throw new IllegalStateException("closed");
            }
            synchronized (p8.this) {
                while (true) {
                    long j3 = this.c;
                    j2 = p8.this.e;
                    if (j3 != j2) {
                        long jB = j2 - p8.this.h.B();
                        long j4 = this.c;
                        if (j4 < jB) {
                            c = 2;
                            break;
                        }
                        long jMin = Math.min(j, j2 - j4);
                        p8.this.h.a(bbVar, this.c - jB, jMin);
                        this.c += jMin;
                        return jMin;
                    }
                    if (!p8.this.f) {
                        if (p8.this.b == null) {
                            p8.this.b = Thread.currentThread();
                            c = 1;
                            break;
                        }
                        this.a.a(p8.this);
                    } else {
                        return -1L;
                    }
                }
                if (c == 2) {
                    long jMin2 = Math.min(j, j2 - this.c);
                    this.b.a(this.c + 32, bbVar, jMin2);
                    this.c += jMin2;
                    return jMin2;
                }
                try {
                    long j5 = p8.this.c.read(p8.this.d, p8.this.i);
                    if (j5 == -1) {
                        p8.this.a(j2);
                        synchronized (p8.this) {
                            p8.this.b = null;
                            p8.this.notifyAll();
                        }
                        return -1L;
                    }
                    long jMin3 = Math.min(j5, j);
                    p8.this.d.a(bbVar, 0L, jMin3);
                    this.c += jMin3;
                    this.b.b(j2 + 32, p8.this.d.m236clone(), j5);
                    synchronized (p8.this) {
                        p8.this.h.write(p8.this.d, j5);
                        if (p8.this.h.B() > p8.this.i) {
                            p8.this.h.skip(p8.this.h.B() - p8.this.i);
                        }
                        p8.this.e += j5;
                    }
                    synchronized (p8.this) {
                        p8.this.b = null;
                        p8.this.notifyAll();
                    }
                    return jMin3;
                } catch (Throwable th) {
                    synchronized (p8.this) {
                        p8.this.b = null;
                        p8.this.notifyAll();
                        throw th;
                    }
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.zb, com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return this.a;
        }
    }

    public p8(RandomAccessFile randomAccessFile, zb zbVar, long j, eb ebVar, long j2) {
        this.a = randomAccessFile;
        this.c = zbVar;
        this.f = zbVar == null;
        this.e = j;
        this.g = ebVar;
        this.i = j2;
    }

    public static p8 a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        o8 o8Var = new o8(randomAccessFile.getChannel());
        bb bbVar = new bb();
        o8Var.a(0L, bbVar, 32L);
        eb ebVar = m;
        if (!bbVar.d(ebVar.j()).equals(ebVar)) {
            throw new IOException("unreadable cache file");
        }
        long j = bbVar.readLong();
        long j2 = bbVar.readLong();
        bb bbVar2 = new bb();
        o8Var.a(j + 32, bbVar2, j2);
        return new p8(randomAccessFile, null, j, bbVar2.r(), 0L);
    }

    public static p8 a(File file, zb zbVar, eb ebVar, long j) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        p8 p8Var = new p8(randomAccessFile, zbVar, 0L, ebVar, j);
        randomAccessFile.setLength(0L);
        p8Var.a(n, -1L, -1L);
        return p8Var;
    }

    private void a(eb ebVar, long j, long j2) throws IOException {
        bb bbVar = new bb();
        bbVar.a(ebVar);
        bbVar.writeLong(j);
        bbVar.writeLong(j2);
        if (bbVar.B() != 32) {
            throw new IllegalArgumentException();
        }
        new o8(this.a.getChannel()).b(0L, bbVar, 32L);
    }

    private void b(long j) throws IOException {
        bb bbVar = new bb();
        bbVar.a(this.g);
        new o8(this.a.getChannel()).b(32 + j, bbVar, this.g.j());
    }

    public void a(long j) throws IOException {
        b(j);
        this.a.getChannel().force(false);
        a(m, j, this.g.j());
        this.a.getChannel().force(false);
        synchronized (this) {
            this.f = true;
        }
        f8.a(this.c);
        this.c = null;
    }

    public boolean a() {
        return this.a == null;
    }

    public eb b() {
        return this.g;
    }

    public zb c() {
        synchronized (this) {
            if (this.a == null) {
                return null;
            }
            this.j++;
            return new a();
        }
    }
}
