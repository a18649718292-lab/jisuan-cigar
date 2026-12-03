package com.finogeeks.lib.applet.p004e.j;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: LeakyBufferedInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends BufferedInputStream {
    private boolean b;
    private boolean c;

    public d(InputStream inputStream, int i) {
        super(inputStream, i);
    }

    private byte[] b() {
        int i = ((BufferedInputStream) this).count - ((BufferedInputStream) this).pos;
        byte[] bArr = new byte[i];
        System.arraycopy(((BufferedInputStream) this).buf, ((BufferedInputStream) this).pos, bArr, 0, i);
        ((BufferedInputStream) this).pos = 0;
        ((BufferedInputStream) this).count = 0;
        return bArr;
    }

    private void c() {
        if (this.b) {
            throw new IllegalStateException();
        }
    }

    private void d() {
        if (this.c) {
            throw new IllegalStateException();
        }
    }

    public synchronized InputStream a() {
        c();
        d();
        this.b = true;
        return new b(new InputStream[]{new ByteArrayInputStream(b()), ((BufferedInputStream) this).in});
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        c();
        this.c = true;
        super.mark(i);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        c();
        this.c = false;
        super.reset();
    }
}
