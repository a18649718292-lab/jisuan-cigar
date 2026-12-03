package com.dothantech.h;

import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import com.umeng.analytics.pro.dn;
import java.nio.charset.StandardCharsets;
import kotlin.UByte;

/* JADX INFO: compiled from: QRCodeWaterMarkChecker.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static int[] a = {197, 257, 571, 991};

    /* JADX WARN: Code duplicated, block: B:38:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0 A[RETURN] */
    public static boolean a(String str, byte[] bArr, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte[] bytes;
        int i8;
        int i9;
        int i10;
        if (bArr != null && bArr.length >= 3) {
            byte b = bArr[0];
            if (((b & UByte.MAX_VALUE) >>> 4) != 5) {
                if (((b & UByte.MAX_VALUE) >>> 4) != 3 || (b & dn.m) != 13) {
                    return false;
                }
                int i11 = bArr[1];
                i2 = ((i11 & 255) >>> 6) & 3;
                i3 = (i11 & 63) << 4;
                i4 = bArr[2];
            } else {
                if ((b & dn.m) == 9) {
                    if (bArr.length < 4) {
                        return false;
                    }
                    byte b2 = bArr[1];
                    if (((b2 & UByte.MAX_VALUE) >>> 4) != 3 || (b2 & dn.m) != 13) {
                        return false;
                    }
                    int i12 = bArr[2];
                    i2 = ((i12 & 255) >>> 6) & 3;
                    i3 = (i12 & 63) << 4;
                    i4 = bArr[3];
                } else {
                    if ((b & dn.m) != 3) {
                        return false;
                    }
                    int i13 = bArr[1];
                    if (((i13 & 255) >>> 4) != 13) {
                        return false;
                    }
                    i2 = ((i13 & 255) >>> 2) & 3;
                    i3 = (i13 & 3) << 8;
                    i5 = bArr[2] & 255;
                }
                i6 = i5 | i3;
                if (i6 == 1022) {
                    return true;
                }
                i7 = 1048575 & (a[i2 & 3] + i);
                if (!TextUtils.isEmpty(str)) {
                    bytes = str.getBytes(StandardCharsets.UTF_8);
                    for (i8 = 0; i8 < bytes.length; i8++) {
                        int i14 = i7 + (i7 >>> 5);
                        int i15 = bytes[i8] & UByte.MAX_VALUE;
                        if ((i8 & 2) == 0) {
                            i9 = 3;
                        } else {
                            i9 = 5;
                        }
                        int i16 = i14 + (i15 * i9);
                        if ((i8 & 1) == 0) {
                            i10 = 11;
                        } else {
                            i10 = 13;
                        }
                        i7 = i16 + i10;
                    }
                }
                if (i6 == (i7 % PointerIconCompat.TYPE_ZOOM_OUT) + 3) {
                    return true;
                }
            }
            i5 = (i4 & 255) >>> 4;
            i6 = i5 | i3;
            if (i6 == 1022) {
                return true;
            }
            i7 = 1048575 & (a[i2 & 3] + i);
            if (!TextUtils.isEmpty(str)) {
                bytes = str.getBytes(StandardCharsets.UTF_8);
                while (i8 < bytes.length) {
                    int i17 = i7 + (i7 >>> 5);
                    int i18 = bytes[i8] & UByte.MAX_VALUE;
                    if ((i8 & 2) == 0) {
                        i9 = 3;
                    } else {
                        i9 = 5;
                    }
                    int i19 = i17 + (i18 * i9);
                    if ((i8 & 1) == 0) {
                        i10 = 11;
                    } else {
                        i10 = 13;
                    }
                    i7 = i19 + i10;
                }
            }
            if (i6 == (i7 % PointerIconCompat.TYPE_ZOOM_OUT) + 3) {
                return true;
            }
        }
        return false;
    }
}
