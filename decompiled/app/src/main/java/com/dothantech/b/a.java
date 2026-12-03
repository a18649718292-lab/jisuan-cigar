package com.dothantech.b;

import android.util.Log;
import com.dothantech.common.ab;
import com.umeng.analytics.pro.dn;
import java.util.Base64;
import kotlin.UByte;

/* JADX INFO: compiled from: BleScanRecord.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    protected static final short[] a = {20, 60, 120, 180, 244, 514};
    protected static final short[] b = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 16, 20};

    /* JADX INFO: renamed from: com.dothantech.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BleScanRecord.java */
    public static class C0006a {
        public short a;
        public short b;
        public short c;
        public short d;
        public short e;
        public String f;
        public char g;
        public int h;
        public byte i;
        public byte j;
        public byte k;
        public byte l;

        public static C0006a a(String str) {
            byte[] bArr;
            if (!ab.a((CharSequence) str) && str.length() >= 16 && str.charAt(0) == 'N' && str.charAt(1) == 'T') {
                try {
                    byte[] bArrDecode = Base64.getDecoder().decode(str);
                    if (bArrDecode == null) {
                        return null;
                    }
                    if (bArrDecode == null || bArrDecode.length < 14 || bArrDecode[0] != 53 || bArrDecode[1] != 51) {
                        bArr = null;
                    } else {
                        bArr = bArrDecode;
                        bArrDecode = null;
                    }
                    if (bArrDecode == null || bArrDecode.length < 3 || bArrDecode.length >= 14 || bArrDecode[0] != 53 || bArrDecode[1] != 51) {
                        bArrDecode = null;
                    }
                    if (bArr == null && bArrDecode == null) {
                        return null;
                    }
                    C0006a c0006a = new C0006a();
                    if (bArr != null) {
                        c0006a.a = (short) (bArr[2] & UByte.MAX_VALUE);
                        c0006a.b = (short) (((short) (bArr[3] & UByte.MAX_VALUE)) * 20);
                        c0006a.c = (short) (bArr[4] & UByte.MAX_VALUE);
                        c0006a.d = (short) (((short) (bArr[5] & UByte.MAX_VALUE)) * 20);
                        c0006a.e = (short) (bArr[6] & UByte.MAX_VALUE);
                        c0006a.f = a.a(bArr, 7, 11, false);
                        c0006a.g = (char) bArr[11];
                        c0006a.h = (short) com.dothantech.common.u.a(bArr[12], bArr[13]);
                        if (bArr.length > 16) {
                            byte b = bArr[16];
                            c0006a.i = (byte) (b & dn.m);
                            c0006a.j = (byte) ((b & UByte.MAX_VALUE) >>> 4);
                        }
                        if (bArr.length > 17) {
                            byte b2 = bArr[17];
                            c0006a.k = (byte) (b2 & dn.m);
                            c0006a.l = (byte) ((b2 & UByte.MAX_VALUE) >>> 4);
                        }
                    }
                    if (bArrDecode != null) {
                        if (bArrDecode.length > 2) {
                            c0006a.h = (short) (bArrDecode[2] & dn.m);
                        }
                        if (bArrDecode.length > 4) {
                            int i = bArrDecode[3] & dn.m;
                            short[] sArr = a.a;
                            short s = i < 6 ? a.a[i] : (short) 180;
                            c0006a.d = s;
                            c0006a.b = s;
                            c0006a.c = a.b[(bArrDecode[3] & UByte.MAX_VALUE) >>> 4];
                            c0006a.e = a.b[bArrDecode[4] & dn.m];
                        }
                        if (bArrDecode.length > 5) {
                            c0006a.g = (char) bArrDecode[5];
                        }
                        if (bArrDecode.length > 6) {
                            byte b3 = bArrDecode[6];
                            c0006a.i = (byte) (b3 & dn.m);
                            c0006a.j = (byte) ((b3 & UByte.MAX_VALUE) >>> 4);
                        }
                        if (bArrDecode.length > 7) {
                            byte b4 = bArrDecode[7];
                            c0006a.k = (byte) (b4 & dn.m);
                            c0006a.l = (byte) ((b4 & UByte.MAX_VALUE) >>> 4);
                        }
                    }
                    return c0006a;
                } catch (Throwable unused) {
                    Log.i("", "DetongFactoryInfo.valueOf() exception!");
                }
            }
            return null;
        }
    }

    private static String a(byte[] bArr, boolean z) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return a(bArr, 0, bArr.length, true);
    }

    public static String a(byte[] bArr, int i, int i2, boolean z) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("0x");
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            sb.append(com.dothantech.common.u.a(bArr[i3]));
        }
        return sb.toString();
    }

    public final String toString() {
        return "flags = " + com.dothantech.common.k.a((byte[]) null) + ", \nuncompletedUUID16 = " + a(null, true) + ", \nfullName     = null, \nshortName    = null, \nfactoryInfo  = " + com.dothantech.common.k.a((byte[]) null) + ", \nfactoryInfo2 = " + com.dothantech.common.k.a((byte[]) null) + ", \ndetongInfo : \n";
    }
}
