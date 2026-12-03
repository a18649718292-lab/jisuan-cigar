package com.umeng.analytics.pro;

/* JADX INFO: compiled from: TMemoryInputTransport.java */
/* JADX INFO: loaded from: classes2.dex */
public final class dt extends du {
    private byte[] a;
    private int b;
    private int c;

    @Override // com.umeng.analytics.pro.du
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.du
    public void b() throws dv {
    }

    @Override // com.umeng.analytics.pro.du
    public void c() {
    }

    public dt() {
    }

    public dt(byte[] bArr) {
        a(bArr);
    }

    public dt(byte[] bArr, int i, int i2) {
        c(bArr, i, i2);
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    public void c(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i + i2;
    }

    public void e() {
        this.a = null;
    }

    @Override // com.umeng.analytics.pro.du
    public int a(byte[] bArr, int i, int i2) throws dv {
        int iH = h();
        if (i2 > iH) {
            i2 = iH;
        }
        if (i2 > 0) {
            System.arraycopy(this.a, this.b, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.umeng.analytics.pro.du
    public void b(byte[] bArr, int i, int i2) throws dv {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.analytics.pro.du
    public byte[] f() {
        return this.a;
    }

    @Override // com.umeng.analytics.pro.du
    public int g() {
        return this.b;
    }

    @Override // com.umeng.analytics.pro.du
    public int h() {
        return this.c - this.b;
    }

    @Override // com.umeng.analytics.pro.du
    public void a(int i) {
        this.b += i;
    }
}
