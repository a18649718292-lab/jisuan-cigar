package com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.UByte;

/* JADX INFO: compiled from: GifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final String y = "b";
    private int[] a;
    private final int[] b;
    private ByteBuffer c;
    private byte[] d;
    private byte[] e;
    private int f;
    private int g;
    private e h;
    private short[] i;
    private byte[] j;
    private byte[] k;
    private byte[] l;
    private int[] m;
    private int n;
    private int o;
    private d p;
    private a q;
    private Bitmap r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private int w;
    private boolean x;

    /* JADX INFO: compiled from: GifDecoder.java */
    interface a {
        Bitmap a(int i, int i2, Bitmap.Config config);

        byte[] a(int i);

        int[] b(int i);
    }

    b(a aVar) {
        this.b = new int[256];
        this.f = 0;
        this.g = 0;
        this.q = aVar;
        this.p = new d();
    }

    private e i() {
        if (this.h == null) {
            this.h = new e();
        }
        return this.h;
    }

    private Bitmap j() {
        Bitmap bitmapA = this.q.a(this.w, this.v, this.x ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        a(bitmapA);
        return bitmapA;
    }

    private int k() {
        int iL = l();
        if (iL > 0) {
            try {
                if (this.d == null) {
                    this.d = this.q.a(255);
                }
                int i = this.f;
                int i2 = this.g;
                int i3 = i - i2;
                if (i3 >= iL) {
                    System.arraycopy(this.e, i2, this.d, 0, iL);
                    this.g += iL;
                } else if (this.c.remaining() + i3 >= iL) {
                    System.arraycopy(this.e, this.g, this.d, 0, i3);
                    this.g = this.f;
                    m();
                    int i4 = iL - i3;
                    System.arraycopy(this.e, 0, this.d, i3, i4);
                    this.g += i4;
                } else {
                    this.t = 1;
                }
            } catch (Exception e) {
                Log.w(y, "Error Reading Block", e);
                this.t = 1;
            }
        }
        return iL;
    }

    private int l() {
        try {
            m();
            byte[] bArr = this.e;
            int i = this.g;
            this.g = i + 1;
            return bArr[i] & UByte.MAX_VALUE;
        } catch (Exception unused) {
            this.t = 1;
            return 0;
        }
    }

    private void m() {
        if (this.f > this.g) {
            return;
        }
        if (this.e == null) {
            this.e = this.q.a(16384);
        }
        this.g = 0;
        int iMin = Math.min(this.c.remaining(), 16384);
        this.f = iMin;
        this.c.get(this.e, 0, iMin);
    }

    public boolean a() {
        if (this.p.c <= 0) {
            return false;
        }
        if (this.n == c() - 1) {
            this.o++;
        }
        int i = this.p.m;
        if (i != -1 && this.o > i) {
            return false;
        }
        this.n = (this.n + 1) % this.p.c;
        return true;
    }

    public int b() {
        return this.n;
    }

    public int c() {
        return this.p.c;
    }

    public int d() {
        return this.p.g;
    }

    public int e() {
        int i;
        if (this.p.c <= 0 || (i = this.n) < 0) {
            return 0;
        }
        return a(i);
    }

    public synchronized Bitmap f() {
        if (this.p.c <= 0 || this.n < 0) {
            String str = y;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "unable to decode frame, frameCount=" + this.p.c + " framePointer=" + this.n);
            }
            this.t = 1;
        }
        int i = this.t;
        if (i != 1 && i != 2) {
            this.t = 0;
            c cVar = this.p.e.get(this.n);
            int i2 = this.n - 1;
            c cVar2 = i2 >= 0 ? this.p.e.get(i2) : null;
            int[] iArr = cVar.k;
            if (iArr == null) {
                iArr = this.p.a;
            }
            this.a = iArr;
            if (iArr != null) {
                if (cVar.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[cVar.h] = 0;
                }
                return a(cVar, cVar2);
            }
            String str2 = y;
            if (Log.isLoggable(str2, 3)) {
                Log.d(str2, "No Valid Color Table for frame #" + this.n);
            }
            this.t = 1;
            return null;
        }
        String str3 = y;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.t);
        }
        return null;
    }

    public int g() {
        return this.p.f;
    }

    public void h() {
        this.o = 0;
    }

    public boolean b(int i) {
        if (i < -1 || i >= c()) {
            return false;
        }
        this.n = i;
        return true;
    }

    int a(int i) {
        if (i >= 0) {
            d dVar = this.p;
            if (i < dVar.c) {
                return dVar.e.get(i).i;
            }
        }
        return -1;
    }

    synchronized void a(d dVar, byte[] bArr) {
        a(dVar, ByteBuffer.wrap(bArr));
    }

    synchronized void a(d dVar, ByteBuffer byteBuffer) {
        a(dVar, byteBuffer, 1);
    }

    synchronized void a(d dVar, ByteBuffer byteBuffer, int i) {
        try {
            if (i > 0) {
                int iHighestOneBit = Integer.highestOneBit(i);
                this.t = 0;
                this.p = dVar;
                this.x = false;
                this.n = -1;
                h();
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.c = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.c.order(ByteOrder.LITTLE_ENDIAN);
                this.s = false;
                Iterator<c> it = dVar.e.iterator();
                while (it.hasNext()) {
                    if (it.next().g == 3) {
                        this.s = true;
                        break;
                    }
                }
                this.u = iHighestOneBit;
                int i2 = dVar.f;
                this.w = i2 / iHighestOneBit;
                int i3 = dVar.g;
                this.v = i3 / iHighestOneBit;
                this.l = this.q.a(i2 * i3);
                this.m = this.q.b(this.w * this.v);
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int a(byte[] bArr) {
        d dVarA = i().a(bArr).a();
        this.p = dVarA;
        if (bArr != null) {
            a(dVarA, bArr);
        }
        return this.t;
    }

    private Bitmap a(c cVar, c cVar2) {
        int i;
        int i2;
        int iA;
        int i3;
        int i4;
        int[] iArr = this.m;
        int i5 = 0;
        if (cVar2 == null) {
            Arrays.fill(iArr, 0);
        }
        int i6 = 3;
        int i7 = 2;
        if (cVar2 != null && (i3 = cVar2.g) > 0) {
            if (i3 == 2) {
                if (!cVar.f) {
                    d dVar = this.p;
                    i4 = dVar.l;
                    if (cVar.k != null && dVar.j == cVar.h) {
                    }
                    a(iArr, cVar2, i4);
                } else if (this.n == 0) {
                    this.x = true;
                }
                i4 = 0;
                a(iArr, cVar2, i4);
            } else if (i3 == 3) {
                Bitmap bitmap = this.r;
                if (bitmap == null) {
                    a(iArr, cVar2, 0);
                } else {
                    int i8 = cVar2.d;
                    int i9 = this.u;
                    int i10 = i8 / i9;
                    int i11 = cVar2.b / i9;
                    int i12 = cVar2.c / i9;
                    int i13 = cVar2.a / i9;
                    int i14 = this.w;
                    bitmap.getPixels(iArr, (i11 * i14) + i13, i14, i13, i11, i12, i10);
                }
            }
        }
        a(cVar);
        int i15 = cVar.d;
        int i16 = this.u;
        int i17 = i15 / i16;
        int i18 = cVar.b / i16;
        int i19 = cVar.c / i16;
        int i20 = cVar.a / i16;
        boolean z = this.n == 0;
        int i21 = 8;
        int i22 = 0;
        int i23 = 1;
        while (i5 < i17) {
            if (cVar.e) {
                if (i22 >= i17) {
                    i23++;
                    if (i23 == i7) {
                        i22 = 4;
                    } else if (i23 == i6) {
                        i21 = 4;
                        i22 = 2;
                    } else if (i23 == 4) {
                        i21 = 2;
                        i22 = 1;
                    }
                }
                i2 = i22 + i21;
            } else {
                i2 = i22;
                i22 = i5;
            }
            int i24 = i22 + i18;
            if (i24 < this.v) {
                int i25 = this.w;
                int i26 = i24 * i25;
                int i27 = i26 + i20;
                int i28 = i27 + i19;
                int i29 = i26 + i25;
                if (i29 < i28) {
                    i28 = i29;
                }
                int i30 = this.u;
                int i31 = i5 * i30 * cVar.c;
                int i32 = ((i28 - i27) * i30) + i31;
                int i33 = i27;
                while (i33 < i28) {
                    int i34 = i17;
                    int i35 = i18;
                    if (this.u == 1) {
                        iA = this.a[this.l[i31] & UByte.MAX_VALUE];
                    } else {
                        iA = a(i31, i32, cVar.c);
                    }
                    if (iA != 0) {
                        iArr[i33] = iA;
                    } else if (!this.x && z) {
                        this.x = true;
                    }
                    i31 += this.u;
                    i33++;
                    i17 = i34;
                    i18 = i35;
                }
            }
            i5++;
            i17 = i17;
            i22 = i2;
            i18 = i18;
            i6 = 3;
            i7 = 2;
        }
        if (this.s && ((i = cVar.g) == 0 || i == 1)) {
            if (this.r == null) {
                this.r = j();
            }
            Bitmap bitmap2 = this.r;
            int i36 = this.w;
            bitmap2.setPixels(iArr, 0, i36, 0, 0, i36, this.v);
        }
        Bitmap bitmapJ = j();
        int i37 = this.w;
        bitmapJ.setPixels(iArr, 0, i37, 0, 0, i37, this.v);
        return bitmapJ;
    }

    public b() {
        this(new g());
    }

    private void a(int[] iArr, c cVar, int i) {
        int i2 = cVar.d;
        int i3 = this.u;
        int i4 = i2 / i3;
        int i5 = cVar.b / i3;
        int i6 = cVar.c / i3;
        int i7 = cVar.a / i3;
        int i8 = this.w;
        int i9 = (i5 * i8) + i7;
        int i10 = (i4 * i8) + i9;
        while (i9 < i10) {
            int i11 = i9 + i6;
            for (int i12 = i9; i12 < i11; i12++) {
                iArr[i12] = i;
            }
            i9 += this.w;
        }
    }

    private int a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.u + i; i9++) {
            byte[] bArr = this.l;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.a[bArr[i9] & UByte.MAX_VALUE];
            if (i10 != 0) {
                i7 += (i10 >> 24) & 255;
                i6 += (i10 >> 16) & 255;
                i5 += (i10 >> 8) & 255;
                i4 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.u + i11; i12++) {
            byte[] bArr2 = this.l;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.a[bArr2[i12] & UByte.MAX_VALUE];
            if (i13 != 0) {
                i7 += (i13 >> 24) & 255;
                i6 += (i13 >> 16) & 255;
                i5 += (i13 >> 8) & 255;
                i4 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i7 / i8) << 24) | ((i6 / i8) << 16) | ((i5 / i8) << 8) | (i4 / i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v16, types: [short] */
    /* JADX WARN: Type inference failed for: r4v18 */
    private void a(c cVar) {
        int i;
        int i2;
        short s;
        this.f = 0;
        this.g = 0;
        if (cVar != null) {
            this.c.position(cVar.j);
        }
        if (cVar == null) {
            d dVar = this.p;
            i = dVar.f;
            i2 = dVar.g;
        } else {
            i = cVar.c;
            i2 = cVar.d;
        }
        int i3 = i * i2;
        byte[] bArr = this.l;
        if (bArr == null || bArr.length < i3) {
            this.l = this.q.a(i3);
        }
        if (this.i == null) {
            this.i = new short[4096];
        }
        if (this.j == null) {
            this.j = new byte[4096];
        }
        if (this.k == null) {
            this.k = new byte[4097];
        }
        int iL = l();
        int i4 = 1;
        int i5 = 1 << iL;
        int i6 = i5 + 1;
        int i7 = i5 + 2;
        int i8 = iL + 1;
        int i9 = (1 << i8) - 1;
        for (int i10 = 0; i10 < i5; i10++) {
            this.i[i10] = 0;
            this.j[i10] = (byte) i10;
        }
        int i11 = -1;
        int i12 = i8;
        int i13 = i7;
        int i14 = i9;
        int i15 = 0;
        int iK = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = -1;
        while (i15 < i3) {
            if (iK == 0) {
                iK = k();
                if (iK <= 0) {
                    this.t = 3;
                    break;
                }
                i17 = 0;
            }
            i16 += (this.d[i17] & UByte.MAX_VALUE) << i18;
            i18 += 8;
            i17 += i4;
            iK += i11;
            i20 = i20;
            i13 = i13;
            i12 = i12;
            int i23 = i22;
            while (true) {
                if (i18 < i12) {
                    i4 = 1;
                    i11 = -1;
                    i22 = i23;
                    i8 = i8;
                    break;
                }
                int i24 = i16 & i14;
                i16 >>= i12;
                i18 -= i12;
                if (i24 != i5) {
                    if (i24 > i13) {
                        i8 = i8;
                        this.t = 3;
                    } else {
                        i8 = i8;
                        if (i24 != i6) {
                            i6 = i6;
                            int i25 = i23;
                            if (i25 == -1) {
                                this.k[i21] = this.j[i24];
                                i23 = i24;
                                i21++;
                                i20 = i23;
                            } else {
                                if (i24 >= i13) {
                                    this.k[i21] = (byte) i20;
                                    s = i25;
                                    i21++;
                                } else {
                                    s = i24;
                                }
                                while (s >= i5) {
                                    this.k[i21] = this.j[s];
                                    s = this.i[s];
                                    i21++;
                                    i24 = i24;
                                }
                                int i26 = i24;
                                byte[] bArr2 = this.j;
                                i20 = bArr2[s] & UByte.MAX_VALUE;
                                int i27 = i21 + 1;
                                int i28 = i5;
                                byte b = (byte) i20;
                                this.k[i21] = b;
                                if (i13 < 4096) {
                                    this.i[i13] = (short) i25;
                                    bArr2[i13] = b;
                                    i13++;
                                    if ((i13 & i14) == 0 && i13 < 4096) {
                                        i12++;
                                        i14 += i13;
                                    }
                                }
                                i21 = i27;
                                while (i21 > 0) {
                                    i21--;
                                    this.l[i19] = this.k[i21];
                                    i15++;
                                    i19++;
                                }
                                i23 = i26;
                                i5 = i28;
                            }
                        }
                    }
                    i8 = i8;
                    i22 = i23;
                    i4 = 1;
                    i11 = -1;
                    break;
                }
                i12 = i8;
                i13 = i7;
                i14 = i9;
                i23 = -1;
            }
        }
        for (int i29 = i19; i29 < i3; i29++) {
            this.l[i29] = 0;
        }
    }

    private static void a(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
    }
}
