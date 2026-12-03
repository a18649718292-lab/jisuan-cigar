package com.finogeeks.lib.applet.f.d;

import java.util.Arrays;

/* JADX INFO: compiled from: SegmentedByteString.java */
/* JADX INFO: loaded from: classes.dex */
final class s extends f {
    final transient byte[][] g;
    final transient int[] h;

    s(c cVar, int i) {
        super(null);
        w.a(cVar.c, 0L, i);
        q qVar = cVar.b;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = qVar.c;
            int i6 = qVar.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            qVar = qVar.f;
        }
        this.g = new byte[i4][];
        this.h = new int[i4 * 2];
        q qVar2 = cVar.b;
        int i7 = 0;
        while (i2 < i) {
            this.g[i7] = qVar2.a;
            i2 += qVar2.c - qVar2.b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.h;
            iArr[i7] = i2;
            iArr[this.g.length + i7] = qVar2.b;
            qVar2.d = true;
            i7++;
            qVar2 = qVar2.f;
        }
    }

    private f i() {
        return new f(g());
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public String a() {
        return i().a();
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public String b() {
        return i().b();
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public f c() {
        return i().c();
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public f d() {
        return i().d();
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public int e() {
        return this.h[this.g.length - 1];
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.e() == e() && a(0, fVar, 0, e())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public f f() {
        return i().f();
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public byte[] g() {
        int[] iArr = this.h;
        byte[][] bArr = this.g;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.h;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.g[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public String h() {
        return i().h();
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int length = this.g.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.g[i2];
            int[] iArr = this.h;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.c = i4;
        return i4;
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public String toString() {
        return i().toString();
    }

    private int b(int i) {
        int iBinarySearch = Arrays.binarySearch(this.h, 0, this.g.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public f a(int i, int i2) {
        return i().a(i, i2);
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public byte a(int i) {
        w.a(this.h[this.g.length - 1], i, 1L);
        int iB = b(i);
        int i2 = iB == 0 ? 0 : this.h[iB - 1];
        int[] iArr = this.h;
        byte[][] bArr = this.g;
        return bArr[iB][(i - i2) + iArr[bArr.length + iB]];
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    void a(c cVar) {
        int length = this.g.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.h;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            q qVar = new q(this.g[i], i3, (i3 + i4) - i2, true, false);
            q qVar2 = cVar.b;
            if (qVar2 == null) {
                qVar.g = qVar;
                qVar.f = qVar;
                cVar.b = qVar;
            } else {
                qVar2.g.a(qVar);
            }
            i++;
            i2 = i4;
        }
        cVar.c += (long) i2;
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public boolean a(int i, f fVar, int i2, int i3) {
        if (i < 0 || i > e() - i3) {
            return false;
        }
        int iB = b(i);
        while (i3 > 0) {
            int i4 = iB == 0 ? 0 : this.h[iB - 1];
            int iMin = Math.min(i3, ((this.h[iB] - i4) + i4) - i);
            int[] iArr = this.h;
            byte[][] bArr = this.g;
            if (!fVar.a(i2, bArr[iB], (i - i4) + iArr[bArr.length + iB], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // com.finogeeks.lib.applet.f.d.f
    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > e() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iB = b(i);
        while (i3 > 0) {
            int i4 = iB == 0 ? 0 : this.h[iB - 1];
            int iMin = Math.min(i3, ((this.h[iB] - i4) + i4) - i);
            int[] iArr = this.h;
            byte[][] bArr2 = this.g;
            if (!w.a(bArr2[iB], (i - i4) + iArr[bArr2.length + iB], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iB++;
        }
        return true;
    }
}
