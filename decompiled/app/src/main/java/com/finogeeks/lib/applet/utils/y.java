package com.finogeeks.lib.applet.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class y {
    public static final int a(BitmapFactory.Options options, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(options, "options");
        Pair pair = TuplesKt.to(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        int i3 = 1;
        if (iIntValue > i2 || iIntValue2 > i) {
            int i4 = iIntValue / 2;
            int i5 = iIntValue2 / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i) {
                i3 *= 2;
            }
        }
        return i3;
    }

    public static final boolean a(String srcFilePath, String dstFilePath, int i, int i2, Bitmap.CompressFormat format, int i3) {
        FileOutputStream fileOutputStream;
        Intrinsics.checkParameterIsNotNull(srcFilePath, "srcFilePath");
        Intrinsics.checkParameterIsNotNull(dstFilePath, "dstFilePath");
        Intrinsics.checkParameterIsNotNull(format, "format");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(srcFilePath, options);
            options.inSampleSize = a(options, i, i2);
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(srcFilePath, options);
            if (i != options.outWidth || i2 != options.outHeight) {
                bitmapDecodeFile = Bitmap.createScaledBitmap(bitmapDecodeFile, i, i2, true);
            }
            fileOutputStream = new FileOutputStream(dstFilePath);
            try {
                bitmapDecodeFile.compress(format, i3, fileOutputStream);
                fileOutputStream.flush();
                x.a(fileOutputStream);
                return true;
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    x.a(fileOutputStream);
                    return false;
                } catch (Throwable th2) {
                    x.a(fileOutputStream);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static final float[] a(Matrix values) {
        Intrinsics.checkParameterIsNotNull(values, "$this$values");
        float[] fArr = new float[9];
        values.getValues(fArr);
        return fArr;
    }
}
