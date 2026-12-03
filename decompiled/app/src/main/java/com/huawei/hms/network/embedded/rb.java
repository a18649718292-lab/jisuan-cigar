package com.huawei.hms.network.embedded;

import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class rb {
    public final long a;
    public boolean c;
    public boolean d;

    @Nullable
    public yb g;
    public final bb b = new bb();
    public final yb e = new a();
    public final zb f = new b();

    public final class a implements yb {
        public final sb a = new sb();

        public a() {
        }

        @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            yb ybVar;
            synchronized (rb.this.b) {
                if (rb.this.c) {
                    return;
                }
                if (rb.this.g != null) {
                    ybVar = rb.this.g;
                } else {
                    if (rb.this.d && rb.this.b.B() > 0) {
                        throw new IOException("source is closed");
                    }
                    rb.this.c = true;
                    rb.this.b.notifyAll();
                    ybVar = null;
                }
                if (ybVar != null) {
                    this.a.a(ybVar.timeout());
                    try {
                        ybVar.close();
                    } finally {
                        this.a.f();
                    }
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
        public void flush() throws IOException {
            yb ybVar;
            synchronized (rb.this.b) {
                if (rb.this.c) {
                    throw new IllegalStateException("closed");
                }
                if (rb.this.g != null) {
                    ybVar = rb.this.g;
                } else {
                    if (rb.this.d && rb.this.b.B() > 0) {
                        throw new IOException("source is closed");
                    }
                    ybVar = null;
                }
            }
            if (ybVar != null) {
                this.a.a(ybVar.timeout());
                try {
                    ybVar.flush();
                } finally {
                    this.a.f();
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return this.a;
        }

        @Override // com.huawei.hms.network.embedded.yb
        public void write(bb bbVar, long j) throws IOException {
            yb ybVar;
            synchronized (rb.this.b) {
                if (!rb.this.c) {
                    while (true) {
                        if (j <= 0) {
                            ybVar = null;
                            break;
                        }
                        if (rb.this.g != null) {
                            ybVar = rb.this.g;
                            break;
                        }
                        if (rb.this.d) {
                            throw new IOException("source is closed");
                        }
                        long jB = rb.this.a - rb.this.b.B();
                        if (jB == 0) {
                            this.a.a(rb.this.b);
                        } else {
                            long jMin = Math.min(jB, j);
                            rb.this.b.write(bbVar, jMin);
                            j -= jMin;
                            rb.this.b.notifyAll();
                        }
                    }
                } else {
                    throw new IllegalStateException("closed");
                }
            }
            if (ybVar != null) {
                this.a.a(ybVar.timeout());
                try {
                    ybVar.write(bbVar, j);
                } finally {
                    this.a.f();
                }
            }
        }
    }

    public final class b implements zb {
        public final ac a = new ac();

        public b() {
        }

        @Override // com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
        public void close() throws IOException {
            synchronized (rb.this.b) {
                rb.this.d = true;
                rb.this.b.notifyAll();
            }
        }

        @Override // com.huawei.hms.network.embedded.zb
        public long read(bb bbVar, long j) throws IOException {
            synchronized (rb.this.b) {
                if (rb.this.d) {
                    throw new IllegalStateException("closed");
                }
                while (rb.this.b.B() == 0) {
                    if (rb.this.c) {
                        return -1L;
                    }
                    this.a.a(rb.this.b);
                }
                long j2 = rb.this.b.read(bbVar, j);
                rb.this.b.notifyAll();
                return j2;
            }
        }

        @Override // com.huawei.hms.network.embedded.zb, com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return this.a;
        }
    }

    public rb(long j) {
        if (j >= 1) {
            this.a = j;
        } else {
            throw new IllegalArgumentException("maxBufferSize < 1: " + j);
        }
    }

    public final yb a() {
        return this.e;
    }

    public void a(yb ybVar) throws IOException {
        boolean z;
        bb bbVar;
        while (true) {
            synchronized (this.b) {
                if (this.g != null) {
                    throw new IllegalStateException("sink already folded");
                }
                if (this.b.i()) {
                    this.d = true;
                    this.g = ybVar;
                    return;
                } else {
                    z = this.c;
                    bbVar = new bb();
                    bb bbVar2 = this.b;
                    bbVar.write(bbVar2, bbVar2.b);
                    this.b.notifyAll();
                }
            }
            try {
                ybVar.write(bbVar, bbVar.b);
                if (z) {
                    ybVar.close();
                } else {
                    ybVar.flush();
                }
            } catch (Throwable th) {
                synchronized (this.b) {
                    this.d = true;
                    this.b.notifyAll();
                    throw th;
                }
            }
        }
    }

    public final zb b() {
        return this.f;
    }
}
