package com.finogeeks.lib.applet.f.d;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: GzipSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements u {
    private final e c;
    private final Inflater d;
    private final m e;
    private int b = 0;
    private final CRC32 f = new CRC32();

    public l(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.d = inflater;
        e eVarA = n.a(uVar);
        this.c = eVarA;
        this.e = new m(eVarA, inflater);
    }

    private void a() throws IOException {
        this.c.h(10L);
        byte bA = this.c.f().a(3L);
        boolean z = ((bA >> 1) & 1) == 1;
        if (z) {
            a(this.c.f(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.c.readShort());
        this.c.skip(8L);
        if (((bA >> 2) & 1) == 1) {
            this.c.h(2L);
            if (z) {
                a(this.c.f(), 0L, 2L);
            }
            long jN = this.c.f().n();
            this.c.h(jN);
            if (z) {
                a(this.c.f(), 0L, jN);
            }
            this.c.skip(jN);
        }
        if (((bA >> 3) & 1) == 1) {
            long jA = this.c.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.c.f(), 0L, jA + 1);
            }
            this.c.skip(jA + 1);
        }
        if (((bA >> 4) & 1) == 1) {
            long jA2 = this.c.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.c.f(), 0L, jA2 + 1);
            }
            this.c.skip(jA2 + 1);
        }
        if (z) {
            a("FHCRC", this.c.n(), (short) this.f.getValue());
            this.f.reset();
        }
    }

    private void b() throws IOException {
        a("CRC", this.c.l(), (int) this.f.getValue());
        a("ISIZE", this.c.l(), (int) this.d.getBytesWritten());
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public long c(c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.b == 0) {
            a();
            this.b = 1;
        }
        if (this.b == 1) {
            long j2 = cVar.c;
            long jC = this.e.c(cVar, j);
            if (jC != -1) {
                a(cVar, j2, jC);
                return jC;
            }
            this.b = 2;
        }
        if (this.b == 2) {
            b();
            this.b = 3;
            if (!this.c.m()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.e.close();
    }

    @Override // com.finogeeks.lib.applet.f.d.u
    public v g() {
        return this.c.g();
    }

    private void a(c cVar, long j, long j2) {
        q qVar = cVar.b;
        while (true) {
            long j3 = qVar.c - qVar.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            qVar = qVar.f;
        }
        while (j2 > 0) {
            int i = (int) (((long) qVar.b) + j);
            int iMin = (int) Math.min(qVar.c - i, j2);
            this.f.update(qVar.a, i, iMin);
            j2 -= (long) iMin;
            qVar = qVar.f;
            j = 0;
        }
    }

    private void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
