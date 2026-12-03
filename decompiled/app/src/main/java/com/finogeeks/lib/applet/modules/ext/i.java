package com.finogeeks.lib.applet.modules.ext;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ByteArray.kt */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final byte[][] a(byte[] split, int i) {
        Intrinsics.checkParameterIsNotNull(split, "$this$split");
        int length = split.length;
        int iCeil = (int) Math.ceil(((double) length) / ((double) i));
        byte[][] bArr = new byte[0][];
        for (int i2 = 0; i2 < iCeil; i2++) {
            int i3 = i2 * i;
            int i4 = i3 + i;
            if (i4 > length) {
                i4 = length;
            }
            bArr = (byte[][]) ArraysKt.plus(bArr, ArraysKt.copyOfRange(split, i3, i4));
        }
        return bArr;
    }

    public static final byte[] a(byte[] merge, byte[] another) {
        Intrinsics.checkParameterIsNotNull(merge, "$this$merge");
        Intrinsics.checkParameterIsNotNull(another, "another");
        int length = merge.length;
        int length2 = another.length;
        byte[] bArr = new byte[length + length2];
        System.arraycopy(merge, 0, bArr, 0, length);
        System.arraycopy(another, 0, bArr, length, length2);
        return bArr;
    }

    public static final byte[] a(byte[][] merge) {
        Intrinsics.checkParameterIsNotNull(merge, "$this$merge");
        int length = merge.length;
        if (length == 0) {
            return null;
        }
        if (length == 1) {
            return merge[0];
        }
        byte[] bArrA = merge[0];
        for (int i = 1; i < length; i++) {
            byte[] bArr = merge[i];
            if (bArr != null) {
                bArrA = bArrA != null ? a(bArrA, bArr) : null;
            }
        }
        return bArrA;
    }
}
