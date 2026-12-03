package com.finogeeks.lib.applet.f.f.i;

import com.finogeeks.lib.applet.f.f.f.k;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;

/* JADX INFO: compiled from: Zip4jUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public static boolean a(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static long b(long j) {
        return a(j) + (j >> 32);
    }

    private static long c(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        if (i < 1980) {
            return 2162688L;
        }
        return (calendar.get(13) >> 1) | ((i - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
    }

    public static long d(long j) {
        if (j < 0) {
            return 2162688L;
        }
        long jC = c(j);
        if (jC != 2162688) {
            return jC + ((j % 2000) << 32);
        }
        return 2162688L;
    }

    public static boolean a(File file) throws com.finogeeks.lib.applet.f.f.c.a {
        if (file == null) {
            throw new com.finogeeks.lib.applet.f.f.c.a("output path is null");
        }
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("output directory is not valid");
        }
        if (file.mkdirs()) {
            return true;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Cannot create output directories");
    }

    private static long a(long j) {
        int i = (int) ((j << 1) & 62);
        int i2 = (int) ((j >> 5) & 63);
        int i3 = (int) ((j >> 11) & 31);
        int i4 = (int) ((j >> 16) & 31);
        int i5 = (int) (((j >> 21) & 15) - 1);
        int i6 = (int) (((j >> 25) & 127) + 1980);
        Calendar calendar = Calendar.getInstance();
        calendar.set(i6, i5, i4, i3, i2, i);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static byte[] a(char[] cArr) {
        byte[] bArr = new byte[cArr.length];
        for (int i = 0; i < cArr.length; i++) {
            bArr[i] = (byte) cArr[i];
        }
        return bArr;
    }

    public static com.finogeeks.lib.applet.f.f.f.r.d a(k kVar) {
        if (kVar.d() != com.finogeeks.lib.applet.f.f.f.r.d.AES_INTERNAL_ONLY) {
            return kVar.d();
        }
        if (kVar.b() != null) {
            return kVar.b().d();
        }
        throw new RuntimeException("AesExtraDataRecord not present in local header for aes encrypted data");
    }

    public static int a(InputStream inputStream, byte[] bArr) throws IOException {
        int iA = inputStream.read(bArr);
        if (iA == bArr.length || (iA = a(inputStream, bArr, iA)) == bArr.length) {
            return iA;
        }
        throw new IOException("Cannot read fully into byte buffer");
    }

    public static int a(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IllegalArgumentException("Negative offset");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i + i2 > bArr.length) {
            throw new IllegalArgumentException("Length greater than buffer size");
        }
        while (i3 != i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                if (i3 == 0) {
                    return -1;
                }
                return i3;
            }
            i3 += i4;
        }
        return i3;
    }

    private static int a(InputStream inputStream, byte[] bArr, int i) throws IOException {
        int length = bArr.length - i;
        int i2 = 0;
        for (int i3 = 1; i < bArr.length && i2 != -1 && i3 < 15; i3++) {
            i2 = inputStream.read(bArr, i, length);
            if (i2 > 0) {
                i += i2;
                length -= i2;
            }
        }
        return i;
    }
}
