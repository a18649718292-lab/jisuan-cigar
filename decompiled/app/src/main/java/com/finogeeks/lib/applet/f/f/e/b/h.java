package com.finogeeks.lib.applet.f.f.e.b;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: SplitOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends OutputStream implements g {
    private RandomAccessFile b;
    private long c;
    private File d;
    private int e;
    private long f;
    private com.finogeeks.lib.applet.f.f.i.e g;

    public h(File file) {
        this(file, -1L);
    }

    private boolean a(byte[] bArr) {
        int iA = this.g.a(bArr);
        for (com.finogeeks.lib.applet.f.f.d.c cVar : com.finogeeks.lib.applet.f.f.d.c.values()) {
            if (cVar != com.finogeeks.lib.applet.f.f.d.c.SPLIT_ZIP && cVar.a() == iA) {
                return true;
            }
        }
        return false;
    }

    private boolean d(int i) {
        long j = this.c;
        return j < 65536 || this.f + ((long) i) <= j;
    }

    private void e() throws IOException {
        String str;
        String strB = com.finogeeks.lib.applet.f.f.i.c.b(this.d.getName());
        String absolutePath = this.d.getAbsolutePath();
        if (this.d.getParent() == null) {
            str = "";
        } else {
            str = this.d.getParent() + System.getProperty("file.separator");
        }
        String str2 = ".z0" + (this.e + 1);
        if (this.e >= 9) {
            str2 = ".z" + (this.e + 1);
        }
        File file = new File(str + strB + str2);
        this.b.close();
        if (file.exists()) {
            throw new IOException("split file: " + file.getName() + " already exists in the current directory, cannot rename this file");
        }
        if (!this.d.renameTo(file)) {
            throw new IOException("cannot rename newly created split file");
        }
        this.d = new File(absolutePath);
        this.b = new RandomAccessFile(this.d, com.finogeeks.lib.applet.f.f.f.r.f.WRITE.a());
        this.e++;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.g
    public long b() {
        return this.b.getFilePointer();
    }

    public int c(int i) {
        return this.b.skipBytes(i);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    public h(File file, long j) throws com.finogeeks.lib.applet.f.f.c.a {
        this.g = new com.finogeeks.lib.applet.f.f.i.e();
        if (j >= 0 && j < 65536) {
            throw new com.finogeeks.lib.applet.f.f.c.a("split length less than minimum allowed split length of 65536 Bytes");
        }
        this.b = new RandomAccessFile(file, com.finogeeks.lib.applet.f.f.f.r.f.WRITE.a());
        this.c = j;
        this.d = file;
        this.e = 0;
        this.f = 0L;
    }

    public long c() {
        return this.c;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public boolean d() {
        return this.c != -1;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i2 <= 0) {
            return;
        }
        long j = this.c;
        if (j == -1) {
            this.b.write(bArr, i, i2);
            this.f += (long) i2;
            return;
        }
        long j2 = this.f;
        if (j2 >= j) {
            e();
            this.b.write(bArr, i, i2);
            this.f = i2;
            return;
        }
        long j3 = i2;
        if (j2 + j3 > j) {
            if (a(bArr)) {
                e();
                this.b.write(bArr, i, i2);
                this.f = j3;
                return;
            } else {
                this.b.write(bArr, i, (int) (this.c - this.f));
                e();
                RandomAccessFile randomAccessFile = this.b;
                long j4 = this.c - this.f;
                randomAccessFile.write(bArr, i + ((int) j4), (int) (j3 - j4));
                this.f = j3 - (this.c - this.f);
                return;
            }
        }
        this.b.write(bArr, i, i2);
        this.f += j3;
    }

    public boolean a(int i) throws com.finogeeks.lib.applet.f.f.c.a {
        if (i >= 0) {
            if (d(i)) {
                return false;
            }
            try {
                e();
                this.f = 0L;
                return true;
            } catch (IOException e) {
                throw new com.finogeeks.lib.applet.f.f.c.a(e);
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("negative buffersize for checkBufferSizeAndStartNextSplitFile");
    }

    public void a(long j) throws IOException {
        this.b.seek(j);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.b.g
    public int a() {
        return this.e;
    }
}
