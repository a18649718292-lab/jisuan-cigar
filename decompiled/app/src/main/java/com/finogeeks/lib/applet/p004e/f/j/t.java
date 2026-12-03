package com.finogeeks.lib.applet.p004e.f.j;

import com.finogeeks.lib.applet.debugger.inspector.protocol.module.Console;
import com.finogeeks.lib.applet.p004e.f.h.a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: ResponseHandlingInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class t extends FilterInputStream {
    private final String b;
    private final OutputStream c;

    @Nullable
    private final f d;
    private final a e;
    private final s f;
    private boolean g;
    private boolean h;

    @Nullable
    private byte[] i;
    private long j;

    public t(InputStream inputStream, String str, OutputStream outputStream, @Nullable f fVar, a aVar, s sVar) {
        super(inputStream);
        this.j = 0L;
        this.b = str;
        this.c = outputStream;
        this.d = fVar;
        this.e = aVar;
        this.f = sVar;
        this.g = false;
    }

    private synchronized int a(int i) {
        if (i == -1) {
            a();
            this.f.a();
            this.h = true;
        }
        return i;
    }

    @Nonnull
    private byte[] b() {
        if (this.i == null) {
            this.i = new byte[1024];
        }
        return this.i;
    }

    private void c() {
        f fVar = this.d;
        if (fVar != null) {
            long jA = fVar.a();
            this.f.b((int) (jA - this.j));
            this.j = jA;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j;
        try {
            if (!this.h) {
                byte[] bArr = new byte[1024];
                j = 0;
                while (true) {
                    int i = read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        j += (long) i;
                    }
                }
            } else {
                j = 0;
            }
            if (j > 0) {
                com.finogeeks.lib.applet.p004e.f.g.a.a(this.e, Console.d.ERROR, Console.e.NETWORK, "There were " + String.valueOf(j) + " bytes that were not consumed while processing request " + this.b);
            }
        } finally {
            super.close();
            a();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        try {
            int iA = a(((FilterInputStream) this).in.read());
            if (iA != -1) {
                this.f.a(1);
                c(iA);
            }
            return iA;
        } catch (IOException e) {
            throw a(e);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException("Mark not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        long j2;
        byte[] bArrB = b();
        j2 = 0;
        while (j2 < j) {
            int i = read(bArrB, 0, (int) Math.min(bArrB.length, j - j2));
            if (i == -1) {
                break;
            }
            j2 += (long) i;
        }
        return j2;
    }

    private synchronized void a() {
        if (!this.g) {
            try {
                try {
                    this.c.close();
                    c();
                } catch (IOException e) {
                    com.finogeeks.lib.applet.p004e.f.g.a.a(this.e, Console.d.ERROR, Console.e.NETWORK, "Could not close the output stream" + e);
                }
                this.g = true;
            } catch (Throwable th) {
                this.g = true;
                throw th;
            }
        }
    }

    private void b(IOException iOException) {
        com.finogeeks.lib.applet.p004e.f.g.a.a(this.e, Console.d.ERROR, Console.e.NETWORK, "Could not write response body to the stream " + iOException);
        a();
    }

    private synchronized void c(int i) {
        try {
            if (this.g) {
                return;
            }
            try {
                this.c.write(i);
                c();
            } catch (IOException e) {
                b(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int iA = a(((FilterInputStream) this).in.read(bArr, i, i2));
            if (iA != -1) {
                this.f.a(iA);
                a(bArr, i, iA);
            }
            return iA;
        } catch (IOException e) {
            throw a(e);
        }
    }

    private IOException a(IOException iOException) {
        this.f.a(iOException);
        return iOException;
    }

    private synchronized void a(byte[] bArr, int i, int i2) {
        try {
            if (this.g) {
                return;
            }
            try {
                this.c.write(bArr, i, i2);
                c();
            } catch (IOException e) {
                b(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
