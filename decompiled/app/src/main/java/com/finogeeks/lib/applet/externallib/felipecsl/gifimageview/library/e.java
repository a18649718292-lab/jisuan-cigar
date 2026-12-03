package com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private ByteBuffer b;
    private d c;
    private final byte[] a = new byte[256];
    private int d = 0;

    private void b(int i) {
        boolean z = false;
        while (!z && !b() && this.c.c <= i) {
            int iC = c();
            if (iC == 33) {
                int iC2 = c();
                if (iC2 == 1) {
                    m();
                } else if (iC2 == 249) {
                    this.c.d = new c();
                    g();
                } else if (iC2 == 254) {
                    m();
                } else if (iC2 != 255) {
                    m();
                } else {
                    e();
                    String str = "";
                    for (int i2 = 0; i2 < 11; i2++) {
                        str = str + ((char) this.a[i2]);
                    }
                    if (str.equals("NETSCAPE2.0")) {
                        j();
                    } else {
                        m();
                    }
                }
            } else if (iC == 44) {
                d dVar = this.c;
                if (dVar.d == null) {
                    dVar.d = new c();
                }
                d();
            } else if (iC != 59) {
                this.c.b = 1;
            } else {
                z = true;
            }
        }
    }

    private int c() {
        try {
            return this.b.get() & UByte.MAX_VALUE;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    private void d() {
        this.c.d.a = k();
        this.c.d.b = k();
        this.c.d.c = k();
        this.c.d.d = k();
        int iC = c();
        boolean z = (iC & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iC & 7) + 1);
        this.c.d.e = (iC & 64) != 0;
        if (z) {
            this.c.d.k = a(iPow);
        } else {
            this.c.d.k = null;
        }
        this.c.d.j = this.b.position();
        n();
        if (b()) {
            return;
        }
        d dVar = this.c;
        dVar.c++;
        dVar.e.add(dVar.d);
    }

    private int e() {
        int iC = c();
        this.d = iC;
        int i = 0;
        if (iC > 0) {
            int i2 = 0;
            while (true) {
                try {
                    int i3 = this.d;
                    if (i >= i3) {
                        break;
                    }
                    i2 = i3 - i;
                    this.b.get(this.a, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.d, e);
                    }
                    this.c.b = 1;
                }
            }
        }
        return i;
    }

    private void f() {
        b(Integer.MAX_VALUE);
    }

    private void g() {
        c();
        int iC = c();
        c cVar = this.c.d;
        cVar.g = (iC & 28) >> 2;
        if (cVar.g == 0) {
            cVar.g = 1;
        }
        this.c.d.f = (iC & 1) != 0;
        int iK = k();
        if (iK < 2) {
            iK = 10;
        }
        c cVar2 = this.c.d;
        cVar2.i = iK * 10;
        cVar2.h = c();
        c();
    }

    private void h() {
        String str = "";
        for (int i = 0; i < 6; i++) {
            str = str + ((char) c());
        }
        if (!str.startsWith("GIF")) {
            this.c.b = 1;
            return;
        }
        i();
        if (!this.c.h || b()) {
            return;
        }
        d dVar = this.c;
        dVar.a = a(dVar.i);
        d dVar2 = this.c;
        dVar2.l = dVar2.a[dVar2.j];
    }

    private void i() {
        this.c.f = k();
        this.c.g = k();
        int iC = c();
        this.c.h = (iC & 128) != 0;
        d dVar = this.c;
        dVar.i = 2 << (iC & 7);
        dVar.j = c();
        this.c.k = c();
    }

    private void j() {
        do {
            e();
            byte[] bArr = this.a;
            if (bArr[0] == 1) {
                int i = bArr[1] & UByte.MAX_VALUE;
                int i2 = bArr[2] & UByte.MAX_VALUE;
                d dVar = this.c;
                dVar.m = (i2 << 8) | i;
                if (dVar.m == 0) {
                    dVar.m = -1;
                }
            }
            if (this.d <= 0) {
                return;
            }
        } while (!b());
    }

    private int k() {
        return this.b.getShort();
    }

    private void l() {
        this.b = null;
        Arrays.fill(this.a, (byte) 0);
        this.c = new d();
        this.d = 0;
    }

    private void m() {
        int iC;
        do {
            try {
                iC = c();
                ByteBuffer byteBuffer = this.b;
                byteBuffer.position(byteBuffer.position() + iC);
            } catch (IllegalArgumentException unused) {
                return;
            }
        } while (iC > 0);
    }

    private void n() {
        c();
        m();
    }

    public e a(ByteBuffer byteBuffer) {
        l();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public e a(byte[] bArr) {
        if (bArr != null) {
            a(ByteBuffer.wrap(bArr));
        } else {
            this.b = null;
            this.c.b = 2;
        }
        return this;
    }

    public d a() {
        if (this.b != null) {
            if (b()) {
                return this.c;
            }
            h();
            if (!b()) {
                f();
                d dVar = this.c;
                if (dVar.c < 0) {
                    dVar.b = 1;
                }
            }
            return this.c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    private int[] a(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & UByte.MAX_VALUE;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & UByte.MAX_VALUE;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & UByte.MAX_VALUE);
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.c.b = 1;
        }
        return iArr;
    }

    private boolean b() {
        return this.c.b != 0;
    }
}
