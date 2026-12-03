package com.finogeeks.mop.plugins.externallibs.brotli.dec;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: BitReader.java */
/* JADX INFO: loaded from: classes2.dex */
final class a {
    private InputStream d;
    private boolean e;
    long f;
    int g;
    private int h;
    private final byte[] a = new byte[4160];
    private final int[] b = new int[1040];
    private final h c = new h();
    private int i = 0;

    a() {
    }

    static void a(a aVar, boolean z) {
        if (aVar.e) {
            int i = ((aVar.h << 2) + ((aVar.g + 7) >> 3)) - 8;
            int i2 = aVar.i;
            if (i > i2) {
                throw new b("Read after end");
            }
            if (z && i != i2) {
                throw new b("Unused bytes after end");
            }
        }
    }

    static void b(a aVar) {
        int i = aVar.g;
        if (i >= 32) {
            int[] iArr = aVar.b;
            int i2 = aVar.h;
            aVar.h = i2 + 1;
            aVar.f = (((long) iArr[i2]) << 32) | (aVar.f >>> 32);
            aVar.g = i - 32;
        }
    }

    static int c(a aVar) {
        return (aVar.e ? (aVar.i + 3) >> 2 : 1024) - aVar.h;
    }

    static void d(a aVar) {
        int i = (64 - aVar.g) & 7;
        if (i != 0 && a(aVar, i) != 0) {
            throw new b("Corrupted padding bits");
        }
    }

    private static void e(a aVar) {
        f(aVar);
        a(aVar, false);
        b(aVar);
        b(aVar);
    }

    static void f(a aVar) {
        int i = aVar.h;
        if (i <= 1015) {
            return;
        }
        if (aVar.e) {
            if (c(aVar) < -2) {
                throw new b("No more input");
            }
            return;
        }
        int i2 = i << 2;
        int i3 = 4096 - i2;
        byte[] bArr = aVar.a;
        System.arraycopy(bArr, i2, bArr, 0, i3);
        aVar.h = 0;
        while (i3 < 4096) {
            try {
                int i4 = aVar.d.read(aVar.a, i3, 4096 - i3);
                if (i4 <= 0) {
                    aVar.e = true;
                    aVar.i = i3;
                    i3 += 3;
                    break;
                }
                i3 += i4;
            } catch (IOException e) {
                throw new b("Failed to read input", e);
            }
        }
        h.a(aVar.c, i3 >> 2);
    }

    static void g(a aVar) {
        if (aVar.g == 64) {
            e(aVar);
        }
    }

    static int a(a aVar, int i) {
        b(aVar);
        long j = aVar.f;
        int i2 = aVar.g;
        int i3 = ((int) (j >>> i2)) & ((1 << i) - 1);
        aVar.g = i2 + i;
        return i3;
    }

    static void a(a aVar, InputStream inputStream) {
        if (aVar.d == null) {
            h.a(aVar.c, aVar.a, aVar.b);
            aVar.d = inputStream;
            aVar.f = 0L;
            aVar.g = 64;
            aVar.h = 1024;
            aVar.e = false;
            e(aVar);
            return;
        }
        throw new IllegalStateException("Bit reader already has associated input stream");
    }

    static void a(a aVar) throws IOException {
        InputStream inputStream = aVar.d;
        aVar.d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    static void a(a aVar, byte[] bArr, int i, int i2) {
        if ((aVar.g & 7) != 0) {
            throw new b("Unaligned copyBytes");
        }
        while (true) {
            int i3 = aVar.g;
            if (i3 == 64 || i2 == 0) {
                break;
            }
            bArr[i] = (byte) (aVar.f >>> i3);
            aVar.g = i3 + 8;
            i2--;
            i++;
        }
        if (i2 == 0) {
            return;
        }
        int iMin = Math.min(c(aVar), i2 >> 2);
        if (iMin > 0) {
            int i4 = iMin << 2;
            System.arraycopy(aVar.a, aVar.h << 2, bArr, i, i4);
            i += i4;
            i2 -= i4;
            aVar.h += iMin;
        }
        if (i2 == 0) {
            return;
        }
        if (c(aVar) <= 0) {
            while (i2 > 0) {
                try {
                    int i5 = aVar.d.read(bArr, i, i2);
                    if (i5 == -1) {
                        throw new b("Unexpected end of input");
                    }
                    i += i5;
                    i2 -= i5;
                } catch (IOException e) {
                    throw new b("Failed to read input", e);
                }
            }
            return;
        }
        b(aVar);
        while (i2 != 0) {
            long j = aVar.f;
            int i6 = aVar.g;
            bArr[i] = (byte) (j >>> i6);
            aVar.g = i6 + 8;
            i2--;
            i++;
        }
        a(aVar, false);
    }
}
