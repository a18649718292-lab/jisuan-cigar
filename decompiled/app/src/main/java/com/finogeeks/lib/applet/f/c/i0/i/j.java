package com.finogeeks.lib.applet.f.c.i0.i;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;

/* JADX INFO: compiled from: Http2Writer.java */
/* JADX INFO: loaded from: classes.dex */
final class j implements Closeable {
    private static final Logger h = Logger.getLogger(e.class.getName());
    private final com.finogeeks.lib.applet.f.d.d b;
    private final boolean c;
    private final com.finogeeks.lib.applet.f.d.c d;
    private int e;
    private boolean f;
    final d.b g;

    j(com.finogeeks.lib.applet.f.d.d dVar, boolean z) {
        this.b = dVar;
        this.c = z;
        com.finogeeks.lib.applet.f.d.c cVar = new com.finogeeks.lib.applet.f.d.c();
        this.d = cVar;
        this.g = new d.b(cVar);
        this.e = 16384;
    }

    public synchronized void a() {
        if (this.f) {
            throw new IOException("closed");
        }
        if (this.c) {
            Logger logger = h;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(com.finogeeks.lib.applet.f.c.i0.c.a(">> CONNECTION %s", e.a.b()));
            }
            this.b.write(e.a.g());
            this.b.flush();
        }
    }

    public int b() {
        return this.e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f = true;
        this.b.close();
    }

    public synchronized void flush() {
        if (this.f) {
            throw new IOException("closed");
        }
        this.b.flush();
    }

    public synchronized void b(m mVar) {
        int i;
        if (this.f) {
            throw new IOException("closed");
        }
        int i2 = 0;
        a(0, mVar.d() * 6, (byte) 4, (byte) 0);
        while (i2 < 10) {
            if (mVar.d(i2)) {
                if (i2 == 4) {
                    i = 3;
                } else {
                    i = i2 == 7 ? 4 : i2;
                }
                this.b.writeShort(i);
                this.b.writeInt(mVar.a(i2));
            }
            i2++;
        }
        this.b.flush();
    }

    public synchronized void a(m mVar) {
        if (!this.f) {
            this.e = mVar.c(this.e);
            if (mVar.b() != -1) {
                this.g.a(mVar.b());
            }
            a(0, 0, (byte) 4, (byte) 1);
            this.b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    private void b(int i, long j) {
        while (j > 0) {
            int iMin = (int) Math.min(this.e, j);
            long j2 = iMin;
            j -= j2;
            a(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.b.b(this.d, j2);
        }
    }

    public synchronized void a(int i, int i2, List<c> list) {
        if (!this.f) {
            this.g.a(list);
            long jV = this.d.v();
            int iMin = (int) Math.min(this.e - 4, jV);
            long j = iMin;
            a(i, iMin + 4, (byte) 5, jV == j ? (byte) 4 : (byte) 0);
            this.b.writeInt(i2 & Integer.MAX_VALUE);
            this.b.b(this.d, j);
            if (jV > j) {
                b(i, jV - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(boolean z, int i, int i2, List<c> list) {
        if (!this.f) {
            a(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, b bVar) {
        if (!this.f) {
            if (bVar.b != -1) {
                a(i, 4, (byte) 3, (byte) 0);
                this.b.writeInt(bVar.b);
                this.b.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(boolean z, int i, com.finogeeks.lib.applet.f.d.c cVar, int i2) {
        if (!this.f) {
            a(i, z ? (byte) 1 : (byte) 0, cVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    void a(int i, byte b, com.finogeeks.lib.applet.f.d.c cVar, int i2) {
        a(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.b.b(cVar, i2);
        }
    }

    public synchronized void a(boolean z, int i, int i2) {
        if (!this.f) {
            a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.b.writeInt(i);
            this.b.writeInt(i2);
            this.b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, b bVar, byte[] bArr) {
        if (!this.f) {
            if (bVar.b != -1) {
                a(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.b.writeInt(i);
                this.b.writeInt(bVar.b);
                if (bArr.length > 0) {
                    this.b.write(bArr);
                }
                this.b.flush();
            } else {
                e.a("errorCode.httpCode == -1", new Object[0]);
                throw null;
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, long j) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (j != 0 && j <= 2147483647L) {
            a(i, 4, (byte) 8, (byte) 0);
            this.b.writeInt((int) j);
            this.b.flush();
        } else {
            e.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            throw null;
        }
    }

    public void a(int i, int i2, byte b, byte b2) {
        Logger logger = h;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.a(false, i, i2, b, b2));
        }
        int i3 = this.e;
        if (i2 > i3) {
            e.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            e.a("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
        a(this.b, i2);
        this.b.writeByte(b & UByte.MAX_VALUE);
        this.b.writeByte(b2 & UByte.MAX_VALUE);
        this.b.writeInt(i & Integer.MAX_VALUE);
    }

    private static void a(com.finogeeks.lib.applet.f.d.d dVar, int i) {
        dVar.writeByte((i >>> 16) & 255);
        dVar.writeByte((i >>> 8) & 255);
        dVar.writeByte(i & 255);
    }

    void a(boolean z, int i, List<c> list) throws IOException {
        if (!this.f) {
            this.g.a(list);
            long jV = this.d.v();
            int iMin = (int) Math.min(this.e, jV);
            long j = iMin;
            byte b = jV == j ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            a(i, iMin, (byte) 1, b);
            this.b.b(this.d, j);
            if (jV > j) {
                b(i, jV - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
