package com.finogeeks.lib.applet.p004e.j;

import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: CompositeInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream {
    private final InputStream[] b;
    private int c;

    public b(InputStream[] inputStreamArr) {
        if (inputStreamArr == null || inputStreamArr.length < 2) {
            throw new IllegalArgumentException("Streams must be non-null and have more than 1 entry");
        }
        this.b = inputStreamArr;
        this.c = 0;
    }

    private void a(int i) {
        IOException iOException = null;
        int i2 = 0;
        while (true) {
            InputStream[] inputStreamArr = this.b;
            if (i2 >= inputStreamArr.length) {
                return;
            }
            try {
                inputStreamArr[i2].close();
            } catch (IOException e) {
                e = e;
                if (i2 != i && iOException != null) {
                    e = iOException;
                }
                if (iOException != null && iOException != e) {
                    FLog.w("CompositeInputStream", "Suppressing exception", iOException);
                }
                iOException = e;
            }
            i2++;
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.b[this.c].available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a(this.c);
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        int i = read(new byte[(int) j]);
        if (i >= 0) {
            return i;
        }
        return -1L;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        do {
            i3 = this.b[this.c].read(bArr, i, i2);
            if (i3 != -1) {
                break;
            }
        } while (a());
        return i3;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i;
        do {
            i = this.b[this.c].read();
            if (i != -1) {
                break;
            }
        } while (a());
        return i;
    }

    private boolean a() {
        int i = this.c + 1;
        if (i >= this.b.length) {
            return false;
        }
        this.c = i;
        return true;
    }
}
