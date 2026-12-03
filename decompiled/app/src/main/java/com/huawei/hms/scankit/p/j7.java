package com.huawei.hms.scankit.p;

import java.util.HashMap;
import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j7 {
    private static float a = 2.51f;
    private static float b = 0.03f;
    private static float c = 2.43f;
    private static float d = 0.59f;
    private static float e = 0.14f;
    private static HashMap f = new HashMap(255);

    private static int a(p4 p4Var) {
        byte[] bArrB = p4Var.b();
        if (bArrB == null) {
            return 1;
        }
        int iC = p4Var.c();
        int iA = p4Var.a();
        long j = 0;
        for (int i = iA / 4; i < (iA * 3) / 4; i++) {
            for (int i2 = iC / 4; i2 < (iC * 3) / 4; i2++) {
                j += (long) (bArrB[(i * iC) + i2] & UByte.MAX_VALUE);
            }
        }
        return (int) ((j / ((long) bArrB.length)) * 4);
    }

    private static int a(int i, float f2) {
        if (!f.containsKey(Integer.valueOf(i))) {
            float f3 = i / f2;
            int i2 = (int) ((f2 * (((a * f3) + b) * f3)) / ((f3 * ((c * f3) + d)) + e));
            f.put(Integer.valueOf(i), Integer.valueOf(i2));
            return i2;
        }
        return ((Integer) f.get(Integer.valueOf(i))).intValue();
    }

    public static p4 b(p4 p4Var) {
        int iA = a(p4Var);
        int iC = p4Var.c();
        int iA2 = p4Var.a();
        byte[] bArrB = p4Var.b();
        byte[] bArr = new byte[iA2 * iC];
        for (int i = 0; i < iA2; i++) {
            for (int i2 = 0; i2 < iC; i2++) {
                int i3 = (i * iC) + i2;
                bArr[i3] = (byte) (a(bArrB[i3] & UByte.MAX_VALUE, iA) & 255);
            }
        }
        f = new HashMap(255);
        return new e6(bArr, iC, iA2, 0, 0, iC, iA2, false);
    }
}
