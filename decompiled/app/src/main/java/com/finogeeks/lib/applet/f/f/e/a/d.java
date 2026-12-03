package com.finogeeks.lib.applet.f.f.e.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: InflaterInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends c {
    private Inflater d;
    private byte[] e;
    private byte[] f;
    private int g;

    public d(b bVar) {
        super(bVar);
        this.f = new byte[1];
        this.d = new Inflater(true);
        this.e = new byte[4096];
    }

    private void b() throws EOFException {
        byte[] bArr = this.e;
        int i = super.read(bArr, 0, bArr.length);
        this.g = i;
        if (i == -1) {
            throw new EOFException("Unexpected end of input stream");
        }
        this.d.setInput(this.e, 0, i);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.c
    public void a(InputStream inputStream) {
        Inflater inflater = this.d;
        if (inflater != null) {
            inflater.end();
            this.d = null;
        }
        super.a(inputStream);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.c, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Inflater inflater = this.d;
        if (inflater != null) {
            inflater.end();
        }
        super.close();
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.c, java.io.InputStream
    public int read() {
        if (read(this.f) == -1) {
            return -1;
        }
        return this.f[0];
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.c
    public void a(PushbackInputStream pushbackInputStream) throws IOException {
        int remaining = this.d.getRemaining();
        if (remaining > 0) {
            pushbackInputStream.unread(a(), this.g - remaining, remaining);
        }
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.c, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.c, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        while (true) {
            try {
                int iInflate = this.d.inflate(bArr, i, i2);
                if (iInflate != 0) {
                    return iInflate;
                }
                if (!this.d.finished() && !this.d.needsDictionary()) {
                    if (this.d.needsInput()) {
                        b();
                    }
                }
                return -1;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
    }
}
