package com.dothantech.data;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import com.dothantech.b.s;
import com.dothantech.common.aa;
import com.dothantech.common.u;
import com.dothantech.common.w;
import com.dothantech.printer.IDzPrinter;
import com.dothantech.printer.IDzPrinter2;
import com.dothantech.printer.ab;
import com.huawei.hms.network.ai.z;
import com.huawei.hms.network.okhttp.PublicSuffixDatabase;
import kotlin.UByte;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: BitmapPackage.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final w a = w.a("DzPrinter.BitmapPackage");
    private static boolean n = s.a(ab.a.n, true);
    private int A;
    private int B;
    private byte[] C;
    private int D;
    private int[] E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private int J;
    private int K;
    private f L;
    private g M;
    private g N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;
    private int X;
    private int Y;
    private int Z;
    private int aa;
    private int ab;
    private int ac;
    private int ad;
    private int ae;
    protected i.a b;
    protected int c;
    protected int d;
    protected int e;
    protected int f;
    protected byte[] g;
    protected int h;
    protected int i;
    protected int j;
    protected int k;
    protected int l;
    protected boolean m;
    private boolean o;
    private boolean p;
    private C0009a q;
    private com.dothantech.b.b.a r;
    private IDzPrinter2.PrinterParam s;
    private int t;
    private short u;
    private int v;
    private int w;
    private int x;
    private com.dothantech.common.i.a y;
    private int z;

    public a(com.dothantech.b.b.a aVar, IDzPrinter2.PrinterParam printerParam) {
        boolean zC = com.dothantech.data.f.c();
        this.o = zC;
        this.p = n && zC;
        this.c = 48;
        this.x = 0;
        this.y = com.dothantech.common.i.a.Normal;
        this.z = 0;
        this.A = 0;
        this.d = 192;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.F = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.aa = 0;
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        this.ae = 0;
        this.r = aVar;
        this.s = printerParam;
        this.u = (short) 0;
        this.t = printerParam.softwareFlags;
        this.v = printerParam.printerDPI;
        this.w = printerParam.printerWidth;
        this.e = b.a;
    }

    /* JADX INFO: renamed from: com.dothantech.data.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapPackage.java */
    public class C0009a implements aa {
        private Bitmap a;
        private boolean b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private i.a i;
        private i.b j;
        private int k;
        private int l;
        private int m;

        @Override // com.dothantech.common.aa
        public final boolean a() {
            return this.j == null && e();
        }

        @Override // com.dothantech.common.aa
        public final boolean b() {
            return this.j == this.i.a();
        }

        @Override // com.dothantech.common.aa
        public final boolean c() {
            i.b bVarA = this.i.a();
            this.j = bVarA;
            return bVarA != null;
        }

        @Override // com.dothantech.common.aa
        public final int d() {
            if (this.j != null || (a(false) && this.j != null)) {
                return this.j.a();
            }
            return 0;
        }

        @Override // com.dothantech.common.aa
        public final i a(int i) {
            if ((this.j == null && (!a(false) || this.j == null)) || this.j.a() > i) {
                return null;
            }
            if (this.j.c() == null || this.j.a() + this.j.c().a() > i) {
                i.b bVar = this.j;
                this.j = bVar.c();
                return bVar;
            }
            i iVar = new i(i);
            while (true) {
                i.b bVar2 = this.j;
                if (bVar2 == null || !iVar.a(bVar2.a, this.j.a())) {
                    return iVar;
                }
                this.j = this.j.c();
            }
        }

        C0009a(Bitmap bitmap, boolean z, int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = bitmap;
            this.b = z;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            i.a aVar = a.this.b;
            this.i = aVar;
            this.j = aVar.a();
        }

        final boolean a(boolean z) {
            if (e()) {
                return false;
            }
            if (a.a.b()) {
                a.a.c(String.format("BitmapBandPackage.printBand() start. currentRow = %d", Integer.valueOf(this.d)));
            }
            a.this.h = 0;
            a.this.i = 0;
            a.this.j = 0;
            a.this.k = 0;
            a.this.l = 0;
            a.this.g = null;
            a.this.b = new i.a();
            int i = (DurationKt.NANOS_IN_MILLIS / (z ? this.e : this.e * 3)) + 1;
            int i2 = this.d;
            int i3 = i2 + i;
            int i4 = this.f;
            if (i3 > i4) {
                i = i4 - i2;
            }
            boolean z2 = i2 + i >= i4;
            int i5 = this.e;
            int[] iArr = new int[i5 * i];
            this.a.getPixels(iArr, 0, i5, 0, i2, i5, i);
            if (a.a.b()) {
                a.a.c(String.format("BitmapBandPackage.printBand() after printBitmap.getPixels()", new Object[0]));
            }
            for (int i6 = 0; i6 < i; i6++) {
                byte[] bArr = new byte[a.this.c];
                int i7 = (this.e * i6) + this.c;
                for (int i8 = 0; i8 < this.h; i8++) {
                    if ((com.dothantech.common.i.a(iArr[i7 + i8]) < a.this.d) != a.this.m) {
                        int i9 = this.g + i8;
                        int i10 = i9 >>> 3;
                        bArr[i10] = (byte) ((128 >>> (i9 & 7)) | bArr[i10]);
                    }
                }
                a.this.a(bArr);
            }
            this.d += i;
            i.b bVar = new i.b(8);
            bVar.a((byte) 37, new byte[]{(byte) ((a.this.j >>> 8) | 192), (byte) a.this.j, (byte) ((a.this.k >>> 8) | 192), (byte) a.this.k}, 4);
            if (this.i.a(bVar) && this.j == null) {
                this.j = bVar;
            }
            if (this.k < a.this.j) {
                this.k = a.this.j;
            }
            if (this.l < a.this.k) {
                this.l = a.this.k;
            }
            if (this.m <= 0 || (a.this.l > 0 && this.m > a.this.l)) {
                this.m = a.this.l;
            }
            if (a.a.b()) {
                a.a.c(String.format("BitmapBandPackage.printBand() end. bandRows = %d", Integer.valueOf(i)));
                a.a.c(String.format("BitmapBandPackage.printBand()  BitmapPackage.this.mBuffer.totalLength() = %d", Integer.valueOf(a.this.b.c())));
                a.a.c(String.format("BitmapBandPackage.printBand()    BitmapPackage.this.mMaxLEDots = %d", Integer.valueOf(a.this.k)));
                a.a.c(String.format("BitmapBandPackage.printBand()                  this.mMaxLEDots = %d", Integer.valueOf(this.l)));
            }
            if (z2) {
                a.this.j = this.k;
                a.this.k = this.l;
                a.this.l = this.m;
                a.this.a();
                if (this.b) {
                    this.a.recycle();
                }
                this.a = null;
            } else {
                int i11 = com.dothantech.data.b.a[a.this.e - 1];
                if (i11 == 1) {
                    a aVar = a.this;
                    aVar.a(aVar.f);
                } else if (i11 == 2) {
                    a.this.c();
                }
                a.this.e = b.b;
                a.this.f = 0;
                new Handler().postDelayed(new com.dothantech.data.c(this), 10L);
            }
            if (this.j == null) {
                this.j = a.this.b.a();
            }
            this.i.b(a.this.b);
            if (a.a.b() && z2) {
                a.a.c(String.format("BitmapBandPackage.printBand() finished. this.mBuffer.totalLength() = %d", Integer.valueOf(this.i.c())));
            }
            return true;
        }

        private boolean e() {
            return a.this.e == b.a;
        }
    }

    protected final boolean a() {
        int i = com.dothantech.data.b.a[this.e - 1];
        if (i == 1) {
            a(this.f + this.K);
        } else {
            if (i != 2) {
                return false;
            }
            c();
            a(this.K);
        }
        this.e = b.a;
        short s = this.u;
        if (s == 16) {
            a(new byte[]{12}, 1);
        } else if (s != 303) {
            a(new com.dothantech.data.f((byte) 40));
        } else {
            a(new byte[]{29, 86, 66, 0}, 4);
        }
        int i2 = this.O + this.P + this.Q + this.R + this.S + this.T + this.U + this.V + this.W;
        w wVar = a;
        if (wVar.b()) {
            wVar.c("Line  Bytes  : " + this.c);
            wVar.c("Image Lines  : " + i2);
            if (this.m) {
                wVar.c("Anti  Color  : YES");
            }
            wVar.c("Buffer Count : " + this.b.b());
            wVar.c(" MaxSfDots   : " + this.j);
            wVar.c(" MaxLEDots   : " + this.k);
            wVar.c(" MinSfDots   : " + this.l);
            wVar.c(" TotalDots   : " + this.F);
            wVar.c(" =============");
            wVar.c(" SumLines    : " + this.O);
            wVar.c(" SumPrints   : " + this.P);
            if (this.o) {
                wVar.c(" SumRLECs    : " + this.Q);
                wVar.c(" SumRLE4Xs   : " + this.R);
                wVar.c(" SumRLE4Ds   : " + this.S);
                wVar.c(" SumRLE5Xs   : " + this.T);
                wVar.c(" SumRLE5Ds   : " + this.U);
                wVar.c(" SumRLE6Xs   : " + this.V);
                wVar.c(" SumRLE6Ds   : " + this.W);
                wVar.c(" SumRepeats  : " + this.X);
                wVar.c(" =============");
                wVar.c(" RLECSaved   : " + this.Y);
                wVar.c(" RLE4XSaved  : " + this.Z);
                wVar.c(" RLE4DSaved  : " + this.aa);
                wVar.c(" RLE5XSaved  : " + this.ab);
                wVar.c(" RLE5DSaved  : " + this.ac);
                wVar.c(" RLE6XSaved  : " + this.ad);
                wVar.c(" RLE6DSaved  : " + this.ae);
            }
        }
        int iC = this.b.c();
        wVar.d(" Total Bytes : " + iC);
        int i3 = this.c * i2;
        wVar.d(String.format(" Dot Percent : %.2f%%", Double.valueOf((((double) this.F) * 100.0d) / ((double) (i3 << 3)))));
        wVar.d(" Image Bytes : " + i3);
        wVar.d(String.format(" Zip Percent : %.2f%%", Double.valueOf((((double) iC) * 100.0d) / ((double) i3))));
        wVar.d("End   BitmapPackage");
        return true;
    }

    public final aa b() {
        C0009a c0009a = this.q;
        if (c0009a == null) {
            return null;
        }
        return c0009a;
    }

    protected final void a(int i) {
        if (i <= 0) {
            return;
        }
        a(0, i);
        this.O += i;
        short s = this.u;
        if (s == 16 || s == 303) {
            while (i >= 255) {
                a(com.dothantech.data.f.a(27, 74, -1));
                i -= 255;
            }
            if (i > 0) {
                a(com.dothantech.data.f.a(27, 74, (byte) i));
            }
        } else {
            while (i > 16383) {
                a((byte) 34, (short) 16383, true);
                i -= 16384;
            }
            if (i > 0) {
                if (!this.o || i > 255) {
                    a((byte) 34, (short) (i - 1), true);
                } else {
                    a(com.dothantech.data.f.a(27, 74, (byte) i));
                }
            }
        }
        this.g = null;
        this.D = 0;
    }

    protected final void c() {
        int i;
        int iC;
        int iC2;
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        f fVar;
        int i5 = this.f;
        if (i5 <= 0) {
            return;
        }
        byte[] bArr2 = this.C;
        int i6 = 0;
        while (true) {
            i = this.B;
            if (i6 >= i || bArr2[i6] != 0) {
                break;
            } else {
                i6++;
            }
        }
        int i7 = i - i6;
        int iA = 0;
        for (int i8 = i6; i8 < this.B; i8++) {
            iA += com.dothantech.common.k.a(bArr2[i8]);
        }
        a(iA, i5);
        if (this.p) {
            int i9 = (i6 >= 192 ? 4 : 3) + (i7 >= 192 ? 2 : 1) + i7;
            int i10 = this.B;
            int i11 = (i10 < 5 || (fVar = this.L) == null || !fVar.a(bArr2, i10)) ? Integer.MAX_VALUE : this.L.b + (this.L.b >= 192 ? 4 : 3);
            g gVar = this.M;
            h hVarA = null;
            h hVarA2 = (gVar == null || (i4 = this.B) < 5) ? null : gVar.a(bArr2, i4);
            if (hVarA2 == null) {
                iC = Integer.MAX_VALUE;
            } else {
                iC = hVarA2.c() + (hVarA2.b() >= 192 ? 4 : 3);
            }
            g gVar2 = this.N;
            if (gVar2 != null && (i3 = this.B) >= 5 && (bArr = this.g) != null) {
                hVarA = gVar2.a(bArr, this.D, bArr2, i3);
            }
            h hVar = hVarA;
            if (hVar == null) {
                iC2 = Integer.MAX_VALUE;
            } else {
                iC2 = hVar.c() + (hVar.b() >= 192 ? 4 : 3);
            }
            if (i11 < i9 && i11 <= iC && i11 <= iC2) {
                this.Q += i5;
                this.Y += i9 - i11;
                a(this.L);
            } else if (iC < i9 && iC <= iC2) {
                int iA2 = hVarA2.a();
                if (iA2 == 4) {
                    this.R += i5;
                    this.Z += i9 - iC;
                    a((byte) 58, hVarA2);
                } else if (iA2 == 5) {
                    this.T += i5;
                    this.ab += i9 - iC;
                    a((byte) 44, hVarA2);
                } else if (iA2 == 6) {
                    this.V += i5;
                    this.ad += i9 - iC;
                    a((byte) 60, hVarA2);
                }
            } else {
                if (iC2 < i9) {
                    int iA3 = hVar.a();
                    if (iA3 == 4) {
                        this.S += i5;
                        this.aa += i9 - iC2;
                        a((byte) 59, hVar);
                    } else if (iA3 == 5) {
                        this.U += i5;
                        this.ac += i9 - iC2;
                        a((byte) 45, hVar);
                    } else if (iA3 == 6) {
                        this.W += i5;
                        this.ae += i9 - iC2;
                        a((byte) 61, hVar);
                    }
                } else {
                    this.P += i5;
                    byte[] bArr3 = new byte[i7 + 6];
                    bArr3[0] = com.dothantech.data.f.a;
                    i2 = 1;
                    bArr3[1] = 43;
                    int iB = com.dothantech.data.f.b(bArr3, com.dothantech.data.f.b(bArr3, 2, i6), i7);
                    com.dothantech.common.f.a(bArr3, iB, bArr2, i6, this.B);
                    a(com.dothantech.data.f.a(bArr3, iB + i7));
                }
                b(i5 - i2);
            }
            i2 = 1;
            b(i5 - i2);
        } else {
            this.P += i5;
            short s = this.u;
            if (s == 16) {
                byte[] bArr4 = new byte[i7 + 6];
                bArr4[0] = com.dothantech.data.f.a;
                bArr4[1] = 43;
                int iB2 = com.dothantech.data.f.b(bArr4, com.dothantech.data.f.b(bArr4, 2, i6), i7);
                com.dothantech.common.f.a(bArr4, iB2, bArr2, i6, this.B);
                a(com.dothantech.data.f.a(bArr4, iB2 + i7));
                b(i5 - 1);
            } else if (s != 303) {
                byte[] bArr5 = new byte[4];
                if (i5 > 16383) {
                    a(new com.dothantech.data.f(PublicSuffixDatabase.i, bArr5, 0, com.dothantech.data.f.a(bArr5, com.dothantech.data.f.a(bArr5, 0, (short) 16383), (short) i6), bArr2, i6, this.B));
                    b(i5 - 16384);
                } else if (i5 > 0) {
                    a(new com.dothantech.data.f(PublicSuffixDatabase.i, bArr5, 0, com.dothantech.data.f.a(bArr5, com.dothantech.data.f.a(bArr5, 0, (short) (i5 - 1)), (short) i6), bArr2, i6, this.B));
                }
            } else {
                int i12 = this.B;
                int i13 = i12 + 8;
                byte[] bArr6 = new byte[i13];
                bArr6[0] = 29;
                bArr6[1] = 118;
                bArr6[2] = 48;
                bArr6[3] = 0;
                bArr6[4] = (byte) i12;
                bArr6[5] = u.b(i12);
                bArr6[6] = 1;
                bArr6[7] = 0;
                com.dothantech.common.f.a(bArr6, 8, bArr2, 0, this.B);
                for (int i14 = 0; i14 < i5; i14++) {
                    a(bArr6, i13);
                }
            }
        }
        this.g = this.C;
        this.D = this.B;
    }

    private void a(f fVar) {
        int i = fVar.b;
        byte[] bArr = new byte[i + 8];
        bArr[0] = com.dothantech.data.f.a;
        bArr[1] = 41;
        int iB = com.dothantech.data.f.b(bArr, 2, i);
        com.dothantech.common.f.a(bArr, iB, fVar.a, 0, i);
        a(com.dothantech.data.f.a(bArr, iB + i));
    }

    /* JADX INFO: compiled from: BitmapPackage.java */
    public static class f {
        public final byte[] a;
        public int b;
        private int c;

        public f(int i) {
            this.a = new byte[i + 2];
        }

        public final boolean a(byte[] bArr, int i) {
            if (bArr == null || i <= 0) {
                return false;
            }
            this.c = i;
            this.b = 0;
            byte b = bArr[0];
            int i2 = 1;
            for (int i3 = 1; i3 < i; i3++) {
                if (bArr[i3] == b) {
                    i2++;
                } else {
                    if (!a(b, i2)) {
                        return false;
                    }
                    b = bArr[i3];
                    i2 = 1;
                }
            }
            return a(b, i2);
        }

        private boolean a(byte b, int i) {
            while (i >= 63) {
                int i2 = this.b;
                if (i2 + 2 > this.c) {
                    return false;
                }
                byte[] bArr = this.a;
                int i3 = i2 + 1;
                this.b = i3;
                bArr[i2] = -1;
                this.b = i2 + 2;
                bArr[i3] = b;
                i -= 63;
            }
            if (i != 0) {
                if (i == 1) {
                    if ((b & UByte.MAX_VALUE) > 192) {
                        int i4 = this.b;
                        if (i4 + 2 > this.c) {
                            return false;
                        }
                        byte[] bArr2 = this.a;
                        this.b = i4 + 1;
                        bArr2[i4] = -63;
                    } else if (this.b + 1 > this.c) {
                        return false;
                    }
                    byte[] bArr3 = this.a;
                    int i5 = this.b;
                    this.b = i5 + 1;
                    bArr3[i5] = b;
                } else {
                    int i6 = this.b;
                    if (i6 + 2 > this.c) {
                        return false;
                    }
                    byte[] bArr4 = this.a;
                    int i7 = i6 + 1;
                    this.b = i7;
                    bArr4[i6] = (byte) (i | 192);
                    this.b = i6 + 2;
                    bArr4[i7] = b;
                }
            }
            return true;
        }
    }

    private void a(byte b2, h hVar) {
        byte[] bArr = hVar.a;
        int iC = hVar.c();
        byte[] bArr2 = new byte[iC + 8];
        bArr2[0] = com.dothantech.data.f.a;
        bArr2[1] = b2;
        int iB = com.dothantech.data.f.b(bArr2, 2, hVar.b());
        com.dothantech.common.f.a(bArr2, iB, bArr, 0, iC);
        a(com.dothantech.data.f.a(bArr2, iB + iC));
    }

    /* JADX INFO: compiled from: BitmapPackage.java */
    public static class g {
        private int a;
        private int b;
        private c c = new c();
        private d d = new d();
        private e e = new e();

        public g(int i) {
            this.a = i & 32816;
        }

        public final h a(byte[] bArr, int i, byte[] bArr2, int i2) {
            int i3 = 0;
            if (i >= i2) {
                while (i3 < i2) {
                    bArr[i3] = (byte) (bArr[i3] ^ bArr2[i3]);
                    i3++;
                }
            } else {
                while (i3 < i) {
                    bArr[i3] = (byte) (bArr[i3] ^ bArr2[i3]);
                    i3++;
                }
                com.dothantech.common.f.a(bArr, i, bArr2, i, i2);
                i = i2;
            }
            return a(bArr, i);
        }

        private boolean a(boolean z, int i) {
            if ((this.b & 32768) != 0 && !this.c.a(z, i)) {
                this.b &= -32769;
            }
            if ((this.b & 16) != 0 && !this.d.a(z, i)) {
                this.b &= -17;
            }
            if ((this.b & 32) != 0 && !this.e.a(z, i)) {
                this.b &= -33;
            }
            return this.b != 0;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x004b  */
        public final h a(byte[] bArr, int i) {
            int i2 = this.a;
            this.b = i2;
            if ((i2 & 32768) != 0) {
                this.c.a(i);
            }
            if ((this.b & 16) != 0) {
                this.d.a(i);
            }
            if ((this.b & 32) != 0) {
                this.e.a(i);
            }
            int i3 = 0;
            int i4 = 128;
            boolean z = false;
            int i5 = 0;
            while (true) {
                if ((bArr[i3] & i4) != 0) {
                    if (z) {
                        i5++;
                    } else {
                        if (!a(false, i5)) {
                            return null;
                        }
                        z = true;
                        i5 = 1;
                    }
                } else if (!z) {
                    i5++;
                } else {
                    if (!a(true, i5)) {
                        return null;
                    }
                    z = false;
                    i5 = 1;
                }
                if (i4 == 1) {
                    i3++;
                    if (i3 >= i) {
                        if (z && !a(true, i5)) {
                            return null;
                        }
                        int i6 = this.b;
                        if ((i6 & 32768) != 0 && (((i6 & 16) == 0 || this.c.c() <= this.d.c()) && ((this.b & 32) == 0 || this.c.c() <= this.e.c()))) {
                            return this.c;
                        }
                        int i7 = this.b;
                        if ((i7 & 32) != 0 && ((i7 & 16) == 0 || this.e.c() <= this.d.c())) {
                            return this.e;
                        }
                        if ((this.b & 16) != 0) {
                            return this.d;
                        }
                        return null;
                    }
                    i4 = 128;
                } else {
                    i4 >>>= 1;
                }
            }
        }
    }

    /* JADX INFO: compiled from: BitmapPackage.java */
    public static abstract class h {
        public byte[] a;
        protected int b;
        protected int c;

        public abstract int a();

        protected h() {
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return ((this.b * a()) + 7) / 8;
        }

        public final void a(int i) {
            this.c = i;
            this.b = 0;
            this.a = new byte[i + 2];
        }
    }

    /* JADX INFO: compiled from: BitmapPackage.java */
    public static class c extends h {
        private static short[] d = {1, 2, 3, 4, 9, 14, 29, 88};

        @Override // com.dothantech.data.a.h
        public final int a() {
            return 4;
        }

        protected c() {
        }

        public final boolean a(boolean z, int i) {
            int i2 = (this.b << 2) / 8;
            int i3 = 7;
            while (i > 0) {
                short s = d[i3];
                if (i >= s) {
                    i -= s;
                    int i4 = (z ? 8 : 0) | i3;
                    int i5 = this.b + 1;
                    this.b = i5;
                    if ((i5 << 2) > (this.c << 3)) {
                        return false;
                    }
                    int i6 = this.b & 1;
                    if (i6 == 0) {
                        byte[] bArr = this.a;
                        bArr[i2] = (byte) (i4 | bArr[i2]);
                        i2++;
                    } else if (i6 == 1) {
                        byte[] bArr2 = this.a;
                        bArr2[i2] = (byte) (bArr2[i2] | (i4 << 4));
                    }
                } else {
                    i3 = i <= 4 ? i - 1 : i3 - 1;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: BitmapPackage.java */
    public static class d extends h {
        private static short[] d = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 24, 36, 48, 120};

        @Override // com.dothantech.data.a.h
        public final int a() {
            return 5;
        }

        protected d() {
        }

        public final boolean a(boolean z, int i) {
            int i2;
            int i3 = (this.b * 5) / 8;
            int i4 = 15;
            while (i > 0) {
                short s = d[i4];
                if (i >= s) {
                    i -= s;
                    int i5 = (z ? 16 : 0) | i4;
                    int i6 = this.b + 1;
                    this.b = i6;
                    if (i6 * 5 > (this.c << 3)) {
                        return false;
                    }
                    switch (this.b & 7) {
                        case 0:
                            byte[] bArr = this.a;
                            i2 = i3 + 1;
                            bArr[i3] = (byte) (i5 | bArr[i3]);
                            break;
                        case 1:
                            byte[] bArr2 = this.a;
                            bArr2[i3] = (byte) (bArr2[i3] | (i5 << 3));
                            continue;
                        case 2:
                            byte[] bArr3 = this.a;
                            i2 = i3 + 1;
                            bArr3[i3] = (byte) (bArr3[i3] | (i5 >>> 2));
                            byte[] bArr4 = this.a;
                            bArr4[i2] = (byte) (bArr4[i2] | ((i5 & 3) << 6));
                            break;
                        case 3:
                            byte[] bArr5 = this.a;
                            bArr5[i3] = (byte) (bArr5[i3] | (i5 << 1));
                            continue;
                        case 4:
                            byte[] bArr6 = this.a;
                            i2 = i3 + 1;
                            bArr6[i3] = (byte) (bArr6[i3] | (i5 >>> 4));
                            byte[] bArr7 = this.a;
                            bArr7[i2] = (byte) (bArr7[i2] | ((i5 & 15) << 4));
                            break;
                        case 5:
                            byte[] bArr8 = this.a;
                            i2 = i3 + 1;
                            bArr8[i3] = (byte) (bArr8[i3] | (i5 >>> 1));
                            byte[] bArr9 = this.a;
                            bArr9[i2] = (byte) (bArr9[i2] | ((i5 & 1) << 7));
                            break;
                        case 6:
                            byte[] bArr10 = this.a;
                            bArr10[i3] = (byte) (bArr10[i3] | (i5 << 2));
                            continue;
                        case 7:
                            byte[] bArr11 = this.a;
                            i2 = i3 + 1;
                            bArr11[i3] = (byte) (bArr11[i3] | (i5 >>> 3));
                            byte[] bArr12 = this.a;
                            bArr12[i2] = (byte) (bArr12[i2] | ((i5 & 7) << 5));
                            break;
                        default:
                            continue;
                    }
                    i3 = i2;
                } else {
                    i4 = i <= 12 ? i - 1 : i4 - 1;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: BitmapPackage.java */
    public static class e extends h {
        private static short[] d = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 41, 62, 83, 104, 125, 146, 167, 188, 209, 230, 461, 923};

        @Override // com.dothantech.data.a.h
        public final int a() {
            return 6;
        }

        protected e() {
        }

        public final boolean a(boolean z, int i) {
            int i2;
            int i3 = (this.b * 6) / 8;
            int i4 = 31;
            while (i > 0) {
                short s = d[i4];
                if (i >= s) {
                    i -= s;
                    int i5 = (z ? 32 : 0) | i4;
                    int i6 = this.b + 1;
                    this.b = i6;
                    if (i6 * 6 > (this.c << 3)) {
                        return false;
                    }
                    int i7 = this.b & 3;
                    if (i7 == 0) {
                        byte[] bArr = this.a;
                        i2 = i3 + 1;
                        bArr[i3] = (byte) (i5 | bArr[i3]);
                    } else if (i7 == 1) {
                        byte[] bArr2 = this.a;
                        bArr2[i3] = (byte) (bArr2[i3] | (i5 << 2));
                    } else if (i7 == 2) {
                        byte[] bArr3 = this.a;
                        i2 = i3 + 1;
                        bArr3[i3] = (byte) (bArr3[i3] | (i5 >>> 4));
                        byte[] bArr4 = this.a;
                        bArr4[i2] = (byte) (bArr4[i2] | ((i5 & 15) << 4));
                    } else if (i7 == 3) {
                        byte[] bArr5 = this.a;
                        i2 = i3 + 1;
                        bArr5[i3] = (byte) (bArr5[i3] | (i5 >>> 2));
                        byte[] bArr6 = this.a;
                        bArr6[i2] = (byte) (bArr6[i2] | ((i5 & 3) << 6));
                    }
                    i3 = i2;
                } else {
                    i4 = i <= 20 ? i - 1 : i4 - 1;
                }
            }
            return true;
        }
    }

    private void b(int i) {
        short s;
        if (i <= 0) {
            return;
        }
        this.X += i;
        byte[] bArr = {com.dothantech.data.f.a, 46, 0, 0};
        short s2 = this.u;
        if (s2 == 16) {
            s = 191;
        } else if (s2 == 303) {
            return;
        } else {
            s = 16383;
        }
        while (i > s) {
            com.dothantech.data.f.a(bArr, 2, s);
            a(com.dothantech.data.f.a(bArr));
            i -= s + 1;
        }
        if (i > 0) {
            a(com.dothantech.data.f.a(bArr, com.dothantech.data.f.a(bArr, 2, (short) (i - 1))));
        }
    }

    private void a(int i, int i2) {
        int i3;
        int[] iArr;
        if (this.j < i) {
            this.j = i;
        } else if (i > 0 && ((i3 = this.l) == 0 || i3 > i)) {
            this.l = i;
        }
        int i4 = i * i2;
        this.F += i4;
        int i5 = 0;
        if (i2 >= this.E.length) {
            while (true) {
                iArr = this.E;
                if (i5 >= iArr.length) {
                    break;
                }
                iArr[i5] = i;
                i5++;
            }
            this.h = iArr.length * i;
            if (this.k < i) {
                this.k = i;
                return;
            }
            return;
        }
        this.h += i4;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = this.h;
            int[] iArr2 = this.E;
            int i8 = this.i;
            this.h = i7 - iArr2[i8];
            iArr2[i8] = i;
            int i9 = i8 + 1;
            this.i = i9;
            if (i9 >= iArr2.length) {
                this.i = 0;
            }
        }
        int length = this.h / this.E.length;
        if (this.k < length) {
            this.k = length;
        }
    }

    private void a(com.dothantech.data.f fVar) {
        this.b.a(fVar);
    }

    private void a(byte[] bArr, int i) {
        this.b.a(bArr, i);
    }

    private void a(byte b2, byte b3) {
        a(new com.dothantech.data.f(b2, b3));
    }

    private void a(byte b2, short s, boolean z) {
        a(new com.dothantech.data.f(b2, s, true));
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: BitmapPackage.java */
    public static final class b {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        private static final /* synthetic */ int[] d = {1, 2, 3};

        public static int[] a() {
            return (int[]) d.clone();
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x039d  */
    /* JADX WARN: Code duplicated, block: B:139:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:141:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:150:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:152:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:155:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:160:0x042a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0431  */
    /* JADX WARN: Code duplicated, block: B:163:0x0439  */
    /* JADX WARN: Code duplicated, block: B:165:0x0449  */
    /* JADX WARN: Code duplicated, block: B:170:0x0477  */
    /* JADX WARN: Code duplicated, block: B:172:0x047b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0480  */
    /* JADX WARN: Code duplicated, block: B:176:0x0495  */
    /* JADX WARN: Code duplicated, block: B:179:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:185:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:188:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:189:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:193:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0203  */
    /* JADX WARN: Code duplicated, block: B:79:0x0206  */
    /* JADX WARN: Code duplicated, block: B:80:0x0209  */
    public final boolean a(Bitmap bitmap, Bundle bundle) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        int iRound5;
        int iRound6;
        Bitmap bitmapA;
        int i;
        int iAbs;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iMax;
        int iMax2;
        int iMin;
        int i8;
        int i9;
        int i10;
        int i11;
        int iMax3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iMin2;
        short s;
        f fVar;
        int i20;
        g gVar;
        g gVar2;
        boolean z;
        int i21;
        com.dothantech.common.i.a aVar;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        w wVar = a;
        wVar.d("Start BitmapPackage");
        if (wVar.b()) {
            wVar.c(bundle2.toString());
            wVar.c("PrinterDPI   : " + this.v);
            wVar.c("PrinterWidth : " + this.w);
        }
        this.b = new i.a();
        int i22 = bundle2.getInt(IDzPrinter.PrintParamName.PAGE_KEY, 0);
        byte b2 = bundle2.getBoolean(IDzPrinter.PrintParamName.PRINT_SEPARATE_LINE);
        short s2 = this.u;
        if (s2 != 16) {
            if (s2 != 303) {
                byte[] bArr = new byte[8];
                bArr[0] = (byte) (i22 >>> 8);
                bArr[1] = (byte) i22;
                bArr[6] = b2;
                a(new com.dothantech.data.f((byte) 32, bArr));
            } else {
                a(new byte[]{27, 64, 26, 56, 1, 26, 57, 1, 26, 58, 2}, 11);
            }
        }
        this.m = bundle2.getBoolean(IDzPrinter.PrintParamName.ANTI_COLOR, false);
        this.G = bundle2.getBoolean(IDzPrinter.PrintParamName.HOR_FLIP, false);
        int i23 = bundle2.getInt(IDzPrinter.PrintParamName.LEFT_MARGIN_01MM, -1);
        if (i23 < 0) {
            iRound = bundle2.getInt(IDzPrinter.PrintParamName.LEFT_MARGIN_PX, -1);
        } else {
            iRound = Math.round((i23 / 100.0f) * (this.v / 25.4f));
        }
        this.H = Math.max(0, iRound);
        int i24 = bundle2.getInt(IDzPrinter.PrintParamName.RIGHT_MARGIN_01MM, -1);
        if (i24 < 0) {
            iRound2 = bundle2.getInt(IDzPrinter.PrintParamName.RIGHT_MARGIN_PX, -1);
        } else {
            iRound2 = Math.round((i24 / 100.0f) * (this.v / 25.4f));
        }
        this.I = Math.max(0, iRound2);
        int i25 = bundle2.getInt(IDzPrinter.PrintParamName.TOP_MARGIN_01MM, -1);
        if (i25 < 0) {
            iRound3 = bundle2.getInt(IDzPrinter.PrintParamName.TOP_MARGIN_PX, -1);
        } else {
            iRound3 = Math.round((i25 / 100.0f) * (this.v / 25.4f));
        }
        this.J = Math.max(0, iRound3);
        int i26 = bundle2.getInt(IDzPrinter.PrintParamName.BOTTOM_MARGIN_01MM, -1);
        if (i26 < 0) {
            iRound4 = bundle2.getInt(IDzPrinter.PrintParamName.BOTTOM_MARGIN_PX, -1);
        } else {
            iRound4 = Math.round((i26 / 100.0f) * (this.v / 25.4f));
        }
        this.K = Math.max(0, iRound4);
        int i27 = bundle2.getInt("PRINT_DENSITY", -1);
        if (i27 >= 0 && i27 < 255 && this.s.darknessCount > i27) {
            a((byte) 67, (byte) i27);
        }
        int i28 = bundle2.getInt(IDzPrinter.PrintParamName.PRINT_SPEED, -1);
        if (i28 >= 0 && i28 < 255 && this.s.speedCount > i28) {
            a((byte) 68, (byte) i28);
        }
        int i29 = bundle2.getInt(IDzPrinter.PrintParamName.GAP_TYPE, -1);
        if (i29 >= 0 && i29 < 255) {
            a((byte) 66, (byte) i29);
            if (i29 != 0) {
                int i30 = bundle2.getInt("GAP_LENGTH_01MM", -1);
                if (i30 < 0 && (i30 = bundle2.getInt(IDzPrinter.PrintParamName.GAP_LENGTH_PX, -1)) >= 0) {
                    i30 = (i30 * 2540) / this.v;
                }
                if (i30 >= 0) {
                    if (i30 > 16383) {
                        int iMin3 = Math.min(i30, 4194303);
                        a(new com.dothantech.data.f((byte) 69, new byte[]{(byte) ((iMin3 >>> 16) | 192), (byte) (iMin3 >>> 8), (byte) iMin3}));
                    } else {
                        a((byte) 69, (short) i30, true);
                    }
                }
            }
        }
        int i31 = bundle2.getInt(IDzPrinter2.PrinterParamName.MOTOR_MODE, -1);
        if (i31 >= 0 && i31 < 255) {
            a((byte) 71, (byte) i31);
        }
        this.x = bundle2.getInt(IDzPrinter.PrintParamName.PRINT_ALIGNMENT, this.t & 1536);
        int i32 = bundle2.getInt(IDzPrinter.PrintParamName.PRINT_DIRECTION, -1);
        if (i32 >= 0) {
            this.y = com.dothantech.common.i.a.a(i32);
        } else {
            this.y = com.dothantech.common.i.a.Normal;
        }
        if ((this.t & 16384) != 0) {
            int iValue = (this.y.value() + com.dothantech.common.i.a.Rotate180.value()) % 360;
            if (iValue == 1) {
                aVar = com.dothantech.common.i.a.Right90;
            } else if (iValue == 2) {
                aVar = com.dothantech.common.i.a.Rotate180;
            } else if (iValue == 3) {
                aVar = com.dothantech.common.i.a.Left90;
            } else if (iValue == 90) {
                aVar = com.dothantech.common.i.a.Right90;
            } else if (iValue == 180) {
                aVar = com.dothantech.common.i.a.Rotate180;
            } else if (iValue != 270) {
                aVar = com.dothantech.common.i.a.Normal;
            } else {
                aVar = com.dothantech.common.i.a.Left90;
            }
            this.y = aVar;
        }
        wVar.c("Direction    : " + this.y.toString());
        int i33 = bundle2.getInt(IDzPrinter.PrintParamName.HORIZONTAL_OFFSET_01MM, Integer.MIN_VALUE);
        if (i33 == Integer.MIN_VALUE) {
            iRound5 = bundle2.getInt(IDzPrinter.PrintParamName.HORIZONTAL_OFFSET_PX, 0);
        } else {
            iRound5 = Math.round((i33 / 100.0f) * (this.v / 25.4f));
        }
        this.z = iRound5;
        wVar.c("HorOffset    : " + this.z);
        int i34 = bundle2.getInt(IDzPrinter.PrintParamName.VERTICAL_OFFSET_01MM, Integer.MIN_VALUE);
        if (i34 == Integer.MIN_VALUE) {
            iRound6 = bundle2.getInt(IDzPrinter.PrintParamName.VERTICAL_OFFSET_PX, 0);
        } else {
            iRound6 = Math.round((i34 / 100.0f) * (this.v / 25.4f));
        }
        this.A = iRound6;
        wVar.c("VerOffset    : " + this.A);
        int i35 = bundle2.getInt(IDzPrinter.PrintParamName.IMAGE_THRESHOLD, -1);
        if (i35 > 0 && i35 < 255) {
            this.d = i35;
        } else {
            this.d = 192;
        }
        wVar.c("Threshold    : " + this.d);
        int i36 = this.A;
        if (i36 > 0) {
            this.J += i36;
            this.A = 0;
        }
        this.e = b.b;
        this.f = this.J;
        this.g = null;
        this.C = null;
        this.D = 0;
        this.B = 0;
        this.E = new int[(int) ((((double) (this.v * 3)) / 25.4d) + 0.5d)];
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.F = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.aa = 0;
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        this.ae = 0;
        if (bitmap == null) {
            return false;
        }
        if (this.G) {
            bitmapA = com.dothantech.common.i.a(bitmap, 0);
            if (bitmapA == null) {
                return false;
            }
        } else {
            bitmapA = bitmap;
        }
        Bitmap bitmapA2 = com.dothantech.common.i.a(bitmapA, this.y, Bitmap.Config.ARGB_8888);
        if (bitmapA2 == null) {
            return false;
        }
        if (bitmapA != bitmap && bitmapA != bitmapA2) {
            bitmapA.recycle();
        }
        int width = bitmapA2.getWidth();
        int height = bitmapA2.getHeight();
        int i37 = this.H;
        int i38 = width + i37 + this.I;
        int iMax4 = this.w;
        int i39 = i38 - iMax4;
        if (i39 > 0) {
            int i40 = this.x;
            if ((i40 & 512) != 0) {
                i39 /= 2;
            } else if ((i40 & 1024) != 0) {
                i39 = 0;
            }
            int i41 = (i37 - i39) + this.z;
            if (i41 >= 0) {
                i21 = 0;
            } else {
                i21 = -i41;
                i41 = 0;
            }
            iMax = Math.min(i41, iMax4);
            iMin = Math.min(i21, width);
            iMax2 = Math.min(iMax4 - iMax, width - iMin);
        } else {
            int i42 = this.x;
            if ((i42 & 512) != 0) {
                iAbs = Math.abs(this.z) << 1;
            } else {
                if ((i42 & 1024) != 0) {
                    iAbs = this.z;
                } else {
                    i = i38 - this.z;
                }
                int i43 = this.w;
                i2 = i - i43;
                iMax4 = Math.max(Math.min(i, i43), 0);
                i3 = this.z;
                if (i3 >= 0) {
                    i8 = this.x;
                    if ((i8 & 512) != 0) {
                        i39 /= 2;
                        int i44 = this.H + (i3 << 1);
                        if (i2 > 0) {
                            i15 = i2 / 2;
                        } else {
                            i15 = 0;
                        }
                        i9 = i44 - i15;
                        i11 = this.I;
                    } else {
                        if ((i8 & 1024) != 0) {
                            i9 = this.H + i3;
                            i11 = this.I;
                        } else {
                            i9 = this.H;
                            i10 = this.I + width;
                        }
                        int i45 = i10 - i3;
                        int iMin4 = Math.min(i9, this.w);
                        iMax3 = Math.max(Math.min(i45, width), 0);
                        i12 = 0;
                        i13 = iMin4;
                        i14 = iMax4;
                    }
                    i10 = (i11 + width) - i39;
                    int i46 = i10 - i3;
                    int iMin5 = Math.min(i9, this.w);
                    iMax3 = Math.max(Math.min(i46, width), 0);
                    i12 = 0;
                    i13 = iMin5;
                    i14 = iMax4;
                } else {
                    i4 = this.x;
                    if ((i4 & 512) != 0) {
                        i39 /= 2;
                    } else {
                        if ((i4 & 1024) != 0) {
                            i5 = this.H;
                            i6 = i5 + i3;
                            i7 = width + i5 + i3;
                        }
                        int i47 = -(i5 + i3);
                        iMax = Math.max(Math.min(i6, this.H), 0);
                        iMax2 = Math.max(Math.min(i7, width), 0);
                        iMin = Math.min(Math.max(i47, 0), width);
                    }
                    int i48 = this.H;
                    i6 = (i48 - i39) + i3;
                    i7 = ((width + i48) - i39) + i3;
                    i5 = i48 - i39;
                    int i49 = -(i5 + i3);
                    iMax = Math.max(Math.min(i6, this.H), 0);
                    iMax2 = Math.max(Math.min(i7, width), 0);
                    iMin = Math.min(Math.max(i49, 0), width);
                }
                i16 = (i14 + 7) / 8;
                this.c = i16;
                if (this.u != 303) {
                    a((byte) 39, (short) i16, true);
                } else {
                    i17 = (this.r.e - i14) / 2;
                    if (i17 > 0) {
                        i18 = ((int) (((double) i17) / (((double) this.r.d) / 25.4d))) + z.t;
                        if (i18 > 255) {
                            i18 = 255;
                        }
                        i19 = 0;
                        a(new byte[]{26, 55, (byte) i18}, 3);
                    }
                    iMin2 = height + Math.min(this.A, i19) + this.J + this.K;
                    s = this.u;
                    if (s != 16) {
                        a(new com.dothantech.data.f((byte) 38, (byte) -64, u.b(iMin2), (byte) iMin2));
                    } else if (s != 303) {
                        a((byte) 38, (short) iMin2, true);
                    }
                    if ((this.t & 128) == 0 && this.p) {
                        fVar = new f(this.c);
                    } else {
                        fVar = null;
                    }
                    this.L = fVar;
                    i20 = this.t;
                    if ((32816 & i20) == 0 && this.p) {
                        gVar = new g(i20);
                    } else {
                        gVar = null;
                    }
                    this.M = gVar;
                    if (gVar != null) {
                        gVar2 = new g(this.t);
                    } else {
                        gVar2 = null;
                    }
                    this.N = gVar2;
                    if (bitmapA2 != bitmap) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C0009a c0009a = new C0009a(bitmapA2, z, i12, Math.max(-this.A, 0), width, height, i13, iMax3);
                    this.q = c0009a;
                    return c0009a.a(true);
                }
                i19 = 0;
                iMin2 = height + Math.min(this.A, i19) + this.J + this.K;
                s = this.u;
                if (s != 16) {
                    a(new com.dothantech.data.f((byte) 38, (byte) -64, u.b(iMin2), (byte) iMin2));
                } else if (s != 303) {
                    a((byte) 38, (short) iMin2, true);
                }
                if ((this.t & 128) == 0) {
                    fVar = null;
                } else {
                    fVar = null;
                }
                this.L = fVar;
                i20 = this.t;
                if ((32816 & i20) == 0) {
                    gVar = null;
                } else {
                    gVar = null;
                }
                this.M = gVar;
                if (gVar != null) {
                    gVar2 = new g(this.t);
                } else {
                    gVar2 = null;
                }
                this.N = gVar2;
                if (bitmapA2 != bitmap) {
                    z = true;
                } else {
                    z = false;
                }
                C0009a c0009a2 = new C0009a(bitmapA2, z, i12, Math.max(-this.A, 0), width, height, i13, iMax3);
                this.q = c0009a2;
                return c0009a2.a(true);
            }
            i = i38 + iAbs;
            int i410 = this.w;
            i2 = i - i410;
            iMax4 = Math.max(Math.min(i, i410), 0);
            i3 = this.z;
            if (i3 >= 0) {
                i8 = this.x;
                if ((i8 & 512) != 0) {
                    i39 /= 2;
                    int i411 = this.H + (i3 << 1);
                    if (i2 > 0) {
                        i15 = i2 / 2;
                    } else {
                        i15 = 0;
                    }
                    i9 = i411 - i15;
                    i11 = this.I;
                } else {
                    if ((i8 & 1024) != 0) {
                        i9 = this.H + i3;
                        i11 = this.I;
                    } else {
                        i9 = this.H;
                        i10 = this.I + width;
                    }
                    int i412 = i10 - i3;
                    int iMin6 = Math.min(i9, this.w);
                    iMax3 = Math.max(Math.min(i412, width), 0);
                    i12 = 0;
                    i13 = iMin6;
                    i14 = iMax4;
                }
                i10 = (i11 + width) - i39;
                int i413 = i10 - i3;
                int iMin7 = Math.min(i9, this.w);
                iMax3 = Math.max(Math.min(i413, width), 0);
                i12 = 0;
                i13 = iMin7;
                i14 = iMax4;
            } else {
                i4 = this.x;
                if ((i4 & 512) != 0) {
                    i39 /= 2;
                } else {
                    if ((i4 & 1024) != 0) {
                        i5 = this.H;
                        i6 = i5 + i3;
                        i7 = width + i5 + i3;
                    }
                    int i414 = -(i5 + i3);
                    iMax = Math.max(Math.min(i6, this.H), 0);
                    iMax2 = Math.max(Math.min(i7, width), 0);
                    iMin = Math.min(Math.max(i414, 0), width);
                }
                int i415 = this.H;
                i6 = (i415 - i39) + i3;
                i7 = ((width + i415) - i39) + i3;
                i5 = i415 - i39;
                int i416 = -(i5 + i3);
                iMax = Math.max(Math.min(i6, this.H), 0);
                iMax2 = Math.max(Math.min(i7, width), 0);
                iMin = Math.min(Math.max(i416, 0), width);
            }
            i16 = (i14 + 7) / 8;
            this.c = i16;
            if (this.u != 303) {
                a((byte) 39, (short) i16, true);
            } else {
                i17 = (this.r.e - i14) / 2;
                if (i17 > 0) {
                    i18 = ((int) (((double) i17) / (((double) this.r.d) / 25.4d))) + z.t;
                    if (i18 > 255) {
                        i18 = 255;
                    }
                    i19 = 0;
                    a(new byte[]{26, 55, (byte) i18}, 3);
                }
                iMin2 = height + Math.min(this.A, i19) + this.J + this.K;
                s = this.u;
                if (s != 16) {
                    a(new com.dothantech.data.f((byte) 38, (byte) -64, u.b(iMin2), (byte) iMin2));
                } else if (s != 303) {
                    a((byte) 38, (short) iMin2, true);
                }
                if ((this.t & 128) == 0) {
                    fVar = null;
                } else {
                    fVar = null;
                }
                this.L = fVar;
                i20 = this.t;
                if ((32816 & i20) == 0) {
                    gVar = null;
                } else {
                    gVar = null;
                }
                this.M = gVar;
                if (gVar != null) {
                    gVar2 = new g(this.t);
                } else {
                    gVar2 = null;
                }
                this.N = gVar2;
                if (bitmapA2 != bitmap) {
                    z = true;
                } else {
                    z = false;
                }
                C0009a c0009a3 = new C0009a(bitmapA2, z, i12, Math.max(-this.A, 0), width, height, i13, iMax3);
                this.q = c0009a3;
                return c0009a3.a(true);
            }
            i19 = 0;
            iMin2 = height + Math.min(this.A, i19) + this.J + this.K;
            s = this.u;
            if (s != 16) {
                a(new com.dothantech.data.f((byte) 38, (byte) -64, u.b(iMin2), (byte) iMin2));
            } else if (s != 303) {
                a((byte) 38, (short) iMin2, true);
            }
            if ((this.t & 128) == 0) {
                fVar = null;
            } else {
                fVar = null;
            }
            this.L = fVar;
            i20 = this.t;
            if ((32816 & i20) == 0) {
                gVar = null;
            } else {
                gVar = null;
            }
            this.M = gVar;
            if (gVar != null) {
                gVar2 = new g(this.t);
            } else {
                gVar2 = null;
            }
            this.N = gVar2;
            if (bitmapA2 != bitmap) {
                z = true;
            } else {
                z = false;
            }
            C0009a c0009a4 = new C0009a(bitmapA2, z, i12, Math.max(-this.A, 0), width, height, i13, iMax3);
            this.q = c0009a4;
            return c0009a4.a(true);
        }
        iMax3 = iMax2;
        i12 = iMin;
        i14 = iMax4;
        i13 = iMax;
        i16 = (i14 + 7) / 8;
        this.c = i16;
        if (this.u != 303) {
            a((byte) 39, (short) i16, true);
        } else {
            i17 = (this.r.e - i14) / 2;
            if (i17 > 0) {
                i18 = ((int) (((double) i17) / (((double) this.r.d) / 25.4d))) + z.t;
                if (i18 > 255) {
                    i18 = 255;
                }
                i19 = 0;
                a(new byte[]{26, 55, (byte) i18}, 3);
            }
            iMin2 = height + Math.min(this.A, i19) + this.J + this.K;
            s = this.u;
            if (s != 16) {
                a(new com.dothantech.data.f((byte) 38, (byte) -64, u.b(iMin2), (byte) iMin2));
            } else if (s != 303) {
                a((byte) 38, (short) iMin2, true);
            }
            if ((this.t & 128) == 0) {
                fVar = null;
            } else {
                fVar = null;
            }
            this.L = fVar;
            i20 = this.t;
            if ((32816 & i20) == 0) {
                gVar = null;
            } else {
                gVar = null;
            }
            this.M = gVar;
            if (gVar != null) {
                gVar2 = new g(this.t);
            } else {
                gVar2 = null;
            }
            this.N = gVar2;
            if (bitmapA2 != bitmap) {
                z = true;
            } else {
                z = false;
            }
            C0009a c0009a5 = new C0009a(bitmapA2, z, i12, Math.max(-this.A, 0), width, height, i13, iMax3);
            this.q = c0009a5;
            return c0009a5.a(true);
        }
        i19 = 0;
        iMin2 = height + Math.min(this.A, i19) + this.J + this.K;
        s = this.u;
        if (s != 16) {
            a(new com.dothantech.data.f((byte) 38, (byte) -64, u.b(iMin2), (byte) iMin2));
        } else if (s != 303) {
            a((byte) 38, (short) iMin2, true);
        }
        if ((this.t & 128) == 0) {
            fVar = null;
        } else {
            fVar = null;
        }
        this.L = fVar;
        i20 = this.t;
        if ((32816 & i20) == 0) {
            gVar = null;
        } else {
            gVar = null;
        }
        this.M = gVar;
        if (gVar != null) {
            gVar2 = new g(this.t);
        } else {
            gVar2 = null;
        }
        this.N = gVar2;
        if (bitmapA2 != bitmap) {
            z = true;
        } else {
            z = false;
        }
        C0009a c0009a6 = new C0009a(bitmapA2, z, i12, Math.max(-this.A, 0), width, height, i13, iMax3);
        this.q = c0009a6;
        return c0009a6.a(true);
    }

    protected final boolean a(byte[] bArr) {
        int i = 0;
        if (this.e == b.a) {
            return false;
        }
        int iMin = Math.min(bArr.length, this.c) - 1;
        while (iMin >= 0 && bArr[iMin] == 0) {
            iMin--;
        }
        if (iMin >= 0) {
            int i2 = iMin + 1;
            int i3 = com.dothantech.data.b.a[this.e - 1];
            if (i3 == 1) {
                a(this.f);
            } else {
                if (i3 != 2) {
                    return false;
                }
                if (this.B == i2) {
                    byte[] bArr2 = this.C;
                    if (i2 > 0 && i2 <= bArr2.length && i2 <= bArr.length) {
                        while (true) {
                            if (i >= i2) {
                                this.f++;
                                return true;
                            }
                            if (bArr2[i] != bArr[i]) {
                                break;
                            }
                            i++;
                        }
                    }
                }
                c();
            }
            this.C = bArr;
            this.B = i2;
            this.f = 1;
            this.e = b.c;
        } else {
            int i4 = com.dothantech.data.b.a[this.e - 1];
            if (i4 != 1) {
                if (i4 != 2) {
                    return false;
                }
                c();
                this.C = null;
                this.B = 0;
                this.f = 1;
                this.e = b.b;
                return true;
            }
            this.f++;
        }
        return true;
    }
}
