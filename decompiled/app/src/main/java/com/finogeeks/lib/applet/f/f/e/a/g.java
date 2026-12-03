package com.finogeeks.lib.applet.f.f.e.a;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.UByte;

/* JADX INFO: compiled from: NumberedSplitRandomAccessFile.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends RandomAccessFile {
    private long b;
    private File[] c;
    private RandomAccessFile d;
    private byte[] e;
    private int f;
    private String g;

    public g(File file, String str, File[] fileArr) throws IOException {
        super(file, str);
        this.e = new byte[1];
        this.f = 0;
        super.close();
        if (com.finogeeks.lib.applet.f.f.f.r.f.WRITE.a().equals(str)) {
            throw new IllegalArgumentException("write mode is not allowed for NumberedSplitRandomAccessFile");
        }
        a(fileArr);
        this.d = new RandomAccessFile(file, str);
        this.c = fileArr;
        this.b = file.length();
        this.g = str;
    }

    public void a(long j) throws IOException {
        this.d.seek(j);
    }

    @Override // java.io.RandomAccessFile
    public long getFilePointer() {
        return this.d.getFilePointer();
    }

    @Override // java.io.RandomAccessFile
    public long length() {
        return this.d.length();
    }

    @Override // java.io.RandomAccessFile
    public int read() {
        if (read(this.e) == -1) {
            return -1;
        }
        return this.e[0] & UByte.MAX_VALUE;
    }

    @Override // java.io.RandomAccessFile
    public void seek(long j) throws IOException {
        int i = (int) (j / this.b);
        if (i != this.f) {
            a(i);
        }
        this.d.seek(j - (((long) i) * this.b));
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(int i) {
        throw new UnsupportedOperationException();
    }

    public void a() throws IOException {
        a(this.c.length - 1);
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        throw null;
    }

    private void a(int i) throws IOException {
        if (this.f == i) {
            return;
        }
        if (i <= this.c.length - 1) {
            RandomAccessFile randomAccessFile = this.d;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.d = new RandomAccessFile(this.c[i], this.g);
            this.f = i;
            return;
        }
        throw new IOException("split counter greater than number of split files");
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d.read(bArr, i, i2);
        if (i3 != -1) {
            return i3;
        }
        int i4 = this.f;
        if (i4 == this.c.length - 1) {
            return -1;
        }
        a(i4 + 1);
        return read(bArr, i, i2);
    }

    private void a(File[] fileArr) throws IOException {
        int i = 1;
        for (File file : fileArr) {
            String strE = com.finogeeks.lib.applet.f.f.i.c.e(file);
            try {
                if (i != Integer.parseInt(strE)) {
                    throw new IOException("Split file number " + i + " does not exist");
                }
                i++;
            } catch (NumberFormatException unused) {
                throw new IOException("Split file extension not in expected format. Found: " + strE + " expected of format: .001, .002, etc");
            }
        }
    }
}
